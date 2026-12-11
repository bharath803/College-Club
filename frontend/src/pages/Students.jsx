import { useEffect, useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import StudentForm from "../components/StudentForm";

function Students() {
  const { isAdmin } = useAuth();
  const [clubs, setStudents] = useState([]);
  const [editing, setEditing] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  const loadStudents = async () => {
    try {
      const { data } = await api.get("/clubs");
      setStudents(data);
      setError("");
    } catch {
      setError("Could not load students");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadStudents();
  }, []);

  const handleSave = async (student) => {
    try {
      if (editing) {
        await api.put(`/clubs/${editing.id}`, student);
      } else {
        await api.post("/clubs", student);
      }
      setEditing(null);
      await loadStudents();
      return true;
    } catch (err) {
      setError(err.response?.status === 403 ? "Only admins can do this" : "Save failed");
      return false;
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this student?")) return;
    try {
      await api.delete(`/clubs/${id}`);
      await loadStudents();
    } catch (err) {
      setError(err.response?.status === 403 ? "Only admins can do this" : "Delete failed");
    }
  };

  return (
    <div>
      <h2>Club</h2>
      {error && <p className="error">{error}</p>}

      {isAdmin && (
        <StudentForm
          key={editing?.id ?? "new"}
          initial={editing}
          onSave={handleSave}
          onCancel={() => setEditing(null)}
        />
      )}

      {loading ? (
        <p>Loading...</p>
      ) : clubs.length === 0 ? (
        <p>No students yet.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Contact_email</th>
              <th>Coordinator</th>
              <th>Category</th>
              {isAdmin && <th>Actions</th>}
            </tr>
          </thead>
          <tbody>
            {clubs.map((s) => (
              <tr key={s.id}>
                <td>{s.id}</td>
                <td>{s.name}</td>
                <td>{s.contact_email}</td>
                <td>{s.coordinator}</td>
                <td>{s.category}</td>
                {isAdmin && (
                  <td className="row">
                    <button className="secondary" onClick={() => setEditing(s)}>Edit</button>
                    <button className="danger" onClick={() => handleDelete(s.id)}>Delete</button>
                  </td>
                )}
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default Students