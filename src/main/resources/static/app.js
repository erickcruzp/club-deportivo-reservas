// Club Deportivo - lógica de UI (catálogo + reserva)
const state = { canchas: [], filtro: 'Todos' };

async function cargarCanchas() {
  const res = await fetch('/canchas');
  state.canchas = await res.json();
  renderCanchas();
}

function renderCanchas() {
  const lista = document.getElementById('lista-canchas');
  const vacio = document.getElementById('mensaje-vacio');
  const contador = document.getElementById('contador-canchas');
  const filtradas = state.filtro === 'Todos'
    ? state.canchas
    : state.canchas.filter(c => c.deporte === state.filtro);

  lista.innerHTML = '';
  filtradas.forEach((c, idx) => {
    const card = document.createElement('article');
    card.className = 'card cancha-card';
    card.setAttribute('data-deporte', c.deporte);
    card.id = `cancha-card-${idx + 1}`;
    card.innerHTML = `
      <span class="sport">${escapeHtml(c.deporte)}</span>
      <h3 class="cancha-nombre">${escapeHtml(c.nombre)}</h3>
      <p class="cancha-tipo">Tipo: ${escapeHtml(c.tipo)}</p>
      <p class="price">S/ ${Number(c.tarifaHora).toFixed(2)} por hora</p>
    `;
    lista.appendChild(card);
  });

  contador.textContent = `Mostrando ${filtradas.length} cancha${filtradas.length === 1 ? '' : 's'}`;
  vacio.hidden = filtradas.length !== 0;
  document.getElementById('stat-canchas').textContent = String(state.canchas.length);
}

function escapeHtml(str) {
  return String(str).replace(/[&<>"]/g, m => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[m]));
}

function configurarFiltros() {
  document.querySelectorAll('.filter-btn').forEach(btn => {
    btn.addEventListener('click', () => {
      document.querySelectorAll('.filter-btn').forEach(b => { b.classList.remove('active'); b.setAttribute('aria-pressed', 'false'); });
      btn.classList.add('active');
      btn.setAttribute('aria-pressed', 'true');
      state.filtro = btn.dataset.deporte;
      renderCanchas();
    });
  });
}

function configurarFormulario() {
  const form = document.getElementById('form-reserva');
  const resultado = document.getElementById('resultado');
  const nombre = document.getElementById('nombreSolicitante');
  const btnCosto = document.getElementById('btn-costo');

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    const nombreVal = nombre.value.trim();
    if (!nombreVal) {
      mostrarResultado('error', 'Ingresa el nombre de quien reserva.');
      nombre.focus();
      return;
    }
    const idDeportista = document.getElementById('deportista').value;
    const cupos = document.getElementById('cupos').value;
    const reservas = document.getElementById('reservasActivas').value;

    resultado.className = 'resultado resultado-neutral';
    resultado.textContent = 'Evaluando reserva...';

    try {
      const url = `/api/reservas/evaluar?idDeportista=${encodeURIComponent(idDeportista)}&cuposDisponibles=${encodeURIComponent(cupos)}&reservasActivas=${encodeURIComponent(reservas)}`;
      const res = await fetch(url);
      const texto = await res.text();
      if (res.ok) {
        mostrarResultado('ok', texto + ` | Solicitante: ${nombreVal}`);
      } else {
        mostrarResultado('error', texto);
      }
    } catch (err) {
      mostrarResultado('error', 'No se pudo conectar con el servidor.');
    }
  });

  btnCosto.addEventListener('click', async () => {
    const idCancha = document.getElementById('cancha').value;
    const horas = document.getElementById('horas').value;
    const costoBox = document.getElementById('resultado-costo');
    costoBox.className = 'resultado resultado-neutral';
    costoBox.textContent = 'Calculando costo...';
    try {
      const res = await fetch(`/api/reservas/costo?idCancha=${encodeURIComponent(idCancha)}&horas=${encodeURIComponent(horas)}`);
      const data = await res.json();
      if (res.ok && data.ok) {
        costoBox.className = 'resultado resultado-ok';
        costoBox.textContent = data.mensaje + ` (${horas} hora(s))`;
      } else {
        costoBox.className = 'resultado resultado-error';
        costoBox.textContent = data.mensaje || 'No se pudo calcular el costo.';
      }
    } catch (err) {
      costoBox.className = 'resultado resultado-error';
      costoBox.textContent = 'No se pudo conectar con el servidor.';
    }
  });

  form.addEventListener('reset', () => {
    setTimeout(() => {
      mostrarResultado('neutral', 'Completa el formulario y presiona "Evaluar reserva".');
      const costoBox = document.getElementById('resultado-costo');
      costoBox.className = 'resultado resultado-neutral';
      costoBox.textContent = 'Calcula el costo según la cancha y las horas.';
    }, 0);
  });
}

function mostrarResultado(tipo, mensaje) {
  const resultado = document.getElementById('resultado');
  resultado.className = 'resultado ' + (tipo === 'ok' ? 'resultado-ok' : tipo === 'error' ? 'resultado-error' : 'resultado-neutral');
  resultado.textContent = mensaje;
}

document.addEventListener('DOMContentLoaded', () => {
  configurarFiltros();
  configurarFormulario();
  cargarCanchas();
});
