---
title: Prenotazioni laboratori Java
description: Demo visiva e interattiva del progetto Java per prenotare i laboratori scolastici, con controlli, calendario, occupazione settimanale e CSV.
---

<style>
:root {
--bg:#f4f1fb;
--surface:#ffffff;
--text:#211a33;
--muted:#6b6480;
--brand:#6546c8;
--brand-dark:#432b91;
--accent:#f2a541;
--green:#16834b;
--red:#b42318;
--border:#ded7f2;
--shadow:0 16px 40px rgba(58,38,116,.13);
}
body { background:var(--bg); color:var(--text); font-family:Inter,ui-sans-serif,system-ui,-apple-system,BlinkMacSystemFont,"Segoe UI",sans-serif; }
.page-header { display:none; }
.main-content { max-width:1180px; padding:34px 18px 64px; }
.main-content h1,.main-content h2,.main-content h3 { color:var(--text); }
.hero {
padding:clamp(30px,6vw,64px);
border-radius:30px;
background:linear-gradient(135deg,#332064,#6546c8 58%,#8b5cf6);
color:white;
box-shadow:var(--shadow);
}
.eyebrow { margin:0 0 10px; color:#ffd08a; font-size:.82rem; font-weight:850; letter-spacing:.14em; text-transform:uppercase; }
.hero h1 { margin:0 0 16px; color:white; font-size:clamp(2.4rem,6vw,4.8rem); line-height:1.02; letter-spacing:-.04em; }
.hero p { max-width:760px; font-size:1.12rem; }
.actions { display:flex; flex-wrap:wrap; gap:12px; margin-top:26px; }
.button {
display:inline-flex; align-items:center; justify-content:center; min-height:44px; padding:10px 18px;
border-radius:999px; background:white; color:var(--brand-dark)!important; font-weight:800; text-decoration:none!important;
}
.button.secondary { background:transparent; color:white!important; box-shadow:inset 0 0 0 1px rgba(255,255,255,.7); }
.notice { margin:22px 0 0; padding:14px 16px; border:1px solid #f0cf8d; border-radius:14px; background:#fff4d6; }
.stats { display:grid; grid-template-columns:repeat(4,1fr); gap:14px; margin:24px 0; }
.stats article,.panel,.lab-card {
background:var(--surface); border:1px solid var(--border); border-radius:22px; box-shadow:var(--shadow);
}
.stats article { padding:22px; }
.stats strong { display:block; font-size:2.15rem; line-height:1; }
.stats span,.muted { color:var(--muted); }
.section-title { margin:46px 0 18px; }
.section-title h2 { margin-bottom:6px; font-size:clamp(1.9rem,4vw,2.8rem); letter-spacing:-.03em; }
.lab-grid,.two-columns { display:grid; grid-template-columns:repeat(2,minmax(0,1fr)); gap:20px; }
.lab-card { padding:26px; }
.lab-icon { font-size:2.7rem; }
.lab-card h3 { margin:10px 0 6px; font-size:1.55rem; }
.badge { display:inline-flex; padding:4px 10px; border-radius:999px; background:#eee9ff; color:var(--brand-dark); font-size:.86rem; font-weight:800; }
.panel { padding:clamp(20px,4vw,32px); }
.lab-buttons { display:flex; flex-wrap:wrap; gap:9px; margin-bottom:18px; }
.lab-buttons button,.booking-form button,.csv-actions button,.small {
min-height:42px; padding:9px 15px; border:1px solid var(--border); border-radius:999px;
background:white; color:var(--text); font:inherit; font-weight:800; cursor:pointer;
}
.lab-buttons button.active { background:var(--brand); border-color:var(--brand); color:white; }
.table-wrap { overflow-x:auto; }
table { width:100%; min-width:820px; border-collapse:collapse; }
th,td { padding:11px; border-bottom:1px solid var(--border); text-align:left; vertical-align:middle; }
th { color:var(--muted); font-size:.82rem; letter-spacing:.04em; text-transform:uppercase; }
.timetable td { min-width:118px; height:62px; }
.slot {
width:100%; min-height:48px; padding:7px; border:0; border-radius:12px; font:inherit; font-size:.86rem; font-weight:750; cursor:pointer;
}
.slot.free { background:#e9f7ef; color:var(--green); }
.slot.free:hover { background:#d5f0df; }
.slot.booked { background:#eee9ff; color:var(--brand-dark); cursor:default; }
.booking-form label { display:block; margin:18px 0 7px; font-weight:800; }
.booking-form input,.booking-form select {
width:100%; min-height:46px; padding:10px 13px; border:1px solid #c9bfe8; border-radius:12px;
background:white; color:var(--text); font:inherit;
}
.booking-form button[type="submit"] { width:100%; margin-top:22px; background:var(--brand); border-color:var(--brand); color:white; }
.message { display:none; margin-top:18px; padding:15px; border-radius:14px; font-weight:750; }
.message.success { display:block; background:#e7f4ec; color:var(--green); }
.message.error { display:block; background:#fdecec; color:var(--red); }
.occupancy { margin:18px 0; }
.occupancy-head { display:flex; justify-content:space-between; gap:16px; margin-bottom:7px; font-weight:800; }
.bar { height:14px; overflow:hidden; border-radius:999px; background:#e9e3f8; }
.bar span { display:block; height:100%; min-width:3px; border-radius:999px; background:linear-gradient(90deg,var(--brand),var(--accent)); }
pre {
overflow-x:auto; padding:18px; border-radius:16px; background:#211a33; color:#f5f1ff;
font-size:.92rem; line-height:1.55;
}
.csv-actions { display:flex; flex-wrap:wrap; gap:10px; margin-top:16px; }
.csv-actions button { background:var(--brand); border-color:var(--brand); color:white; }
.small { min-height:36px; padding:7px 12px; white-space:nowrap; }
.concepts { display:flex; flex-wrap:wrap; gap:9px; padding:0; list-style:none; }
.concepts li { padding:8px 12px; border-radius:999px; background:#eee9ff; color:var(--brand-dark); font-weight:750; }
.footer-note { margin-top:34px; color:var(--muted); text-align:center; }
@media (max-width:900px) {
.stats { grid-template-columns:repeat(2,1fr); }
.lab-grid,.two-columns { grid-template-columns:1fr; }
}
</style>

<section class="hero">
<p class="eyebrow">Java · OOP · Eccezioni · CSV</p>
<h1>Prenotazioni laboratori scolastici</h1>
<p>Prova nel browser la logica del programma Java: calendario settimanale, controllo dei conflitti, postazioni disponibili, occupazione e salvataggio CSV.</p>
<div class="actions">
<a class="button" href="#calendario">Apri il calendario</a>
<a class="button secondary" href="https://github.com/pakotocci-ux/prenotazioni-laboratori-java">Apri il codice su GitHub</a>
</div>
</section>

<div class="notice"><strong>Demo visiva su GitHub Pages.</strong> Le prenotazioni restano solo in questa pagina e si azzerano ricaricandola. Il programma originale è l’applicazione Java da console nella repository.</div>

<section class="stats" aria-label="Numeri principali">
<article><strong>2</strong><span>Laboratori</span></article>
<article><strong id="stat-bookings">0</strong><span>Prenotazioni attive</span></article>
<article><strong>8</strong><span>Ore scolastiche al giorno</span></article>
<article><strong>6</strong><span>Giorni a settimana</span></article>
</section>

<section id="laboratori">
<div class="section-title">
<p class="eyebrow">Laboratori</p>
<h2>Gli spazi prenotabili</h2>
</div>
<div class="lab-grid">
<article class="lab-card">
<div class="lab-icon" aria-hidden="true">💻</div>
<span class="badge">INF1 · Informatica</span>
<h3>Lab Informatica 1</h3>
<p class="muted">24 postazioni. La classe non può avere più alunni delle postazioni disponibili.</p>
</article>
<article class="lab-card">
<div class="lab-icon" aria-hidden="true">🔌</div>
<span class="badge">ELE1 · Elettronica</span>
<h3>Lab Elettronica</h3>
<p class="muted">15 postazioni. Per questo laboratorio il programma Java non applica il vincolo numerico della classe.</p>
</article>
</div>
</section>

<section id="calendario">
<div class="section-title">
<p class="eyebrow">Calendario</p>
<h2>Settimana dell’11 gennaio 2027</h2>
<p class="muted">Scegli il laboratorio e tocca uno spazio libero per preparare la prenotazione. La domenica la scuola è chiusa.</p>
</div>
<div class="panel">
<div class="lab-buttons" id="lab-buttons"></div>
<div class="table-wrap">
<table class="timetable" id="timetable"></table>
</div>
</div>
</section>

<section id="prenota">
<div class="section-title">
<p class="eyebrow">Nuova prenotazione</p>
<h2>Prova i controlli del programma</h2>
<p class="muted">Puoi provare un conflitto, la classe 3BI nel laboratorio di informatica, una domenica oppure l’ora 9.</p>
</div>
<div class="two-columns">
<article class="panel">
<form class="booking-form" id="booking-form">
<label for="lab">Laboratorio</label>
<select id="lab">
<option value="INF1">INF1 · Lab Informatica 1</option>
<option value="ELE1">ELE1 · Lab Elettronica</option>
</select>
<label for="date">Data</label>
<input id="date" type="date" value="2027-01-11" required>
<label for="hour">Ora scolastica</label>
<select id="hour">
<option value="1">Ora 1</option>
<option value="2">Ora 2</option>
<option value="3">Ora 3</option>
<option value="4">Ora 4</option>
<option value="5">Ora 5</option>
<option value="6">Ora 6</option>
<option value="7">Ora 7</option>
<option value="8">Ora 8</option>
<option value="9">Ora 9 · non valida</option>
</select>
<label for="teacher">Docente</label>
<input id="teacher" type="text" value="Rossi" required>
<label for="school-class">Classe</label>
<select id="school-class">
<option value="4AI">4AI · 22 alunni</option>
<option value="3BI">3BI · 27 alunni</option>
</select>
<button type="submit">Prenota laboratorio</button>
<div class="message" id="message" role="status"></div>
</form>
</article>
<article class="panel">
<h3>Occupazione settimanale</h3>
<p class="muted">Calcolata su 6 giorni × 8 ore, cioè 48 spazi per laboratorio.</p>
<div id="occupancy"></div>
<h3>Regole applicate</h3>
<ul>
<li>Ore ammesse: dalla 1 alla 8.</li>
<li>Nessuna prenotazione la domenica.</li>
<li>Nessuna sovrapposizione nello stesso laboratorio.</li>
<li>In informatica, alunni non superiori alle postazioni.</li>
</ul>
</article>
</div>
</section>

<section id="elenco">
<div class="section-title">
<p class="eyebrow">Elenco</p>
<h2>Prenotazioni registrate</h2>
</div>
<div class="panel table-wrap">
<table>
<thead><tr><th>Data</th><th>Ora</th><th>Laboratorio</th><th>Docente</th><th>Classe</th><th>Alunni</th><th></th></tr></thead>
<tbody id="booking-rows"></tbody>
</table>
</div>
</section>

<section id="csv">
<div class="section-title">
<p class="eyebrow">Salvataggio</p>
<h2>Anteprima del file CSV</h2>
<p class="muted">Ogni riga usa il formato del programma Java: laboratorio, data, ora, docente, classe e numero di alunni separati da punto e virgola.</p>
</div>
<div class="panel">
<pre id="csv-preview"></pre>
<div class="csv-actions">
<button type="button" id="download-csv">Scarica prenotazioni.csv</button>
</div>
</div>
</section>

<section id="java">
<div class="section-title">
<p class="eyebrow">Codice Java</p>
<h2>Classi e concetti utilizzati</h2>
</div>
<div class="panel">
<ul class="concepts">
<li>Main</li>
<li>TipoLab</li>
<li>PrenotazioneException</li>
<li>Laboratorio</li>
<li>Classe</li>
<li>Prenotazione</li>
<li>GestorePrenotazioni</li>
<li>LocalDate</li>
<li>Stream API</li>
<li>File CSV</li>
</ul>
<p><a href="https://github.com/pakotocci-ux/prenotazioni-laboratori-java/blob/main/src/Main.java">Apri src/Main.java</a> · <a href="https://github.com/pakotocci-ux/prenotazioni-laboratori-java/blob/main/output-esempio.txt">Vedi l’output di esempio</a></p>
</div>
</section>

<p class="footer-note">Progetto Java da console · Demo interattiva GitHub Pages</p>
<p class="footer-note">© 2026 Pasquale Tocci. Tutti i diritti riservati. Copia, modifica e riutilizzo richiedono autorizzazione scritta.</p>

<script>
const labs = [
{ code: 'INF1', name: 'Lab Informatica 1', seats: 24, type: 'INFORMATICA' },
{ code: 'ELE1', name: 'Lab Elettronica', seats: 15, type: 'ELETTRONICA' }
];
const classes = [
{ name: '4AI', students: 22 },
{ name: '3BI', students: 27 }
];
let bookings = [
{ id: 1, lab: 'INF1', date: '2027-01-11', hour: 2, teacher: 'Rossi', className: '4AI', students: 22 },
{ id: 2, lab: 'INF1', date: '2027-01-11', hour: 1, teacher: 'Bianchi', className: '4AI', students: 22 },
{ id: 3, lab: 'ELE1', date: '2027-01-11', hour: 2, teacher: 'Neri', className: '3BI', students: 27 }
];
let selectedLab = 'INF1';
const week = [
{ label: 'Lunedì 11', date: '2027-01-11' },
{ label: 'Martedì 12', date: '2027-01-12' },
{ label: 'Mercoledì 13', date: '2027-01-13' },
{ label: 'Giovedì 14', date: '2027-01-14' },
{ label: 'Venerdì 15', date: '2027-01-15' },
{ label: 'Sabato 16', date: '2027-01-16' }
];

function labByCode(code) {
return labs.find((lab) => lab.code === code);
}
function classByName(name) {
return classes.find((schoolClass) => schoolClass.name === name);
}
function formatDate(value) {
const parts = value.split('-').map(Number);
return new Date(parts[0], parts[1] - 1, parts[2]).toLocaleDateString('it-IT');
}
function showMessage(text, type) {
const message = document.querySelector('#message');
message.textContent = text;
message.className = 'message ' + type;
}

function renderLabButtons() {
document.querySelector('#lab-buttons').innerHTML = labs.map((lab) =>
'<button type="button" data-lab="' + lab.code + '" class="' + (lab.code === selectedLab ? 'active' : '') + '">' + lab.code + ' · ' + lab.name + '</button>'
).join('');
document.querySelectorAll('#lab-buttons button').forEach((button) => {
button.addEventListener('click', () => {
selectedLab = button.dataset.lab;
document.querySelector('#lab').value = selectedLab;
renderAll();
});
});
}

function renderTimetable() {
let html = '<thead><tr><th>Ora</th>' + week.map((day) => '<th>' + day.label + '</th>').join('') + '</tr></thead><tbody>';
for (let hour = 1; hour <= 8; hour++) {
html += '<tr><th>Ora ' + hour + '</th>';
week.forEach((day) => {
const booking = bookings.find((item) => item.lab === selectedLab && item.date === day.date && item.hour === hour);
if (booking) {
html += '<td><button type="button" class="slot booked" disabled>' + booking.className + '<br>' + booking.teacher + '</button></td>';
} else {
html += '<td><button type="button" class="slot free" data-date="' + day.date + '" data-hour="' + hour + '">Libero</button></td>';
}
});
html += '</tr>';
}
html += '</tbody>';
document.querySelector('#timetable').innerHTML = html;
document.querySelectorAll('.slot.free').forEach((slot) => {
slot.addEventListener('click', () => {
document.querySelector('#lab').value = selectedLab;
document.querySelector('#date').value = slot.dataset.date;
document.querySelector('#hour').value = slot.dataset.hour;
document.querySelector('#prenota').scrollIntoView({ behavior: 'smooth' });
showMessage('Spazio libero selezionato: completa docente e classe, poi premi Prenota laboratorio.', 'success');
});
});
}

function renderBookings() {
const sorted = [...bookings].sort((a, b) => a.date.localeCompare(b.date) || a.hour - b.hour || a.lab.localeCompare(b.lab));
document.querySelector('#booking-rows').innerHTML = sorted.map((booking) =>
'<tr><td>' + formatDate(booking.date) + '</td><td>Ora ' + booking.hour + '</td><td><strong>' + booking.lab + '</strong> · ' + labByCode(booking.lab).name + '</td><td>' + booking.teacher + '</td><td>' + booking.className + '</td><td>' + booking.students + '</td><td><button type="button" class="small" data-cancel="' + booking.id + '">Annulla</button></td></tr>'
).join('');
document.querySelectorAll('[data-cancel]').forEach((button) => {
button.addEventListener('click', () => {
bookings = bookings.filter((booking) => booking.id !== Number(button.dataset.cancel));
renderAll();
showMessage('Prenotazione annullata nella demo.', 'success');
});
});
document.querySelector('#stat-bookings').textContent = bookings.length;
}

function renderOccupancy() {
document.querySelector('#occupancy').innerHTML = labs.map((lab) => {
const count = bookings.filter((booking) => booking.lab === lab.code && week.some((day) => day.date === booking.date)).length;
const percent = count / 48 * 100;
const label = percent.toFixed(1).replace('.', ',') + '%';
return '<div class="occupancy"><div class="occupancy-head"><span>' + lab.code + ' · ' + lab.name + '</span><span>' + label + '</span></div><div class="bar"><span style="width:' + Math.max(percent, 1) + '%"></span></div></div>';
}).join('');
}

function csvText() {
return [...bookings]
.sort((a, b) => a.date.localeCompare(b.date) || a.hour - b.hour)
.map((booking) => [booking.lab, booking.date, booking.hour, booking.teacher, booking.className, booking.students].join(';'))
.join('\n');
}
function renderCsv() {
document.querySelector('#csv-preview').textContent = csvText() || 'Nessuna prenotazione.';
}
function renderAll() {
renderLabButtons();
renderTimetable();
renderBookings();
renderOccupancy();
renderCsv();
}

document.querySelector('#lab').addEventListener('change', (event) => {
selectedLab = event.target.value;
renderAll();
});

document.querySelector('#booking-form').addEventListener('submit', (event) => {
event.preventDefault();
const lab = labByCode(document.querySelector('#lab').value);
const date = document.querySelector('#date').value;
const hour = Number(document.querySelector('#hour').value);
const teacher = document.querySelector('#teacher').value.trim();
const schoolClass = classByName(document.querySelector('#school-class').value);
const parts = date.split('-').map(Number);
const selectedDate = new Date(parts[0], parts[1] - 1, parts[2]);

if (!teacher) {
showMessage('Inserisci il nome del docente.', 'error');
return;
}
if (hour < 1 || hour > 8) {
showMessage('Errore: ora non valida: ' + hour + '. Sono ammesse le ore dalla 1 alla 8.', 'error');
return;
}
if (selectedDate.getDay() === 0) {
showMessage('Errore: la scuola è chiusa la domenica.', 'error');
return;
}
const conflict = bookings.find((booking) => booking.lab === lab.code && booking.date === date && booking.hour === hour);
if (conflict) {
showMessage('Errore: laboratorio già occupato il ' + formatDate(date) + ' all’ora ' + hour + ' da ' + conflict.className + ' (' + conflict.teacher + ').', 'error');
return;
}
if (lab.type === 'INFORMATICA' && schoolClass.students > lab.seats) {
showMessage('Errore: postazioni insufficienti per la classe ' + schoolClass.name + ' (' + schoolClass.students + ' alunni, ' + lab.seats + ' postazioni).', 'error');
return;
}

bookings.push({
id: bookings.length ? Math.max(...bookings.map((booking) => booking.id)) + 1 : 1,
lab: lab.code,
date,
hour,
teacher,
className: schoolClass.name,
students: schoolClass.students
});
selectedLab = lab.code;
renderAll();
showMessage('OK: ' + lab.code + ' prenotato il ' + formatDate(date) + ' all’ora ' + hour + ' per ' + schoolClass.name + '.', 'success');
});

document.querySelector('#download-csv').addEventListener('click', () => {
const blob = new Blob([csvText() + '\n'], { type: 'text/csv;charset=utf-8' });
const url = URL.createObjectURL(blob);
const link = document.createElement('a');
link.href = url;
link.download = 'prenotazioni.csv';
link.click();
URL.revokeObjectURL(url);
});

renderAll();
</script>
