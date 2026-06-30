import { useState } from "react";
import { createUser } from "./api/userApi";
import { addWeight, getWeightLogs } from "./api/weightApi";
import { addCalories, getCalorieLogs } from "./api/calorieApi";
import { createWorkout, getWorkouts } from "./api/workoutApi";
import { addExercise, getExercises } from "./api/exerciseApi";

function App() {
  const [email, setEmail] = useState("");
  const [userId, setUserId] = useState("");
  const [weight, setWeight] = useState("");
  const [weightLogs, setWeightLogs] = useState([]);
  const [message, setMessage] = useState("");
  const [calories, setCalories] = useState("");
  const [calorieLogs, setCalorieLogs] = useState([]);
  const [workoutName, setWorkoutName] = useState("");
  const [workoutId, setWorkoutId] = useState("");
  const [workouts, setWorkouts] = useState([]);
  const [exerciseName, setExerciseName] = useState("");
  const [sets, setSets] = useState("");
  const [reps, setReps] = useState("");
  const [exerciseWeight, setExerciseWeight] = useState("");
  const [exercises, setExercises] = useState([]);

  async function handleCreateUser(e) {
    e.preventDefault();

    try {
      const user = await createUser(email);
      setUserId(user.id);
      setMessage(`User created! ID: ${user.id}, Email: ${user.email}`);
      setEmail("");
    } catch (error) {
      setMessage(error.message);
    }
  }

  async function handleAddWeight(e) {
    e.preventDefault();

    try {
      const weightLog = await addWeight(userId, weight);
      setMessage(`Weight logged: ${weightLog.weight}`);
      setWeight("");
    } catch (error) {
      setMessage(error.message);
    }
  }

  async function handleGetWeightLogs() {
    try {
      const logs = await getWeightLogs(userId);
      setWeightLogs(logs);
      setMessage("Weight history loaded");
    } catch (error) {
      setMessage(error.message);
    }
  }

  async function handleAddCalories(e) {
    e.preventDefault();

    try {
      const calorieLog = await addCalories(userId, calories);
      setMessage(`Calories logged: ${calorieLog.calories}`);
      setCalories("");
    } catch (error) {
      setMessage(error.message);
    }
  }

  async function handleGetCalorieLogs() {
    try {
      const logs = await getCalorieLogs(userId);
      setCalorieLogs(logs);
      setMessage("Calorie history loaded");
    } catch (error) {
      setMessage(error.message);
    }
  }

  async function handleCreateWorkout(e) {
    e.preventDefault();

    try {
      const workout = await createWorkout(userId, workoutName);

      setWorkoutId(workout.id);
      setMessage(`Workout created: ${workout.name}`);

      setWorkoutName("");
    } catch (error) {
      setMessage(error.message);
    }
  }

  async function handleGetWorkouts() {
    try {
      const logs = await getWorkouts(userId);
      setWorkouts(logs);
      setMessage("Workout history loaded");
    } catch (error) {
      setMessage(error.message);
    }
  }

  async function handleAddExercise(e) {
    e.preventDefault();

    try {
      const exercise = await addExercise(
        workoutId,
        exerciseName,
        sets,
        reps,
        exerciseWeight
      );

      setMessage(`Exercise added: ${exercise.exerciseName}`);
      setExerciseName("");
      setSets("");
      setReps("");
      setExerciseWeight("");
    } catch (error) {
      setMessage(error.message);
    }
  }

  async function handleGetExercises() {
    try {
      const logs = await getExercises(workoutId);
      setExercises(logs);
      setMessage("Exercises loaded");
    } catch (error) {
      setMessage(error.message);
    }
  }

  return (
    <div>
      <h1>Fitness Tracker</h1>

      <form onSubmit={handleCreateUser}>
        <h2>Create User</h2>

        <input
          type="email"
          placeholder="Enter email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />

        <button type="submit">Create User</button>
      </form>

      <form onSubmit={handleAddWeight}>
        <h2>Log Weight</h2>

        <input
          type="number"
          placeholder="User ID"
          value={userId}
          onChange={(e) => setUserId(e.target.value)}
        />

        <input
          type="number"
          placeholder="Weight"
          value={weight}
          onChange={(e) => setWeight(e.target.value)}
        />

        <button type="submit">Add Weight</button>
      </form>

      <button onClick={handleGetWeightLogs}>
        View Weight History
      </button>

      <ul>
        {weightLogs.map((log) => (
          <li key={log.id}>
            {log.weight} lbs
          </li>
        ))}
      </ul>

      <form onSubmit={handleAddCalories}>
        <h2>Log Calories</h2>

        <input
          type="number"
          placeholder="User ID"
          value={userId}
          onChange={(e) => setUserId(e.target.value)}
        />

        <input
          type="number"
          placeholder="Calories"
          value={calories}
          onChange={(e) => setCalories(e.target.value)}
        />

        <button type="submit">Add Calories</button>
      </form>

      <button onClick={handleGetCalorieLogs}>
        View Calorie History
      </button>

      <ul>
        {calorieLogs.map((log) => (
          <li key={log.id}>
            {log.calories} calories
          </li>
        ))}
      </ul>

      <form onSubmit={handleCreateWorkout}>
        <h2>Create Workout</h2>

        <input
          type="number"
          placeholder="User ID"
          value={userId}
          onChange={(e) => setUserId(e.target.value)}
        />

        <input
          type="text"
          placeholder="Workout Name"
          value={workoutName}
          onChange={(e) => setWorkoutName(e.target.value)}
        />

        <button type="submit">
          Create Workout
        </button>
      </form>

      <button onClick={handleGetWorkouts}>
        View Workouts
      </button>

      <ul>
        {workouts.map((workout) => (
          <li key={workout.id}>
            ID: {workout.id} — {workout.name}
          </li>
        ))}
      </ul>

      <form onSubmit={handleAddExercise}>
        <h2>Add Exercise</h2>

        <input
          type="number"
          placeholder="Workout ID"
          value={workoutId}
          onChange={(e) => setWorkoutId(e.target.value)}
        />

        <input
          type="text"
          placeholder="Exercise Name"
          value={exerciseName}
          onChange={(e) => setExerciseName(e.target.value)}
        />

        <input
          type="number"
          placeholder="Sets"
          value={sets}
          onChange={(e) => setSets(e.target.value)}
        />

        <input
          type="number"
          placeholder="Reps"
          value={reps}
          onChange={(e) => setReps(e.target.value)}
        />

        <input
          type="number"
          placeholder="Weight"
          value={exerciseWeight}
          onChange={(e) => setExerciseWeight(e.target.value)}
        />

        <button type="submit">Add Exercise</button>
      </form>

      <button onClick={handleGetExercises}>
        View Exercises
      </button>

      <ul>
        {exercises.map((exercise) => (
          <li key={exercise.id}>
            {exercise.exerciseName}: {exercise.sets} sets x {exercise.reps} reps @ {exercise.weight} lbs
          </li>
        ))}
      </ul>

      <p>{message}</p>
    </div>
  );
}

export default App;
