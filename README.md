# Producer-Consumer Problem in Java

## Project Description
This project demonstrates the Producer-Consumer problem using Java multithreading and `BlockingQueue`.

It uses two producer threads and three consumer threads to process 200 orders using a bounded queue with a capacity of 10.

## Requirements
- 2 Producer Threads
- 3 Consumer Threads
- Queue Capacity: 10
- Total Orders: 200 (100 per producer)
- Graceful thread termination

## Technologies Used
- Java
- Multithreading
- BlockingQueue
- ArrayBlockingQueue
- AtomicInteger

## Implementation Details

1. **ArrayBlockingQueue:** Maintains a bounded queue with a maximum capacity of 10.
2. **Producer:** Two producer threads generate 100 orders each.
3. **Consumer:** Three consumer threads retrieve and process orders.
4. **put():** Adds orders to the queue and waits if it is full.
5. **take():** Retrieves orders and waits if the queue is empty.
6. **join():** Ensures producer threads finish before termination signals are sent.
7. **Poison Pill:** A special value (-1) is used to stop all consumer threads gracefully.

## How It Works

1. Three consumer threads start and wait for orders.
2. Two producer threads generate 200 orders.
3. Consumers retrieve and process orders simultaneously.
4. After both producers finish, three poison pills are inserted into the queue.
5. Each consumer receives one poison pill and terminates.
6. The main thread waits for all consumers to finish.

## How to Run

1. Install JDK 17 or later.
2. Save the program as `ProducerConsumer.java`.
3. Open the terminal in the project folder.
4. Compile the program:
bash
javac ProducerConsumer.java
5. Run the program:
bash
java ProducerConsumer

## Key Features
- Thread-safe communication.
- Fixed-size bounded queue.
- No busy waiting.
- Proper synchronization through BlockingQueue.
- Graceful thread termination.
- All 200 orders are processed.

## Expected Output

Produced: 1
Produced: 2
Consumed: 1
Consumed: 2
...
All 200 orders processed!
```

*Note: The actual production and consumption order may vary because multiple threads execute concurrently.*

## Conclusion

This project demonstrates Java multithreading, inter-thread communication, BlockingQueue operations, and graceful thread termination using poison pills.
