// SPORTZONE - app.js
// Funcionalidades: navegación móvil, canchas (API), filtros, reserva, costo, noticias, contacto, scroll top.

const state = { canchas: [], filtro: 'Todos' };

/* ===================== CANCHAS (API) ===================== */
async function cargarCanchas() {
  try {
    const res = await fetch('/canchas');
    state.canchas = await res.json();
  } catch (e) {
    state.canchas = [];
  }
  renderCanchas();
}

function renderCanchas() {
  const lista = document.getElementById('lista-canchas');
  const vacio = document.getElementById('mensaje-vacio');
  const contador = document.getElementById('contador-canchas');
  const stat = document.getElementById('stat-canchas');
  if (!lista) return;

  const filtradas = state.filtro === 'Todos'
    ? state.canchas
    : state.canchas.filter(c => c.deporte === state.filtro);

  lista.innerHTML = '';
  filtradas.forEach((c, idx) => {
    const card = document.createElement('article');
    card.className = 'cancha-card';
    card.setAttribute('data-deporte', c.deporte);
    card.id = `cancha-card-${idx + 1}`;

    const deporteIcon = c.deporte === 'Futbol' ? '⚽' : c.deporte === 'Basquet' ? '🏀' : '🏐';
    const deporteLabel = c.deporte === 'Futbol' ? 'Fútbol' : c.deporte === 'Basquet' ? 'Básquet' : 'Vóley';
    const img = c.deporte === 'Futbol'
      ? 'https://images.unsplash.com/photo-1529900748604-07564a03e7a6?q=80&w=900&auto=format&fit=crop'
      : c.deporte === 'Basquet'
        ? 'https://images.unsplash.com/photo-1546519638-68e109498ffc?q=80&w=900&auto=format&fit=crop'
        : 'https://images.unsplash.com/photo-1612872087720-bb876e2e67d1?q=80&w=900&auto=format&fit=crop';

    card.innerHTML = `
      <div class="cancha-card-img">
        <img src="${img}" alt="Cancha de ${escapeHtml(deporteLabel)}" loading="lazy">
        <span class="cancha-sport-badge">${deporteIcon} ${escapeHtml(deporteLabel)}</span>
      </div>
      <div class="cancha-card-body">
        <span class="sport">${escapeHtml(c.deporte)}</span>
        <h3 class="cancha-nombre">${escapeHtml(c.nombre)}</h3>
        <p class="cancha-tipo">Superficie: ${escapeHtml(c.tipo)}</p>
        <div class="cancha-card-footer">
          <p class="price">S/ ${Number(c.tarifaHora).toFixed(2)} <span class="price-unit">/ hora</span></p>
          <a class="btn-card-reservar" href="#reserva" data-cancha-id="${idx + 1}">Reservar</a>
        </div>
      </div>
    `;
    lista.appendChild(card);
  });

  // botones "Reservar" de las tarjetas -> preseleccionan cancha
  lista.querySelectorAll('.btn-card-reservar').forEach(btn => {
    btn.addEventListener('click', () => {
      const id = btn.getAttribute('data-cancha-id');
      const select = document.getElementById('cancha');
      if (select && id) select.value = id;
    });
  });

  if (contador) contador.textContent = `Mostrando ${filtradas.length} cancha${filtradas.length === 1 ? '' : 's'}`;
  if (vacio) vacio.hidden = filtradas.length !== 0;
  if (stat) stat.textContent = String(state.canchas.length);
}

function escapeHtml(str) {
  return String(str).replace(/[&<>"']/g, m => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[m]));
}

/* ===================== FILTROS CANCHAS ===================== */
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

/* ===================== FORMULARIO RESERVA ===================== */
function configurarFormulario() {
  const form = document.getElementById('form-reserva');
  const resultado = document.getElementById('resultado');
  const nombre = document.getElementById('nombreSolicitante');
  const btnCosto = document.getElementById('btn-costo');
  if (!form) return;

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

  if (btnCosto) {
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
          costoBox.textContent = (data && data.mensaje) ? data.mensaje : 'No se pudo calcular el costo.';
        }
      } catch (err) {
        costoBox.className = 'resultado resultado-error';
        costoBox.textContent = 'No se pudo conectar con el servidor.';
      }
    });
  }

  form.addEventListener('reset', () => {
    setTimeout(() => {
      mostrarResultado('neutral', 'Completa el formulario y presiona "Evaluar reserva".');
      const costoBox = document.getElementById('resultado-costo');
      if (costoBox) { costoBox.className = 'resultado resultado-neutral'; costoBox.textContent = 'Calcula el costo según la cancha y las horas.'; }
    }, 0);
  });
}

function mostrarResultado(tipo, mensaje) {
  const resultado = document.getElementById('resultado');
  if (!resultado) return;
  resultado.className = 'resultado ' + (tipo === 'ok' ? 'resultado-ok' : tipo === 'error' ? 'resultado-error' : 'resultado-neutral');
  resultado.textContent = mensaje;
}

