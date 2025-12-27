# Task Dependency Scheduler (Java CLI)

This Task Dependency Scheduler schedules tasks with dependencies by modeling them as a directed graph and computing a valid execution order using topological sorting. Cycles are detected and reported deterministically.

## Concepts
 Directed graph (adjacency list)
 Topological sort (Kahn’s Algorithm)
 Cycle detection
 Time complexity: O(V + E)

## Commands
add-task <taskName>
add-dependency <task> <dependsOn>
schedule
exit

## Example
add-task A
add-task B
add-task C
add-dependency A B
add-dependency B C
schedule

Output:
C
B
A

## Run
javac Main.java
java Main
