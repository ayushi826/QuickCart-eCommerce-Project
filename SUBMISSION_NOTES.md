# QuickCart — Submission Notes

## Abstract
QuickCart is a multi-page eCommerce demonstration application built with a React frontend and Java Spring Boot REST API. Users can browse and search products, view product details, manage a shopping bag, complete a demo checkout, and review demo order history. The admin demonstration page supports product creation and deletion.

## Pages
Home, Shop, Product Details, Shopping Bag, Checkout, Order Confirmation, Customer Sign-in Demo, Profile, Order History, and Admin Dashboard.

## Architecture
React + Vite frontend → REST API → Spring Boot Controller → Spring Data JPA Repository → H2 database.

## Implemented
Product listing, product search, category filtering, product details, add/remove/update cart quantities, demo checkout, local order history, demo sign-in, admin product create/delete.

## Limitations
Authentication and admin authorization are demonstration-only and not secured. Cart and order data are stored in browser localStorage. Payment processing and persistent order management are not implemented.
