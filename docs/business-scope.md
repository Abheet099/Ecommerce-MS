# Business Scope

## Purpose

Build an enterprise-style e-commerce backend that is useful as a real application design exercise, not only a CRUD demo. The system should support customer shopping, admin operations, support visibility, checkout failure handling, reporting, and operational observability.

## In Scope

- Customer registration and login
- Product browsing and product detail viewing
- Cart management
- Checkout and order placement
- Inventory reservation and stock deduction
- Mock payment processing with success and failure flows
- Shipment creation and tracking simulation
- Customer notifications through simulated channels
- Admin product and inventory management
- Admin reporting for sales, orders, payments, and inventory
- Support user visibility into order, payment, and shipment status

## Out Of Scope For Initial Version

- Real payment gateway integration
- Real carrier integration
- Coupons and promotions
- Product reviews and ratings
- Recommendations
- Marketplace sellers
- Returns and replacement workflows
- Multi-currency support
- Advanced tax calculation

## Success Criteria

- A customer can browse products, add items to cart, and complete checkout.
- Inventory is reserved before payment and released if payment fails.
- Orders have clear status history.
- Admin users can manage products and stock.
- Support users can diagnose failed or delayed orders.
- Reporting views are built from business events.
- The system can run locally with Docker Compose.

