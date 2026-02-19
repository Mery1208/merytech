package com.mery.utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.mery.DAO.DAOFactory;
import com.mery.models.ItemCarrito;
import com.mery.models.Producto;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Utilidades para gestionar el carrito anónimo en cookies JSON.
 * La cookie dura 2 días (172800 segundos).
 */
public class CarritoUtils {

    private static final String COOKIE_NAME = "carritoMeryTech";
    private static final int COOKIE_MAX_AGE = 172800; // 2 días
    private static final Gson gson = new Gson();

    /**
     * Lee el carrito desde la cookie. Devuelve lista vacía si no existe.
     */
    public static List<ItemCarrito> leerCarritoCookie(HttpServletRequest request) {
        List<ItemCarrito> items = new ArrayList<>();
        Cookie[] cookies = request.getCookies();
        if (cookies == null)
            return items;

        for (Cookie c : cookies) {
            if (COOKIE_NAME.equals(c.getName())) {
                try {
                    String json = URLDecoder.decode(c.getValue(), "UTF-8");
                    // La cookie guarda solo idProducto y cantidad para evitar datos obsoletos
                    Type listType = new TypeToken<List<ItemCookieDTO>>() {
                    }.getType();
                    List<ItemCookieDTO> dtos = gson.fromJson(json, listType);
                    if (dtos != null) {
                        for (ItemCookieDTO dto : dtos) {
                            Producto prod = DAOFactory.getProductoDAO().getById(dto.idProducto);
                            if (prod != null) {
                                items.add(new ItemCarrito(prod, dto.cantidad));
                            }
                        }
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
                break;
            }
        }
        return items;
    }

    /**
     * Guarda el carrito en la cookie como JSON (solo idProducto + cantidad).
     */
    public static void guardarCarritoCookie(HttpServletResponse response, List<ItemCarrito> items) {
        List<ItemCookieDTO> dtos = new ArrayList<>();
        for (ItemCarrito item : items) {
            dtos.add(new ItemCookieDTO(item.getProducto().getIdProducto(), item.getCantidad()));
        }
        try {
            String json = URLEncoder.encode(gson.toJson(dtos), "UTF-8");
            Cookie cookie = new Cookie(COOKIE_NAME, json);
            cookie.setMaxAge(COOKIE_MAX_AGE);
            cookie.setPath("/");
            response.addCookie(cookie);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    /**
     * Elimina la cookie del carrito.
     */
    public static void borrarCarritoCookie(HttpServletResponse response) {
        Cookie cookie = new Cookie(COOKIE_NAME, "");
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);
    }

    /** DTO interno para serializar en la cookie. */
    private static class ItemCookieDTO {
        int idProducto;
        int cantidad;

        ItemCookieDTO(int idProducto, int cantidad) {
            this.idProducto = idProducto;
            this.cantidad = cantidad;
        }
    }
}
