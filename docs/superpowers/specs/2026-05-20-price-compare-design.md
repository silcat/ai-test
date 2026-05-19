# Price Compare - Design Spec

## Overview

A web tool for individual consumers to search a product once and see its price across JD.com, Taobao, and Pinduoduo in a single unified table, with spec filtering, price history charts, and favorites.

**MVP focus**: Single-product cross-platform comparison. Cross-model comparison deferred.

## Architecture

```
price-compare-web/          Frontend (Vue 3 + TS + Vite)
  port :5173 dev
  proxy /api/* -> localhost:8080
  MSW intercepts /api/* in mock mode

ai-test/                    Existing Maven project
  ai-test-service/
    ai-test-price/          REST controller, service, mock data
  ai-test-service-api/
    ai-test-price-api/      DTOs, VOs, request/response types
```

Frontend and backend are separate projects. In mock phase, the frontend runs standalone with MSW — no backend needed for UI development.

## Tech Stack

| Layer | Choice | Notes |
|-------|--------|-------|
| Frontend | Vue 3 + TypeScript + Vite | Pinia for state, Vue Router for routing |
| Charts | ECharts | Price history line chart |
| Mock | MSW (Mock Service Worker) | Intercepts at network level, shares API types |
| Backend | Spring Boot (Java) | Extends existing ai-test Maven project |
| Build | Maven (backend), Vite (frontend) | Independent builds |

## Data Model

### Product (search result item)

- id: string
- name: string ("iPhone 16 Pro Max")
- spec: { storage, color, ... }
- platforms: [{ platform, price, url, couponInfo }]
- lowestPrice: number
- imageUrl: string

### PriceHistory

- productId: string
- platform: string
- points: [{ date, price }]

### Favorite

- id: string
- productId: string
- addedAt: ISO timestamp

## API Contracts

| Method | Path | Description | Response |
|--------|------|-------------|----------|
| GET | /api/products/search?q=&spec= | Search products | Product[] |
| GET | /api/products/:id/price-history | Price history per platform | { jd, taobao, pdd } |
| GET | /api/favorites | List favorites | Product[] |
| POST | /api/favorites | Add favorite | { id } |
| DELETE | /api/favorites/:id | Remove favorite | 204 |

## Frontend Component Tree

```
App.vue
+-- SearchView.vue              /  main page
|   +-- SearchBar.vue           search input + button
|   +-- SpecFilter.vue          spec filter tags (storage/color)
|   +-- CompareTable.vue        cross-platform price table
|   |   +-- PlatformCell.vue    single platform price (with coupon)
|   +-- PriceChart.vue          ECharts history chart (drawer/modal)
+-- FavoritesView.vue           /favorites page
    +-- FavoriteList.vue        favorite product list
```

## Backend Module Structure

```
ai-test-price/
  src/main/java/org/muyuan/price/
    controller/PriceController.java
    service/PriceService.java
    service/impl/PriceServiceImpl.java   <- mock data in MVP
    entity/Product.java
    dto/PriceHistoryDTO.java
    mock/ProductMockData.java

ai-test-price-api/
  src/main/java/org/muyuan/price/
    dto/SearchRequest.java
    dto/ProductDTO.java
    vo/ProductVO.java
    vo/PlatformPriceVO.java
    vo/PriceHistoryVO.java
```

## Mock Strategy

- MSW handlers in frontend replicate exact API contract above
- Mock data covers 8-10 products across 2-3 categories (phones, air conditioners)
- Each product has ~3 spec dimensions and prices on all 3 platforms
- Price history is 30-day generated time series
- Switching to real backend: change VITE_API_MODE=real, MSW disables, requests go to localhost:8080

## MVP Scope

- Search product by keyword
- Cross-platform price table (JD / Taobao / PDD)
- Spec filter (storage, color, etc.)
- Price history line chart per product per platform
- Add / view / remove favorites
- Mock data covering 8-10 products

## Out of Scope (v1)

- Cross-model comparison (iPhone 16 vs Xiaomi 15)
- Real e-commerce API / crawler integration
- Coupon auto-calculation (shown as text, not factored into price)
- User accounts / authentication
- Mobile responsive layout (desktop-first for MVP)
- Internationalization
