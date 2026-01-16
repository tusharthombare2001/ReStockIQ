import { useState } from "react";
import { saveProduct } from  "../service/ProductService";

import "./Product.css";

function AddProduct() {

  const [product, setProduct] = useState({
    name: "",
    price: "",
    reorderLevel: "",
    category: "",
    active: true
  });

  const [msg, setMsg] = useState("");

  const handleChange = (e) => {
    setProduct({
      ...product,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await saveProduct(product);
      setMsg("✅ Product saved successfully");
    } catch (err) {
      setMsg("❌ Validation error or server issue");
    }
  };

  return (
    <div className="page">
      <div className="product-container">
        <h2>Add Product</h2>

        <form onSubmit={handleSubmit}>
          <input
            name="name"
            placeholder="Product Name"
            onChange={handleChange}
            required
          />

          <input
            name="price"
            type="number"
            placeholder="Price"
            onChange={handleChange}
          />

          <input
            name="reorderLevel"
            type="number"
            placeholder="Reorder Level"
            onChange={handleChange}
            required
          />

          <input
            name="category"
            placeholder="Category"
            onChange={handleChange}
          />

          <button type="submit">Save Product</button>
        </form>

        <p>{msg}</p>
      </div>
    </div>
  );
}

export default AddProduct;
