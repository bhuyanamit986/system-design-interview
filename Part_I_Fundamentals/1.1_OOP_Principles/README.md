# 1.1 Object-Oriented Programming Principles

## Table of Contents
- [Core OOP Concepts](#core-oop-concepts)
- [The Four Pillars of OOP](#the-four-pillars-of-oop)
- [SOLID Principles](#solid-principles)
- [Composition vs Inheritance](#composition-vs-inheritance)
- [Practice Examples](#practice-examples)
- [Interview Questions](#interview-questions)

---

## Core OOP Concepts

Object-Oriented Programming (OOP) is a programming paradigm that organizes code into objects and classes, making it easier to create modular, reusable, and maintainable software.

### Key Terminology

```
┌─────────────────────────────────────────────────────────────┐
│                    OOP TERMINOLOGY                          │
├─────────────────────────────────────────────────────────────┤
│ CLASS      │ Blueprint/template for creating objects        │
│ OBJECT     │ Instance of a class                           │
│ ATTRIBUTE  │ Data/properties stored in an object          │
│ METHOD     │ Functions that operate on object data        │
│ INSTANCE   │ Specific occurrence of an object             │
└─────────────────────────────────────────────────────────────┘
```

---

## The Four Pillars of OOP

### 1. Encapsulation 🔒

**Definition**: Bundling data and methods that operate on that data within a single unit (class), and restricting access to internal implementation details.

#### Visual Representation:
```
    ┌─────────────────────────────────────┐
    │           ENCAPSULATION             │
    │                                     │
    │  ┌─────────────────────────────────┐ │
    │  │        PUBLIC INTERFACE         │ │
    │  │  + deposit(amount)              │ │
    │  │  + withdraw(amount)             │ │
    │  │  + getBalance()                 │ │
    │  └─────────────────────────────────┘ │
    │                                     │
    │  ┌─────────────────────────────────┐ │
    │  │       PRIVATE INTERNALS         │ │
    │  │  - balance                      │ │
    │  │  - validateAmount()             │ │
    │  │  - updateBalance()              │ │
    │  └─────────────────────────────────┘ │
    └─────────────────────────────────────┘
```

#### Example Implementation:

```python
class BankAccount:
    def __init__(self, account_number, initial_balance=0):
        self.account_number = account_number  # Public
        self._balance = initial_balance       # Protected (convention)
        self.__pin = None                     # Private
    
    # Public methods (interface)
    def deposit(self, amount):
        if self._validate_amount(amount):
            self._balance += amount
            return True
        return False
    
    def withdraw(self, amount):
        if self._validate_amount(amount) and amount <= self._balance:
            self._balance -= amount
            return True
        return False
    
    def get_balance(self):
        return self._balance
    
    # Private method (internal implementation)
    def _validate_amount(self, amount):
        return amount > 0 and isinstance(amount, (int, float))
    
    def __set_pin(self, pin):  # Private method
        self.__pin = pin
```

**Benefits of Encapsulation:**
- **Data Protection**: Prevents unauthorized access to internal data
- **Modularity**: Changes to internal implementation don't affect external code
- **Maintainability**: Easier to modify and debug
- **Abstraction**: Users interact with simple interfaces

---

### 2. Inheritance 🧬

**Definition**: Mechanism that allows a class to inherit properties and methods from another class, promoting code reuse and establishing hierarchical relationships.

#### Visual Representation:
```
                    ┌─────────────────┐
                    │     VEHICLE     │
                    │                 │
                    │ + start()       │
                    │ + stop()        │
                    │ + fuel_type     │
                    └─────────┬───────┘
                              │
                    ┌─────────┴───────┐
                    │   INHERITANCE   │
                    └─────────┬───────┘
              ┌───────────────┼───────────────┐
              │               │               │
    ┌─────────▼─────┐ ┌───────▼──────┐ ┌─────▼──────┐
    │      CAR      │ │     TRUCK    │ │ MOTORCYCLE │
    │               │ │              │ │            │
    │ + drive()     │ │ + loadCargo()│ │ + wheelie()│
    │ + num_doors   │ │ + capacity   │ │ + cc       │
    └───────────────┘ └──────────────┘ └────────────┘
```

#### Types of Inheritance:

1. **Single Inheritance**: One child class inherits from one parent class
2. **Multiple Inheritance**: One child class inherits from multiple parent classes
3. **Multilevel Inheritance**: Chain of inheritance (A→B→C)
4. **Hierarchical Inheritance**: Multiple child classes inherit from one parent
5. **Hybrid Inheritance**: Combination of multiple inheritance types

#### Example Implementation:

```python
# Base class
class Vehicle:
    def __init__(self, brand, model, year):
        self.brand = brand
        self.model = model
        self.year = year
        self.is_running = False
    
    def start(self):
        self.is_running = True
        return f"{self.brand} {self.model} started"
    
    def stop(self):
        self.is_running = False
        return f"{self.brand} {self.model} stopped"
    
    def get_info(self):
        return f"{self.year} {self.brand} {self.model}"

# Derived class
class Car(Vehicle):
    def __init__(self, brand, model, year, num_doors):
        super().__init__(brand, model, year)  # Call parent constructor
        self.num_doors = num_doors
    
    def drive(self):
        if self.is_running:
            return f"Driving the {self.brand} {self.model}"
        return "Car is not started"
    
    def honk(self):
        return "Beep beep!"

# Another derived class
class Truck(Vehicle):
    def __init__(self, brand, model, year, cargo_capacity):
        super().__init__(brand, model, year)
        self.cargo_capacity = cargo_capacity
        self.cargo_loaded = 0
    
    def load_cargo(self, weight):
        if self.cargo_loaded + weight <= self.cargo_capacity:
            self.cargo_loaded += weight
            return f"Loaded {weight}kg. Total: {self.cargo_loaded}kg"
        return "Cannot load: exceeds capacity"

# Usage
my_car = Car("Toyota", "Camry", 2023, 4)
print(my_car.start())      # Inherited method
print(my_car.drive())      # Car-specific method
print(my_car.get_info())   # Inherited method

my_truck = Truck("Ford", "F-150", 2023, 1000)
print(my_truck.load_cargo(500))  # Truck-specific method
```

---

### 3. Polymorphism 🎭

**Definition**: The ability of objects of different classes to be treated as objects of a common base class, while maintaining their specific behaviors.

#### Types of Polymorphism:

1. **Runtime Polymorphism (Method Overriding)**
2. **Compile-time Polymorphism (Method Overloading)**

#### Visual Representation:
```
    ┌─────────────────────────────────────────────────────────┐
    │                  POLYMORPHISM                           │
    │                                                         │
    │  Same Interface → Different Implementations             │
    │                                                         │
    │    ┌─────────┐    ┌─────────┐    ┌─────────┐          │
    │    │   DOG   │    │   CAT   │    │  BIRD   │          │
    │    │         │    │         │    │         │          │
    │    │make_    │    │make_    │    │make_    │          │
    │    │sound()  │    │sound()  │    │sound()  │          │
    │    │  ↓      │    │  ↓      │    │  ↓      │          │
    │    │"Woof!"  │    │"Meow!"  │    │"Tweet!" │          │
    │    └─────────┘    └─────────┘    └─────────┘          │
    └─────────────────────────────────────────────────────────┘
```

#### Example Implementation:

```python
from abc import ABC, abstractmethod

# Abstract base class
class Animal(ABC):
    def __init__(self, name):
        self.name = name
    
    @abstractmethod
    def make_sound(self):
        pass
    
    @abstractmethod
    def move(self):
        pass
    
    def eat(self):
        return f"{self.name} is eating"

# Concrete implementations
class Dog(Animal):
    def make_sound(self):
        return f"{self.name} says Woof!"
    
    def move(self):
        return f"{self.name} runs on four legs"

class Cat(Animal):
    def make_sound(self):
        return f"{self.name} says Meow!"
    
    def move(self):
        return f"{self.name} walks gracefully"

class Bird(Animal):
    def make_sound(self):
        return f"{self.name} says Tweet!"
    
    def move(self):
        return f"{self.name} flies in the sky"

# Polymorphic behavior
def animal_concert(animals):
    """Demonstrates polymorphism - same method call, different behaviors"""
    for animal in animals:
        print(animal.make_sound())  # Polymorphic call
        print(animal.move())        # Polymorphic call
        print(animal.eat())         # Inherited method
        print("-" * 30)

# Usage
animals = [
    Dog("Buddy"),
    Cat("Whiskers"),
    Bird("Tweety")
]

animal_concert(animals)
```

#### Method Overloading Example (Python style):

```python
class Calculator:
    def add(self, *args):
        """Method overloading using variable arguments"""
        if len(args) == 2:
            return args[0] + args[1]
        elif len(args) == 3:
            return args[0] + args[1] + args[2]
        else:
            return sum(args)
    
    def multiply(self, a, b=1, c=1):
        """Method overloading using default parameters"""
        return a * b * c

# Usage
calc = Calculator()
print(calc.add(2, 3))        # 5
print(calc.add(1, 2, 3))     # 6
print(calc.add(1, 2, 3, 4))  # 10

print(calc.multiply(5))      # 5
print(calc.multiply(5, 2))   # 10
print(calc.multiply(5, 2, 3)) # 30
```

---

### 4. Abstraction 🎨

**Definition**: Hiding complex implementation details while exposing only the essential features and functionality to the user.

#### Visual Representation:
```
    ┌─────────────────────────────────────────────────────────┐
    │                   ABSTRACTION                           │
    │                                                         │
    │  ┌─────────────────────────────────────────────────────┐ │
    │  │            USER INTERFACE                           │ │
    │  │                                                     │ │
    │  │  [Start Car]  [Stop Car]  [Drive]  [Fuel Up]      │ │
    │  │                                                     │ │
    │  └─────────────────────────────────────────────────────┘ │
    │                           │                             │
    │                    ABSTRACTION LAYER                    │
    │                           │                             │
    │  ┌─────────────────────────────────────────────────────┐ │
    │  │              COMPLEX INTERNALS                      │ │
    │  │                                                     │ │
    │  │  • Engine combustion cycles                        │ │
    │  │  • Fuel injection timing                           │ │
    │  │  • Transmission gear ratios                        │ │
    │  │  • Brake hydraulic systems                         │ │
    │  │  • Electronic control units                        │ │
    │  │                                                     │ │
    │  └─────────────────────────────────────────────────────┘ │
    └─────────────────────────────────────────────────────────┘
```

#### Example Implementation:

```python
from abc import ABC, abstractmethod

# Abstract class defining the interface
class DatabaseConnection(ABC):
    """Abstract base class for database connections"""
    
    @abstractmethod
    def connect(self):
        """Establish connection to database"""
        pass
    
    @abstractmethod
    def execute_query(self, query):
        """Execute a database query"""
        pass
    
    @abstractmethod
    def close(self):
        """Close database connection"""
        pass

# Concrete implementation for MySQL
class MySQLConnection(DatabaseConnection):
    def __init__(self, host, username, password, database):
        self.host = host
        self.username = username
        self.password = password
        self.database = database
        self.connection = None
    
    def connect(self):
        # Complex MySQL connection logic hidden from user
        print(f"Connecting to MySQL at {self.host}")
        print("- Establishing TCP connection")
        print("- Authenticating user")
        print("- Selecting database")
        self.connection = f"MySQL connection to {self.database}"
        return "Connected to MySQL"
    
    def execute_query(self, query):
        if not self.connection:
            raise Exception("Not connected to database")
        
        # Complex query execution logic hidden
        print(f"Executing MySQL query: {query}")
        print("- Parsing SQL syntax")
        print("- Optimizing query plan")
        print("- Executing query")
        return f"MySQL result for: {query}"
    
    def close(self):
        if self.connection:
            print("Closing MySQL connection")
            self.connection = None

# Concrete implementation for PostgreSQL
class PostgreSQLConnection(DatabaseConnection):
    def __init__(self, host, username, password, database):
        self.host = host
        self.username = username
        self.password = password
        self.database = database
        self.connection = None
    
    def connect(self):
        # Complex PostgreSQL connection logic hidden from user
        print(f"Connecting to PostgreSQL at {self.host}")
        print("- Establishing connection")
        print("- SSL handshake")
        print("- Authentication")
        self.connection = f"PostgreSQL connection to {self.database}"
        return "Connected to PostgreSQL"
    
    def execute_query(self, query):
        if not self.connection:
            raise Exception("Not connected to database")
        
        # Different implementation, same interface
        print(f"Executing PostgreSQL query: {query}")
        print("- Query preprocessing")
        print("- Execution planning")
        print("- Result processing")
        return f"PostgreSQL result for: {query}"
    
    def close(self):
        if self.connection:
            print("Closing PostgreSQL connection")
            self.connection = None

# High-level database manager that uses abstraction
class DatabaseManager:
    def __init__(self, db_connection: DatabaseConnection):
        self.db = db_connection
    
    def get_user_data(self, user_id):
        """High-level method that abstracts database operations"""
        try:
            self.db.connect()
            result = self.db.execute_query(f"SELECT * FROM users WHERE id = {user_id}")
            return result
        finally:
            self.db.close()

# Usage - User doesn't need to know database-specific details
mysql_db = MySQLConnection("localhost", "admin", "password", "myapp")
postgres_db = PostgreSQLConnection("localhost", "admin", "password", "myapp")

# Same interface, different implementations
manager1 = DatabaseManager(mysql_db)
manager2 = DatabaseManager(postgres_db)

print("=== MySQL ===")
print(manager1.get_user_data(123))

print("\n=== PostgreSQL ===")
print(manager2.get_user_data(123))
```

---

## SOLID Principles

The SOLID principles are five design principles that make software designs more understandable, flexible, and maintainable.

### Visual Overview:
```
    ┌─────────────────────────────────────────────────────────┐
    │                  SOLID PRINCIPLES                       │
    ├─────────────────────────────────────────────────────────┤
    │ S │ Single Responsibility Principle                     │
    │ O │ Open/Closed Principle                              │
    │ L │ Liskov Substitution Principle                      │
    │ I │ Interface Segregation Principle                    │
    │ D │ Dependency Inversion Principle                     │
    └─────────────────────────────────────────────────────────┘
```

### 1. Single Responsibility Principle (SRP) 📝

**Definition**: A class should have only one reason to change, meaning it should have only one job or responsibility.

#### ❌ Violation Example:
```python
class User:
    def __init__(self, name, email):
        self.name = name
        self.email = email
    
    def save_to_database(self):
        # Database logic - RESPONSIBILITY 1
        print(f"Saving {self.name} to database")
    
    def send_email(self, message):
        # Email logic - RESPONSIBILITY 2
        print(f"Sending email to {self.email}: {message}")
    
    def validate_email(self):
        # Validation logic - RESPONSIBILITY 3
        return "@" in self.email
```

#### ✅ Correct Implementation:
```python
# Single responsibility: User data management
class User:
    def __init__(self, name, email):
        self.name = name
        self.email = email

# Single responsibility: Database operations
class UserRepository:
    def save(self, user):
        print(f"Saving {user.name} to database")
    
    def find_by_email(self, email):
        print(f"Finding user by email: {email}")

# Single responsibility: Email operations
class EmailService:
    def send_email(self, user, message):
        print(f"Sending email to {user.email}: {message}")

# Single responsibility: Validation
class UserValidator:
    def validate_email(self, email):
        return "@" in email and "." in email
    
    def validate_name(self, name):
        return len(name) > 0

# Usage
user = User("John Doe", "john@example.com")
repository = UserRepository()
email_service = EmailService()
validator = UserValidator()

if validator.validate_email(user.email):
    repository.save(user)
    email_service.send_email(user, "Welcome!")
```

### 2. Open/Closed Principle (OCP) 🔓🔒

**Definition**: Software entities should be open for extension but closed for modification.

#### Visual Representation:
```
    ┌─────────────────────────────────────────────────────────┐
    │                OPEN/CLOSED PRINCIPLE                    │
    │                                                         │
    │  ┌─────────────────┐                                   │
    │  │   BASE CLASS    │ ← CLOSED for modification         │
    │  │                 │                                   │
    │  │  + calculate()  │                                   │
    │  └─────────┬───────┘                                   │
    │            │                                           │
    │            │ OPEN for extension                        │
    │            │                                           │
    │  ┌─────────▼───────┐  ┌─────────────────┐             │
    │  │   EXTENSION 1   │  │   EXTENSION 2   │             │
    │  │                 │  │                 │             │
    │  │  + calculate()  │  │  + calculate()  │             │
    │  └─────────────────┘  └─────────────────┘             │
    └─────────────────────────────────────────────────────────┘
```

#### ❌ Violation Example:
```python
class DiscountCalculator:
    def calculate_discount(self, customer_type, amount):
        if customer_type == "regular":
            return amount * 0.05
        elif customer_type == "premium":
            return amount * 0.10
        elif customer_type == "vip":
            return amount * 0.20
        # Adding new customer type requires modifying this method
```

#### ✅ Correct Implementation:
```python
from abc import ABC, abstractmethod

# Abstract base class - closed for modification
class DiscountStrategy(ABC):
    @abstractmethod
    def calculate_discount(self, amount):
        pass

# Concrete implementations - open for extension
class RegularCustomerDiscount(DiscountStrategy):
    def calculate_discount(self, amount):
        return amount * 0.05

class PremiumCustomerDiscount(DiscountStrategy):
    def calculate_discount(self, amount):
        return amount * 0.10

class VIPCustomerDiscount(DiscountStrategy):
    def calculate_discount(self, amount):
        return amount * 0.20

# New customer type - extension without modification
class CorporateCustomerDiscount(DiscountStrategy):
    def calculate_discount(self, amount):
        return amount * 0.15

class DiscountCalculator:
    def __init__(self, strategy: DiscountStrategy):
        self.strategy = strategy
    
    def calculate(self, amount):
        return self.strategy.calculate_discount(amount)

# Usage
regular_calc = DiscountCalculator(RegularCustomerDiscount())
premium_calc = DiscountCalculator(PremiumCustomerDiscount())
corporate_calc = DiscountCalculator(CorporateCustomerDiscount())

print(f"Regular discount: ${regular_calc.calculate(100)}")
print(f"Premium discount: ${premium_calc.calculate(100)}")
print(f"Corporate discount: ${corporate_calc.calculate(100)}")
```

### 3. Liskov Substitution Principle (LSP) 🔄

**Definition**: Objects of a superclass should be replaceable with objects of its subclasses without breaking the application.

#### ❌ Violation Example:
```python
class Bird:
    def fly(self):
        return "Flying high!"

class Sparrow(Bird):
    def fly(self):
        return "Sparrow flying!"

class Ostrich(Bird):
    def fly(self):
        raise Exception("Ostriches can't fly!")  # Violates LSP

# This breaks when we substitute Ostrich for Bird
def make_bird_fly(bird: Bird):
    return bird.fly()  # Will fail for Ostrich

birds = [Sparrow(), Ostrich()]
for bird in birds:
    print(make_bird_fly(bird))  # Exception for Ostrich!
```

#### ✅ Correct Implementation:
```python
from abc import ABC, abstractmethod

class Bird(ABC):
    @abstractmethod
    def move(self):
        pass

class FlyingBird(Bird):
    def fly(self):
        return "Flying high!"
    
    def move(self):
        return self.fly()

class FlightlessBird(Bird):
    def run(self):
        return "Running fast!"
    
    def move(self):
        return self.run()

class Sparrow(FlyingBird):
    def fly(self):
        return "Sparrow flying!"

class Ostrich(FlightlessBird):
    def run(self):
        return "Ostrich running at 60 mph!"

# Now substitution works correctly
def make_bird_move(bird: Bird):
    return bird.move()  # Works for all Bird subclasses

birds = [Sparrow(), Ostrich()]
for bird in birds:
    print(make_bird_move(bird))  # Works for both!
```

### 4. Interface Segregation Principle (ISP) ✂️

**Definition**: No client should be forced to depend on methods it does not use.

#### ❌ Violation Example:
```python
class Worker:
    def work(self):
        pass
    
    def eat(self):
        pass
    
    def sleep(self):
        pass

class HumanWorker(Worker):
    def work(self):
        return "Human working"
    
    def eat(self):
        return "Human eating"
    
    def sleep(self):
        return "Human sleeping"

class RobotWorker(Worker):
    def work(self):
        return "Robot working"
    
    def eat(self):
        raise Exception("Robots don't eat!")  # Forced to implement
    
    def sleep(self):
        raise Exception("Robots don't sleep!")  # Forced to implement
```

#### ✅ Correct Implementation:
```python
from abc import ABC, abstractmethod

# Segregated interfaces
class Workable(ABC):
    @abstractmethod
    def work(self):
        pass

class Eatable(ABC):
    @abstractmethod
    def eat(self):
        pass

class Sleepable(ABC):
    @abstractmethod
    def sleep(self):
        pass

# Implementations only use what they need
class HumanWorker(Workable, Eatable, Sleepable):
    def work(self):
        return "Human working"
    
    def eat(self):
        return "Human eating"
    
    def sleep(self):
        return "Human sleeping"

class RobotWorker(Workable):  # Only implements what it needs
    def work(self):
        return "Robot working"

# Usage
def manage_work(worker: Workable):
    return worker.work()

def manage_break(worker: Eatable):
    return worker.eat()

human = HumanWorker()
robot = RobotWorker()

print(manage_work(human))  # Works
print(manage_work(robot))  # Works
print(manage_break(human))  # Works
# manage_break(robot)  # Won't compile - robot doesn't implement Eatable
```

### 5. Dependency Inversion Principle (DIP) 🔄

**Definition**: High-level modules should not depend on low-level modules. Both should depend on abstractions.

#### Visual Representation:
```
    ┌─────────────────────────────────────────────────────────┐
    │            DEPENDENCY INVERSION                         │
    │                                                         │
    │  ┌─────────────────┐                                   │
    │  │  HIGH-LEVEL     │                                   │
    │  │    MODULE       │                                   │
    │  └─────────┬───────┘                                   │
    │            │                                           │
    │            ▼ depends on                                │
    │  ┌─────────────────┐                                   │
    │  │   ABSTRACTION   │                                   │
    │  │   (Interface)   │                                   │
    │  └─────────┬───────┘                                   │
    │            │                                           │
    │            ▲ implements                                │
    │  ┌─────────────────┐                                   │
    │  │   LOW-LEVEL     │                                   │
    │  │    MODULE       │                                   │
    │  └─────────────────┘                                   │
    └─────────────────────────────────────────────────────────┘
```

#### ❌ Violation Example:
```python
# Low-level module
class MySQLDatabase:
    def save(self, data):
        return f"Saving to MySQL: {data}"

# High-level module directly depends on low-level module
class UserService:
    def __init__(self):
        self.database = MySQLDatabase()  # Direct dependency!
    
    def create_user(self, user_data):
        # Business logic
        processed_data = f"Processed: {user_data}"
        return self.database.save(processed_data)

# Hard to test and extend
service = UserService()  # Always uses MySQL
```

#### ✅ Correct Implementation:
```python
from abc import ABC, abstractmethod

# Abstraction
class DatabaseInterface(ABC):
    @abstractmethod
    def save(self, data):
        pass

# Low-level modules implement the abstraction
class MySQLDatabase(DatabaseInterface):
    def save(self, data):
        return f"Saving to MySQL: {data}"

class PostgreSQLDatabase(DatabaseInterface):
    def save(self, data):
        return f"Saving to PostgreSQL: {data}"

class MongoDatabase(DatabaseInterface):
    def save(self, data):
        return f"Saving to MongoDB: {data}"

# High-level module depends on abstraction
class UserService:
    def __init__(self, database: DatabaseInterface):
        self.database = database  # Depends on abstraction
    
    def create_user(self, user_data):
        # Business logic
        processed_data = f"Processed: {user_data}"
        return self.database.save(processed_data)

# Dependency injection - flexible and testable
mysql_service = UserService(MySQLDatabase())
postgres_service = UserService(PostgreSQLDatabase())
mongo_service = UserService(MongoDatabase())

print(mysql_service.create_user("John Doe"))
print(postgres_service.create_user("Jane Smith"))
print(mongo_service.create_user("Bob Johnson"))
```

---

## Composition vs Inheritance

### When to Use Composition vs Inheritance

#### Visual Comparison:
```
    ┌─────────────────────────────────────────────────────────┐
    │              INHERITANCE vs COMPOSITION                 │
    │                                                         │
    │  INHERITANCE (IS-A)        │  COMPOSITION (HAS-A)      │
    │                            │                           │
    │  ┌─────────────┐           │  ┌─────────────┐          │
    │  │   ANIMAL    │           │  │     CAR     │          │
    │  └──────┬──────┘           │  └──────┬──────┘          │
    │         │                  │         │                 │
    │  ┌──────▼──────┐           │  ┌──────▼──────┐          │
    │  │     DOG     │           │  │   ENGINE    │          │
    │  │             │           │  │   WHEELS    │          │
    │  │ Dog IS-A    │           │  │   SEATS     │          │
    │  │ Animal      │           │  │             │          │
    │  └─────────────┘           │  │ Car HAS-A   │          │
    │                            │  │ Engine      │          │
    │                            │  └─────────────┘          │
    └─────────────────────────────────────────────────────────┘
```

### Inheritance Example:
```python
# Base class
class Animal:
    def __init__(self, name, species):
        self.name = name
        self.species = species
    
    def eat(self):
        return f"{self.name} is eating"
    
    def sleep(self):
        return f"{self.name} is sleeping"

# Inheritance - Dog IS-A Animal
class Dog(Animal):
    def __init__(self, name, breed):
        super().__init__(name, "Canine")
        self.breed = breed
    
    def bark(self):
        return f"{self.name} says Woof!"
    
    def fetch(self):
        return f"{self.name} is fetching the ball"

# Usage
my_dog = Dog("Buddy", "Golden Retriever")
print(my_dog.eat())    # Inherited method
print(my_dog.bark())   # Dog-specific method
```

### Composition Example:
```python
# Component classes
class Engine:
    def __init__(self, horsepower, fuel_type):
        self.horsepower = horsepower
        self.fuel_type = fuel_type
        self.is_running = False
    
    def start(self):
        self.is_running = True
        return f"Engine started ({self.horsepower} HP)"
    
    def stop(self):
        self.is_running = False
        return "Engine stopped"

class Wheels:
    def __init__(self, count, size):
        self.count = count
        self.size = size
    
    def rotate(self):
        return f"{self.count} wheels rotating"

class GPS:
    def __init__(self):
        self.current_location = "Unknown"
    
    def navigate_to(self, destination):
        return f"Navigating to {destination}"

# Composition - Car HAS-A Engine, Wheels, GPS
class Car:
    def __init__(self, make, model):
        self.make = make
        self.model = model
        # Composition: Car HAS these components
        self.engine = Engine(200, "Gasoline")
        self.wheels = Wheels(4, "18 inch")
        self.gps = GPS()
    
    def start(self):
        return self.engine.start()
    
    def drive(self):
        if self.engine.is_running:
            return f"{self.make} {self.model} is driving. {self.wheels.rotate()}"
        return "Cannot drive: engine not running"
    
    def navigate_to(self, destination):
        return self.gps.navigate_to(destination)

# Usage
my_car = Car("Toyota", "Camry")
print(my_car.start())
print(my_car.drive())
print(my_car.navigate_to("Downtown"))
```

### Decision Matrix:

| Use Inheritance When: | Use Composition When: |
|----------------------|----------------------|
| True "IS-A" relationship exists | "HAS-A" relationship exists |
| You want to reuse code from base class | You want to reuse functionality |
| Subclass is a specialized version | You need flexibility in behavior |
| Hierarchy is stable | Components may change independently |
| You need polymorphic behavior | You want to avoid deep inheritance |

---

## Practice Examples

### Example 1: E-commerce System

```python
from abc import ABC, abstractmethod
from typing import List

# Product hierarchy using inheritance
class Product:
    def __init__(self, name, price, category):
        self.name = name
        self.price = price
        self.category = category
    
    def get_info(self):
        return f"{self.name} - ${self.price}"

class DigitalProduct(Product):
    def __init__(self, name, price, download_size):
        super().__init__(name, price, "Digital")
        self.download_size = download_size
    
    def download(self):
        return f"Downloading {self.name} ({self.download_size}MB)"

class PhysicalProduct(Product):
    def __init__(self, name, price, weight, dimensions):
        super().__init__(name, price, "Physical")
        self.weight = weight
        self.dimensions = dimensions
    
    def calculate_shipping(self, distance):
        return self.weight * 0.1 * distance

# Payment processing using strategy pattern
class PaymentProcessor(ABC):
    @abstractmethod
    def process_payment(self, amount):
        pass

class CreditCardProcessor(PaymentProcessor):
    def process_payment(self, amount):
        return f"Processing ${amount} via Credit Card"

class PayPalProcessor(PaymentProcessor):
    def process_payment(self, amount):
        return f"Processing ${amount} via PayPal"

class CryptoProcessor(PaymentProcessor):
    def process_payment(self, amount):
        return f"Processing ${amount} via Cryptocurrency"

# Shopping cart using composition
class ShoppingCart:
    def __init__(self):
        self.items: List[Product] = []
        self.payment_processor: PaymentProcessor = None
    
    def add_item(self, product: Product):
        self.items.append(product)
    
    def remove_item(self, product: Product):
        if product in self.items:
            self.items.remove(product)
    
    def calculate_total(self):
        return sum(item.price for item in self.items)
    
    def set_payment_method(self, processor: PaymentProcessor):
        self.payment_processor = processor
    
    def checkout(self):
        if not self.payment_processor:
            return "Please select a payment method"
        
        total = self.calculate_total()
        return self.payment_processor.process_payment(total)

# Usage
cart = ShoppingCart()

# Add products
ebook = DigitalProduct("Python Guide", 29.99, 15)
laptop = PhysicalProduct("Gaming Laptop", 1299.99, 5.2, "15x10x1 inches")

cart.add_item(ebook)
cart.add_item(laptop)

# Set payment method and checkout
cart.set_payment_method(CreditCardProcessor())
print(cart.checkout())

# Change payment method
cart.set_payment_method(PayPalProcessor())
print(cart.checkout())
```

---

## Interview Questions

### Conceptual Questions:

1. **What are the four pillars of OOP? Explain each with real-world examples.**

2. **Explain the difference between abstraction and encapsulation with code examples.**

3. **What is the difference between method overloading and method overriding?**

4. **Explain all SOLID principles with examples of violations and correct implementations.**

5. **When would you choose composition over inheritance? Provide a scenario.**

### Coding Questions:

1. **Design a simple banking system that demonstrates all four OOP principles.**

2. **Implement a notification system that follows the Open/Closed principle.**

3. **Create a shape hierarchy that properly implements the Liskov Substitution Principle.**

4. **Design a logging system that follows the Dependency Inversion Principle.**

### Advanced Questions:

1. **How do you handle the diamond problem in multiple inheritance?**

2. **Explain the Template Method pattern and how it relates to OOP principles.**

3. **Design a plugin architecture that allows for runtime loading of components.**

---

## Summary

Object-Oriented Programming provides a powerful paradigm for organizing and structuring code through:

1. **Encapsulation**: Bundling data and methods, controlling access
2. **Inheritance**: Code reuse through hierarchical relationships  
3. **Polymorphism**: Same interface, different implementations
4. **Abstraction**: Hiding complexity, exposing essential features

The **SOLID principles** guide us in creating maintainable, flexible, and robust object-oriented designs:

- **S**ingle Responsibility: One class, one job
- **O**pen/Closed: Open for extension, closed for modification
- **L**iskov Substitution: Subclasses should be substitutable
- **I**nterface Segregation: Don't force unnecessary dependencies
- **D**ependency Inversion: Depend on abstractions, not concretions

**Composition vs Inheritance**: Choose composition for "HAS-A" relationships and when you need flexibility; choose inheritance for true "IS-A" relationships and when you need polymorphic behavior.

These concepts form the foundation for more advanced design patterns and system architecture decisions in software engineering interviews.