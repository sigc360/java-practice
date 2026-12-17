# RC Car Race Simulator

A Java program that tests whether remote-controlled cars can finish a race track
before their battery runs out.

## The rules
- Every car starts with 100% battery.
- Each drive moves the car `speed` metres and uses `batteryDrain`% battery.
- If the battery is lower than the drain, the car can't drive anymore.
- A car finishes if it reaches the track distance before that happens.
