const BASE_URL = "http://localhost:8080";

export async function addCalories(userId, calories) {
  const response = await fetch(`${BASE_URL}/users/${userId}/calories`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ calories: Number(calories) }),
  });

  if (!response.ok) {
    throw new Error("Failed to add calories");
  }

  return response.json();
}

export async function getCalorieLogs(userId) {
  const response = await fetch(`http://localhost:8080/users/${userId}/calories`);

  if (!response.ok) {
    throw new Error("Failed to fetch calorie logs");
  }

  return response.json();
}