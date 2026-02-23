# String Parsing / Implementation Problems

## Core Patterns

### 1. Sequential Parsing (atoi, version numbers)
```
Step 1: Skip whitespace
Step 2: Handle sign
Step 3: Parse digits
Step 4: Handle overflow: check BEFORE multiply/add
```
Overflow check: `if (result > (MAX_VALUE - digit) / 10)` catches both multiply and add overflow.

### 2. Stack-Based Expression Evaluation
**Calculator I (+ - parentheses):**
- Stack stores cumulative sign.
- '(' pushes current sign, ')' pops.

**Calculator II (+ - * /):**
- Track previous operator.
- +/- → push operand to stack.
- */ → pop, compute, push result.
- Sum stack at end.

### 3. Greedy Value Table (Roman Numerals)
- Integer → Roman: greedily subtract largest value, append symbol.
- Roman → Integer: scan right-to-left, subtract if current < previous.

### 4. Digit-by-Digit Arithmetic
- Multiply Strings: result[i+j] and result[i+j+1] accumulate products.
- Add Strings: right-to-left with carry propagation.

### 5. Backtracking for Expression Generation
- Expression Add Operators: try all splits and operators.
- Track `prevOperand` for multiplication precedence.

## Common Mistakes
- Integer overflow (use long or check before operation)
- Leading zeros (skip in backtracking)
- Edge cases: empty string, single character, all spaces
- Not handling negative numbers in parsing
