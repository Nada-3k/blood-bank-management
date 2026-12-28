# Blood Bank Management System

A Java console app that registers blood donors, queues patient requests, and finds donors for each request. It is built on hand-written data structures instead of the Java collections.

## Features

- Register and remove donors and patients
- Process patient requests in arrival order and list donors with the same blood type
- Search donors by blood type and city
- Count donors by city, and patients by blood type, city or urgency
- Look up a patient request by ID

## Data structures

| Structure | Used for | Why |
|---|---|---|
| Singly linked list | Donors | Donors can be added or removed without shifting elements |
| Linked-list queue | Patient requests | First in, first out matches how requests are handled |

## Run it

You need JDK 8 or later.

```bash
javac -d out src/bloodbank/*.java
java -cp out bloodbank.BloodBankApp
```

The app starts with made-up sample donors and patients, so every menu option can be tried right away.

## Known limits

- Matching uses the same blood type only. It does not apply medical compatibility rules, such as O- being a universal donor.
- Urgency is recorded and counted, but does not change the queue order.
- Data is kept in memory and is lost on exit.

## About

Group project (five students) for CS 212, Data Structures, Princess Nourah bint Abdulrahman University, 2025. The basic linked list and queue operations follow the standard textbook form; the search, count and processing methods were added for this project.