/* ===================== MENÚ MÓVIL ===================== */
function configurarMenu() {
  const toggle = document.getElementById('menu-toggle');
  const nav = document.getElementById('main-nav');
  if (!toggle || !nav) return;

  toggle.addEventListener('click', () => {
    const abierto = nav.classList.toggle('open');
    toggle.classList.toggle('open', abierto);
    toggle.setAttribute('aria-expanded', abierto ? 'true' : 'false');
  });

  // Cerrar al hacer clic en un enlace
  nav.querySelectorAll('a[href^="#"]').forEach(a => {
    a.addEventListener('click', () => {
      nav.classList.remove('open');
      toggle.classList.remove('open');
      toggle.setAttribute('aria-expanded', 'false');
    });
  });

  // Resaltar link activo al hacer scroll
  const sections = document.querySelectorAll('section[id]');
  const links = nav.querySelectorAll('.nav-link');
  function onScroll() {
    let current = '';
    sections.forEach(sec => {
      const top = sec.offsetTop - 120;
      if (window.scrollY >= top) current = sec.getAttribute('id');
    });
    links.forEach(link => {
      link.classList.toggle('active', link.getAttribute('href') === '#' + current);
    });
  }
  window.addEventListener('scroll', onScroll, { passive: true });
  onScroll();
}

/* ===================== NOTICIAS: filtro + búsqueda ===================== */
function configurarNoticias() {
  const filtro = document.getElementById('filtro-noticia-deporte');
  const buscador = document.getElementById('buscador-noticias');
  const cards = document.querySelectorAll('.news-card');
  const empty = document.getElementById('news-empty');

  function aplicar() {
    const dep = filtro ? filtro.value.toLowerCase() : 'todos';
    const q = buscador ? buscador.value.trim().toLowerCase() : '';
    let visibles = 0;
    cards.forEach(card => {
      const cardDep = (card.getAttribute('data-deporte') || '').toLowerCase();
      const texto = card.textContent.toLowerCase();
      const okDep = (dep === 'todos' || cardDep === dep);
      const okQ = (q === '' || texto.includes(q));
      const show = okDep && okQ;
      card.style.display = show ? '' : 'none';
      if (show) visibles++;
    });
    if (empty) empty.hidden = visibles !== 0;
  }

  if (filtro) filtro.addEventListener('change', aplicar);
  if (buscador) buscador.addEventListener('input', aplicar);

  // Botones "Leer más"
  document.querySelectorAll('.btn-read').forEach(btn => {
    btn.addEventListener('click', () => {
      const id = btn.getAttribute('data-target');
      const more = document.getElementById('news-more-' + (id ? id.replace('n','') : ''));
      // fallback: buscar por data-target en el mismo card
      const card = btn.closest('.news-card');
      const moreEl = card ? card.querySelector('.news-more') : more;
      if (!moreEl) return;
      const visible = !moreEl.hidden;
      moreEl.hidden = visible;
      btn.textContent = visible ? 'Leer más' : 'Leer menos';
    });
  });
}

/* ===================== CONTACTO: validación ===================== */
function configurarContacto() {
  const form = document.getElementById('form-contacto');
  if (!form) return;
  const nombre = document.getElementById('contacto-nombre');
  const email = document.getElementById('contacto-email');
  const deporte = document.getElementById('contacto-deporte');
  const mensaje = document.getElementById('contacto-mensaje');
  const resultado = document.getElementById('contacto-resultado');

  function setError(id, msg) {
    const el = document.getElementById(id);
    if (el) el.textContent = msg;
  }
  function limpiarErrores() {
    setError('error-nombre', '');
    setError('error-email', '');
    setError('error-deporte', '');
    setError('error-mensaje', '');
  }
  function esEmail(val) {
    return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(val);
  }

  form.addEventListener('submit', (e) => {
    e.preventDefault();
    limpiarErrores();
    let ok = true;
    const vNombre = nombre.value.trim();
    const vEmail = email.value.trim();
    const vDeporte = deporte.value;
    const vMensaje = mensaje.value.trim();

    if (!vNombre) { setError('error-nombre', 'El nombre es obligatorio.'); ok = false; }
    else if (vNombre.length < 3) { setError('error-nombre', 'Ingresa un nombre válido (mínimo 3 caracteres).'); ok = false; }

    if (!vEmail) { setError('error-email', 'El correo es obligatorio.'); ok = false; }
    else if (!esEmail(vEmail)) { setError('error-email', 'Ingresa un correo válido (ej: nombre@correo.com).'); ok = false; }

    if (!vDeporte) { setError('error-deporte', 'Selecciona tu deporte favorito.'); ok = false; }

    if (!vMensaje) { setError('error-mensaje', 'El mensaje es obligatorio.'); ok = false; }
    else if (vMensaje.length < 10) { setError('error-mensaje', 'El mensaje debe tener al menos 10 caracteres.'); ok = false; }

    if (!ok) {
      resultado.className = 'resultado resultado-error';
      resultado.textContent = 'Corrige los campos marcados para continuar.';
      return;
    }

    resultado.className = 'resultado resultado-ok';
    resultado.textContent = `¡Gracias, ${vNombre}! Tu mensaje sobre ${vDeporte} fue enviado correctamente. (Demostración)`;
    form.reset();
  });

  form.addEventListener('reset', () => {
    limpiarErrores();
    resultado.className = 'resultado resultado-neutral';
    resultado.textContent = 'Completa el formulario y presiona "Enviar mensaje".';
  });
}

/* ===================== BOTÓN VOLVER ARRIBA ===================== */
function configurarBackToTop() {
  const btn = document.getElementById('btn-volver-arriba');
  if (!btn) return;
  function toggle() {
    if (window.scrollY > 500) btn.classList.add('show');
    else btn.classList.remove('show');
  }
  window.addEventListener('scroll', toggle, { passive: true });
  btn.addEventListener('click', () => window.scrollTo({ top: 0, behavior: 'smooth' }));
  toggle();
}

/* ===================== INIT ===================== */
document.addEventListener('DOMContentLoaded', () => {
  configurarMenu();
  configurarFiltros();
  configurarFormulario();
  cargarCanchas();
  configurarNoticias();
  configurarContacto();
  configurarBackToTop();
});
