const API_BASE = 'http://localhost:8080';

async function apiPost(path, params) {
    const url = new URL(API_BASE + path);
    Object.entries(params).forEach(([k, v]) => url.searchParams.append(k, v));
    const res = await fetch(url, { method: 'POST' });
    return res.json();
}

async function apiGet(path) {
    const res = await fetch(API_BASE + path);
    return res.json();
}
