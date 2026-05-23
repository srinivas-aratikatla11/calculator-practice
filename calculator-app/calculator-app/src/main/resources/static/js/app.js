// =============================================
//  DEMO CALCULATOR - Frontend JS
//  Calls the Spring Boot REST API
// =============================================

const API_BASE = '/api/calculator';
let history = [];

async function calculate(operation) {
  const num1 = parseFloat(document.getElementById('num1').value);
  const num2 = parseFloat(document.getElementById('num2').value);
  const statusBar = document.getElementById('statusBar');

  // Validate inputs
  if (isNaN(num1) || isNaN(num2)) {
    showError('Please enter valid numbers in both fields.');
    return;
  }

  statusBar.textContent = '';
  setResultLoading();

  try {
    const response = await fetch(`${API_BASE}/calculate`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ num1, num2, operation })
    });

    const data = await response.json();

    if (!response.ok || !data.success) {
      showError(data.errorMessage || 'Calculation failed.');
      setResultError();
      return;
    }

    // Show result
    document.getElementById('resultDisplay').textContent = formatNumber(data.result);
    document.getElementById('expression').textContent = data.expression;
    document.getElementById('resultDisplay').style.color = 'var(--accent-color)';

    // Add to history
    addToHistory(data.expression);

  } catch (err) {
    showError('Could not connect to server. Is the backend running?');
    setResultError();
    console.error('API error:', err);
  }
}

function formatNumber(num) {
  // Show up to 8 decimal places, strip trailing zeros
  if (Number.isInteger(num)) return num.toString();
  return parseFloat(num.toFixed(8)).toString();
}

function showError(msg) {
  document.getElementById('statusBar').textContent = '⚠ ' + msg;
}

function setResultLoading() {
  document.getElementById('resultDisplay').textContent = '...';
  document.getElementById('resultDisplay').style.color = 'var(--text-muted)';
}

function setResultError() {
  document.getElementById('resultDisplay').textContent = 'Error';
  document.getElementById('resultDisplay').style.color = 'var(--danger-color)';
}

function clearAll() {
  document.getElementById('num1').value = '';
  document.getElementById('num2').value = '';
  document.getElementById('resultDisplay').textContent = '0';
  document.getElementById('resultDisplay').style.color = 'var(--accent-color)';
  document.getElementById('expression').textContent = '—';
  document.getElementById('statusBar').textContent = '';
}

function addToHistory(expression) {
  history.unshift(expression); // newest first
  if (history.length > 15) history.pop(); // keep max 15
  renderHistory();
}

function clearHistory() {
  history = [];
  renderHistory();
}

function renderHistory() {
  const list = document.getElementById('historyList');
  if (history.length === 0) {
    list.innerHTML = '<li class="empty-history">No calculations yet...</li>';
    return;
  }
  list.innerHTML = history
    .map(expr => `<li><span class="history-item-result">${expr}</span></li>`)
    .join('');
}

// Allow Enter key to trigger calculate - defaults to Add
document.addEventListener('keydown', (e) => {
  if (e.key === 'Enter') calculate('add');
});
