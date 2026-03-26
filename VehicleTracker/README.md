# Vehicle Tracker

A Java console application for managing a vehicle fleet.
Built as a portfolio project to demonstrate core Java skills.

## Features

- Add vehicles with name, plate number, driver, speed, and fuel level
- View the full fleet with all details
- Update a vehicle's speed and fuel level
- Remove a vehicle from the fleet
- Data persists between sessions via file I/O (fleet.txt)

## Concepts Demonstrated

- Object-oriented programming — Vehicle class with fields, constructor, getters and setters
- ArrayList of objects
- File I/O — saving and loading data with FileWriter and BufferedReader
- Menu-driven application loop using while and switch
- Input handling with Scanner and Integer.parseInt / Double.parseDouble
- Exception handling with try/catch for IOException

## How to Run

1. Open the project in IntelliJ IDEA
2. Run VehicleTracker.java
3. Use the menu to manage your fleet
4. Data is automatically saved to fleet.txt on exit

## Project Structure
```
VehicleTracker/
├── Vehicle.java         # Vehicle class — blueprint for each vehicle
├── VehicleTracker.java  # Main application — menu, file I/O, all features
└── fleet.txt            # Auto-generated — stores fleet data between sessions
```

## Author

Cameron Brighton — Junior Java Developer
github.com/CreatorCam604