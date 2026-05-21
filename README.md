# SEG 2106 — Software Engineering Concepts

Compiler-front-end exercises and state machine design in Java, C, and Lex/Flex.

## Projects

### Assignment 3 — Recursive Descent Parser (Java)
Predictive LL(1) parser that validates tokenized input against a context-free grammar with productions for programs, statements, procedure calls, and arithmetic expressions. Reports SUCCESS or ERROR.

### Lab 2 — Traffic Light Simulator (Java)
Timer-driven traffic light FSM with 8 states (N/S and W/E phases including left-turn arrows). Uses an event-handler pattern with scheduled timer callbacks for state transitions. Supports configurable traffic conditions.

### Lab 4 — Lexical Analyzers (Lex/Flex)
- **Part A:** Scanners for counting lines, tokenizing variables/operators/separators, and a full token-returning scanner with `tokens.h` header
- **Part B:** Pattern-matching scanners including a regex-based email address validator

## Tech Stack
- **Languages:** Java, C, Lex/Flex
- **Concepts:** LL(1) parsing, context-free grammars, finite state machines, lexical analysis, regular expressions, event-driven design

## Structure
```
Assignment3-Parser/            — Recursive descent parser + test inputs
Lab2-TrafficLightSimulator/    — Traffic light state machine (Java)
Lab4-LexicalAnalyzer/
├── PartA/                     — Token scanners (.lex files)
└── PartB/                     — Pattern matchers (string/email validation)
```
