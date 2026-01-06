# Sculpture Sales Simulator

A Java application that simulates sculpture inventory management and sales.

## Description

This program simulates a sculpture shop's operations over multiple months. It loads inventory from a CSV file, performs initial purchases, simulates monthly sales, and replenishes stock. Great example of file I/O, object-oriented design, and business logic simulation.

## How It Works

1. Loads sculpture data from CSV (name, type, quantity, price)
2. Performs initial stock purchase
3. Simulates monthly sales cycles
4. Replenishes stock between months
5. Displays status after each phase

## Features

- CSV file parsing
- Object-oriented inventory management
- Multi-month sales simulation
- Stock tracking and replenishment

## Usage

```bash
javac *.java
java Main
```

## Example Output

```
=== INITIAL STOCK ===
Sculpture: Venus, Stock: 10, Price: $500

=== AFTER INITIAL PURCHASE ===
Sculpture: Venus, Stock: 15, Price: $500

=== MONTH 2 ===
Replenishing stock...
```

## Files

- `Main.java` - Entry point and simulation controller
- `Sculpture.java` - Sculpture data model
- `SculptureApp.java` - Business logic and CSV parsing
- `list.csv` - Sample inventory data
