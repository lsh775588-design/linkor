import { API_BASE_URL } from "@/constants/config";
import { getToken } from "@/store/auth";

function authHeaders(): Record<string, string> {
  const token = getToken();
  return {
    "Content-Type": "application/json",
    ...(token ? { Authorization: `Bearer ${token}` } : {}),
  };
}

async function handleResponse(response: Response) {
  const json = await response.json();
  if (!json.success) {
    throw new Error(json.message);
  }
  return json.data;
}

export async function apiPost(path: string, body: unknown) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method: "POST",
    headers: authHeaders(),
    body: JSON.stringify(body),
  });
  return handleResponse(response);
}

export async function apiGet(path: string) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method: "GET",
    headers: authHeaders(),
  });
  return handleResponse(response);
}

export async function apiPatch(path: string) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method: "PATCH",
    headers: authHeaders(),
  });
  return handleResponse(response);
}
