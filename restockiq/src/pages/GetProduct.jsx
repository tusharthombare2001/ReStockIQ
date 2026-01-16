import { useState } from "react";
import { getProductById } from "../service/ProductService";

import "./Product.css";

function GetProduct() {

  const [id, setId] = useState("");
  const [product, setProduct] = useState(null);
  const [msg, setMsg] = useState("");

  const searchProduct = async () => {
    try {
      const res = await getProductById(id);
      setProduct(res.data);
      setMsg("");
    } catch (err) {
      setProduct(null);
      setMsg("❌ Product not found");
    }
  };

  return (
    <div className="page">
      <div className="product-container">
        <h2>Get Product By ID</h2>

        <input
          placeholder="Enter Product ID"
          value={id}
          onChange={(e) => setId(e.target.value)}
        />

        <button onClick={searchProduct}>Search</button>

        {msg && <p>{msg}</p>}

        {product && (
          <div className="product-card">
            <p><b>Name:</b> {product.name}</p>
            <p><b>Price:</b> ₹{product.price}</p>
            <p><b>Reorder Level:</b> {product.reorderLevel}</p>
            <p><b>Category:</b> {product.category}</p>
            <p><b>Status:</b> {product.active ? "Active" : "Inactive"}</p>
          </div>
        )}
      </div>
    </div>
  );
}

export default GetProduct;
