# QuickCart — Multi-page Full-Stack eCommerce Demo

A lightweight student eCommerce application with a multi-page React storefront and a Java Spring Boot REST API.

## Pages
- Home / landing page
- Shop catalogue with search and category filters
- Product detail
- Shopping bag
- Checkout demo and order confirmation
- Customer sign-in demo, profile and order history
- Admin dashboard with product create/delete and recent demo orders

## Stack
- Java 21, Spring Boot 3.4.5, Spring Web, Spring Data JPA, Bean Validation
- H2 in-memory database with sample product seed data
- React + Vite + JavaScript + CSS

## Run locally

Backend:
```bash
cd backend
mvn spring-boot:run
```
API: http://localhost:8080/api/products

Frontend (second terminal):
```bash
cd frontend
npm install
npm run dev
```
Open the Vite URL (usually http://localhost:5173).

Set `VITE_API_URL` to your deployed backend URL before building the frontend for production.

## Important scope and honesty notes
This is a student demonstration MVP. Product catalogue operations use the Spring Boot API when the backend is available. The demo sign-in is not real authentication; admin tools are not protected by Spring Security. Cart and demo orders are stored in browser localStorage, not in the backend database. Checkout does not collect payments. No Stripe, JWT, persistent order API, or production-grade security is implemented.

## Suggested next improvements
Implement Spring Security + JWT, server-side cart/order persistence, authorization for admin endpoints, payment gateway test mode, automated tests, and production deployment with a persistent database.
