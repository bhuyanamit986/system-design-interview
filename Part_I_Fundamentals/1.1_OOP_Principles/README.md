# 1.1 Object-Oriented Programming Principles

## Table of Contents
- [What is Object-Oriented Programming?](#what-is-object-oriented-programming)
- [Core OOP Concepts](#core-oop-concepts)
- [The Four Pillars of OOP](#the-four-pillars-of-oop)
- [SOLID Principles](#solid-principles)
- [Composition vs Inheritance](#composition-vs-inheritance)
- [Design Patterns Overview](#design-patterns-overview)
- [Practice Examples](#practice-examples)
- [Interview Questions](#interview-questions)
- [Summary & Key Takeaways](#summary--key-takeaways)

---

## What is Object-Oriented Programming?

### Definition and Philosophy

**Object-Oriented Programming (OOP)** is a programming paradigm that models real-world entities as objects with properties (attributes) and behaviors (methods). It's based on the concept of "objects" that contain both data and code to manipulate that data.

#### Why OOP Matters in Software Engineering

```
┌─────────────────────────────────────────────────────────┐
│                WHY OOP IS IMPORTANT                     │
│                                                         │
│  🎯 PROBLEM SOLVING     │  🔧 MAINTAINABILITY          │
│  • Models real world    │  • Easier to modify          │
│  • Intuitive design     │  • Clear code structure      │
│  • Natural thinking     │  • Reduced complexity        │
│                         │                               │
│  🔄 REUSABILITY         │  📈 SCALABILITY              │
│  • Write once, use many │  • Easy to extend            │
│  • Component-based      │  • Modular architecture      │
│  • DRY principle        │  • Team collaboration        │
└─────────────────────────────────────────────────────────┘
```

#### OOP vs Other Programming Paradigms

| Paradigm | Focus | Example | Best For |
|----------|-------|---------|----------|
| **Procedural** | Functions and procedures | C, Pascal | System programming, simple scripts |
| **Functional** | Pure functions, immutability | Haskell, Lisp | Data processing, mathematical computations |
| **Object-Oriented** | Objects and classes | Java, C++, Python | Large applications, GUI, business logic |
| **Logic** | Rules and facts | Prolog | AI, expert systems |

#### Real-World Analogy: The Car Example

Think of OOP like designing a car manufacturing system:

```
┌─────────────────────────────────────────────────────────┐
│                    CAR MANUFACTURING                    │
│                                                         │
│  🏭 CLASS (Blueprint)     │  🚗 OBJECT (Instance)      │
│  • Car specifications     │  • Specific car (Honda)    │
│  • Design patterns        │  • Unique VIN number       │
│  • Manufacturing process  │  • Actual color, model     │
│                         │                               │
│  📋 ATTRIBUTES (Data)    │  ⚙️ METHODS (Behaviors)     │
│  • Color, model, year    │  • Start engine             │
│  • Engine type, fuel     │  • Accelerate, brake        │
│  • Number of doors       │  • Turn on lights           │
└─────────────────────────────────────────────────────────┘
```

---

## Core OOP Concepts

### Key Terminology and Definitions

#### Essential OOP Terms Explained

```
┌─────────────────────────────────────────────────────────────┐
│                    OOP TERMINOLOGY                          │
├─────────────────────────────────────────────────────────────┤
│ CLASS      │ Blueprint/template for creating objects        │
│            │ Defines structure and behavior                 │
│            │ Like a cookie cutter for cookies              │
├─────────────────────────────────────────────────────────────┤
│ OBJECT     │ Instance of a class                           │
│            │ Real entity created from class blueprint      │
│            │ Like an actual cookie from the cutter         │
├─────────────────────────────────────────────────────────────┤
│ ATTRIBUTE  │ Data/properties stored in an object          │
│            │ Characteristics that describe the object      │
│            │ Like color, size, flavor of a cookie          │
├─────────────────────────────────────────────────────────────┤
│ METHOD     │ Functions that operate on object data        │
│            │ Actions the object can perform               │
│            │ Like eating, breaking, sharing a cookie       │
├─────────────────────────────────────────────────────────────┤
│ INSTANCE   │ Specific occurrence of an object             │
│            │ One particular object created from class      │
│            │ Like "this specific chocolate chip cookie"    │
└─────────────────────────────────────────────────────────────┘
```

#### Visual Representation of OOP Concepts

```
┌─────────────────────────────────────────────────────────┐
│                OOP CONCEPT RELATIONSHIP                  │
│                                                         │
│  ┌─────────────┐    creates    ┌─────────────┐         │
│  │    CLASS    │ ────────────► │   OBJECT    │         │
│  │ (Blueprint) │               │ (Instance)  │         │
│  └─────────────┘               └─────────────┘         │
│         │                              │                │
│         │ contains                     │ contains       │
│         ▼                              ▼                │
│  ┌─────────────┐               ┌─────────────┐         │
│  │ ATTRIBUTES  │               │ ATTRIBUTES  │         │
│  │ (Properties)│               │ (Values)    │         │
│  └─────────────┘               └─────────────┘         │
│         │                              │                │
│         │ defines                      │ uses           │
│         ▼                              ▼                │
│  ┌─────────────┐               ┌─────────────┐         │
│  │   METHODS   │               │   METHODS   │         │
│  │ (Behaviors) │               │ (Actions)   │         │
│  └─────────────┘               └─────────────┘         │
└─────────────────────────────────────────────────────────┘
```

#### Detailed Concept Explanations

##### 1. Class - The Blueprint
A **class** is like a blueprint or template that defines:
- **Structure**: What data (attributes) the objects will have
- **Behavior**: What actions (methods) the objects can perform
- **Rules**: How objects should be created and used

**Real-world analogy**: A house blueprint defines the structure, rooms, and features, but you need to build actual houses (objects) from it.

##### 2. Object - The Instance
An **object** is a specific instance created from a class. Each object:
- Has its own unique identity
- Contains actual data values (not just definitions)
- Can perform actions defined in the class

**Real-world analogy**: While the blueprint defines "a house," each actual house built from that blueprint is a unique object with its own address, color, and contents.

##### 3. Attributes - The Data
**Attributes** (also called properties or fields) are the data that objects contain:
- They represent the state of an object
- Each object can have different values for the same attributes
- They can be of different data types (string, number, boolean, etc.)

**Real-world analogy**: A car's attributes include color (red), model (Toyota Camry), year (2023), and mileage (15,000 miles).

##### 4. Methods - The Behavior
**Methods** are functions that belong to a class and define what objects can do:
- They operate on the object's data (attributes)
- They can change the object's state
- They can return information about the object

**Real-world analogy**: A car's methods include start(), accelerate(), brake(), and turnOnLights().

#### Code Example: Understanding the Concepts

```python
# CLASS DEFINITION (Blueprint)
class Car:
    # ATTRIBUTES (Properties/Data)
    def __init__(self, brand, model, year, color):
        self.brand = brand      # Instance attribute
        self.model = model      # Instance attribute
        self.year = year        # Instance attribute
        self.color = color      # Instance attribute
        self.is_running = False # Instance attribute
        self.speed = 0          # Instance attribute
    
    # METHODS (Behaviors/Actions)
    def start(self):
        """Start the car engine"""
        if not self.is_running:
            self.is_running = True
            print(f"{self.brand} {self.model} started!")
        else:
            print("Car is already running!")
    
    def accelerate(self, speed_increase):
        """Increase car speed"""
        if self.is_running:
            self.speed += speed_increase
            print(f"Accelerating! Current speed: {self.speed} mph")
        else:
            print("Cannot accelerate - car is not running!")
    
    def brake(self, speed_decrease):
        """Decrease car speed"""
        if self.speed > 0:
            self.speed = max(0, self.speed - speed_decrease)
            print(f"Braking! Current speed: {self.speed} mph")
        else:
            print("Car is already stopped!")
    
    def get_info(self):
        """Get car information"""
        return f"{self.year} {self.brand} {self.model} ({self.color})"

# CREATING OBJECTS (Instances)
# Each object is a unique instance of the Car class
my_car = Car("Toyota", "Camry", 2023, "Blue")      # Object 1
your_car = Car("Honda", "Civic", 2022, "Red")      # Object 2
family_car = Car("Ford", "Explorer", 2021, "Black") # Object 3

# USING OBJECTS
print("=== My Car ===")
print(my_car.get_info())  # Method call
my_car.start()            # Method call
my_car.accelerate(30)     # Method call

print("\n=== Your Car ===")
print(your_car.get_info()) # Different object, different data
your_car.start()           # Same method, different object

# Each object maintains its own state
print(f"My car speed: {my_car.speed}")      # 30
print(f"Your car speed: {your_car.speed}")  # 0
```

#### Memory and Object Lifecycle

```
┌─────────────────────────────────────────────────────────┐
│                OBJECT LIFECYCLE                         │
│                                                         │
│  1. CLASS DEFINITION    │  Memory: Code stored once    │
│     ┌─────────────┐     │                               │
│     │    Car      │     │                               │
│     │  (Blueprint)│     │                               │
│     └─────────────┘     │                               │
│                         │                               │
│  2. OBJECT CREATION     │  Memory: New object created  │
│     ┌─────────────┐     │  ┌─────────────────────────┐  │
│     │ my_car      │────►│  │ brand: "Toyota"         │  │
│     │ (Instance)  │     │  │ model: "Camry"          │  │
│     └─────────────┘     │  │ year: 2023              │  │
│                         │  │ color: "Blue"           │  │
│                         │  │ is_running: False       │  │
│                         │  │ speed: 0                │  │
│                         │  └─────────────────────────┘  │
│                         │                               │
│  3. METHOD EXECUTION    │  Memory: Methods use object  │
│     my_car.start()      │  data to perform actions     │
│                         │                               │
│  4. OBJECT DESTRUCTION  │  Memory: Object cleaned up   │
│     (Garbage Collection)│  when no longer referenced    │
└─────────────────────────────────────────────────────────┘
```

---

## The Four Pillars of OOP

The four pillars of OOP are the fundamental principles that make object-oriented programming powerful and effective. Think of them as the four cornerstones that support the entire OOP building.

```
┌─────────────────────────────────────────────────────────┐
│                THE FOUR PILLARS OF OOP                  │
│                                                         │
│  🔒 ENCAPSULATION    │  🧬 INHERITANCE                 │
│  • Data hiding       │  • Code reuse                   │
│  • Access control    │  • Hierarchical relationships   │
│  • Implementation    │  • "IS-A" relationships          │
│    protection        │                                 │
│                      │                                 │
│  🎭 POLYMORPHISM     │  🎨 ABSTRACTION                 │
│  • Same interface    │  • Hide complexity              │
│  • Different         │  • Show only essentials         │
│    implementations   │  • Simplify usage               │
└─────────────────────────────────────────────────────────┘
```

### 1. Encapsulation 🔒

**Definition**: Encapsulation is the mechanism of bundling data (attributes) and methods (functions) that operate on that data within a single unit (class), while restricting access to internal implementation details from outside the class.

#### Why Encapsulation Matters

```
┌─────────────────────────────────────────────────────────┐
│                WHY ENCAPSULATION?                       │
│                                                         │
│  🛡️ DATA PROTECTION    │  🔧 MAINTENANCE               │
│  • Prevent unauthorized │  • Change internal code      │
│    access to data       │    without affecting users   │
│  • Control how data     │  • Easier debugging          │
│    is modified          │  • Better code organization   │
│                         │                               │
│  🎯 SIMPLICITY         │  🔒 SECURITY                  │
│  • Hide complexity      │  • Prevent data corruption   │
│  • Provide clean        │  • Control validation        │
│    interface            │  • Enforce business rules     │
└─────────────────────────────────────────────────────────┘
```

#### Visual Representation of Encapsulation:

```
┌─────────────────────────────────────────────────────────┐
│                    ENCAPSULATION LAYERS                 │
│                                                         │
│  ┌─────────────────────────────────────────────────────┐ │
│  │              EXTERNAL WORLD                         │ │
│  │  (Other classes, main program, etc.)                │ │
│  └─────────────────┬───────────────────────────────────┘ │
│                    │                                    │
│                    │ Can only access                    │
│                    ▼                                    │
│  ┌─────────────────────────────────────────────────────┐ │
│  │            PUBLIC INTERFACE                         │ │
│  │  (What others can see and use)                     │ │
│  │                                                     │ │
│  │  + deposit(amount)          + withdraw(amount)      │ │
│  │  + getBalance()             + transfer(to, amount)  │ │
│  │  + getAccountNumber()       + getAccountInfo()      │ │
│  └─────────────────┬───────────────────────────────────┘ │
│                    │                                    │
│                    │ Cannot access                      │
│                    ▼                                    │
│  ┌─────────────────────────────────────────────────────┐ │
│  │           PRIVATE IMPLEMENTATION                    │ │
│  │  (Internal details hidden from outside)            │ │
│  │                                                     │ │
│  │  - balance (private data)                          │ │
│  │  - accountNumber (private data)                    │ │
│  │  - validateAmount() (private method)               │ │
│  │  - updateBalance() (private method)                │ │
│  │  - logTransaction() (private method)               │ │
│  │  - calculateInterest() (private method)            │ │
│  └─────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────┘
```

#### Access Modifiers Explained

```
┌─────────────────────────────────────────────────────────┐
│                ACCESS MODIFIERS                         │
│                                                         │
│  PUBLIC (+)     │  Anyone can access                    │
│                 │  • Interface methods                  │
│                 │  • Essential functionality            │
│                 │  • What users need to know            │
│                 │                                       │
│  PRIVATE (-)    │  Only within the same class           │
│                 │  • Internal data                      │
│                 │  • Helper methods                     │
│                 │  • Implementation details             │
│                 │                                       │
│  PROTECTED (#)  │  Same class + subclasses              │
│                 │  • Shared with inheritance            │
│                 │  • Family access only                 │
│                 │  • Not for public use                 │
└─────────────────────────────────────────────────────────┘
```

#### Real-World Analogy: The ATM Machine

Think of an ATM machine as a perfect example of encapsulation:

```
┌─────────────────────────────────────────────────────────┐
│                    ATM MACHINE                          │
│                                                         │
│  PUBLIC INTERFACE (What you can do):                   │
│  ┌─────────────────────────────────────────────────────┐ │
│  │  • Insert card                                      │ │
│  │  • Enter PIN                                        │ │
│  │  • Withdraw money                                   │ │
│  │  • Check balance                                    │ │
│  │  • Transfer funds                                   │ │
│  │  • Print receipt                                    │ │
│  └─────────────────────────────────────────────────────┘ │
│                                                         │
│  PRIVATE INTERNALS (What you can't see):               │
│  ┌─────────────────────────────────────────────────────┐ │
│  │  • Internal cash counting mechanism                 │ │
│  │  • Database connection details                      │ │
│  │  • Security algorithms                             │ │
│  │  • Hardware control systems                        │ │
│  │  • Transaction logging system                      │ │
│  │  • Error handling mechanisms                       │ │
│  └─────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────┘
```

**Why this works:**
- You don't need to know how the ATM counts money internally
- You can't accidentally break the internal mechanisms
- The bank can update internal systems without changing how you use the ATM
- Security is maintained because sensitive operations are hidden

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

## Design Patterns Overview

Design patterns are reusable solutions to common problems that occur in software design. They represent best practices evolved over time and provide a common vocabulary for developers.

### What Are Design Patterns?

```
┌─────────────────────────────────────────────────────────┐
│                DESIGN PATTERNS                          │
│                                                         │
│  🎯 PROBLEM-SOLVING     │  📚 KNOWLEDGE SHARING         │
│  • Proven solutions     │  • Common vocabulary          │
│  • Best practices       │  • Team communication         │
│  • Reusable approaches  │  • Code documentation         │
│                         │                               │
│  🔧 MAINTAINABILITY     │  🚀 EFFICIENCY               │
│  • Cleaner code        │  • Faster development         │
│  • Easier to modify    │  • Less reinventing           │
│  • Better structure    │  • Industry standards         │
└─────────────────────────────────────────────────────────┘
```

### Categories of Design Patterns

```
┌─────────────────────────────────────────────────────────┐
│              DESIGN PATTERN CATEGORIES                  │
│                                                         │
│  🏗️ CREATIONAL         │  🧩 STRUCTURAL                │
│  • Object creation     │  • Object composition         │
│  • Flexibility in      │  • Relationships between      │
│    instantiation       │    objects                    │
│  • Examples:           │  • Examples:                  │
│    - Singleton         │    - Adapter                  │
│    - Factory           │    - Decorator                │
│    - Builder           │    - Facade                   │
│                         │                               │
│  🔄 BEHAVIORAL         │  🎯 ARCHITECTURAL              │
│  • Object interaction  │  • System-wide patterns       │
│  • Communication       │  • High-level structure       │
│    between objects     │  • Examples:                  │
│  • Examples:           │    - MVC                      │
│    - Observer          │    - MVP                      │
│    - Strategy          │    - MVVM                     │
│    - Command           │    - Microservices            │
└─────────────────────────────────────────────────────────┘
```

### Essential Design Patterns for Interviews

#### 1. Singleton Pattern
**Purpose**: Ensure only one instance of a class exists
**Use Case**: Database connections, logging systems, configuration managers

```python
class DatabaseConnection:
    _instance = None
    _connection = None
    
    def __new__(cls):
        if cls._instance is None:
            cls._instance = super().__new__(cls)
        return cls._instance
    
    def connect(self):
        if self._connection is None:
            self._connection = "Database connected"
        return self._connection

# Usage
db1 = DatabaseConnection()
db2 = DatabaseConnection()
print(db1 is db2)  # True - same instance
```

#### 2. Factory Pattern
**Purpose**: Create objects without specifying their exact class
**Use Case**: Payment processors, notification systems, UI components

```python
from abc import ABC, abstractmethod

class PaymentProcessor(ABC):
    @abstractmethod
    def process_payment(self, amount):
        pass

class CreditCardProcessor(PaymentProcessor):
    def process_payment(self, amount):
        return f"Processed ${amount} via Credit Card"

class PayPalProcessor(PaymentProcessor):
    def process_payment(self, amount):
        return f"Processed ${amount} via PayPal"

class PaymentFactory:
    @staticmethod
    def create_processor(payment_type):
        processors = {
            'credit_card': CreditCardProcessor,
            'paypal': PayPalProcessor
        }
        processor_class = processors.get(payment_type)
        if processor_class:
            return processor_class()
        raise ValueError(f"Unknown payment type: {payment_type}")

# Usage
processor = PaymentFactory.create_processor('credit_card')
result = processor.process_payment(100.00)
```

#### 3. Observer Pattern
**Purpose**: Define a one-to-many dependency between objects
**Use Case**: Event systems, model-view updates, notification systems

```python
from abc import ABC, abstractmethod

class Observer(ABC):
    @abstractmethod
    def update(self, message):
        pass

class Subject:
    def __init__(self):
        self._observers = []
    
    def attach(self, observer):
        self._observers.append(observer)
    
    def detach(self, observer):
        self._observers.remove(observer)
    
    def notify(self, message):
        for observer in self._observers:
            observer.update(message)

class EmailNotifier(Observer):
    def update(self, message):
        print(f"Email: {message}")

class SMSNotifier(Observer):
    def update(self, message):
        print(f"SMS: {message}")

# Usage
newsletter = Subject()
email_notifier = EmailNotifier()
sms_notifier = SMSNotifier()

newsletter.attach(email_notifier)
newsletter.attach(sms_notifier)

newsletter.notify("New article published!")
```

### When to Use Design Patterns

```
┌─────────────────────────────────────────────────────────┐
│              WHEN TO USE DESIGN PATTERNS                │
│                                                         │
│  ✅ GOOD TIMES TO USE    │  ❌ AVOID WHEN               │
│  • Solving common        │  • Over-engineering         │
│    problems              │  • Simple problems           │
│  • Team needs common     │  • Learning phase           │
│    vocabulary            │  • One-time solutions        │
│  • Code reusability      │  • Performance critical      │
│    is important          │    sections                  │
│  • Maintenance is        │  • Patterns don't fit       │
│    a priority            │    the problem               │
└─────────────────────────────────────────────────────────┘
```

---

## Summary & Key Takeaways

### The Four Pillars of OOP

Object-Oriented Programming provides a powerful paradigm for organizing and structuring code through:

1. **🔒 Encapsulation**: Bundling data and methods, controlling access
   - Protects data integrity
   - Simplifies interfaces
   - Enables easier maintenance

2. **🧬 Inheritance**: Code reuse through hierarchical relationships
   - Promotes code reusability
   - Establishes "IS-A" relationships
   - Enables polymorphic behavior

3. **🎭 Polymorphism**: Same interface, different implementations
   - Provides flexibility
   - Enables runtime method resolution
   - Supports extensible designs

4. **🎨 Abstraction**: Hiding complexity, exposing essential features
   - Reduces complexity
   - Focuses on what matters
   - Improves usability

### SOLID Principles

The **SOLID principles** guide us in creating maintainable, flexible, and robust object-oriented designs:

- **S**ingle Responsibility: One class, one job
- **O**pen/Closed: Open for extension, closed for modification
- **L**iskov Substitution: Subclasses should be substitutable
- **I**nterface Segregation: Don't force unnecessary dependencies
- **D**ependency Inversion: Depend on abstractions, not concretions

### Design Decisions

**Composition vs Inheritance**: 
- Choose composition for "HAS-A" relationships and when you need flexibility
- Choose inheritance for true "IS-A" relationships and when you need polymorphic behavior

**Design Patterns**:
- Use proven solutions for common problems
- Improve code maintainability and team communication
- Don't over-engineer simple solutions

### Interview Success Tips

```
┌─────────────────────────────────────────────────────────┐
│                INTERVIEW SUCCESS TIPS                   │
│                                                         │
│  🎯 UNDERSTANDING       │  💡 PRACTICAL APPLICATION    │
│  • Know the concepts    │  • Use real-world examples   │
│  • Explain clearly      │  • Show code implementations │
│  • Give analogies       │  • Discuss trade-offs        │
│                         │                               │
│  🔧 PROBLEM SOLVING     │  🚀 COMMUNICATION            │
│  • Think step by step   │  • Explain your reasoning    │
│  • Consider edge cases  │  • Ask clarifying questions  │
│  • Discuss alternatives │  • Be open to feedback       │
└─────────────────────────────────────────────────────────┘
```

### Next Steps

These concepts form the foundation for:
- **Advanced Design Patterns**: More complex architectural patterns
- **System Design**: Large-scale application architecture
- **Framework Development**: Building reusable libraries
- **Code Reviews**: Evaluating and improving existing code
- **Team Collaboration**: Communicating design decisions effectively

Remember: The goal is not to memorize patterns, but to understand the principles behind them and apply them appropriately to solve real problems.