/**
 * registro.js - Validaciones Ajax para el formulario de registro
 * - Comprueba disponibilidad del email en tiempo real
 * - Calcula la letra del NIF automáticamente
 * - Valida que las contraseñas coincidan
 */

// ============================================================
// Comprobación de email disponible (Ajax)
// ============================================================
const emailInput = document.getElementById('email');
const emailMsg = document.getElementById('emailMsg');
let emailTimer;

if (emailInput) {
    emailInput.addEventListener('input', function () {
        clearTimeout(emailTimer);
        const email = this.value.trim();
        emailMsg.textContent = '';
        this.classList.remove('error', 'ok');

        if (!email || !email.includes('@')) return;

        emailTimer = setTimeout(() => {
            fetch(getContextPath() + '/Ajax?accion=checkEmail&email=' + encodeURIComponent(email))
                .then(r => r.json())
                .then(data => {
                    if (data.disponible) {
                        emailMsg.textContent = '✅ Email disponible';
                        emailMsg.style.color = 'var(--success)';
                        emailInput.classList.add('ok');
                        emailInput.classList.remove('error');
                    } else {
                        emailMsg.textContent = '❌ Email ya registrado';
                        emailMsg.style.color = 'var(--danger)';
                        emailInput.classList.add('error');
                        emailInput.classList.remove('ok');
                    }
                })
                .catch(() => { emailMsg.textContent = ''; });
        }, 600);
    });
}

// ============================================================
// Cálculo de letra del NIF (Ajax)
// ============================================================
const nifNumerosInput = document.getElementById('nifNumeros');
const nifInput = document.getElementById('nif');
const nifMsg = document.getElementById('nifMsg');

if (nifNumerosInput) {
    nifNumerosInput.addEventListener('input', function () {
        const numeros = this.value.trim();
        if (numeros.length === 8 && /^\d{8}$/.test(numeros)) {
            fetch(getContextPath() + '/Ajax?accion=nifLetra&numeros=' + numeros)
                .then(r => r.json())
                .then(data => {
                    if (data.letra) {
                        nifInput.value = numeros + data.letra;
                        nifMsg.textContent = 'Letra calculada: ' + data.letra;
                    }
                })
                .catch(() => {});
        } else {
            nifMsg.textContent = '';
        }
    });
}

// ============================================================
// Validación de contraseñas coincidentes
// ============================================================
const passInput = document.getElementById('password');
const repiteInput = document.getElementById('repitePassword');
const passMsg = document.getElementById('passMsg');

if (repiteInput) {
    repiteInput.addEventListener('input', function () {
        if (passInput.value === this.value) {
            passMsg.textContent = '✅ Las contraseñas coinciden';
            passMsg.style.color = 'var(--success)';
            this.classList.add('ok');
            this.classList.remove('error');
        } else {
            passMsg.textContent = '❌ Las contraseñas no coinciden';
            passMsg.style.color = 'var(--danger)';
            this.classList.add('error');
            this.classList.remove('ok');
        }
    });
}

// ============================================================
// Bloquear envío si email no disponible o contraseñas distintas
// ============================================================
const formRegistro = document.getElementById('formRegistro');
if (formRegistro) {
    formRegistro.addEventListener('submit', function (e) {
        if (emailInput && emailInput.classList.contains('error')) {
            e.preventDefault();
            alert('El email introducido ya está registrado.');
            return;
        }
        if (passInput && repiteInput && passInput.value !== repiteInput.value) {
            e.preventDefault();
            alert('Las contraseñas no coinciden.');
        }
    });
}

// ============================================================
// Utilidad: obtener el context path desde la URL
// ============================================================
function getContextPath() {
    const path = window.location.pathname;
    const parts = path.split('/');
    // El context path es la primera parte de la URL
    return '/' + parts[1];
}
