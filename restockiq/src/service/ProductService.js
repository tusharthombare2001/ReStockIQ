import axios from "axios";

const API_URL = "http://localhost:8080/api";

export const saveProduct = (product) => {
  return axios.post(`${API_URL}/save`, product);
};

export const getProductById = (id) => {
  return axios.get(`${API_URL}/${id}`);
};
