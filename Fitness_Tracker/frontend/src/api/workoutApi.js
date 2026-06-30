const BASE_URL = "http://localhost:8080";

export async function createWorkout(userId, name) {
  const response = await fetch(`${BASE_URL}/users/${userId}/workouts`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      name: name,
    }),
  });

  if (!response.ok) {
    throw new Error("Failed to create workout");
  }

  return response.json();
}

export async function getWorkouts(userId) {
  const response = await fetch(`http://localhost:8080/users/${userId}/workouts`);

  if (!response.ok) {
    throw new Error("Failed to fetch workouts");
  }

  return response.json();
}