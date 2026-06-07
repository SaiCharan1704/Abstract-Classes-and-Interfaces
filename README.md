# Abstract Classes and Interfaces in Java

A core object-oriented programming (OOP) project designed to demonstrate the functional differences, use cases, and syntax variations between **Interfaces** and **Abstract Classes** in Java.

## 📌 Project Overview
This repository contains a clean Java implementation that designs a flexible geometric shape hierarchy. It fulfills the following requirements:
1. **`Shape` (Interface):** Defines the contracts for calculating structural properties (`calculateArea()` and `calculatePerimeter()`).
2. **`Circle` (Concrete Class):** Implements `Shape` directly, representing a non-polygonal geometry.
3. **`Polygon` (Abstract Class):** Implements `Shape` while introducing an abstract layer to manage properties native to multi-sided figures (like trackable side counts).
4. **`Square` (Concrete Class):** Inherits from `Polygon` to utilize both the side-tracking mechanics and shape calculation contracts.

---

## 🛠️ Architecture & Class Hierarchy

```text
       ┌───────────────┐
       │   <<interface>>│
       │     Shape     │
       └───────┬───────┘
               │
       ┌───────┴───────┐
       ▼               ▼
┌────────────┐   ┌──────────────┐
│   Circle   │   │  «abstract»  │
└────────────┘   │   Polygon    │
                 └──────┬───────┘
                        │
                 ┌──────┴───────┐
                 ▼              ▼
           ┌────────────┐
           │   Square   │
           └────────────┘
