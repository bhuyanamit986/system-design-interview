# 1.3 Database Fundamentals

## Table of Contents
- [What are Databases and Why Do They Matter?](#what-are-databases-and-why-do-they-matter)
- [SQL vs NoSQL Databases](#sql-vs-nosql-databases)
- [ACID Properties](#acid-properties)
- [Normalization and Denormalization](#normalization-and-denormalization)
- [Indexing Strategies](#indexing-strategies)
- [Database Design Patterns](#database-design-patterns)
- [Query Optimization](#query-optimization)
- [Transactions and Concurrency](#transactions-and-concurrency)
- [Database Scaling Strategies](#database-scaling-strategies)
- [Practice Examples](#practice-examples)
- [Interview Questions](#interview-questions)
- [Summary & Key Takeaways](#summary--key-takeaways)

---

## What are Databases and Why Do They Matter?

### Understanding Databases in Modern Software

A **database** is an organized collection of data that can be easily accessed, managed, and updated. Think of it as a digital filing cabinet that stores information in a structured way, making it easy to find and use.

```
┌─────────────────────────────────────────────────────────┐
│                WHAT IS A DATABASE?                      │
│                                                         │
│  📊 DATA STORAGE        │  🔍 DATA RETRIEVAL            │
│  • Organized collection │  • Quick search and access    │
│  • Structured format    │  • Complex queries            │
│  • Persistent storage   │  • Filtering and sorting      │
│  • Data integrity       │  • Aggregation and analysis   │
│                         │                               │
│  🔒 DATA MANAGEMENT     │  🚀 PERFORMANCE               │
│  • Concurrent access    │  • Optimized for speed        │
│  • Data consistency     │  • Handles large datasets     │
│  • Security controls    │  • Scalable architecture      │
│  • Backup and recovery  │  • Efficient indexing         │
└─────────────────────────────────────────────────────────┘
```

### Why Databases Are Essential in Software Engineering

```
┌─────────────────────────────────────────────────────────┐
│              WHY DATABASES MATTER                       │
│                                                         │
│  🏢 BUSINESS CRITICAL   │  📈 SCALABILITY               │
│  • Store customer data  │  • Handle millions of users   │
│  • Process transactions │  • Support global operations  │
│  • Generate reports     │  • Manage growing data        │
│  • Enable analytics     │  • Ensure performance         │
│                         │                               │
│  🔒 DATA INTEGRITY      │  🎯 USER EXPERIENCE           │
│  • Prevent data loss    │  • Fast response times        │
│  • Ensure consistency   │  • Reliable data access       │
│  • Maintain accuracy    │  • Seamless operations        │
│  • Support compliance   │  • Real-time updates          │
└─────────────────────────────────────────────────────────┘
```

### Real-World Database Examples

#### E-commerce Platform
```
┌─────────────────────────────────────────────────────────┐
│                E-COMMERCE DATABASE                      │
│                                                         │
│  👥 USERS TABLE         │  🛒 ORDERS TABLE              │
│  • User ID (Primary)    │  • Order ID (Primary)        │
│  • Name, Email          │  • User ID (Foreign Key)      │
│  • Address, Phone       │  • Order Date, Total          │
│  • Password Hash        │  • Status, Payment Info       │
│                         │                               │
│  📦 PRODUCTS TABLE      │  🛍️ ORDER_ITEMS TABLE        │
│  • Product ID (Primary) │  • Order ID (Foreign Key)     │
│  • Name, Description    │  • Product ID (Foreign Key)   │
│  • Price, Category      │  • Quantity, Price            │
│  • Stock, Images        │  • Subtotal                   │
└─────────────────────────────────────────────────────────┘
```

#### Social Media Platform
```
┌─────────────────────────────────────────────────────────┐
│                SOCIAL MEDIA DATABASE                    │
│                                                         │
│  👤 USERS               │  📝 POSTS                     │
│  • User ID, Username    │  • Post ID, User ID           │
│  • Profile Info         │  • Content, Timestamp         │
│  • Privacy Settings     │  • Likes, Comments Count      │
│                         │                               │
│  👥 FOLLOWERS           │  💬 COMMENTS                  │
│  • Follower ID          │  • Comment ID, Post ID        │
│  • Following ID         │  • User ID, Content           │
│  • Follow Date          │  • Timestamp, Likes           │
└─────────────────────────────────────────────────────────┘
```

### Database vs File Storage

```
┌─────────────────────────────────────────────────────────┐
│              DATABASE vs FILE STORAGE                   │
│                                                         │
│  🗄️ FILE STORAGE         │  🗃️ DATABASE STORAGE         │
│  • Simple text files     │  • Structured tables         │
│  • Manual organization   │  • Automatic organization    │
│  • No data validation    │  • Built-in validation       │
│  • No concurrent access  │  • Multi-user support        │
│  • No query language     │  • Powerful query language   │
│  • No relationships      │  • Complex relationships     │
│  • No backup/recovery    │  • Built-in backup/recovery  │
│  • No security           │  • Advanced security         │
│  • No indexing           │  • Optimized indexing        │
└─────────────────────────────────────────────────────────┘
```

### Types of Database Systems

```
┌─────────────────────────────────────────────────────────┐
│                DATABASE TYPES OVERVIEW                  │
│                                                         │
│  📊 RELATIONAL (SQL)    │  📄 NON-RELATIONAL (NoSQL)   │
│  • Tables with rows     │  • Flexible data models      │
│    and columns          │  • Document, Key-Value,       │
│  • ACID compliance      │    Graph, Column-family       │
│  • SQL queries          │  • Eventual consistency       │
│  • Strong consistency   │  • Horizontal scaling        │
│  • Examples: MySQL,     │  • Examples: MongoDB,        │
│    PostgreSQL, Oracle   │    Redis, Neo4j, Cassandra   │
│                         │                               │
│  🏠 IN-MEMORY           │  ☁️ CLOUD DATABASES            │
│  • Data stored in RAM   │  • Managed by cloud          │
│  • Extremely fast       │    providers                 │
│  • Volatile (lost on    │  • Auto-scaling              │
│    restart)             │  • High availability          │
│  • Examples: Redis,     │  • Examples: AWS RDS,        │
│    Memcached            │    Google Cloud SQL,         │
│                         │    Azure Database             │
└─────────────────────────────────────────────────────────┘
```

---

## SQL vs NoSQL Databases

### Comparison Overview

#### Visual Representation:
```
    ┌─────────────────────────────────────────────────────────┐
    │                 DATABASE LANDSCAPE                      │
    │                                                         │
    │  SQL (RELATIONAL)          │  NoSQL (NON-RELATIONAL)   │
    │                            │                           │
    │  ┌─────────────────┐       │  ┌─────────────────┐      │
    │  │     TABLES      │       │  │    DOCUMENTS    │      │
    │  │                 │       │  │                 │      │
    │  │ ID │ Name │ Age │       │  │ {                │      │
    │  │ 1  │ John │ 25  │       │  │   "id": 1,       │      │
    │  │ 2  │ Jane │ 30  │       │  │   "name": "John",│      │
    │  │ 3  │ Bob  │ 35  │       │  │   "age": 25      │      │
    │  └─────────────────┘       │  │ }                │      │
    │                            │  └─────────────────┘      │
    │                            │                           │
    │  • Fixed Schema            │  • Flexible Schema        │
    │  • ACID Compliance         │  • Eventual Consistency   │
    │  • Complex Queries         │  • Horizontal Scaling     │
    │  • Vertical Scaling        │  • High Performance       │
    └─────────────────────────────────────────────────────────┘
```

### SQL Databases (RDBMS)

#### Characteristics:
- **Structured**: Fixed schema with tables, rows, columns
- **ACID Compliant**: Ensures data integrity
- **Complex Queries**: Supports JOINs, subqueries, aggregations
- **Mature Ecosystem**: Well-established tools and practices

#### Popular SQL Databases:
```
┌─────────────────────────────────────────────────────────────┐
│                    SQL DATABASES                            │
├─────────────────────────────────────────────────────────────┤
│ MySQL      │ • Most popular open-source                    │
│            │ • Good for web applications                   │
│            │ • Strong community support                    │
├─────────────────────────────────────────────────────────────┤
│ PostgreSQL │ • Advanced features (JSON, arrays)           │
│            │ • Strong consistency                          │
│            │ • Extensible                                  │
├─────────────────────────────────────────────────────────────┤
│ Oracle     │ • Enterprise-grade                            │
│            │ • Advanced analytics                          │
│            │ • High performance                            │
├─────────────────────────────────────────────────────────────┤
│ SQL Server │ • Microsoft ecosystem                         │
│            │ • Business intelligence                       │
│            │ • Cloud integration                           │
└─────────────────────────────────────────────────────────────┘
```

#### Example Schema Design:
```sql
-- E-commerce Database Schema
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    parent_category_id INT,
    FOREIGN KEY (parent_category_id) REFERENCES categories(category_id)
);

CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INT DEFAULT 0,
    category_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

CREATE TABLE orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL,
    status ENUM('pending', 'processing', 'shipped', 'delivered', 'cancelled') DEFAULT 'pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);
```

### NoSQL Databases

#### Types of NoSQL Databases:

```
    ┌─────────────────────────────────────────────────────────┐
    │                  NoSQL TYPES                            │
    │                                                         │
    │  DOCUMENT        KEY-VALUE       COLUMN-FAMILY  GRAPH   │
    │                                                         │
    │  ┌─────────┐     ┌─────────┐     ┌─────────┐   ┌─────┐ │
    │  │{        │     │ Key:Val │     │ Row Key │   │ A─B │ │
    │  │ "id":1, │     │ ─────── │     │ ─────── │   │ │ │ │ │
    │  │ "name": │     │ user:   │     │ Col Fam │   │ C─D │ │
    │  │ "John"  │     │ {data}  │     │ ─────── │   │     │ │
    │  │}        │     │         │     │ Values  │   │     │ │
    │  └─────────┘     └─────────┘     └─────────┘   └─────┘ │
    │                                                         │
    │  MongoDB        Redis           Cassandra      Neo4j   │
    │  CouchDB        DynamoDB        HBase          ArangoDB│
    └─────────────────────────────────────────────────────────┘
```

#### 1. Document Databases (MongoDB Example):

```javascript
// MongoDB Document Structure
{
  "_id": ObjectId("507f1f77bcf86cd799439011"),
  "user_id": 12345,
  "username": "john_doe",
  "profile": {
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "address": {
      "street": "123 Main St",
      "city": "New York",
      "zipCode": "10001"
    }
  },
  "orders": [
    {
      "order_id": "ORD001",
      "date": ISODate("2023-01-15"),
      "items": [
        {
          "product_id": "PROD123",
          "name": "Laptop",
          "price": 999.99,
          "quantity": 1
        }
      ],
      "total": 999.99
    }
  ],
  "preferences": {
    "newsletter": true,
    "notifications": ["email", "sms"]
  },
  "created_at": ISODate("2023-01-01"),
  "last_login": ISODate("2023-01-15")
}

// MongoDB Operations
// Insert document
db.users.insertOne({
  username: "jane_smith",
  email: "jane@example.com",
  profile: {
    firstName: "Jane",
    lastName: "Smith"
  }
});

// Query documents
db.users.find({
  "profile.email": "john@example.com"
});

// Update document
db.users.updateOne(
  { username: "john_doe" },
  { 
    $set: { "profile.lastName": "Johnson" },
    $push: { "preferences.notifications": "push" }
  }
);

// Aggregation pipeline
db.users.aggregate([
  { $match: { "orders.total": { $gt: 500 } } },
  { $group: { 
      _id: null, 
      avgOrderValue: { $avg: "$orders.total" },
      totalUsers: { $sum: 1 }
    }
  }
]);
```

#### 2. Key-Value Stores (Redis Example):

```python
import redis

# Connect to Redis
r = redis.Redis(host='localhost', port=6379, db=0)

# Basic key-value operations
r.set('user:1000:name', 'John Doe')
r.set('user:1000:email', 'john@example.com')
name = r.get('user:1000:name').decode('utf-8')

# Hash operations (for structured data)
r.hset('user:1000', mapping={
    'name': 'John Doe',
    'email': 'john@example.com',
    'age': 30
})
user_data = r.hgetall('user:1000')

# List operations (for ordered data)
r.lpush('user:1000:orders', 'order:123', 'order:124')
recent_orders = r.lrange('user:1000:orders', 0, 4)

# Set operations (for unique collections)
r.sadd('user:1000:interests', 'technology', 'sports', 'music')
interests = r.smembers('user:1000:interests')

# Sorted sets (for ranked data)
r.zadd('leaderboard', {'player1': 100, 'player2': 150, 'player3': 200})
top_players = r.zrevrange('leaderboard', 0, 2, withscores=True)

# Expiration (TTL)
r.setex('session:abc123', 3600, 'user_data')  # Expires in 1 hour

# Pub/Sub for real-time messaging
r.publish('notifications', 'New message for user 1000')
```

#### 3. Column-Family (Cassandra Example):

```sql
-- Cassandra CQL (Cassandra Query Language)
CREATE KEYSPACE ecommerce 
WITH REPLICATION = {
  'class': 'SimpleStrategy',
  'replication_factor': 3
};

USE ecommerce;

-- Time-series data for user activities
CREATE TABLE user_activities (
    user_id UUID,
    activity_time TIMESTAMP,
    activity_type TEXT,
    details MAP<TEXT, TEXT>,
    PRIMARY KEY (user_id, activity_time)
) WITH CLUSTERING ORDER BY (activity_time DESC);

-- Insert data
INSERT INTO user_activities (user_id, activity_time, activity_type, details)
VALUES (
    uuid(), 
    '2023-01-15 10:30:00', 
    'page_view', 
    {'page': '/products', 'duration': '45s'}
);

-- Query recent activities for a user
SELECT * FROM user_activities 
WHERE user_id = 123e4567-e89b-12d3-a456-426614174000 
AND activity_time >= '2023-01-01'
LIMIT 10;

-- Product catalog with denormalized data
CREATE TABLE products_by_category (
    category TEXT,
    product_id UUID,
    name TEXT,
    price DECIMAL,
    description TEXT,
    tags SET<TEXT>,
    PRIMARY KEY (category, product_id)
);
```

#### 4. Graph Databases (Neo4j Example):

```cypher
// Neo4j Cypher Query Language

// Create nodes
CREATE (john:User {name: 'John Doe', email: 'john@example.com'})
CREATE (jane:User {name: 'Jane Smith', email: 'jane@example.com'})
CREATE (laptop:Product {name: 'Gaming Laptop', price: 1299.99})
CREATE (mouse:Product {name: 'Wireless Mouse', price: 29.99})

// Create relationships
MATCH (john:User {name: 'John Doe'}), (laptop:Product {name: 'Gaming Laptop'})
CREATE (john)-[:PURCHASED {date: '2023-01-15', quantity: 1}]->(laptop)

MATCH (john:User {name: 'John Doe'}), (jane:User {name: 'Jane Smith'})
CREATE (john)-[:FRIENDS_WITH {since: '2022-06-01'}]->(jane)

// Find friends who bought similar products
MATCH (user:User)-[:FRIENDS_WITH]-(friend:User)-[:PURCHASED]->(product:Product)
WHERE user.name = 'John Doe'
RETURN friend.name, product.name, product.price

// Recommendation engine: products bought by friends
MATCH (user:User {name: 'John Doe'})-[:FRIENDS_WITH]-(friend:User)-[:PURCHASED]->(product:Product)
WHERE NOT (user)-[:PURCHASED]->(product)
RETURN product.name, COUNT(*) as friend_purchases
ORDER BY friend_purchases DESC
LIMIT 5

// Find shortest path between users
MATCH path = shortestPath((user1:User {name: 'John Doe'})-[*]-(user2:User {name: 'Bob Wilson'}))
RETURN path
```

### When to Choose SQL vs NoSQL:

#### Choose SQL When:
- **Complex relationships** between data
- **ACID compliance** is critical
- **Complex queries** with JOINs are needed
- **Data consistency** is more important than availability
- **Mature tooling** and expertise is required

#### Choose NoSQL When:
- **Horizontal scaling** is needed
- **Flexible schema** requirements
- **High performance** for simple queries
- **Large volumes** of unstructured data
- **Rapid development** and iteration

---

## ACID Properties

### Overview of ACID:

```
    ┌─────────────────────────────────────────────────────────┐
    │                    ACID PROPERTIES                      │
    │                                                         │
    │  A - ATOMICITY     │  C - CONSISTENCY                  │
    │  All or Nothing    │  Valid State Always               │
    │                    │                                   │
    │  I - ISOLATION     │  D - DURABILITY                   │
    │  Concurrent Safety │  Permanent Storage                │
    └─────────────────────────────────────────────────────────┘
```

### 1. Atomicity ⚛️

**Definition**: A transaction is treated as a single unit - either all operations succeed or all fail.

#### Example Scenario: Bank Transfer
```sql
-- Transfer $100 from Account A to Account B
BEGIN TRANSACTION;

-- Step 1: Debit from Account A
UPDATE accounts 
SET balance = balance - 100 
WHERE account_id = 'A' AND balance >= 100;

-- Step 2: Credit to Account B
UPDATE accounts 
SET balance = balance + 100 
WHERE account_id = 'B';

-- If both operations succeed
COMMIT;

-- If any operation fails
-- ROLLBACK;  -- This undoes all changes
```

#### Implementation Example:
```python
import sqlite3

def transfer_money(conn, from_account, to_account, amount):
    """Atomic money transfer"""
    try:
        cursor = conn.cursor()
        
        # Start transaction
        cursor.execute("BEGIN TRANSACTION")
        
        # Check sufficient balance
        cursor.execute(
            "SELECT balance FROM accounts WHERE account_id = ?", 
            (from_account,)
        )
        balance = cursor.fetchone()[0]
        
        if balance < amount:
            raise ValueError("Insufficient funds")
        
        # Debit from source account
        cursor.execute(
            "UPDATE accounts SET balance = balance - ? WHERE account_id = ?",
            (amount, from_account)
        )
        
        # Credit to destination account
        cursor.execute(
            "UPDATE accounts SET balance = balance + ? WHERE account_id = ?",
            (amount, to_account)
        )
        
        # Commit transaction
        cursor.execute("COMMIT")
        return True
        
    except Exception as e:
        # Rollback on any error
        cursor.execute("ROLLBACK")
        print(f"Transaction failed: {e}")
        return False

# Usage
conn = sqlite3.connect('bank.db')
success = transfer_money(conn, 'ACC001', 'ACC002', 100.00)
```

### 2. Consistency 🎯

**Definition**: Database remains in a valid state before and after transaction.

#### Consistency Rules Example:
```sql
-- Create table with constraints
CREATE TABLE accounts (
    account_id VARCHAR(10) PRIMARY KEY,
    balance DECIMAL(10, 2) NOT NULL CHECK (balance >= 0),
    account_type ENUM('checking', 'savings') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Foreign key constraint for referential integrity
CREATE TABLE transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    from_account VARCHAR(10),
    to_account VARCHAR(10),
    amount DECIMAL(10, 2) NOT NULL CHECK (amount > 0),
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (from_account) REFERENCES accounts(account_id),
    FOREIGN KEY (to_account) REFERENCES accounts(account_id)
);

-- Trigger to maintain consistency
DELIMITER //
CREATE TRIGGER check_balance_consistency
    BEFORE UPDATE ON accounts
    FOR EACH ROW
BEGIN
    IF NEW.balance < 0 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Balance cannot be negative';
    END IF;
END//
DELIMITER ;
```

### 3. Isolation 🔒

**Definition**: Concurrent transactions don't interfere with each other.

#### Isolation Levels:

```
    ┌─────────────────────────────────────────────────────────┐
    │                ISOLATION LEVELS                         │
    │                                                         │
    │  Level              │ Dirty │ Non-Rep │ Phantom         │
    │                     │ Read  │ Read    │ Read            │
    ├─────────────────────┼───────┼─────────┼─────────────────┤
    │ READ UNCOMMITTED    │  Yes  │   Yes   │   Yes           │
    │ READ COMMITTED      │  No   │   Yes   │   Yes           │
    │ REPEATABLE READ     │  No   │   No    │   Yes           │
    │ SERIALIZABLE        │  No   │   No    │   No            │
    └─────────────────────────────────────────────────────────┘
```

#### Concurrency Problems:

```sql
-- Dirty Read Example
-- Transaction 1
BEGIN TRANSACTION;
UPDATE accounts SET balance = 1000 WHERE account_id = 'A';
-- Transaction not yet committed

-- Transaction 2 (with READ UNCOMMITTED)
SELECT balance FROM accounts WHERE account_id = 'A';
-- Reads 1000 (dirty data)

-- Transaction 1 rolls back
ROLLBACK;
-- Transaction 2 read invalid data!

-- Non-Repeatable Read Example
-- Transaction 1
BEGIN TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 'A';  -- Returns 500

-- Transaction 2
UPDATE accounts SET balance = 1000 WHERE account_id = 'A';
COMMIT;

-- Transaction 1 (same transaction)
SELECT balance FROM accounts WHERE account_id = 'A';  -- Returns 1000
-- Same query, different result!

-- Phantom Read Example
-- Transaction 1
BEGIN TRANSACTION;
SELECT COUNT(*) FROM accounts WHERE balance > 1000;  -- Returns 5

-- Transaction 2
INSERT INTO accounts VALUES ('NEW001', 1500, 'checking');
COMMIT;

-- Transaction 1 (same transaction)
SELECT COUNT(*) FROM accounts WHERE balance > 1000;  -- Returns 6
-- New row appeared!
```

#### Locking Mechanisms:
```python
import threading
import time

class DatabaseLock:
    def __init__(self):
        self.locks = {}
        self.lock_manager = threading.Lock()
    
    def acquire_lock(self, resource_id, lock_type='exclusive'):
        """Acquire lock on resource"""
        with self.lock_manager:
            if resource_id not in self.locks:
                self.locks[resource_id] = {
                    'type': lock_type,
                    'count': 1,
                    'owner': threading.current_thread().ident
                }
                return True
            
            # Handle shared locks
            if lock_type == 'shared' and self.locks[resource_id]['type'] == 'shared':
                self.locks[resource_id]['count'] += 1
                return True
            
            return False  # Lock conflict
    
    def release_lock(self, resource_id):
        """Release lock on resource"""
        with self.lock_manager:
            if resource_id in self.locks:
                self.locks[resource_id]['count'] -= 1
                if self.locks[resource_id]['count'] == 0:
                    del self.locks[resource_id]

# Usage in transaction
def isolated_transaction(db_lock, resource_id):
    if db_lock.acquire_lock(resource_id):
        try:
            # Perform database operations
            print(f"Thread {threading.current_thread().ident} working on {resource_id}")
            time.sleep(1)  # Simulate work
        finally:
            db_lock.release_lock(resource_id)
    else:
        print(f"Could not acquire lock for {resource_id}")
```

### 4. Durability 💾

**Definition**: Committed transactions are permanently stored, even in case of system failure.

#### Implementation Techniques:

```python
class WriteAheadLog:
    """Write-Ahead Logging for durability"""
    
    def __init__(self, log_file):
        self.log_file = log_file
        self.buffer = []
    
    def log_operation(self, transaction_id, operation, data):
        """Log operation before executing"""
        log_entry = {
            'timestamp': time.time(),
            'transaction_id': transaction_id,
            'operation': operation,
            'data': data,
            'status': 'pending'
        }
        
        # Write to log file immediately
        with open(self.log_file, 'a') as f:
            f.write(f"{log_entry}\n")
            f.flush()  # Force write to disk
        
        return log_entry
    
    def mark_committed(self, transaction_id):
        """Mark transaction as committed in log"""
        commit_entry = {
            'timestamp': time.time(),
            'transaction_id': transaction_id,
            'operation': 'COMMIT',
            'status': 'committed'
        }
        
        with open(self.log_file, 'a') as f:
            f.write(f"{commit_entry}\n")
            f.flush()
    
    def recover_from_log(self):
        """Recover database state from log after crash"""
        transactions = {}
        
        with open(self.log_file, 'r') as f:
            for line in f:
                entry = eval(line.strip())  # In practice, use proper parsing
                tx_id = entry['transaction_id']
                
                if entry['operation'] == 'COMMIT':
                    if tx_id in transactions:
                        transactions[tx_id]['committed'] = True
                else:
                    if tx_id not in transactions:
                        transactions[tx_id] = {'operations': [], 'committed': False}
                    transactions[tx_id]['operations'].append(entry)
        
        # Replay committed transactions
        for tx_id, tx_data in transactions.items():
            if tx_data['committed']:
                for operation in tx_data['operations']:
                    self.replay_operation(operation)
    
    def replay_operation(self, operation):
        """Replay operation during recovery"""
        print(f"Replaying: {operation}")
        # Execute the operation again
```

---

## Normalization and Denormalization

### Database Normalization

#### Normal Forms Overview:

```
    ┌─────────────────────────────────────────────────────────┐
    │                 NORMALIZATION FORMS                     │
    │                                                         │
    │  1NF: Atomic Values    │  2NF: No Partial Dependencies │
    │  No Repeating Groups   │  Must be in 1NF first         │
    │                        │                               │
    │  3NF: No Transitive    │  BCNF: Every Determinant      │
    │  Dependencies          │  is a Candidate Key           │
    └─────────────────────────────────────────────────────────┘
```

#### Example: Unnormalized Table
```sql
-- Unnormalized Student Course Table (0NF)
CREATE TABLE student_courses_unnormalized (
    student_id INT,
    student_name VARCHAR(100),
    student_email VARCHAR(100),
    courses VARCHAR(500),  -- "Math,Physics,Chemistry"
    instructors VARCHAR(500),  -- "Dr.Smith,Dr.Jones,Dr.Brown"
    course_credits VARCHAR(100)  -- "3,4,3"
);
```

#### First Normal Form (1NF):
```sql
-- 1NF: Atomic values, no repeating groups
CREATE TABLE student_courses_1nf (
    student_id INT,
    student_name VARCHAR(100),
    student_email VARCHAR(100),
    course_name VARCHAR(100),
    instructor VARCHAR(100),
    credits INT
);

-- Sample data
INSERT INTO student_courses_1nf VALUES
(1, 'John Doe', 'john@email.com', 'Mathematics', 'Dr. Smith', 3),
(1, 'John Doe', 'john@email.com', 'Physics', 'Dr. Jones', 4),
(1, 'John Doe', 'john@email.com', 'Chemistry', 'Dr. Brown', 3),
(2, 'Jane Smith', 'jane@email.com', 'Mathematics', 'Dr. Smith', 3);
```

#### Second Normal Form (2NF):
```sql
-- 2NF: Remove partial dependencies
-- Separate students table
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    student_email VARCHAR(100)
);

-- Separate courses table
CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    instructor VARCHAR(100),
    credits INT
);

-- Junction table for many-to-many relationship
CREATE TABLE student_enrollments (
    student_id INT,
    course_id INT,
    enrollment_date DATE,
    grade CHAR(2),
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);
```

#### Third Normal Form (3NF):
```sql
-- 3NF: Remove transitive dependencies
-- Separate instructors table
CREATE TABLE instructors (
    instructor_id INT PRIMARY KEY,
    instructor_name VARCHAR(100),
    department VARCHAR(100),
    email VARCHAR(100)
);

-- Updated courses table
CREATE TABLE courses_3nf (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    instructor_id INT,
    credits INT,
    FOREIGN KEY (instructor_id) REFERENCES instructors(instructor_id)
);

-- Departments table (if needed)
CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100),
    building VARCHAR(100)
);

-- Updated instructors table
CREATE TABLE instructors_3nf (
    instructor_id INT PRIMARY KEY,
    instructor_name VARCHAR(100),
    department_id INT,
    email VARCHAR(100),
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);
```

### Denormalization

#### When to Denormalize:
- **Performance optimization** for read-heavy workloads
- **Reduce complex JOINs**
- **Data warehousing** and analytics
- **Caching frequently accessed data**

#### Example: E-commerce Denormalization
```sql
-- Normalized approach (multiple JOINs required)
SELECT 
    o.order_id,
    u.username,
    u.email,
    p.product_name,
    p.price,
    oi.quantity,
    c.category_name
FROM orders o
JOIN users u ON o.user_id = u.user_id
JOIN order_items oi ON o.order_id = oi.order_id
JOIN products p ON oi.product_id = p.product_id
JOIN categories c ON p.category_id = c.category_id;

-- Denormalized approach (single table query)
CREATE TABLE order_summary_denormalized (
    order_id INT,
    user_id INT,
    username VARCHAR(50),
    user_email VARCHAR(100),
    product_id INT,
    product_name VARCHAR(200),
    product_price DECIMAL(10, 2),
    category_name VARCHAR(100),
    quantity INT,
    order_date TIMESTAMP,
    total_amount DECIMAL(10, 2)
);

-- Simple query on denormalized table
SELECT * FROM order_summary_denormalized 
WHERE username = 'john_doe' 
ORDER BY order_date DESC;
```

#### Materialized Views for Denormalization:
```sql
-- Create materialized view for complex aggregations
CREATE MATERIALIZED VIEW monthly_sales_summary AS
SELECT 
    DATE_FORMAT(order_date, '%Y-%m') as month,
    category_name,
    COUNT(*) as total_orders,
    SUM(quantity) as total_items_sold,
    SUM(total_amount) as total_revenue,
    AVG(total_amount) as avg_order_value
FROM order_summary_denormalized
GROUP BY DATE_FORMAT(order_date, '%Y-%m'), category_name;

-- Refresh materialized view periodically
REFRESH MATERIALIZED VIEW monthly_sales_summary;
```

---

## Indexing Strategies

### Types of Indexes

#### Visual Representation:
```
    ┌─────────────────────────────────────────────────────────┐
    │                    INDEX TYPES                          │
    │                                                         │
    │  PRIMARY INDEX     │  SECONDARY INDEX                  │
    │  ┌─────────────┐   │  ┌─────────────┐                 │
    │  │ Key │ Ptr   │   │  │ Key │ Ptr   │                 │
    │  ├─────┼───────┤   │  ├─────┼───────┤                 │
    │  │  1  │  →    │   │  │ 'A' │  →    │                 │
    │  │  2  │  →    │   │  │ 'B' │  →    │                 │
    │  │  3  │  →    │   │  │ 'C' │  →    │                 │
    │  └─────┴───────┘   │  └─────┴───────┘                 │
    │                    │                                  │
    │  CLUSTERED         │  NON-CLUSTERED                   │
    │  (Data sorted by   │  (Index points to data)         │
    │   index key)       │                                  │
    └─────────────────────────────────────────────────────────┘
```

### 1. B-Tree Indexes (Most Common)

#### Structure:
```
                    [50, 100]
                   /    |    \
              [25, 40]  |  [75, 90, 120]
             /   |   \  |  /   |   |   \
        [10,20] [30] [45] [60] [80] [95] [110,130]
```

#### Implementation Example:
```sql
-- Create B-tree index (default type)
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_products_price ON products(price);
CREATE INDEX idx_orders_date ON orders(order_date);

-- Composite index
CREATE INDEX idx_orders_user_date ON orders(user_id, order_date);

-- Query that uses index
EXPLAIN SELECT * FROM users WHERE email = 'john@example.com';
-- Shows: Using index (idx_users_email)

-- Range query using index
SELECT * FROM products WHERE price BETWEEN 100 AND 500;
-- Uses idx_products_price for efficient range scan
```

### 2. Hash Indexes

#### Characteristics:
- **O(1) lookup** for equality comparisons
- **No range queries** support
- **Memory-based** storage engines

```sql
-- Create hash index (MySQL Memory engine)
CREATE TABLE user_sessions (
    session_id VARCHAR(32) PRIMARY KEY,
    user_id INT,
    created_at TIMESTAMP,
    INDEX USING HASH (session_id)
) ENGINE=MEMORY;

-- Efficient for exact matches
SELECT user_id FROM user_sessions WHERE session_id = 'abc123def456';

-- NOT efficient for range queries
-- SELECT * FROM user_sessions WHERE session_id LIKE 'abc%';  -- Won't use hash index
```

### 3. Bitmap Indexes

#### Use Case: Low Cardinality Data
```sql
-- Example: Gender column (only 'M', 'F', 'Other')
-- Bitmap representation:
-- Row 1: M -> 100 (binary)
-- Row 2: F -> 010 (binary)  
-- Row 3: M -> 100 (binary)
-- Row 4: Other -> 001 (binary)

-- Efficient for queries like:
SELECT COUNT(*) FROM users WHERE gender = 'M' AND age > 25;
-- Uses bitwise operations: bitmap_gender_M AND bitmap_age_gt_25
```

### 4. Partial Indexes

```sql
-- Index only active users
CREATE INDEX idx_active_users_email 
ON users(email) 
WHERE status = 'active';

-- Index only recent orders
CREATE INDEX idx_recent_orders 
ON orders(order_date, user_id) 
WHERE order_date >= '2023-01-01';

-- Conditional index for large tables
CREATE INDEX idx_expensive_products 
ON products(name) 
WHERE price > 1000;
```

### 5. Full-Text Indexes

```sql
-- Create full-text index
CREATE FULLTEXT INDEX idx_products_search 
ON products(name, description);

-- Full-text search queries
SELECT * FROM products 
WHERE MATCH(name, description) AGAINST('laptop gaming' IN NATURAL LANGUAGE MODE);

SELECT * FROM products 
WHERE MATCH(name, description) AGAINST('+laptop -refurbished' IN BOOLEAN MODE);

-- Relevance scoring
SELECT *, MATCH(name, description) AGAINST('laptop gaming') as relevance
FROM products 
WHERE MATCH(name, description) AGAINST('laptop gaming')
ORDER BY relevance DESC;
```

### Index Optimization Strategies

#### 1. Query Analysis:
```python
# Python script to analyze slow queries
import mysql.connector

def analyze_slow_queries(connection):
    cursor = connection.cursor()
    
    # Enable slow query log analysis
    cursor.execute("SET GLOBAL slow_query_log = 'ON'")
    cursor.execute("SET GLOBAL long_query_time = 1")  # Log queries > 1 second
    
    # Analyze query execution plan
    queries_to_analyze = [
        "SELECT * FROM orders WHERE user_id = 123 AND order_date > '2023-01-01'",
        "SELECT COUNT(*) FROM products WHERE category_id = 5 AND price BETWEEN 100 AND 500",
        "SELECT u.name, COUNT(o.order_id) FROM users u LEFT JOIN orders o ON u.user_id = o.user_id GROUP BY u.user_id"
    ]
    
    for query in queries_to_analyze:
        print(f"\nAnalyzing: {query}")
        cursor.execute(f"EXPLAIN {query}")
        
        for row in cursor.fetchall():
            print(f"Table: {row[0]}, Type: {row[1]}, Key: {row[2]}, Rows: {row[3]}")

def suggest_indexes(connection):
    """Suggest indexes based on query patterns"""
    cursor = connection.cursor()
    
    # Find tables without indexes
    cursor.execute("""
        SELECT table_name, column_name 
        FROM information_schema.columns 
        WHERE table_schema = DATABASE() 
        AND column_name IN ('user_id', 'created_at', 'status', 'email')
        AND table_name NOT IN (
            SELECT DISTINCT table_name 
            FROM information_schema.statistics 
            WHERE table_schema = DATABASE()
        )
    """)
    
    suggestions = cursor.fetchall()
    print("Suggested indexes:")
    for table, column in suggestions:
        print(f"CREATE INDEX idx_{table}_{column} ON {table}({column});")
```

#### 2. Index Maintenance:
```sql
-- Monitor index usage
SELECT 
    schemaname,
    tablename,
    indexname,
    idx_scan as index_scans,
    idx_tup_read as tuples_read,
    idx_tup_fetch as tuples_fetched
FROM pg_stat_user_indexes 
ORDER BY idx_scan DESC;

-- Find unused indexes
SELECT 
    schemaname,
    tablename,
    indexname,
    idx_scan
FROM pg_stat_user_indexes 
WHERE idx_scan = 0;

-- Rebuild fragmented indexes
ALTER INDEX idx_users_email REBUILD;

-- Update index statistics
ANALYZE TABLE users;
```

---

## Database Design Patterns

### 1. Single Table Inheritance

```sql
-- All entity types in one table
CREATE TABLE employees (
    id INT PRIMARY KEY,
    type ENUM('manager', 'developer', 'designer'),
    name VARCHAR(100),
    email VARCHAR(100),
    -- Manager-specific fields
    department VARCHAR(50),
    budget DECIMAL(10, 2),
    -- Developer-specific fields
    programming_languages TEXT,
    years_experience INT,
    -- Designer-specific fields
    design_tools TEXT,
    portfolio_url VARCHAR(200)
);

-- Queries with type filtering
SELECT * FROM employees WHERE type = 'developer' AND years_experience > 5;
```

### 2. Class Table Inheritance

```sql
-- Base table
CREATE TABLE employees (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    hire_date DATE
);

-- Specific tables
CREATE TABLE managers (
    id INT PRIMARY KEY,
    department VARCHAR(50),
    budget DECIMAL(10, 2),
    FOREIGN KEY (id) REFERENCES employees(id)
);

CREATE TABLE developers (
    id INT PRIMARY KEY,
    programming_languages TEXT,
    years_experience INT,
    FOREIGN KEY (id) REFERENCES employees(id)
);

-- Query requiring JOIN
SELECT e.name, e.email, d.programming_languages
FROM employees e
JOIN developers d ON e.id = d.id
WHERE d.years_experience > 5;
```

### 3. Event Sourcing Pattern

```sql
-- Event store table
CREATE TABLE events (
    event_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    aggregate_id VARCHAR(36) NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    event_data JSON NOT NULL,
    event_version INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_aggregate_id (aggregate_id),
    INDEX idx_event_type (event_type)
);

-- Sample events
INSERT INTO events (aggregate_id, event_type, event_data, event_version) VALUES
('user-123', 'UserCreated', '{"name": "John Doe", "email": "john@example.com"}', 1),
('user-123', 'EmailChanged', '{"old_email": "john@example.com", "new_email": "john.doe@example.com"}', 2),
('user-123', 'UserDeactivated', '{"reason": "account_closure", "deactivated_by": "admin"}', 3);

-- Rebuild aggregate state from events
SELECT 
    aggregate_id,
    event_type,
    event_data,
    event_version,
    created_at
FROM events 
WHERE aggregate_id = 'user-123' 
ORDER BY event_version;
```

### 4. CQRS (Command Query Responsibility Segregation)

```sql
-- Write model (normalized for consistency)
CREATE TABLE orders_write (
    order_id INT PRIMARY KEY,
    user_id INT,
    status VARCHAR(20),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE order_items_write (
    order_item_id INT PRIMARY KEY,
    order_id INT,
    product_id INT,
    quantity INT,
    price DECIMAL(10, 2),
    FOREIGN KEY (order_id) REFERENCES orders_write(order_id)
);

-- Read model (denormalized for performance)
CREATE TABLE orders_read (
    order_id INT PRIMARY KEY,
    user_id INT,
    user_name VARCHAR(100),
    user_email VARCHAR(100),
    status VARCHAR(20),
    total_amount DECIMAL(10, 2),
    item_count INT,
    product_names TEXT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

-- Synchronization process (could be triggered or batch)
INSERT INTO orders_read (
    order_id, user_id, user_name, user_email, status, 
    total_amount, item_count, product_names, created_at, updated_at
)
SELECT 
    o.order_id,
    o.user_id,
    u.name,
    u.email,
    o.status,
    SUM(oi.quantity * oi.price) as total_amount,
    COUNT(oi.order_item_id) as item_count,
    GROUP_CONCAT(p.name SEPARATOR ', ') as product_names,
    o.created_at,
    o.updated_at
FROM orders_write o
JOIN users u ON o.user_id = u.user_id
JOIN order_items_write oi ON o.order_id = oi.order_id
JOIN products p ON oi.product_id = p.product_id
WHERE o.updated_at > (SELECT COALESCE(MAX(updated_at), '1970-01-01') FROM orders_read)
GROUP BY o.order_id;
```

---

## Query Optimization

### 1. Execution Plan Analysis

```sql
-- MySQL EXPLAIN
EXPLAIN FORMAT=JSON
SELECT u.name, COUNT(o.order_id) as order_count
FROM users u
LEFT JOIN orders o ON u.user_id = o.user_id
WHERE u.created_at > '2023-01-01'
GROUP BY u.user_id, u.name
HAVING COUNT(o.order_id) > 5
ORDER BY order_count DESC
LIMIT 10;

-- PostgreSQL EXPLAIN ANALYZE
EXPLAIN (ANALYZE, BUFFERS, FORMAT JSON)
SELECT u.name, COUNT(o.order_id) as order_count
FROM users u
LEFT JOIN orders o ON u.user_id = o.user_id
WHERE u.created_at > '2023-01-01'
GROUP BY u.user_id, u.name
HAVING COUNT(o.order_id) > 5
ORDER BY order_count DESC
LIMIT 10;
```

### 2. Query Optimization Techniques

#### A. Index Optimization:
```sql
-- Before: Slow query
SELECT * FROM orders WHERE user_id = 123 AND status = 'pending' AND created_at > '2023-01-01';

-- Create composite index
CREATE INDEX idx_orders_user_status_date ON orders(user_id, status, created_at);

-- After: Fast query using composite index
-- Index covers all WHERE conditions
```

#### B. JOIN Optimization:
```sql
-- Inefficient: Large table first
SELECT u.name, o.total_amount
FROM orders o
JOIN users u ON o.user_id = u.user_id
WHERE o.created_at > '2023-12-01'  -- Recent orders only
AND u.status = 'active';

-- Optimized: Filter first, then join
SELECT u.name, o.total_amount
FROM (
    SELECT user_id, total_amount 
    FROM orders 
    WHERE created_at > '2023-12-01'
) o
JOIN (
    SELECT user_id, name 
    FROM users 
    WHERE status = 'active'
) u ON o.user_id = u.user_id;
```

#### C. Subquery Optimization:
```sql
-- Inefficient: Correlated subquery
SELECT u.name
FROM users u
WHERE EXISTS (
    SELECT 1 FROM orders o 
    WHERE o.user_id = u.user_id 
    AND o.total_amount > 1000
);

-- Optimized: JOIN instead of subquery
SELECT DISTINCT u.name
FROM users u
JOIN orders o ON u.user_id = o.user_id
WHERE o.total_amount > 1000;
```

### 3. Query Caching Strategies

```python
import redis
import json
import hashlib

class QueryCache:
    def __init__(self, redis_client):
        self.redis = redis_client
        self.default_ttl = 3600  # 1 hour
    
    def get_cache_key(self, query, params=None):
        """Generate cache key from query and parameters"""
        query_string = f"{query}:{json.dumps(params, sort_keys=True)}"
        return f"query_cache:{hashlib.md5(query_string.encode()).hexdigest()}"
    
    def get_cached_result(self, query, params=None):
        """Get cached query result"""
        cache_key = self.get_cache_key(query, params)
        cached_data = self.redis.get(cache_key)
        
        if cached_data:
            return json.loads(cached_data)
        return None
    
    def cache_result(self, query, params, result, ttl=None):
        """Cache query result"""
        cache_key = self.get_cache_key(query, params)
        ttl = ttl or self.default_ttl
        
        self.redis.setex(
            cache_key, 
            ttl, 
            json.dumps(result, default=str)
        )
    
    def invalidate_pattern(self, pattern):
        """Invalidate cache entries matching pattern"""
        keys = self.redis.keys(f"query_cache:*{pattern}*")
        if keys:
            self.redis.delete(*keys)

# Usage example
def get_user_orders(user_id, cache):
    query = "SELECT * FROM orders WHERE user_id = %s ORDER BY created_at DESC"
    params = [user_id]
    
    # Try cache first
    cached_result = cache.get_cached_result(query, params)
    if cached_result:
        return cached_result
    
    # Execute query
    # result = execute_query(query, params)
    result = [{"order_id": 1, "total": 100.00}]  # Mock result
    
    # Cache result
    cache.cache_result(query, params, result, ttl=1800)  # 30 minutes
    
    return result
```

---

## Transactions and Concurrency

### Transaction Management

```python
import sqlite3
from contextlib import contextmanager

@contextmanager
def database_transaction(connection):
    """Context manager for database transactions"""
    cursor = connection.cursor()
    try:
        cursor.execute("BEGIN TRANSACTION")
        yield cursor
        cursor.execute("COMMIT")
    except Exception as e:
        cursor.execute("ROLLBACK")
        raise e
    finally:
        cursor.close()

def transfer_with_transaction(conn, from_account, to_account, amount):
    """Safe money transfer using transaction"""
    with database_transaction(conn) as cursor:
        # Check balance
        cursor.execute(
            "SELECT balance FROM accounts WHERE account_id = ?", 
            (from_account,)
        )
        balance = cursor.fetchone()[0]
        
        if balance < amount:
            raise ValueError("Insufficient funds")
        
        # Perform transfer
        cursor.execute(
            "UPDATE accounts SET balance = balance - ? WHERE account_id = ?",
            (amount, from_account)
        )
        
        cursor.execute(
            "UPDATE accounts SET balance = balance + ? WHERE account_id = ?",
            (amount, to_account)
        )
        
        # Log transaction
        cursor.execute(
            "INSERT INTO transaction_log (from_account, to_account, amount) VALUES (?, ?, ?)",
            (from_account, to_account, amount)
        )

# Usage
conn = sqlite3.connect('bank.db')
try:
    transfer_with_transaction(conn, 'ACC001', 'ACC002', 100.00)
    print("Transfer successful")
except Exception as e:
    print(f"Transfer failed: {e}")
```

### Deadlock Prevention

```python
import threading
import time
from contextlib import contextmanager

class DeadlockPreventionLock:
    """Ordered locking to prevent deadlocks"""
    
    def __init__(self):
        self.locks = {}
        self.lock_manager = threading.Lock()
    
    @contextmanager
    def acquire_multiple_locks(self, resource_ids):
        """Acquire multiple locks in sorted order to prevent deadlock"""
        # Sort resource IDs to ensure consistent ordering
        sorted_ids = sorted(resource_ids)
        acquired_locks = []
        
        try:
            for resource_id in sorted_ids:
                if resource_id not in self.locks:
                    self.locks[resource_id] = threading.Lock()
                
                self.locks[resource_id].acquire()
                acquired_locks.append(resource_id)
            
            yield
            
        finally:
            # Release locks in reverse order
            for resource_id in reversed(acquired_locks):
                self.locks[resource_id].release()

# Usage example
def transfer_between_accounts(lock_manager, account1, account2, amount):
    """Transfer money between accounts with deadlock prevention"""
    with lock_manager.acquire_multiple_locks([account1, account2]):
        print(f"Transferring ${amount} from {account1} to {account2}")
        time.sleep(0.1)  # Simulate database operations
        print(f"Transfer completed: {account1} -> {account2}")

# Test concurrent transfers
lock_manager = DeadlockPreventionLock()

# These transfers won't deadlock because locks are acquired in sorted order
t1 = threading.Thread(target=transfer_between_accounts, args=(lock_manager, "ACC001", "ACC002", 100))
t2 = threading.Thread(target=transfer_between_accounts, args=(lock_manager, "ACC002", "ACC001", 50))

t1.start()
t2.start()
t1.join()
t2.join()
```

---

## Database Scaling Strategies

### Understanding Database Scaling

As applications grow, databases need to handle more data, more users, and more requests. Scaling strategies help maintain performance and availability.

```
┌─────────────────────────────────────────────────────────┐
│                WHY DATABASE SCALING?                    │
│                                                         │
│  📈 GROWTH CHALLENGES   │  🎯 SCALING GOALS             │
│  • More users           │  • Maintain performance       │
│  • More data            │  • Ensure availability        │
│  • More requests        │  • Handle peak loads          │
│  • Global distribution  │  • Reduce latency             │
│  • Complex queries      │  • Improve throughput         │
└─────────────────────────────────────────────────────────┘
```

### Vertical Scaling (Scale Up)

**Definition**: Increase the power of existing hardware (more CPU, RAM, storage).

```
┌─────────────────────────────────────────────────────────┐
│                VERTICAL SCALING                         │
│                                                         │
│  BEFORE:                │  AFTER:                       │
│  ┌─────────────────┐    │  ┌─────────────────┐          │
│  │   Server A      │    │  │   Server A+     │          │
│  │   CPU: 4 cores  │    │  │   CPU: 16 cores │          │
│  │   RAM: 16 GB    │    │  │   RAM: 64 GB    │          │
│  │   Storage: 1TB  │    │  │   Storage: 4TB  │          │
│  └─────────────────┘    │  └─────────────────┘          │
│                                                         │
│  ✅ PROS:                │  ❌ CONS:                     │
│  • Simple to implement  │  • Limited by hardware       │
│  • No code changes      │  • Single point of failure   │
│  • Immediate effect     │  • Expensive at high levels  │
│  • No data migration    │  • Not suitable for very     │
│                         │    large scale               │
└─────────────────────────────────────────────────────────┘
```

### Horizontal Scaling (Scale Out)

**Definition**: Add more servers to distribute the load.

```
┌─────────────────────────────────────────────────────────┐
│                HORIZONTAL SCALING                       │
│                                                         │
│  BEFORE:                │  AFTER:                       │
│  ┌─────────────────┐    │  ┌─────┐ ┌─────┐ ┌─────┐     │
│  │   Server A      │    │  │Server│ │Server│ │Server│   │
│  │   (All data)    │    │  │  A   │ │  B   │ │  C   │   │
│  └─────────────────┘    │  └─────┘ └─────┘ └─────┘     │
│                         │     │       │       │         │
│                         │     └───────┼───────┘         │
│                         │             │                 │
│                         │  ┌─────────────────────────┐   │
│                         │  │    Load Balancer        │   │
│                         │  └─────────────────────────┘   │
│                                                         │
│  ✅ PROS:                │  ❌ CONS:                     │
│  • Unlimited scaling     │  • Complex to implement      │
│  • Fault tolerance       │  • Data consistency issues   │
│  • Cost effective        │  • Requires code changes     │
│  • Geographic distribution│  • Network latency          │
└─────────────────────────────────────────────────────────┘
```

### Database Sharding

**Definition**: Split data across multiple databases based on a shard key.

```
┌─────────────────────────────────────────────────────────┐
│                    DATABASE SHARDING                    │
│                                                         │
│  ORIGINAL DATABASE:     │  SHARDED DATABASES:           │
│  ┌─────────────────┐    │  ┌─────────┐ ┌─────────┐     │
│  │   All Users     │    │  │ Shard 1 │ │ Shard 2 │     │
│  │   User 1-1000   │    │  │Users 1- │ │Users 501│     │
│  │   User 1001-    │    │  │  500    │ │  -1000  │     │
│  │   2000          │    │  └─────────┘ └─────────┘     │
│  │   User 2001-    │    │  ┌─────────┐ ┌─────────┐     │
│  │   3000          │    │  │ Shard 3 │ │ Shard 4 │     │
│  └─────────────────┘    │  │Users    │ │Users    │     │
│                         │  │1001-1500│ │1501-2000│     │
│                         │  └─────────┘ └─────────┘     │
└─────────────────────────────────────────────────────────┘
```

#### Sharding Strategies

```
┌─────────────────────────────────────────────────────────┐
│                SHARDING STRATEGIES                      │
│                                                         │
│  🔢 RANGE SHARDING      │  🎯 HASH SHARDING             │
│  • Split by ranges      │  • Use hash function          │
│  • User ID 1-1000 →     │  • hash(user_id) % 4          │
│    Shard 1              │  • Even distribution          │
│  • User ID 1001-2000 →  │  • Hard to add/remove         │
│    Shard 2              │    shards                     │
│  • Easy to add shards   │  • Good for random access     │
│  • Uneven distribution  │                               │
│                         │                               │
│  📍 DIRECTORY SHARDING  │  🏢 GEOGRAPHIC SHARDING       │
│  • Lookup table for     │  • Split by geographic        │
│    shard location       │    regions                    │
│  • Flexible shard       │  • US users → US shard        │
│    assignment           │  • EU users → EU shard        │
│  • Single point of      │  • Low latency for local      │
│    failure (lookup)     │    users                      │
└─────────────────────────────────────────────────────────┘
```

### Read Replicas

**Definition**: Create copies of the database for read operations.

```
┌─────────────────────────────────────────────────────────┐
│                  READ REPLICAS                          │
│                                                         │
│  WRITE OPERATIONS:      │  READ OPERATIONS:             │
│  ┌─────────────────┐    │  ┌─────────────────┐          │
│  │   Master DB     │    │  │   Master DB     │          │
│  │   (Writes)      │    │  │   (Writes)      │          │
│  └─────────┬───────┘    │  └─────────┬───────┘          │
│            │            │            │                  │
│            │ Replication│            │ Replication      │
│            ▼            │            ▼                  │
│  ┌─────────────────┐    │  ┌─────────────────┐          │
│  │   Read Replica  │    │  │   Read Replica  │          │
│  │   (Reads)       │    │  │   (Reads)       │          │
│  └─────────────────┘    │  └─────────────────┘          │
│                         │  ┌─────────────────┐          │
│                         │  │   Read Replica  │          │
│                         │  │   (Reads)       │          │
│                         │  └─────────────────┘          │
└─────────────────────────────────────────────────────────┘
```

### Database Partitioning

**Definition**: Split large tables into smaller, manageable pieces.

```
┌─────────────────────────────────────────────────────────┐
│                TABLE PARTITIONING                       │
│                                                         │
│  ORIGINAL TABLE:        │  PARTITIONED TABLE:           │
│  ┌─────────────────┐    │  ┌─────────────────┐          │
│  │   orders        │    │  │ orders_2023     │          │
│  │   (All data)    │    │  │ orders_2022     │          │
│  │   - 10M rows    │    │  │ orders_2021     │          │
│  └─────────────────┘    │  │ orders_2020     │          │
│                         │  └─────────────────┘          │
│                         │                               │
│  PARTITION TYPES:       │  BENEFITS:                    │
│  • Range: By date       │  • Faster queries             │
│  • List: By category    │  • Easier maintenance         │
│  • Hash: By hash value  │  • Parallel processing        │
│  • Composite: Multiple  │  • Better backup strategy     │
│    criteria             │                               │
└─────────────────────────────────────────────────────────┘
```

### Caching Strategies

```
┌─────────────────────────────────────────────────────────┐
│                CACHING STRATEGIES                       │
│                                                         │
│  🏠 APPLICATION CACHE   │  🗄️ DATABASE CACHE            │
│  • In-memory storage    │  • Query result cache         │
│  • Fastest access       │  • Buffer pool                │
│  • Limited by RAM       │  • Index cache                │
│  • Examples: Redis,     │  • Built into DBMS            │
│    Memcached            │                               │
│                         │                               │
│  🌐 CDN CACHE           │  🔄 CACHE PATTERNS            │
│  • Geographic           │  • Cache-Aside: App manages   │
│    distribution         │  • Write-Through: Write to    │
│  • Static content       │    cache and DB               │
│  • Reduced latency      │  • Write-Behind: Write to     │
│  • Examples: CloudFlare,│    cache, sync to DB later    │
│    AWS CloudFront       │  • Refresh-Ahead: Proactive   │
│                         │    cache refresh              │
└─────────────────────────────────────────────────────────┘
```

### Choosing the Right Scaling Strategy

```
┌─────────────────────────────────────────────────────────┐
│              SCALING STRATEGY DECISION                  │
│                                                         │
│  📊 SMALL SCALE         │  🏢 MEDIUM SCALE              │
│  • Vertical scaling     │  • Read replicas              │
│  • Single database      │  • Database partitioning      │
│  • Simple caching       │  • Application caching        │
│  • < 1M users           │  • 1M - 10M users             │
│                         │                               │
│  🌍 LARGE SCALE         │  🚀 ENTERPRISE SCALE          │
│  • Horizontal scaling   │  • Microservices              │
│  • Database sharding    │  • Multi-region deployment    │
│  • Advanced caching     │  • Event-driven architecture  │
│  • 10M - 100M users     │  • 100M+ users                │
└─────────────────────────────────────────────────────────┘
```

---

## Practice Examples

### Example 1: Social Media Database Design

```sql
-- Users table
CREATE TABLE users (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    bio TEXT,
    profile_picture_url VARCHAR(500),
    is_verified BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_created_at (created_at)
);

-- Posts table
CREATE TABLE posts (
    post_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    content TEXT NOT NULL,
    image_urls JSON,
    hashtags JSON,
    location VARCHAR(200),
    is_public BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    INDEX idx_user_id (user_id),
    INDEX idx_created_at (created_at),
    INDEX idx_public_posts (is_public, created_at),
    FULLTEXT INDEX idx_content_search (content)
);

-- Followers relationship (many-to-many)
CREATE TABLE user_follows (
    follower_id BIGINT,
    following_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    PRIMARY KEY (follower_id, following_id),
    FOREIGN KEY (follower_id) REFERENCES users(user_id),
    FOREIGN KEY (following_id) REFERENCES users(user_id),
    INDEX idx_follower (follower_id),
    INDEX idx_following (following_id)
);

-- Likes table
CREATE TABLE post_likes (
    user_id BIGINT,
    post_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    PRIMARY KEY (user_id, post_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (post_id) REFERENCES posts(post_id),
    INDEX idx_post_likes (post_id, created_at)
);

-- Comments table
CREATE TABLE comments (
    comment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    post_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    parent_comment_id BIGINT NULL,  -- For nested comments
    content TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    FOREIGN KEY (post_id) REFERENCES posts(post_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (parent_comment_id) REFERENCES comments(comment_id),
    INDEX idx_post_comments (post_id, created_at),
    INDEX idx_user_comments (user_id, created_at)
);

-- Sample queries
-- Get user's feed (posts from followed users)
SELECT 
    p.post_id,
    p.content,
    u.username,
    u.profile_picture_url,
    p.created_at,
    (SELECT COUNT(*) FROM post_likes pl WHERE pl.post_id = p.post_id) as like_count,
    (SELECT COUNT(*) FROM comments c WHERE c.post_id = p.post_id) as comment_count
FROM posts p
JOIN users u ON p.user_id = u.user_id
JOIN user_follows uf ON u.user_id = uf.following_id
WHERE uf.follower_id = 123  -- Current user's ID
    AND p.is_public = TRUE
ORDER BY p.created_at DESC
LIMIT 20;

-- Get trending hashtags
SELECT 
    hashtag,
    COUNT(*) as usage_count
FROM posts p,
JSON_TABLE(p.hashtags, '$[*]' COLUMNS (hashtag VARCHAR(100) PATH '$')) as jt
WHERE p.created_at >= DATE_SUB(NOW(), INTERVAL 24 HOUR)
GROUP BY hashtag
ORDER BY usage_count DESC
LIMIT 10;
```

---

## Interview Questions

### Conceptual Questions:

1. **Explain the differences between SQL and NoSQL databases. When would you choose each?**

2. **What are ACID properties? Explain each with examples.**

3. **What's the difference between clustered and non-clustered indexes?**

4. **Explain database normalization. What are the trade-offs?**

5. **How do you handle database scaling? Vertical vs Horizontal scaling.**

### Design Questions:

1. **Design a database schema for a ride-sharing application like Uber.**

2. **How would you design a database for a chat application with millions of users?**

3. **Design a database schema for an e-learning platform.**

### Performance Questions:

1. **How would you optimize a slow-running query?**

2. **Explain different types of database indexes and when to use each.**

3. **How do you handle database deadlocks?**

### Advanced Questions:

1. **Explain CAP theorem and its implications for database design.**

2. **How would you implement database sharding?**

3. **Design a caching strategy for a high-traffic application.**

---

## Summary

Database fundamentals are crucial for system design and application development:

**Key Concepts:**
- **SQL vs NoSQL**: Choose based on consistency needs, scalability requirements, and query complexity
- **ACID Properties**: Ensure data integrity through Atomicity, Consistency, Isolation, and Durability
- **Normalization**: Reduce redundancy and improve data integrity
- **Denormalization**: Optimize for read performance when needed
- **Indexing**: Critical for query performance - choose the right type for your use case

**Design Patterns:**
- **Event Sourcing**: Store events rather than current state
- **CQRS**: Separate read and write models for optimization
- **Materialized Views**: Pre-computed results for complex queries

**Performance Optimization:**
- **Query Analysis**: Use EXPLAIN to understand execution plans
- **Index Strategy**: Create indexes that match your query patterns
- **Caching**: Reduce database load with intelligent caching
- **Connection Pooling**: Manage database connections efficiently

**Concurrency Control:**
- **Transaction Management**: Ensure data consistency
- **Deadlock Prevention**: Use ordered locking strategies
- **Isolation Levels**: Balance consistency with performance

These concepts form the foundation for designing scalable, reliable database systems in modern applications.

---

## Summary & Key Takeaways

### The Foundation of Data Management

Database fundamentals are essential for building robust, scalable applications. Understanding these concepts is crucial for system design, performance optimization, and making informed architectural decisions.

### Database Types and Their Applications

```
┌─────────────────────────────────────────────────────────┐
│              DATABASE TYPE SELECTION                    │
│                                                         │
│  📊 RELATIONAL (SQL)    │  📄 NON-RELATIONAL (NoSQL)   │
│  • Structured data      │  • Flexible schemas          │
│  • ACID compliance      │  • High performance          │
│  • Complex queries      │  • Horizontal scaling        │
│  • Strong consistency   │  • Eventual consistency      │
│  • Examples: Banking,   │  • Examples: Social media,   │
│    E-commerce, ERP      │    IoT, Real-time apps       │
│                         │                               │
│  🏠 IN-MEMORY           │  ☁️ CLOUD DATABASES            │
│  • Ultra-fast access    │  • Managed services          │
│  • Caching layer        │  • Auto-scaling              │
│  • Session storage      │  • High availability         │
│  • Real-time analytics  │  • Global distribution       │
└─────────────────────────────────────────────────────────┘
```

### ACID Properties Mastery

Understanding ACID properties is crucial for data integrity:

```
┌─────────────────────────────────────────────────────────┐
│                ACID PROPERTIES GUIDE                    │
│                                                         │
│  ⚛️ ATOMICITY           │  🎯 CONSISTENCY               │
│  • All or nothing       │  • Valid state always        │
│  • Transaction success  │  • Business rules enforced   │
│    or complete rollback │  • Data integrity maintained  │
│  • Example: Money       │  • Example: Account balance  │
│    transfer             │    never negative             │
│                         │                               │
│  🔒 ISOLATION           │  💾 DURABILITY                │
│  • Concurrent safety    │  • Permanent storage          │
│  • Transaction isolation│  • Survives system failures  │
│  • Prevents conflicts   │  • Write-ahead logging        │
│  • Example: Two users   │  • Example: Database         │
│    updating same data   │    recovery after crash       │
└─────────────────────────────────────────────────────────┘
```

### Normalization vs Denormalization

```
┌─────────────────────────────────────────────────────────┐
│            NORMALIZATION vs DENORMALIZATION             │
│                                                         │
│  📐 NORMALIZATION       │  🚀 DENORMALIZATION           │
│  • Reduce redundancy    │  • Improve read performance   │
│  • Prevent anomalies    │  • Reduce complex JOINs       │
│  • Maintain consistency │  • Faster queries             │
│  • Easier maintenance   │  • Better for analytics       │
│  • More storage space   │  • Data duplication           │
│  • Slower queries       │  • Update complexity          │
│  • Use for OLTP        │  • Use for OLAP               │
└─────────────────────────────────────────────────────────┘
```

### Indexing Strategy Essentials

```
┌─────────────────────────────────────────────────────────┐
│                INDEXING STRATEGIES                      │
│                                                         │
│  🌳 B-TREE INDEXES      │  🗂️ HASH INDEXES              │
│  • Most common type     │  • O(1) lookup time          │
│  • Range queries        │  • Equality only              │
│  • Sorted data          │  • Memory-based               │
│  • Examples: Primary    │  • Examples: Session data     │
│    keys, foreign keys   │                               │
│                         │                               │
│  📊 COMPOSITE INDEXES   │  🔍 SPECIALIZED INDEXES       │
│  • Multiple columns     │  • Full-text search          │
│  • Leftmost prefix      │  • Spatial data               │
│  • Order matters        │  • Partial indexes            │
│  • Examples: (user_id,  │  • Examples: Search engines,  │
│    created_at)          │    GIS applications           │
└─────────────────────────────────────────────────────────┘
```

### Query Optimization Principles

```
┌─────────────────────────────────────────────────────────┐
│              QUERY OPTIMIZATION GUIDE                   │
│                                                         │
│  🔍 ANALYSIS            │  ⚡ OPTIMIZATION               │
│  • Use EXPLAIN plans    │  • Create appropriate         │
│  • Identify bottlenecks │    indexes                    │
│  • Monitor performance  │  • Optimize JOINs             │
│  • Profile slow queries │  • Use LIMIT clauses          │
│                         │  • Avoid SELECT *             │
│                         │                               │
│  📊 CACHING             │  🏗️ ARCHITECTURE               │
│  • Query result cache   │  • Read replicas              │
│  • Application cache    │  • Database sharding          │
│  • CDN for static data  │  • Connection pooling         │
│  • Redis/Memcached      │  • Load balancing             │
└─────────────────────────────────────────────────────────┘
```

### Scaling Strategies Overview

```
┌─────────────────────────────────────────────────────────┐
│                SCALING STRATEGIES                       │
│                                                         │
│  📈 VERTICAL SCALING    │  🌐 HORIZONTAL SCALING        │
│  • Scale up hardware    │  • Add more servers           │
│  • Simple to implement  │  • Unlimited scaling          │
│  • Single point of      │  • Fault tolerance            │
│    failure              │  • Complex implementation     │
│  • Limited by hardware  │  • Data consistency issues    │
│                         │                               │
│  🔀 SHARDING            │  📖 READ REPLICAS              │
│  • Split data across    │  • Separate read/write        │
│    multiple databases   │  • Improve read performance   │
│  • Distribute load      │  • Reduce master load         │
│  • Complex queries      │  • Eventual consistency       │
│  • Data migration       │  • Replication lag            │
└─────────────────────────────────────────────────────────┘
```

### Database Design Best Practices

```
┌─────────────────────────────────────────────────────────┐
│              DATABASE DESIGN BEST PRACTICES             │
│                                                         │
│  🎯 DESIGN PRINCIPLES   │  🔧 IMPLEMENTATION            │
│  • Start with           │  • Use appropriate data       │
│    requirements         │    types                      │
│  • Normalize first      │  • Add constraints            │
│  • Denormalize for      │  • Create indexes             │
│    performance          │  • Plan for growth            │
│  • Consider access      │  • Monitor performance        │
│    patterns             │  • Regular maintenance        │
│                         │                               │
│  🚀 PERFORMANCE         │  🔒 SECURITY                  │
│  • Index frequently     │  • Use parameterized queries  │
│    queried columns      │  • Implement access control   │
│  • Avoid N+1 queries    │  • Encrypt sensitive data     │
│  • Use connection       │  • Regular security audits    │
│    pooling              │  • Backup and recovery        │
└─────────────────────────────────────────────────────────┘
```

### Common Database Patterns

```
┌─────────────────────────────────────────────────────────┐
│                COMMON DATABASE PATTERNS                 │
│                                                         │
│  🏗️ SINGLE TABLE        │  🧩 CLASS TABLE               │
│  • All entities in one   │  • Separate tables for       │
│    table                 │    each class                │
│  • Type discriminator    │  • Foreign key relationships │
│  • Simple queries        │  • Normalized design         │
│  • Some null columns     │  • Complex JOINs              │
│                         │                               │
│  📝 EVENT SOURCING      │  🔄 CQRS                     │
│  • Store events, not     │  • Separate read/write       │
│    state                 │    models                    │
│  • Complete audit trail  │  • Optimized for each        │
│  • Replay capability     │    operation type            │
│  • Complex queries       │  • Eventual consistency      │
└─────────────────────────────────────────────────────────┘
```

### Interview Success Strategies

#### Key Concepts to Master
1. **Database Types**: When to use SQL vs NoSQL
2. **ACID Properties**: Understanding data integrity
3. **Normalization**: Balancing structure vs performance
4. **Indexing**: Optimizing query performance
5. **Scaling**: Handling growth and load
6. **Transactions**: Managing concurrent access
7. **Query Optimization**: Writing efficient queries

#### Common Interview Questions
- "How would you design a database for a social media platform?"
- "Explain the difference between SQL and NoSQL databases"
- "How do you handle database scaling for a growing application?"
- "What are the trade-offs of database normalization?"
- "How would you optimize a slow-running query?"

#### Problem-Solving Approach
1. **Understand Requirements**: Clarify data, users, and operations
2. **Choose Database Type**: SQL vs NoSQL based on needs
3. **Design Schema**: Tables, relationships, constraints
4. **Plan Indexing**: Optimize for common queries
5. **Consider Scaling**: Plan for growth and performance
6. **Address Security**: Authentication, authorization, encryption

### Real-World Applications

```
┌─────────────────────────────────────────────────────────┐
│              REAL-WORLD APPLICATIONS                    │
│                                                         │
│  🏦 FINANCIAL SYSTEMS   │  🛒 E-COMMERCE                │
│  • ACID compliance      │  • Product catalogs           │
│  • Transaction integrity│  • User management            │
│  • Audit trails         │  • Order processing           │
│  • Regulatory compliance│  • Inventory management       │
│                         │                               │
│  📱 SOCIAL MEDIA        │  🎮 GAMING                    │
│  • User profiles        │  • Player data                │
│  • Content feeds        │  • Game state                 │
│  • Real-time updates    │  • Leaderboards               │
│  • Recommendation       │  • Matchmaking                │
│    systems              │                               │
│                         │                               │
│  🏥 HEALTHCARE          │  🚗 IOT SYSTEMS               │
│  • Patient records      │  • Sensor data                │
│  • Medical history      │  • Real-time monitoring       │
│  • Compliance           │  • Device management           │
│  • Privacy protection   │  • Analytics                  │
└─────────────────────────────────────────────────────────┘
```

### Next Steps for Mastery

1. **Practice Database Design**: Design schemas for different applications
2. **Learn Query Optimization**: Study EXPLAIN plans and indexing
3. **Understand Scaling**: Implement read replicas and sharding
4. **Explore NoSQL**: Work with MongoDB, Redis, and other databases
5. **Study Real Systems**: Analyze how companies like Facebook, Google handle data
6. **Stay Updated**: Follow database trends and new technologies

### Key Success Metrics

- **Design Skills**: Can design efficient database schemas
- **Performance Knowledge**: Understand query optimization and indexing
- **Scaling Awareness**: Know when and how to scale databases
- **Problem Solving**: Can troubleshoot database issues
- **Technology Selection**: Choose appropriate database technologies

Remember: Database design is not just about storing data—it's about creating systems that can grow, perform, and maintain data integrity as your application scales. Focus on understanding the principles, then apply them to real-world scenarios.