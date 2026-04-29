import React, { useEffect, useState } from "react";
import API from "../services/api";

function StudentList({ refreshTrigger }) {
  const [students, setStudents] = useState([]);

  const fetchStudents = async () => {
    const res = await API.get("");
    setStudents(res.data);
  };

  const deleteStudent = async (id) => {
    await API.delete(`/${id}`);
    fetchStudents();
  };

  useEffect(() => {
    fetchStudents();
  }, [refreshTrigger]);

  return (
    <div>
      {students.map((s) => (
        <div className="student-card" key={s.id}>
          <div>
            <strong>{s.name}</strong><br/>
            {s.email}<br/>
            {s.course}
          </div>
          <button className="delete-btn" onClick={() => deleteStudent(s.id)}>
            Delete
          </button>
        </div>
      ))}
    </div>
  );
}

export default StudentList;