const BASE_URL = "http://localhost:8080";

export async function createUser(email) {
  const response = await fetch(`${BASE_URL}/users`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ email }),
  });

  if (!response.ok) {
    throw new Error("Failed to create user");
  }

  return response.json();
}