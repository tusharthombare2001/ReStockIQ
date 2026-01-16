import { useState } from "react";
import { Link } from "react-router-dom";
import "./Auth.css";

function Register() {

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [role, setRole] = useState("USER");
  const [msg, setMsg] = useState("");

  const registerUser = async () => {
    const response = await fetch("http://localhost:8080/api/auth/register", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email, password, role })
    });

    const text = await response.text();
    setMsg(text);
  };

  return (
    <div className="page">
    <div className="auth-container">
      <h2>Register</h2>

      <input
        type="email"
        placeholder="Email"
        onChange={(e) => setEmail(e.target.value)}
      />

      <input
        type="password"
        placeholder="Password"
        onChange={(e) => setPassword(e.target.value)}
      />

      <select onChange={(e) => setRole(e.target.value)}>
        <option value="USER">USER</option>
        <option value="ADMIN">ADMIN</option>
      </select>

      <button onClick={registerUser}>Register</button>

      <p>{msg}</p>

      <p>
        Already registered? <Link to="/login">Login</Link>
      </p>
    </div>
    </div>
  );
}

export default Register;
