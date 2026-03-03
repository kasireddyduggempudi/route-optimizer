# Delivery Route Optimizer

## Overview

This project implements a delivery route optimization system for a delivery executive handling multiple food orders.

Given:
- Delivery executive current location
- Multiple orders
- Each order containing:
    - Restaurant location (pickup)
    - Customer location (drop)
    - Preparation time

The system determines the optimal delivery sequence to minimize total completion time.

Travel time is calculated using the Haversine formula with an assumed average speed of **20 km/hr**.

---

## Problem Statement

A delivery executive (for example, Aman) receives a batch of N orders.

Each order consists of:
- A restaurant location
- A customer location
- A preparation time

All restaurants:
- Receive the order at the same time
- Start preparing immediately

The goal is to compute the best possible route that minimizes total delivery time, considering:
- Travel time
- Waiting time (if food is not ready)
- Order sequencing

---

## Assumptions

- All restaurants receive orders simultaneously.
- Food preparation starts immediately.
- Average travel speed is fixed at 20 km/hr.
- The delivery executive can handle multiple orders in a single batch.
- The system optimizes the sequence of batched orders to minimize total completion time.
- In the current implementation, pickup and delivery for each order are handled sequentially (pickup is immediately followed by its drop in route simulation).
- **True multi-pick-before-drop routing (e.g., picking from multiple restaurants before delivering) is not supported in this version**

---

## Approach

This problem resembles a simplified pickup and delivery routing problem.

To balance optimality and scalability, I implemented multiple optimization strategies using the **Strategy Pattern**.

### 1. Brute Force Strategy

- Used when number of orders ≤ 6
- Generates all permutations of orders
- Simulates each route
- Calculates total time (including waiting)
- Selects the minimum

This guarantees an optimal solution for small batch sizes.

Factorial growth increases very quickly:

| Orders | Permutations |
|--------|-------------|
| 3      | 6           |
| 4      | 24          |
| 5      | 120         |
| 6      | 720         |
| 7      | 5040        |

720 permutations are acceptable, but beyond that performance degrades rapidly.

---

### 2. Greedy Strategy

- Used when number of orders > 6
- Selects the next nearest restaurant dynamically
- Accounts for preparation time
- Allows batching multiple pickups before completing all deliveries (depending on route order)
- Avoids excessive computation

This does not guarantee global optimality but scales much better for larger batches.

---

### Strategy Selection

Strategy selection is handled through a `RouteStrategyFactory`.

- If orders ≤ 6 → Brute Force
- Otherwise → Greedy

This keeps the system:
- Open for extension
- Cleanly structured
- Easy to add new optimization strategies later

---

## How to Run the Project

### Prerequisites

- Java 17+
- Maven 3.8+

---

### Build the project

```bash
mvn clean install
```

### Run the application

```bash
mvn spring-boot:run
```
or

> Open the project in Intellij and Run the project clicking the play icon on top
