const form = document.getElementById('loginForm');
const mensajeError = document.getElementById('mensajeError');

form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const usuario = document.getElementById('usuario').value;
    const contrasena = document.getElementById('contrasena').value;

    mensajeError.textContent = '';

    try {
        const res = await fetch('/api/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ usuario, contrasena })
        });

        if (!res.ok) {
            mensajeError.textContent = 'Usuario o contraseña incorrectos';
            return;
        }

        const datos = await res.json();

        // Guardamos la sesión en el navegador (dura mientras la pestaña esté abierta)
        sessionStorage.setItem('usuarioActivo', JSON.stringify(datos));

        // Redirige según el rol
        if (datos.rol === 'ADMIN') {
            window.location.href = 'personas.html';
        } else {
            // Por ahora, como no hay otra pantalla lista, mostramos un mensaje
            alert(`Bienvenido ${datos.nombre}. Tu rol es ${datos.rol}. Aún no hay una vista para este rol.`);
        }

    } catch (error) {
        mensajeError.textContent = 'Error de conexión con el servidor';
    }
});