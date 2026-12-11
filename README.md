<p align="center">
  <img src="https://img.shields.io/badge/Solutions-576%20%7C%20572%20Java%20%2B%204%20SQL-4B8BBE?style=for-the-badge&logo=leetcode&logoColor=FFA116"/>
  <img src="https://img.shields.io/badge/Language-Java%2017-E76F00?style=for-the-badge&logo=java&logoColor=white"/>
  <img src="https://img.shields.io/badge/Easy-198-44B77B?style=for-the-badge"/>
  <img src="https://img.shields.io/badge/Medium-328-FCB833?style=for-the-badge"/>
  <img src="https://img.shields.io/badge/Hard-50-EB5C5C?style=for-the-badge"/>
</p>

<h1 align="center">Java DSA Solutions</h1>

<p align="center">
  <b>Pattern-first, interview-ready DSA solutions.</b><br/>
  Not a scatter of answers — a <i>playbook</i>: every file maps to a pattern you can recognize and reproduce on a whiteboard.
</p>

<p align="center">
  <a href="https://linkedin.com/in/trinadhgorrela"><img src="https://img.shields.io/badge/-LinkedIn-0A66C2?style=flat-square&logo=linkedin&logoColor=white"/></a>
  <a href="https://github.com/TrinadhGorrela"><img src="https://img.shields.io/badge/-GitHub-181717?style=flat-square&logo=github&logoColor=white"/></a>
  <a href="https://leetcode.com/u/Trinadh462/"><img src="https://img.shields.io/badge/-LeetCode-FFA116?style=flat-square&logo=leetcode&logoColor=black"/></a>
</p>

---

Most DSA and competitive programming repos are flat folders of files named after problem numbers. This one is different — it's organized by **algorithmic pattern**, because that's how problems are actually *solved* in an interview: you're never told "this is a DP problem." You have to recognize it.

If you're grinding for **SDE interviews at product-based companies**, this is a study guide, not just an answer key.

## Table of Contents

