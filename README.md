# Hospital Queue Management System

A Java application that implements a priority queue system for managing hospital cases. The system organizes patients based on the severity of their conditions, ensuring that critical cases are attended to first.

## Features

- Priority-based patient queue management
- Patient information tracking (name, address, CPF, phone number)
- Case management with descriptions
- Automatic sorting based on priority levels (1-critical to 4-low)

## Usage

The system uses the following priority levels:
1. Critical
2. Serious
3. Medium
4. Low

Each patient case includes:
- Patient's personal information
- Case description
- Priority level

## Implementation Details

The project uses Java's `PriorityQueue` implementation for efficient queue management and implements the `Comparable` interface for proper case prioritization.