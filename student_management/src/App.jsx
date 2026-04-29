import React, { useState } from "react";
import StudentForm from "./components/StudentForm";
import StudentList from "./components/StudentList";
import "./App.css";

function App() {
  const [refresh, setRefresh] = useState(false);

  const triggerRefresh = () => {
    setRefresh(!refresh);
  };

  return (
    <div className="container">
      <h1>🎓 Student Management</h1>
      <StudentForm refresh={triggerRefresh} />
      <StudentList refreshTrigger={refresh} />
    </div>
  );
}

export default App;