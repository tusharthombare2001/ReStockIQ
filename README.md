# ReStockIQ – Smart Inventory with Auto-Reorder Engine

                       ## 📌 Project Purpose
Manual inventory tracking often leads to stockouts and delayed reordering.  
ReStockIQ automates reorder decisions when stock falls below a defined threshold, while still keeping **admin approval** in control.  
The system is inspired by real-world **ERP inventory workflows**.

										---

                      ## 🚀 Core Features
 					- Product and Inventory management
					- Sell operation with stock validation
					- Automatic reorder request when stock falls below threshold
					- Admin approval or rejection of reorder requests
					- Low-stock visibility API for operational monitoring
					- Global exception handling for clean API responses

										---

							## 🔄 High-Level Flow

										---

							## 🔗 API List
					- POST `/api/products`
					- POST `/api/inventory`
					- POST `/api/sell`
					- POST `/api/reorders/{id}/approve`
					- GET `/api/inventory/low-stock`

										---

							## 🛠 Tech Stack
					- Java
					- Spring Boot
					- Spring Data JPA
					- MySQL
					- Hibernate

										---

						## 📊 System Flow Diagram



								[ Client / User ]
      									  |
      									  v
								[ Sell Product API ]
     								      |
   									       v
								[ Inventory Updated ]
     									   |
    								       v
								[ Check Stock Level ]
       									   |
  								 (Stock <= Reorder Level?)
     									   |
    									  YES
     									   |
     									   v
								[ Create ReorderRequest (PENDING) ]
    									    |
    									    v
								[ Admin Reviews Reorder ]
      									    |
 								  -------------------------
							      |                       |
 								  v                       v
								[ APPROVE ]            REJECT[^REJECT]
 								  |                       |
  								  v                       v
								[ Stock Increased ]    NO change [^NO change]

  					          