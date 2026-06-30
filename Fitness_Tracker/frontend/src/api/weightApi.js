const BASE_URL = "http://localhost:8080";

export async function addWeight(userId, weight) {
  const response = await fetch(`${BASE_URL}/users/${userId}/weight`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ weight: Number(weight) }),
  });

  if (!response.ok) {
    throw new Error("Failed to add weight");
  }

  return response.json();
}

export async function getWeightLogs(userId) {
  const response = await fetch(`http://localhost:8080/users/${userId}/weight`);

  if (!response.ok) {
    throw new Error("Failed to fetch weight logs");
  }

  return response.json();
}