- [Why pattern-based?](#why-pattern-based)
- [Quick stats](#quick-stats)
- [Progress by pattern](#progress-by-pattern)
- [Conventions used throughout](#conventions-used-throughout)
- [Repository structure](#repository-structure)
- [Tech stack](#tech-stack)
- [Updates](#updates)
- [Author](#author)

## Why pattern-based?

Interviews don't hand you a topic tag. A *"sliding window"* problem, a *"two pointers"* problem, and a *"binary search"* problem can all look superficially alike. The ability that gets you hired is the ability to **map a fresh, weird problem onto a known pattern**.

Each subdirectory here is a studied pattern:

- **All** solutions in a folder share the same recognition heuristic — read any two and the pattern clicks.
- **Difficulty is a by-product**, not the organizing idea. You build up from recognizing a pattern to mastering it.
- **Edge cases are called out explicitly** (empty input, single element, boundaries) — the exact things that decide pass/fail on the judge and in review.

I built this the way you actually study: practice first, notice the recurring shapes, then file each solution under the shape it belongs to.

## Quick stats

| Metric | Value |
| ------ | ----- |
| **Total solutions** | **576** (572 Java + 4 SQL) |
| Difficulty | 🟢 198 Easy · 🟡 328 Medium · 🔴 50 Hard |
| Patterns covered | **29** |
| Language | Java 17 — standard library only, zero external deps |
| Structure | Organized by **algorithmic pattern**, self-contained files |

## Progress by pattern

| Pattern | Solved | Easy | Medium | Hard |
| ------- | ------ | :---: | :----: | :---: |
| Dynamic Programming | 77 | 4 | 60 | 13 |
| Math | 52 | 37 | 15 | 0 |
| Array | 48 | 33 | 15 | 0 |
| Greedy | 45 | 7 | 32 | 6 |
| Tree | 32 | 13 | 17 | 2 |
| Hash Table | 31 | 20 | 10 | 1 |
| Two Pointers | 30 | 14 | 14 | 2 |
| Binary Search | 29 | 8 | 18 | 3 |
| Linked List | 29 | 8 | 20 | 1 |
| Prefix Sum | 24 | 10 | 14 | 0 |
| Sliding Window | 23 | 5 | 16 | 2 |
| Matrix | 21 | 4 | 16 | 1 |
| Graph | 20 | 3 | 15 | 2 |
| String | 20 | 17 | 3 | 0 |
| Backtracking | 19 | 0 | 15 | 4 |
| Stack | 19 | 4 | 12 | 3 |
| Bit Manipulation | 11 | 6 | 5 | 0 |
| Heap | 11 | 1 | 8 | 2 |
| Monotonic Stack | 8 | 0 | 7 | 1 |
| Union Find | 5 | 0 | 4 | 1 |
| Segment Tree | 4 | 1 | 0 | 3 |
| Intervals | 3 | 0 | 3 | 0 |
| Topological Sort | 3 | 0 | 2 | 1 |
| Divide and Conquer | 2 | 0 | 1 | 1 |
| Game Theory | 2 | 0 | 2 | 0 |
| Binary Indexed Tree | 1 | 0 | 0 | 1 |
| Combinatorics | 1 | 0 | 1 | 0 |
| Design | 1 | 0 | 1 | 0 |
| Queue | 1 | 0 | 1 | 0 |
| **Total (Java)** | **572** | **195** | **327** | **50** |
| Database (SQL) | 4 | 3 | 1 | 0 |
| **Grand total** | **576** | **198** | **328** | **50** |

## Conventions used throughout

- **Iterative over recursive** wherever a clean iterative version exists (stacks/queues instead of recursion for traversal-heavy problems).
- **Bottom-up tabulation** for DP, not top-down memoization — unless the recursive structure is significantly clearer.
- Every file documents its **source platform, difficulty, tags, time complexity, and space complexity** in a header comment.
- **Edge cases** (empty input, single element, boundary values) are handled explicitly, not assumed away.
- Solutions are **self-contained** and named after the problem — no cross-file imports to hunt down.
- We include **Standard Algorithms** like sorting.

## Repository structure

```
java-dsa-solutions/
├── Array/               ── 48
├── Backtracking/        ── 19
├── Binary Indexed Tree/ ── 1
├── Binary Search/       ── 29
├── Bit Manipulation/    ── 11
├── Combinatorics/       ── 1
├── Database/            ── 4 (SQL)
├── Design/              ── 1
├── Divide and Conquer/  ── 2
├── Dynamic Programming/ ── 77
├── Game Theory/         ── 2
├── Graph/               ── 20
├── Greedy/              ── 45
├── Hash Table/          ── 31
├── Heap/                ── 11
├── Intervals/           ── 3
├── Linked List/         ── 29
├── Math/                ── 52
├── Matrix/              ── 21
├── Monotonic Stack/     ── 8
├── Prefix Sum/          ── 24
├── Queue/               ── 1
├── Segment Tree/        ── 4
├── Sliding Window/      ── 23
├── Stack/               ── 19
├── String/              ── 20
├── Topological Sort/    ── 3
├── Tree/                ── 32
├── Two Pointers/        ── 30
└── Union Find/          ── 5
```

## Tech stack

- **Java 17**
- **No external libraries** — pure `java.util` (`ArrayList`, `HashMap`, `ArrayDeque`, `PriorityQueue`, etc.)
- SQL solutions use plain, portable query syntax

## Updates

> **This repository is updated daily** — new solutions are added as problems are solved, keeping the collection consistently fresh and growing.

## Author

<p align="left">
  <b>Siva Satya Trinadh Gorrela</b><br/>
  Self-taught developer crossing from an ECE background into full-stack & backend engineering.<br/>
  <a href="https://linkedin.com/in/trinadhgorrela">LinkedIn</a> · <a href="https://github.com/TrinadhGorrela">GitHub</a>
</p>

