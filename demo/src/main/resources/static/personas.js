const API_URL = '/api/personas';

const form = document.getElementById('personaForm');
const cuerpoTabla = document.getElementById('cuerpoTabla');
const formTitle = document.getElementById('formTitle');
const btnCancelar = document.getElementById('btnCancelar');

const tipoDocInput = document.getElementById('tipoDoc');
const idPersonaInput = document.getElementById('idPersona');
const pNombreInput = document.getElementById('pNombre');
const sNombreInput = document.getElementById('sNombre');
const pApellidoInput = document.getElementById('pApellido');
const sApellidoInput = document.getElementById('sApellido');
const direccionInput = document.getElementById('direccion');
const telefonoInput = document.getElementById('telefono');
const celularInput = document.getElementById('celular');

let editando = false;
let idOriginal = null;

// --- Protección de acceso: solo ADMIN puede ver esta página ---
const sesion = JSON.parse(sessionStorage.getItem('usuarioActivo'));

if (!sesion || sesion.rol !== 'ADMIN') {
    alert('No tienes permiso para acceder a esta página');
    window.location.href = 'index.html';
}
// --- Fin de la protección ---

document.addEventListener('DOMContentLoaded', cargarPersonas);

async function cargarPersonas() {
    const res = await fetch(API_URL);
    const personas = await res.json();

    cuerpoTabla.innerHTML = '';

    personas.forEach(p => {
        const fila = document.createElement('tr');
        fila.innerHTML = `
            <td>${p.id.tipoDocumentoCodTdoc}</td>
            <td>${p.id.idPersona}</td>
            <td>${p.primerNombre} ${p.segundoNombre || ''}</td>
            <td>${p.primerApellido} ${p.segundoApellido || ''}</td>
            <td>${p.direccionPersona}</td>
            <td>${p.telefonoPersona || ''}</td>
            <td>${p.celPersona || ''}</td>
            <td>
                <button class="btn-editar" onclick='editarPersona(${JSON.stringify(p)})'>Editar</button>
                <button class="btn-eliminar" onclick="eliminarPersona('${p.id.tipoDocumentoCodTdoc}', ${p.id.idPersona})">Eliminar</button>
            </td>
        `;
        cuerpoTabla.appendChild(fila);
    });
}

form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const persona = {
        id: {
            tipoDocumentoCodTdoc: tipoDocInput.value,
            idPersona: parseInt(idPersonaInput.value)
        },
        primerNombre: pNombreInput.value,
        segundoNombre: sNombreInput.value || null,
        primerApellido: pApellidoInput.value,
        segundoApellido: sApellidoInput.value || null,
        direccionPersona: direccionInput.value,
        telefonoPersona: telefonoInput.value ? parseInt(telefonoInput.value) : null,
        celPersona: celularInput.value ? parseInt(celularInput.value) : null
    };

    if (editando) {
        await fetch(`${API_URL}/${idOriginal.tipoDoc}/${idOriginal.idPersona}`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(persona)
        });
    } else {
        await fetch(API_URL, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(persona)
        });
    }

    resetFormulario();
    cargarPersonas();
});

function editarPersona(persona) {
    editando = true;
    idOriginal = {
        tipoDoc: persona.id.tipoDocumentoCodTdoc,
        idPersona: persona.id.idPersona
    };

    tipoDocInput.value = persona.id.tipoDocumentoCodTdoc;
    idPersonaInput.value = persona.id.idPersona;
    tipoDocInput.disabled = true;
    idPersonaInput.disabled = true;

    pNombreInput.value = persona.primerNombre;
    sNombreInput.value = persona.segundoNombre || '';
    pApellidoInput.value = persona.primerApellido;
    sApellidoInput.value = persona.segundoApellido || '';
    direccionInput.value = persona.direccionPersona;
    telefonoInput.value = persona.telefonoPersona || '';
    celularInput.value = persona.celPersona || '';

    formTitle.textContent = 'Editando Persona';
    btnCancelar.style.display = 'inline-block';
    window.scrollTo(0, 0);
}

async function eliminarPersona(tipoDoc, idPersona) {
    if (!confirm('¿Seguro que quieres eliminar esta persona?')) return;

    await fetch(`${API_URL}/${tipoDoc}/${idPersona}`, { method: 'DELETE' });
    cargarPersonas();
}

btnCancelar.addEventListener('click', resetFormulario);

function resetFormulario() {
    form.reset();
    editando = false;
    idOriginal = null;
    tipoDocInput.disabled = false;
    idPersonaInput.disabled = false;
    formTitle.textContent = 'Nueva Persona';
    btnCancelar.style.display = 'none';
}