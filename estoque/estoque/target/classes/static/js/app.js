async function api(url, opcoes = {}) {
  const resposta = await fetch(url, {
    headers: { 'Content-Type': 'application/json' },
    ...opcoes
  });
  if (resposta.status === 401) {
    window.location.href = '/login.html';
    throw new Error('Sessão expirada. Faça login novamente.');
  }
  const dados = await resposta.json().catch(() => ({}));
  if (!resposta.ok) throw new Error(dados.erro || 'Erro inesperado. Tente novamente.');
  return dados;
}

function mostrarMensagem(texto, tipo = 'sucesso') {
  const el = document.getElementById('mensagem');
  if (!el) return;
  el.textContent = texto;
  el.className = 'msg ' + tipo;
  window.scrollTo({ top: 0, behavior: 'smooth' });
}

function escapar(valor) {
  const div = document.createElement('div');
  div.textContent = valor ?? '';
  return div.innerHTML;
}

function formatarMoeda(valor) {
  return Number(valor).toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' });
}

async function carregarUsuarioLogado() {
  const el = document.getElementById('usuario-logado');
  if (!el) return;
  try {
    const u = await api('/api/usuarios/me');
    el.textContent = 'Olá, ' + u.nome;
  } catch (e) {
  }
}

document.addEventListener('DOMContentLoaded', carregarUsuarioLogado);
