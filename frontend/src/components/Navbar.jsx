import { useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

function Navbar() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  if (!user) return null;

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <nav className="navbar">
      <strong>Club Directory</strong>
      <div>
        <span className="badge">{user.username} · {user.role}</span>
        <button className="secondary" onClick={handleLogout}>Logout</button>
      </div>
    </nav>
  );
}

export default Navbar