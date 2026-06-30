const BASE_URL = "http://localhost:8080";

export async function addExercise(workoutId, exerciseName, sets, reps, weight) {
  const response = await fetch(`${BASE_URL}/workouts/${workoutId}/exercises`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      exerciseName,
      sets: Number(sets),
      reps: Number(reps),
      weight: Number(weight),
    }),
  });

  if (!response.ok) {
    throw new Error("Failed to add exercise");
  }

  return response.json();
}

export async function getExercises(workoutId) {
  const response = await fetch(`http://localhost:8080/workouts/${workoutId}/exercises`);

  if (!response.ok) {
    throw new Error("Failed to fetch exercises");
  }

  return response.json();
}