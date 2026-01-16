import { Link } from "react-router-dom";
import "./Home.css";

function Home() {
  return (
    <div>
      <header className="navbar">
        <h2 className="logo">ReStockIQ</h2>

 <Link to="/add-product" className="nav-item">
            Add Product
          </Link>

          <Link to="/get-product" className="nav-item">
            Get Product
          </Link>

        

        <Link to="/login">
          <button className="login-btn">Login</button>
        </Link>



      </header>

      <div className="content">
        <h1>Welcome to ReStockIQ</h1>
        <p>Smart Inventory Management System</p>
      </div>
    </div>
  );
}

export default Home;
