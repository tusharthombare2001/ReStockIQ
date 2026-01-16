
import './App.css';
import { BrowserRouter, Routes, Route } from "react-router-dom";
import Login from "./Login";
import Register from "./Register";
import Home from "./Home"; 

import AddProduct from "./pages/AddProduct";
import GetProduct from "./pages/GetProduct";


function App() {
   return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />

           <Route path="/add-product" element={<AddProduct />} />
        <Route path="/get-product" element={<GetProduct />} />

      </Routes>
    </BrowserRouter>
  );
}


export default App;
