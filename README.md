# Check Assumptions

Comments: Each `//` comment counts as a "comment". Every `/*...*/` or `/** ...*/` also counts as a "comment" no matter how many lines. Comments written inside strings don't count.

Comment Lines: Each line that has a `//`, `/*...*/`, or `/**...*/` comment counts once. Multi-line block comments count every line from start to end. Multiple comments on the same line still only count as 1 line.

Loops: Each for, foreach, while, or do-while statement counts as a "Loop". Nested loops count separately. Loops written inside comments, strings, etc don't count.

The AntiHungarian check flags field names starting with m followed by an uppercase letter or digit, such as mInteger

Expressions: Each Checkstyle `EXPR` node counts as one expression. Multiple operators inside one expression still count as part of that single expression.

Operators (AI-assisted Java definition): Arithmetic, relational, logical, bitwise, and assignment symbols, casts, control and primitive type keywords (like `if`, `for`, `return`, `int`), commas, semicolons, and closing brackets `)`, `}`, `]` (one per bracket pair).

Operands (AI-assisted Java definition): Identifiers (`IDENT`, including variable, method, class, and type names), number/char/string literals, and `true`, `false`, `null`, `this`, `super`.

Halstead Length: Total number of operators + total number of operands (`N = N1 + N2`).

Halstead Vocabulary: Number of unique operator and operand token texts (`n = n1 + n2`).

Halstead Volume: `N * log2(n)` (returns `0.0` if vocabulary is `0`).