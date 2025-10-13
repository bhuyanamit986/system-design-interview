# 1.2 Data Structures & Algorithms Review

## Table of Contents
- [Time & Space Complexity Analysis](#time--space-complexity-analysis)
- [Common Data Structures](#common-data-structures)
- [Essential Algorithms](#essential-algorithms)
- [Algorithm Design Techniques](#algorithm-design-techniques)
- [Practice Problems](#practice-problems)
- [Interview Tips](#interview-tips)

---

## Time & Space Complexity Analysis

### Big O Notation Overview

Big O notation describes the upper bound of algorithm performance as input size grows.

#### Visual Representation:
```
    Performance (Operations)
    │
    │     O(n!)
    │     │
    │     │    O(2^n)
    │     │    │
    │     │    │   O(n^2)
    │     │    │   │
    │     │    │   │    O(n log n)
    │     │    │   │    │
    │     │    │   │    │   O(n)
    │     │    │   │    │   │
    │     │    │   │    │   │  O(log n)
    │     │    │   │    │   │  │
    │     │    │   │    │   │  │ O(1)
    │     │    │   │    │   │  │ │
    └─────┴────┴───┴────┴───┴──┴─┴────► Input Size (n)
```

### Complexity Classes:

| Notation | Name | Example | Description |
|----------|------|---------|-------------|
| O(1) | Constant | Array access | Same time regardless of input size |
| O(log n) | Logarithmic | Binary search | Halves search space each step |
| O(n) | Linear | Linear search | Time grows linearly with input |
| O(n log n) | Linearithmic | Merge sort | Efficient sorting algorithms |
| O(n²) | Quadratic | Bubble sort | Nested loops over input |
| O(2^n) | Exponential | Fibonacci (naive) | Doubles with each additional input |
| O(n!) | Factorial | Traveling salesman | Permutations of input |

### Complexity Analysis Examples:

```python
# O(1) - Constant Time
def get_first_element(arr):
    if arr:
        return arr[0]  # Always takes same time
    return None

# O(log n) - Logarithmic Time
def binary_search(arr, target):
    left, right = 0, len(arr) - 1
    
    while left <= right:
        mid = (left + right) // 2
        if arr[mid] == target:
            return mid
        elif arr[mid] < target:
            left = mid + 1  # Eliminate left half
        else:
            right = mid - 1  # Eliminate right half
    
    return -1

# O(n) - Linear Time
def linear_search(arr, target):
    for i, element in enumerate(arr):
        if element == target:
            return i
    return -1

# O(n log n) - Linearithmic Time
def merge_sort(arr):
    if len(arr) <= 1:
        return arr
    
    mid = len(arr) // 2
    left = merge_sort(arr[:mid])    # O(log n) levels
    right = merge_sort(arr[mid:])   # O(log n) levels
    
    return merge(left, right)       # O(n) work per level

def merge(left, right):
    result = []
    i = j = 0
    
    while i < len(left) and j < len(right):
        if left[i] <= right[j]:
            result.append(left[i])
            i += 1
        else:
            result.append(right[j])
            j += 1
    
    result.extend(left[i:])
    result.extend(right[j:])
    return result

# O(n²) - Quadratic Time
def bubble_sort(arr):
    n = len(arr)
    for i in range(n):          # Outer loop: n iterations
        for j in range(0, n-i-1):  # Inner loop: n iterations
            if arr[j] > arr[j+1]:
                arr[j], arr[j+1] = arr[j+1], arr[j]
    return arr

# O(2^n) - Exponential Time
def fibonacci_naive(n):
    if n <= 1:
        return n
    return fibonacci_naive(n-1) + fibonacci_naive(n-2)  # Two recursive calls

# O(n) - Optimized Fibonacci
def fibonacci_optimized(n):
    if n <= 1:
        return n
    
    a, b = 0, 1
    for _ in range(2, n + 1):
        a, b = b, a + b
    return b
```

### Space Complexity Analysis:

```python
# O(1) - Constant Space
def find_max(arr):
    max_val = arr[0]  # Only one extra variable
    for num in arr:
        if num > max_val:
            max_val = num
    return max_val

# O(n) - Linear Space
def reverse_array(arr):
    return arr[::-1]  # Creates new array of size n

# O(log n) - Logarithmic Space (due to recursion stack)
def binary_search_recursive(arr, target, left=0, right=None):
    if right is None:
        right = len(arr) - 1
    
    if left > right:
        return -1
    
    mid = (left + right) // 2
    if arr[mid] == target:
        return mid
    elif arr[mid] < target:
        return binary_search_recursive(arr, target, mid + 1, right)
    else:
        return binary_search_recursive(arr, target, left, mid - 1)

# O(n) - Linear Space (recursion stack)
def factorial_recursive(n):
    if n <= 1:
        return 1
    return n * factorial_recursive(n - 1)  # n recursive calls on stack
```

---

## Common Data Structures

### 1. Arrays 📊

#### Characteristics:
- **Access Time**: O(1)
- **Search Time**: O(n)
- **Insertion/Deletion**: O(n) (due to shifting)
- **Space**: O(n)

#### Visual Representation:
```
    Array: [10, 20, 30, 40, 50]
    Index:  0   1   2   3   4

    Memory Layout:
    ┌────┬────┬────┬────┬────┐
    │ 10 │ 20 │ 30 │ 40 │ 50 │
    └────┴────┴────┴────┴────┘
     0    1    2    3    4
```

#### Implementation and Operations:

```python
class DynamicArray:
    def __init__(self):
        self.capacity = 2
        self.size = 0
        self.data = [None] * self.capacity
    
    def __getitem__(self, index):
        """O(1) - Access element"""
        if 0 <= index < self.size:
            return self.data[index]
        raise IndexError("Index out of bounds")
    
    def __setitem__(self, index, value):
        """O(1) - Set element"""
        if 0 <= index < self.size:
            self.data[index] = value
        else:
            raise IndexError("Index out of bounds")
    
    def append(self, value):
        """O(1) amortized - Add to end"""
        if self.size >= self.capacity:
            self._resize()
        
        self.data[self.size] = value
        self.size += 1
    
    def insert(self, index, value):
        """O(n) - Insert at specific position"""
        if index < 0 or index > self.size:
            raise IndexError("Index out of bounds")
        
        if self.size >= self.capacity:
            self._resize()
        
        # Shift elements to the right
        for i in range(self.size, index, -1):
            self.data[i] = self.data[i - 1]
        
        self.data[index] = value
        self.size += 1
    
    def delete(self, index):
        """O(n) - Delete element"""
        if index < 0 or index >= self.size:
            raise IndexError("Index out of bounds")
        
        # Shift elements to the left
        for i in range(index, self.size - 1):
            self.data[i] = self.data[i + 1]
        
        self.size -= 1
    
    def _resize(self):
        """O(n) - Double the capacity"""
        old_data = self.data
        self.capacity *= 2
        self.data = [None] * self.capacity
        
        for i in range(self.size):
            self.data[i] = old_data[i]
    
    def __len__(self):
        return self.size
    
    def __str__(self):
        return str([self.data[i] for i in range(self.size)])

# Usage
arr = DynamicArray()
arr.append(10)
arr.append(20)
arr.append(30)
print(arr)  # [10, 20, 30]

arr.insert(1, 15)
print(arr)  # [10, 15, 20, 30]

arr.delete(2)
print(arr)  # [10, 15, 30]
```

### 2. Linked Lists 🔗

#### Characteristics:
- **Access Time**: O(n)
- **Search Time**: O(n)
- **Insertion/Deletion**: O(1) if position known
- **Space**: O(n)

#### Visual Representation:
```
    Singly Linked List:
    ┌────┬────┐    ┌────┬────┐    ┌────┬────┐    ┌────┬────┐
    │ 10 │  ──┼───►│ 20 │  ──┼───►│ 30 │  ──┼───►│ 40 │NULL│
    └────┴────┘    └────┴────┘    └────┴────┘    └────┴────┘
     Head                                           Tail

    Doubly Linked List:
    ┌────┬────┬────┐    ┌────┬────┬────┐    ┌────┬────┬────┐
    │NULL│ 10 │  ──┼───►│ ◄──│ 20 │  ──┼───►│ ◄──│ 30 │NULL│
    └────┴────┴────┘    └────┴────┴────┘    └────┴────┴────┘
     Head                                           Tail
```

#### Implementation:

```python
class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class LinkedList:
    def __init__(self):
        self.head = None
        self.size = 0
    
    def append(self, val):
        """O(n) - Add to end"""
        new_node = ListNode(val)
        if not self.head:
            self.head = new_node
        else:
            current = self.head
            while current.next:
                current = current.next
            current.next = new_node
        self.size += 1
    
    def prepend(self, val):
        """O(1) - Add to beginning"""
        new_node = ListNode(val)
        new_node.next = self.head
        self.head = new_node
        self.size += 1
    
    def insert(self, index, val):
        """O(n) - Insert at position"""
        if index < 0 or index > self.size:
            raise IndexError("Index out of bounds")
        
        if index == 0:
            self.prepend(val)
            return
        
        new_node = ListNode(val)
        current = self.head
        for _ in range(index - 1):
            current = current.next
        
        new_node.next = current.next
        current.next = new_node
        self.size += 1
    
    def delete(self, val):
        """O(n) - Delete first occurrence"""
        if not self.head:
            return False
        
        if self.head.val == val:
            self.head = self.head.next
            self.size -= 1
            return True
        
        current = self.head
        while current.next:
            if current.next.val == val:
                current.next = current.next.next
                self.size -= 1
                return True
            current = current.next
        
        return False
    
    def find(self, val):
        """O(n) - Search for value"""
        current = self.head
        index = 0
        while current:
            if current.val == val:
                return index
            current = current.next
            index += 1
        return -1
    
    def reverse(self):
        """O(n) - Reverse the list"""
        prev = None
        current = self.head
        
        while current:
            next_temp = current.next
            current.next = prev
            prev = current
            current = next_temp
        
        self.head = prev
    
    def __str__(self):
        result = []
        current = self.head
        while current:
            result.append(str(current.val))
            current = current.next
        return " -> ".join(result)

# Usage
ll = LinkedList()
ll.append(10)
ll.append(20)
ll.append(30)
print(ll)  # 10 -> 20 -> 30

ll.prepend(5)
print(ll)  # 5 -> 10 -> 20 -> 30

ll.reverse()
print(ll)  # 30 -> 20 -> 10 -> 5
```

### 3. Stacks 📚

#### Characteristics:
- **LIFO**: Last In, First Out
- **Push/Pop**: O(1)
- **Peek**: O(1)
- **Space**: O(n)

#### Visual Representation:
```
    Stack Operations:
    
    Push(30)     Push(40)     Pop()        Pop()
    ┌────┐       ┌────┐       ┌────┐       ┌────┐
    │ 30 │       │ 40 │       │    │       │    │
    ├────┤       ├────┤       ├────┤       ├────┤
    │ 20 │  ───► │ 30 │  ───► │ 30 │  ───► │    │
    ├────┤       ├────┤       ├────┤       ├────┤
    │ 10 │       │ 20 │       │ 20 │       │ 20 │
    ├────┤       ├────┤       ├────┤       ├────┤
    │  5 │       │ 10 │       │ 10 │       │ 10 │
    ├────┤       ├────┤       ├────┤       ├────┤
    │    │       │  5 │       │  5 │       │  5 │
    └────┘       └────┘       └────┘       └────┘
     Top          Top          Top          Top
```

#### Implementation:

```python
class Stack:
    def __init__(self):
        self.items = []
    
    def push(self, item):
        """O(1) - Add item to top"""
        self.items.append(item)
    
    def pop(self):
        """O(1) - Remove and return top item"""
        if self.is_empty():
            raise IndexError("Stack is empty")
        return self.items.pop()
    
    def peek(self):
        """O(1) - Return top item without removing"""
        if self.is_empty():
            raise IndexError("Stack is empty")
        return self.items[-1]
    
    def is_empty(self):
        """O(1) - Check if stack is empty"""
        return len(self.items) == 0
    
    def size(self):
        """O(1) - Return number of items"""
        return len(self.items)
    
    def __str__(self):
        return str(self.items)

# Applications of Stack
def is_balanced_parentheses(s):
    """Check if parentheses are balanced"""
    stack = Stack()
    pairs = {'(': ')', '[': ']', '{': '}'}
    
    for char in s:
        if char in pairs:  # Opening bracket
            stack.push(char)
        elif char in pairs.values():  # Closing bracket
            if stack.is_empty():
                return False
            if pairs[stack.pop()] != char:
                return False
    
    return stack.is_empty()

def evaluate_postfix(expression):
    """Evaluate postfix expression"""
    stack = Stack()
    operators = {'+', '-', '*', '/'}
    
    for token in expression.split():
        if token not in operators:
            stack.push(float(token))
        else:
            b = stack.pop()
            a = stack.pop()
            if token == '+':
                stack.push(a + b)
            elif token == '-':
                stack.push(a - b)
            elif token == '*':
                stack.push(a * b)
            elif token == '/':
                stack.push(a / b)
    
    return stack.pop()

# Usage
print(is_balanced_parentheses("([{}])"))  # True
print(is_balanced_parentheses("([)]"))    # False
print(evaluate_postfix("3 4 + 2 *"))      # 14.0
```

### 4. Queues 🚶‍♂️🚶‍♀️🚶‍♂️

#### Characteristics:
- **FIFO**: First In, First Out
- **Enqueue/Dequeue**: O(1)
- **Front/Rear**: O(1)
- **Space**: O(n)

#### Visual Representation:
```
    Queue Operations:
    
    Enqueue(40)              Dequeue()
    ┌─────────────────┐      ┌─────────────────┐
    │ 10│20│30│40│   │ ───► │   │20│30│40│   │
    └─────────────────┘      └─────────────────┘
      ↑           ↑            ↑           ↑
     Front       Rear         Front       Rear
```

#### Implementation:

```python
from collections import deque

class Queue:
    def __init__(self):
        self.items = deque()
    
    def enqueue(self, item):
        """O(1) - Add item to rear"""
        self.items.append(item)
    
    def dequeue(self):
        """O(1) - Remove and return front item"""
        if self.is_empty():
            raise IndexError("Queue is empty")
        return self.items.popleft()
    
    def front(self):
        """O(1) - Return front item without removing"""
        if self.is_empty():
            raise IndexError("Queue is empty")
        return self.items[0]
    
    def rear(self):
        """O(1) - Return rear item without removing"""
        if self.is_empty():
            raise IndexError("Queue is empty")
        return self.items[-1]
    
    def is_empty(self):
        """O(1) - Check if queue is empty"""
        return len(self.items) == 0
    
    def size(self):
        """O(1) - Return number of items"""
        return len(self.items)
    
    def __str__(self):
        return str(list(self.items))

# Circular Queue Implementation
class CircularQueue:
    def __init__(self, capacity):
        self.capacity = capacity
        self.queue = [None] * capacity
        self.front = 0
        self.rear = -1
        self.size = 0
    
    def enqueue(self, item):
        """O(1) - Add item to rear"""
        if self.is_full():
            raise OverflowError("Queue is full")
        
        self.rear = (self.rear + 1) % self.capacity
        self.queue[self.rear] = item
        self.size += 1
    
    def dequeue(self):
        """O(1) - Remove and return front item"""
        if self.is_empty():
            raise IndexError("Queue is empty")
        
        item = self.queue[self.front]
        self.queue[self.front] = None
        self.front = (self.front + 1) % self.capacity
        self.size -= 1
        return item
    
    def is_empty(self):
        return self.size == 0
    
    def is_full(self):
        return self.size == self.capacity

# BFS using Queue
def bfs_traversal(graph, start):
    """Breadth-First Search traversal"""
    visited = set()
    queue = Queue()
    result = []
    
    queue.enqueue(start)
    visited.add(start)
    
    while not queue.is_empty():
        vertex = queue.dequeue()
        result.append(vertex)
        
        for neighbor in graph[vertex]:
            if neighbor not in visited:
                visited.add(neighbor)
                queue.enqueue(neighbor)
    
    return result

# Usage
graph = {
    'A': ['B', 'C'],
    'B': ['A', 'D', 'E'],
    'C': ['A', 'F'],
    'D': ['B'],
    'E': ['B', 'F'],
    'F': ['C', 'E']
}

print(bfs_traversal(graph, 'A'))  # ['A', 'B', 'C', 'D', 'E', 'F']
```

### 5. Trees 🌳

#### Binary Tree Characteristics:
- **Access/Search**: O(log n) average, O(n) worst
- **Insertion/Deletion**: O(log n) average, O(n) worst
- **Space**: O(n)

#### Visual Representation:
```
    Binary Tree:
           1
         /   \
        2     3
       / \   / \
      4   5 6   7

    Binary Search Tree:
           8
         /   \
        3     10
       / \      \
      1   6     14
         / \    /
        4   7  13

    Tree Traversals:
    Inorder (Left, Root, Right): 1, 3, 4, 6, 7, 8, 10, 13, 14
    Preorder (Root, Left, Right): 8, 3, 1, 6, 4, 7, 10, 14, 13
    Postorder (Left, Right, Root): 1, 4, 7, 6, 3, 13, 14, 10, 8
```

#### Implementation:

```python
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class BinarySearchTree:
    def __init__(self):
        self.root = None
    
    def insert(self, val):
        """O(log n) average - Insert value"""
        self.root = self._insert_recursive(self.root, val)
    
    def _insert_recursive(self, node, val):
        if not node:
            return TreeNode(val)
        
        if val < node.val:
            node.left = self._insert_recursive(node.left, val)
        elif val > node.val:
            node.right = self._insert_recursive(node.right, val)
        
        return node
    
    def search(self, val):
        """O(log n) average - Search for value"""
        return self._search_recursive(self.root, val)
    
    def _search_recursive(self, node, val):
        if not node or node.val == val:
            return node
        
        if val < node.val:
            return self._search_recursive(node.left, val)
        else:
            return self._search_recursive(node.right, val)
    
    def delete(self, val):
        """O(log n) average - Delete value"""
        self.root = self._delete_recursive(self.root, val)
    
    def _delete_recursive(self, node, val):
        if not node:
            return node
        
        if val < node.val:
            node.left = self._delete_recursive(node.left, val)
        elif val > node.val:
            node.right = self._delete_recursive(node.right, val)
        else:
            # Node to be deleted found
            if not node.left:
                return node.right
            elif not node.right:
                return node.left
            
            # Node has two children
            min_node = self._find_min(node.right)
            node.val = min_node.val
            node.right = self._delete_recursive(node.right, min_node.val)
        
        return node
    
    def _find_min(self, node):
        while node.left:
            node = node.left
        return node
    
    def inorder_traversal(self):
        """O(n) - Left, Root, Right"""
        result = []
        self._inorder_recursive(self.root, result)
        return result
    
    def _inorder_recursive(self, node, result):
        if node:
            self._inorder_recursive(node.left, result)
            result.append(node.val)
            self._inorder_recursive(node.right, result)
    
    def preorder_traversal(self):
        """O(n) - Root, Left, Right"""
        result = []
        self._preorder_recursive(self.root, result)
        return result
    
    def _preorder_recursive(self, node, result):
        if node:
            result.append(node.val)
            self._preorder_recursive(node.left, result)
            self._preorder_recursive(node.right, result)
    
    def postorder_traversal(self):
        """O(n) - Left, Right, Root"""
        result = []
        self._postorder_recursive(self.root, result)
        return result
    
    def _postorder_recursive(self, node, result):
        if node:
            self._postorder_recursive(node.left, result)
            self._postorder_recursive(node.right, result)
            result.append(node.val)
    
    def level_order_traversal(self):
        """O(n) - Level by level (BFS)"""
        if not self.root:
            return []
        
        result = []
        queue = [self.root]
        
        while queue:
            node = queue.pop(0)
            result.append(node.val)
            
            if node.left:
                queue.append(node.left)
            if node.right:
                queue.append(node.right)
        
        return result

# Usage
bst = BinarySearchTree()
values = [8, 3, 10, 1, 6, 14, 4, 7, 13]
for val in values:
    bst.insert(val)

print("Inorder:", bst.inorder_traversal())      # [1, 3, 4, 6, 7, 8, 10, 13, 14]
print("Preorder:", bst.preorder_traversal())    # [8, 3, 1, 6, 4, 7, 10, 14, 13]
print("Postorder:", bst.postorder_traversal())  # [1, 4, 7, 6, 3, 13, 14, 10, 8]
print("Level order:", bst.level_order_traversal()) # [8, 3, 10, 1, 6, 14, 4, 7, 13]
```

### 6. Hash Tables 🗂️

#### Characteristics:
- **Access/Search**: O(1) average, O(n) worst
- **Insertion/Deletion**: O(1) average, O(n) worst
- **Space**: O(n)

#### Visual Representation:
```
    Hash Table with Chaining:
    
    Hash Function: h(key) = key % 7
    
    Index  Bucket
    ┌───┐  ┌─────────────────────────────┐
    │ 0 │──│ NULL                        │
    ├───┤  ├─────────────────────────────┤
    │ 1 │──│ (15,val) → (22,val) → NULL  │
    ├───┤  ├─────────────────────────────┤
    │ 2 │──│ (9,val) → NULL              │
    ├───┤  ├─────────────────────────────┤
    │ 3 │──│ (10,val) → NULL             │
    ├───┤  ├─────────────────────────────┤
    │ 4 │──│ NULL                        │
    ├───┤  ├─────────────────────────────┤
    │ 5 │──│ (5,val) → (12,val) → NULL   │
    ├───┤  ├─────────────────────────────┤
    │ 6 │──│ (6,val) → NULL              │
    └───┘  └─────────────────────────────┘
```

#### Implementation:

```python
class HashNode:
    def __init__(self, key, value):
        self.key = key
        self.value = value
        self.next = None

class HashTable:
    def __init__(self, capacity=10):
        self.capacity = capacity
        self.size = 0
        self.buckets = [None] * capacity
    
    def _hash(self, key):
        """Simple hash function"""
        if isinstance(key, int):
            return key % self.capacity
        elif isinstance(key, str):
            hash_value = 0
            for char in key:
                hash_value = (hash_value * 31 + ord(char)) % self.capacity
            return hash_value
        else:
            return hash(key) % self.capacity
    
    def put(self, key, value):
        """O(1) average - Insert/Update key-value pair"""
        index = self._hash(key)
        
        if not self.buckets[index]:
            # No collision
            self.buckets[index] = HashNode(key, value)
            self.size += 1
        else:
            # Handle collision with chaining
            current = self.buckets[index]
            while current:
                if current.key == key:
                    # Update existing key
                    current.value = value
                    return
                if not current.next:
                    break
                current = current.next
            
            # Add new node at end of chain
            current.next = HashNode(key, value)
            self.size += 1
        
        # Resize if load factor > 0.75
        if self.size > self.capacity * 0.75:
            self._resize()
    
    def get(self, key):
        """O(1) average - Get value by key"""
        index = self._hash(key)
        current = self.buckets[index]
        
        while current:
            if current.key == key:
                return current.value
            current = current.next
        
        raise KeyError(f"Key '{key}' not found")
    
    def delete(self, key):
        """O(1) average - Delete key-value pair"""
        index = self._hash(key)
        current = self.buckets[index]
        
        if not current:
            raise KeyError(f"Key '{key}' not found")
        
        # If first node is the target
        if current.key == key:
            self.buckets[index] = current.next
            self.size -= 1
            return current.value
        
        # Search in the chain
        while current.next:
            if current.next.key == key:
                value = current.next.value
                current.next = current.next.next
                self.size -= 1
                return value
            current = current.next
        
        raise KeyError(f"Key '{key}' not found")
    
    def _resize(self):
        """O(n) - Resize hash table when load factor is high"""
        old_buckets = self.buckets
        self.capacity *= 2
        self.size = 0
        self.buckets = [None] * self.capacity
        
        # Rehash all existing elements
        for head in old_buckets:
            current = head
            while current:
                self.put(current.key, current.value)
                current = current.next
    
    def keys(self):
        """O(n) - Get all keys"""
        result = []
        for head in self.buckets:
            current = head
            while current:
                result.append(current.key)
                current = current.next
        return result
    
    def values(self):
        """O(n) - Get all values"""
        result = []
        for head in self.buckets:
            current = head
            while current:
                result.append(current.value)
                current = current.next
        return result
    
    def __len__(self):
        return self.size
    
    def __str__(self):
        items = []
        for head in self.buckets:
            current = head
            while current:
                items.append(f"{current.key}: {current.value}")
                current = current.next
        return "{" + ", ".join(items) + "}"

# Usage
ht = HashTable()
ht.put("name", "John")
ht.put("age", 30)
ht.put("city", "New York")
ht.put(42, "answer")

print(ht)  # {name: John, age: 30, city: New York, 42: answer}
print(ht.get("name"))  # John
print(ht.keys())       # ['name', 'age', 'city', 42]

ht.delete("age")
print(ht)  # {name: John, city: New York, 42: answer}
```

### 7. Graphs 🕸️

#### Characteristics:
- **Representation**: Adjacency List O(V+E), Adjacency Matrix O(V²)
- **BFS/DFS**: O(V+E)
- **Shortest Path**: O(V²) to O((V+E)logV) depending on algorithm

#### Visual Representation:
```
    Graph Representations:
    
    Graph:      A ─── B
               /│     │\
              / │     │ \
             C  │     │  D
              \ │     │ /
               \│     │/
                E ─── F

    Adjacency List:
    A: [B, C, E]
    B: [A, D, F]
    C: [A, E]
    D: [B, F]
    E: [A, C, F]
    F: [B, D, E]

    Adjacency Matrix:
       A B C D E F
    A [0 1 1 0 1 0]
    B [1 0 0 1 0 1]
    C [1 0 0 0 1 0]
    D [0 1 0 0 0 1]
    E [1 0 1 0 0 1]
    F [0 1 0 1 1 0]
```

#### Implementation:

```python
from collections import defaultdict, deque
import heapq

class Graph:
    def __init__(self, directed=False):
        self.graph = defaultdict(list)
        self.directed = directed
    
    def add_edge(self, u, v, weight=1):
        """Add edge between vertices u and v"""
        self.graph[u].append((v, weight))
        if not self.directed:
            self.graph[v].append((u, weight))
    
    def get_vertices(self):
        """Get all vertices"""
        vertices = set()
        for u in self.graph:
            vertices.add(u)
            for v, _ in self.graph[u]:
                vertices.add(v)
        return list(vertices)
    
    def dfs(self, start, visited=None):
        """O(V+E) - Depth-First Search"""
        if visited is None:
            visited = set()
        
        result = []
        stack = [start]
        
        while stack:
            vertex = stack.pop()
            if vertex not in visited:
                visited.add(vertex)
                result.append(vertex)
                
                # Add neighbors to stack (reverse order for consistent traversal)
                for neighbor, _ in reversed(self.graph[vertex]):
                    if neighbor not in visited:
                        stack.append(neighbor)
        
        return result
    
    def dfs_recursive(self, start, visited=None, result=None):
        """O(V+E) - Recursive DFS"""
        if visited is None:
            visited = set()
        if result is None:
            result = []
        
        visited.add(start)
        result.append(start)
        
        for neighbor, _ in self.graph[start]:
            if neighbor not in visited:
                self.dfs_recursive(neighbor, visited, result)
        
        return result
    
    def bfs(self, start):
        """O(V+E) - Breadth-First Search"""
        visited = set()
        queue = deque([start])
        result = []
        
        visited.add(start)
        
        while queue:
            vertex = queue.popleft()
            result.append(vertex)
            
            for neighbor, _ in self.graph[vertex]:
                if neighbor not in visited:
                    visited.add(neighbor)
                    queue.append(neighbor)
        
        return result
    
    def has_cycle(self):
        """Detect cycle in graph"""
        if self.directed:
            return self._has_cycle_directed()
        else:
            return self._has_cycle_undirected()
    
    def _has_cycle_undirected(self):
        """Cycle detection for undirected graph"""
        visited = set()
        
        for vertex in self.get_vertices():
            if vertex not in visited:
                if self._dfs_cycle_undirected(vertex, -1, visited):
                    return True
        return False
    
    def _dfs_cycle_undirected(self, vertex, parent, visited):
        visited.add(vertex)
        
        for neighbor, _ in self.graph[vertex]:
            if neighbor not in visited:
                if self._dfs_cycle_undirected(neighbor, vertex, visited):
                    return True
            elif neighbor != parent:
                return True
        
        return False
    
    def _has_cycle_directed(self):
        """Cycle detection for directed graph using DFS"""
        WHITE, GRAY, BLACK = 0, 1, 2
        color = defaultdict(int)
        
        def dfs_visit(vertex):
            color[vertex] = GRAY
            
            for neighbor, _ in self.graph[vertex]:
                if color[neighbor] == GRAY:  # Back edge found
                    return True
                if color[neighbor] == WHITE and dfs_visit(neighbor):
                    return True
            
            color[vertex] = BLACK
            return False
        
        for vertex in self.get_vertices():
            if color[vertex] == WHITE:
                if dfs_visit(vertex):
                    return True
        
        return False
    
    def dijkstra(self, start):
        """O((V+E)logV) - Shortest path from start to all vertices"""
        distances = defaultdict(lambda: float('inf'))
        distances[start] = 0
        pq = [(0, start)]
        visited = set()
        
        while pq:
            current_dist, current = heapq.heappop(pq)
            
            if current in visited:
                continue
            
            visited.add(current)
            
            for neighbor, weight in self.graph[current]:
                distance = current_dist + weight
                
                if distance < distances[neighbor]:
                    distances[neighbor] = distance
                    heapq.heappush(pq, (distance, neighbor))
        
        return dict(distances)
    
    def topological_sort(self):
        """O(V+E) - Topological sort for DAG"""
        if not self.directed:
            raise ValueError("Topological sort only works for directed graphs")
        
        visited = set()
        stack = []
        
        def dfs_visit(vertex):
            visited.add(vertex)
            for neighbor, _ in self.graph[vertex]:
                if neighbor not in visited:
                    dfs_visit(neighbor)
            stack.append(vertex)
        
        for vertex in self.get_vertices():
            if vertex not in visited:
                dfs_visit(vertex)
        
        return stack[::-1]  # Reverse to get topological order

# Usage Examples
print("=== Undirected Graph ===")
g = Graph(directed=False)
g.add_edge('A', 'B')
g.add_edge('A', 'C')
g.add_edge('B', 'D')
g.add_edge('C', 'D')
g.add_edge('D', 'E')

print("DFS from A:", g.dfs('A'))
print("BFS from A:", g.bfs('A'))
print("Has cycle:", g.has_cycle())

print("\n=== Directed Graph ===")
dg = Graph(directed=True)
dg.add_edge('A', 'B')
dg.add_edge('A', 'C')
dg.add_edge('B', 'D')
dg.add_edge('C', 'D')
dg.add_edge('D', 'E')

print("DFS from A:", dg.dfs('A'))
print("Topological sort:", dg.topological_sort())

print("\n=== Weighted Graph (Dijkstra) ===")
wg = Graph(directed=True)
wg.add_edge('A', 'B', 4)
wg.add_edge('A', 'C', 2)
wg.add_edge('B', 'D', 3)
wg.add_edge('C', 'D', 1)
wg.add_edge('C', 'E', 5)
wg.add_edge('D', 'E', 1)

print("Shortest paths from A:", wg.dijkstra('A'))
```

---

## Essential Algorithms

### 1. Sorting Algorithms 📊

#### Comparison of Sorting Algorithms:

| Algorithm | Best Case | Average Case | Worst Case | Space | Stable |
|-----------|-----------|--------------|------------|-------|--------|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | Yes |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | No |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Yes |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | No |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) | No |

#### Implementation:

```python
def bubble_sort(arr):
    """O(n²) - Simple but inefficient"""
    n = len(arr)
    for i in range(n):
        swapped = False
        for j in range(0, n - i - 1):
            if arr[j] > arr[j + 1]:
                arr[j], arr[j + 1] = arr[j + 1], arr[j]
                swapped = True
        if not swapped:  # Optimization: early termination
            break
    return arr

def selection_sort(arr):
    """O(n²) - Finds minimum and places it at beginning"""
    n = len(arr)
    for i in range(n):
        min_idx = i
        for j in range(i + 1, n):
            if arr[j] < arr[min_idx]:
                min_idx = j
        arr[i], arr[min_idx] = arr[min_idx], arr[i]
    return arr

def insertion_sort(arr):
    """O(n²) - Builds sorted array one element at a time"""
    for i in range(1, len(arr)):
        key = arr[i]
        j = i - 1
        while j >= 0 and arr[j] > key:
            arr[j + 1] = arr[j]
            j -= 1
        arr[j + 1] = key
    return arr

def merge_sort(arr):
    """O(n log n) - Divide and conquer approach"""
    if len(arr) <= 1:
        return arr
    
    mid = len(arr) // 2
    left = merge_sort(arr[:mid])
    right = merge_sort(arr[mid:])
    
    return merge(left, right)

def merge(left, right):
    """Merge two sorted arrays"""
    result = []
    i = j = 0
    
    while i < len(left) and j < len(right):
        if left[i] <= right[j]:
            result.append(left[i])
            i += 1
        else:
            result.append(right[j])
            j += 1
    
    result.extend(left[i:])
    result.extend(right[j:])
    return result

def quick_sort(arr):
    """O(n log n) average - Divide and conquer with pivot"""
    if len(arr) <= 1:
        return arr
    
    pivot = arr[len(arr) // 2]
    left = [x for x in arr if x < pivot]
    middle = [x for x in arr if x == pivot]
    right = [x for x in arr if x > pivot]
    
    return quick_sort(left) + middle + quick_sort(right)

def heap_sort(arr):
    """O(n log n) - Uses heap data structure"""
    def heapify(arr, n, i):
        largest = i
        left = 2 * i + 1
        right = 2 * i + 2
        
        if left < n and arr[left] > arr[largest]:
            largest = left
        
        if right < n and arr[right] > arr[largest]:
            largest = right
        
        if largest != i:
            arr[i], arr[largest] = arr[largest], arr[i]
            heapify(arr, n, largest)
    
    n = len(arr)
    
    # Build max heap
    for i in range(n // 2 - 1, -1, -1):
        heapify(arr, n, i)
    
    # Extract elements from heap one by one
    for i in range(n - 1, 0, -1):
        arr[0], arr[i] = arr[i], arr[0]
        heapify(arr, i, 0)
    
    return arr

# Testing sorting algorithms
import random
import time

def test_sorting_algorithm(sort_func, arr):
    """Test and time a sorting algorithm"""
    arr_copy = arr.copy()
    start_time = time.time()
    sorted_arr = sort_func(arr_copy)
    end_time = time.time()
    return sorted_arr, end_time - start_time

# Generate test data
test_data = [random.randint(1, 1000) for _ in range(100)]

algorithms = [
    ("Bubble Sort", bubble_sort),
    ("Selection Sort", selection_sort),
    ("Insertion Sort", insertion_sort),
    ("Merge Sort", merge_sort),
    ("Quick Sort", quick_sort),
    ("Heap Sort", heap_sort)
]

print("Sorting Algorithm Performance:")
print("-" * 40)
for name, func in algorithms:
    sorted_arr, time_taken = test_sorting_algorithm(func, test_data)
    print(f"{name:15}: {time_taken:.6f} seconds")
```

### 2. Searching Algorithms 🔍

```python
def linear_search(arr, target):
    """O(n) - Sequential search"""
    for i, element in enumerate(arr):
        if element == target:
            return i
    return -1

def binary_search(arr, target):
    """O(log n) - Requires sorted array"""
    left, right = 0, len(arr) - 1
    
    while left <= right:
        mid = (left + right) // 2
        if arr[mid] == target:
            return mid
        elif arr[mid] < target:
            left = mid + 1
        else:
            right = mid - 1
    
    return -1

def binary_search_recursive(arr, target, left=0, right=None):
    """O(log n) - Recursive implementation"""
    if right is None:
        right = len(arr) - 1
    
    if left > right:
        return -1
    
    mid = (left + right) // 2
    if arr[mid] == target:
        return mid
    elif arr[mid] < target:
        return binary_search_recursive(arr, target, mid + 1, right)
    else:
        return binary_search_recursive(arr, target, left, mid - 1)

def interpolation_search(arr, target):
    """O(log log n) for uniformly distributed data"""
    left, right = 0, len(arr) - 1
    
    while left <= right and target >= arr[left] and target <= arr[right]:
        if left == right:
            if arr[left] == target:
                return left
            return -1
        
        # Interpolation formula
        pos = left + ((target - arr[left]) * (right - left)) // (arr[right] - arr[left])
        
        if arr[pos] == target:
            return pos
        elif arr[pos] < target:
            left = pos + 1
        else:
            right = pos - 1
    
    return -1

def exponential_search(arr, target):
    """O(log n) - For unbounded/infinite arrays"""
    if arr[0] == target:
        return 0
    
    # Find range for binary search
    i = 1
    while i < len(arr) and arr[i] <= target:
        i *= 2
    
    # Binary search in found range
    return binary_search_range(arr, target, i // 2, min(i, len(arr) - 1))

def binary_search_range(arr, target, left, right):
    """Binary search in a specific range"""
    while left <= right:
        mid = (left + right) // 2
        if arr[mid] == target:
            return mid
        elif arr[mid] < target:
            left = mid + 1
        else:
            right = mid - 1
    return -1

# Usage examples
sorted_array = [1, 3, 5, 7, 9, 11, 13, 15, 17, 19]
target = 7

print(f"Linear Search: {linear_search(sorted_array, target)}")
print(f"Binary Search: {binary_search(sorted_array, target)}")
print(f"Binary Search (Recursive): {binary_search_recursive(sorted_array, target)}")
print(f"Interpolation Search: {interpolation_search(sorted_array, target)}")
print(f"Exponential Search: {exponential_search(sorted_array, target)}")
```

---

## Algorithm Design Techniques

### 1. Divide and Conquer 🔪

**Principle**: Break problem into smaller subproblems, solve recursively, combine results.

```python
def merge_sort_detailed(arr):
    """Divide and Conquer example"""
    print(f"Dividing: {arr}")
    
    # Base case
    if len(arr) <= 1:
        return arr
    
    # Divide
    mid = len(arr) // 2
    left = merge_sort_detailed(arr[:mid])
    right = merge_sort_detailed(arr[mid:])
    
    # Conquer (merge)
    result = merge_detailed(left, right)
    print(f"Merged: {result}")
    return result

def merge_detailed(left, right):
    """Combine step"""
    result = []
    i = j = 0
    
    while i < len(left) and j < len(right):
        if left[i] <= right[j]:
            result.append(left[i])
            i += 1
        else:
            result.append(right[j])
            j += 1
    
    result.extend(left[i:])
    result.extend(right[j:])
    return result

def closest_pair_points(points):
    """Find closest pair of points using divide and conquer"""
    def distance(p1, p2):
        return ((p1[0] - p2[0])**2 + (p1[1] - p2[1])**2)**0.5
    
    def closest_pair_rec(px, py):
        n = len(px)
        
        # Base case for small arrays
        if n <= 3:
            min_dist = float('inf')
            for i in range(n):
                for j in range(i + 1, n):
                    min_dist = min(min_dist, distance(px[i], px[j]))
            return min_dist
        
        # Divide
        mid = n // 2
        midpoint = px[mid]
        
        pyl = [point for point in py if point[0] <= midpoint[0]]
        pyr = [point for point in py if point[0] > midpoint[0]]
        
        # Conquer
        dl = closest_pair_rec(px[:mid], pyl)
        dr = closest_pair_rec(px[mid:], pyr)
        
        # Find minimum of the two halves
        d = min(dl, dr)
        
        # Check points near the dividing line
        strip = [point for point in py if abs(point[0] - midpoint[0]) < d]
        
        for i in range(len(strip)):
            j = i + 1
            while j < len(strip) and (strip[j][1] - strip[i][1]) < d:
                d = min(d, distance(strip[i], strip[j]))
                j += 1
        
        return d
    
    # Sort points by x and y coordinates
    px = sorted(points, key=lambda p: p[0])
    py = sorted(points, key=lambda p: p[1])
    
    return closest_pair_rec(px, py)

# Example usage
points = [(2, 3), (12, 30), (40, 50), (5, 1), (12, 10), (3, 4)]
print(f"Closest pair distance: {closest_pair_points(points)}")
```

### 2. Dynamic Programming 💎

**Principle**: Break problem into overlapping subproblems, store results to avoid recomputation.

```python
def fibonacci_dp(n, memo={}):
    """Fibonacci with memoization"""
    if n in memo:
        return memo[n]
    
    if n <= 1:
        return n
    
    memo[n] = fibonacci_dp(n-1, memo) + fibonacci_dp(n-2, memo)
    return memo[n]

def fibonacci_tabulation(n):
    """Fibonacci with tabulation (bottom-up)"""
    if n <= 1:
        return n
    
    dp = [0] * (n + 1)
    dp[1] = 1
    
    for i in range(2, n + 1):
        dp[i] = dp[i-1] + dp[i-2]
    
    return dp[n]

def longest_common_subsequence(text1, text2):
    """LCS using dynamic programming"""
    m, n = len(text1), len(text2)
    dp = [[0] * (n + 1) for _ in range(m + 1)]
    
    for i in range(1, m + 1):
        for j in range(1, n + 1):
            if text1[i-1] == text2[j-1]:
                dp[i][j] = dp[i-1][j-1] + 1
            else:
                dp[i][j] = max(dp[i-1][j], dp[i][j-1])
    
    return dp[m][n]

def knapsack_01(weights, values, capacity):
    """0/1 Knapsack problem"""
    n = len(weights)
    dp = [[0] * (capacity + 1) for _ in range(n + 1)]
    
    for i in range(1, n + 1):
        for w in range(1, capacity + 1):
            if weights[i-1] <= w:
                dp[i][w] = max(
                    values[i-1] + dp[i-1][w - weights[i-1]],  # Include item
                    dp[i-1][w]  # Exclude item
                )
            else:
                dp[i][w] = dp[i-1][w]
    
    return dp[n][capacity]

def coin_change(coins, amount):
    """Minimum coins needed to make amount"""
    dp = [float('inf')] * (amount + 1)
    dp[0] = 0
    
    for coin in coins:
        for i in range(coin, amount + 1):
            dp[i] = min(dp[i], dp[i - coin] + 1)
    
    return dp[amount] if dp[amount] != float('inf') else -1

# Examples
print(f"Fibonacci(10): {fibonacci_dp(10)}")
print(f"LCS('ABCDGH', 'AEDFHR'): {longest_common_subsequence('ABCDGH', 'AEDFHR')}")
print(f"Knapsack: {knapsack_01([10, 20, 30], [60, 100, 120], 50)}")
print(f"Coin change for 11 with [1,2,5]: {coin_change([1, 2, 5], 11)}")
```

### 3. Greedy Algorithms 🤑

**Principle**: Make locally optimal choice at each step.

```python
def activity_selection(start, finish):
    """Select maximum number of non-overlapping activities"""
    n = len(start)
    activities = list(zip(start, finish, range(n)))
    activities.sort(key=lambda x: x[1])  # Sort by finish time
    
    selected = [activities[0]]
    last_finish = activities[0][1]
    
    for i in range(1, n):
        if activities[i][0] >= last_finish:
            selected.append(activities[i])
            last_finish = activities[i][1]
    
    return [activity[2] for activity in selected]

def fractional_knapsack(weights, values, capacity):
    """Fractional knapsack using greedy approach"""
    n = len(weights)
    items = [(values[i]/weights[i], weights[i], values[i], i) for i in range(n)]
    items.sort(reverse=True)  # Sort by value/weight ratio
    
    total_value = 0
    result = [0] * n
    
    for ratio, weight, value, index in items:
        if capacity >= weight:
            # Take whole item
            capacity -= weight
            total_value += value
            result[index] = 1
        else:
            # Take fraction of item
            fraction = capacity / weight
            total_value += value * fraction
            result[index] = fraction
            break
    
    return total_value, result

def huffman_coding(freq):
    """Huffman coding for data compression"""
    import heapq
    
    class Node:
        def __init__(self, char, freq):
            self.char = char
            self.freq = freq
            self.left = None
            self.right = None
        
        def __lt__(self, other):
            return self.freq < other.freq
    
    # Create leaf nodes and add to priority queue
    heap = [Node(char, freq) for char, freq in freq.items()]
    heapq.heapify(heap)
    
    # Build Huffman tree
    while len(heap) > 1:
        left = heapq.heappop(heap)
        right = heapq.heappop(heap)
        
        merged = Node(None, left.freq + right.freq)
        merged.left = left
        merged.right = right
        
        heapq.heappush(heap, merged)
    
    # Generate codes
    codes = {}
    
    def generate_codes(node, code=""):
        if node:
            if node.char:  # Leaf node
                codes[node.char] = code or "0"
            else:
                generate_codes(node.left, code + "0")
                generate_codes(node.right, code + "1")
    
    generate_codes(heap[0])
    return codes

# Examples
start_times = [1, 3, 0, 5, 8, 5]
finish_times = [2, 4, 6, 7, 9, 9]
print(f"Selected activities: {activity_selection(start_times, finish_times)}")

weights = [10, 40, 20, 30]
values = [60, 40, 100, 120]
capacity = 50
value, fractions = fractional_knapsack(weights, values, capacity)
print(f"Fractional knapsack value: {value}")

freq = {'a': 5, 'b': 9, 'c': 12, 'd': 13, 'e': 16, 'f': 45}
codes = huffman_coding(freq)
print(f"Huffman codes: {codes}")
```

---

## Practice Problems

### Easy Level:

1. **Two Sum**: Find two numbers that add up to target
2. **Valid Parentheses**: Check if parentheses are balanced
3. **Merge Two Sorted Lists**: Combine two sorted linked lists
4. **Maximum Subarray**: Find contiguous subarray with largest sum
5. **Binary Tree Inorder Traversal**: Traverse tree inorder

### Medium Level:

1. **Longest Substring Without Repeating Characters**
2. **Add Two Numbers** (linked list representation)
3. **3Sum**: Find all unique triplets that sum to zero
4. **Group Anagrams**: Group strings that are anagrams
5. **Binary Tree Level Order Traversal**

### Hard Level:

1. **Median of Two Sorted Arrays**
2. **Merge k Sorted Lists**
3. **Trapping Rain Water**
4. **Longest Valid Parentheses**
5. **Serialize and Deserialize Binary Tree**

---

## Interview Tips

### 1. Problem-Solving Approach:

```
1. UNDERSTAND the problem
   - Read carefully
   - Ask clarifying questions
   - Identify constraints

2. PLAN your approach
   - Think of brute force first
   - Optimize step by step
   - Consider edge cases

3. CODE the solution
   - Start with pseudocode
   - Write clean, readable code
   - Test with examples

4. OPTIMIZE and TEST
   - Analyze time/space complexity
   - Consider alternative approaches
   - Test edge cases
```

### 2. Time Complexity Analysis:

- **Always analyze** both time and space complexity
- **Use Big O notation** correctly
- **Consider best, average, and worst cases**
- **Explain your reasoning** clearly

### 3. Common Patterns:

- **Two Pointers**: For array problems
- **Sliding Window**: For substring/subarray problems
- **Fast & Slow Pointers**: For cycle detection
- **Merge Intervals**: For overlapping ranges
- **Topological Sort**: For dependency problems
- **Tree DFS**: For tree path problems
- **Tree BFS**: For level-order problems
- **Dynamic Programming**: For optimization problems

### 4. Implementation Tips:

- **Handle edge cases** (empty input, single element, etc.)
- **Use meaningful variable names**
- **Add comments** for complex logic
- **Test your code** with examples
- **Consider integer overflow** for large numbers

---

## Summary

Data Structures and Algorithms form the foundation of efficient software development:

**Key Data Structures:**
- **Arrays**: Fast access, slow insertion/deletion
- **Linked Lists**: Dynamic size, sequential access
- **Stacks**: LIFO operations, function calls, parsing
- **Queues**: FIFO operations, BFS, scheduling
- **Trees**: Hierarchical data, searching, sorting
- **Hash Tables**: Fast lookup, caching, indexing
- **Graphs**: Relationships, networks, paths

**Essential Algorithms:**
- **Sorting**: Organize data efficiently
- **Searching**: Find elements quickly
- **Graph Traversal**: Explore connected data
- **Dynamic Programming**: Optimize overlapping subproblems
- **Greedy**: Make locally optimal choices

**Complexity Analysis:**
- Understand Big O notation
- Analyze both time and space complexity
- Consider trade-offs between different approaches

These concepts are crucial for technical interviews and building efficient systems in software engineering roles.