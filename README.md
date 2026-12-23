<p align="center">
  <img src="https://img.shields.io/badge/Solutions-593%20%7C%20589%20Java%20%2B%204%20SQL-4B8BBE?style=for-the-badge&logo=leetcode&logoColor=FFA116"/>
  <img src="https://img.shields.io/badge/Language-Java%2017-E76F00?style=for-the-badge&logo=java&logoColor=white"/>
  <img src="https://img.shields.io/badge/Easy-203-44B77B?style=for-the-badge"/>
  <img src="https://img.shields.io/badge/Medium-339-FCB833?style=for-the-badge"/>
  <img src="https://img.shields.io/badge/Hard-51-EB5C5C?style=for-the-badge"/>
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
| **Total solutions** | **593** (589 Java + 4 SQL) |
| Difficulty | 🟢 203 Easy · 🟡 339 Medium · 🔴 51 Hard |
| Patterns covered | **28** |
| Language | Java 17 — standard library only, zero external deps |
| Structure | Organized by **algorithmic pattern**, self-contained files |

## Progress by pattern

| Pattern | Solved | Easy | Medium | Hard |
| ------- | ------ | :---: | :----: | :---: |
| Dynamic Programming | 74 | 4 | 58 | 12 |
| Math | 55 | 39 | 15 | 1 |
| Greedy | 47 | 8 | 34 | 5 |
| Array | 43 | 30 | 13 | 0 |
| Tree | 35 | 14 | 19 | 2 |
| Hash Table | 34 | 22 | 11 | 1 |
| Two Pointers | 33 | 16 | 14 | 3 |
| Binary Search | 29 | 7 | 18 | 4 |
| Linked List | 29 | 8 | 20 | 1 |
| Graph | 28 | 4 | 22 | 2 |
| Matrix | 25 | 5 | 19 | 1 |
| Prefix Sum | 23 | 10 | 13 | 0 |
| Sliding Window | 22 | 3 | 17 | 2 |
| Backtracking | 21 | 1 | 16 | 4 |
| String | 21 | 18 | 3 | 0 |
| Stack | 19 | 4 | 12 | 3 |
| Heap | 13 | 1 | 9 | 3 |
| Bit Manipulation | 10 | 4 | 6 | 0 |
| Monotonic Stack | 10 | 1 | 7 | 2 |
| Intervals | 5 | 0 | 5 | 0 |
| Design | 3 | 1 | 2 | 0 |
| Game Theory | 2 | 0 | 2 | 0 |
| Segment Tree | 2 | 0 | 0 | 2 |
| Topological Sort | 2 | 0 | 1 | 1 |
| Binary Indexed Tree | 1 | 0 | 0 | 1 |
| Combinatorics | 1 | 0 | 1 | 0 |
| Divide and Conquer | 1 | 0 | 1 | 0 |
| Union Find | 1 | 0 | 0 | 1 |
| **Total (Java)** | **589** | **200** | **338** | **51** |
| Database (SQL) | 4 | 3 | 1 | 0 |
| **Grand total** | **593** | **203** | **339** | **51** |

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
├── Array/               ── 43
├── Backtracking/        ── 21
├── Binary Indexed Tree/ ── 1
├── Binary Search/       ── 29
├── Bit Manipulation/    ── 10
├── Combinatorics/       ── 1
├── Database/            ── 4 (SQL)
├── Design/              ── 3
├── Divide and Conquer/  ── 1
├── Dynamic Programming/ ── 74
├── Game Theory/         ── 2
├── Graph/               ── 28
├── Greedy/              ── 47
├── Hash Table/          ── 34
├── Heap/                ── 13
├── Intervals/           ── 5
├── Linked List/         ── 29
├── Math/                ── 55
├── Matrix/              ── 25
├── Monotonic Stack/     ── 10
├── Prefix Sum/          ── 23
├── Segment Tree/        ── 2
├── Sliding Window/      ── 22
├── Stack/               ── 19
├── String/              ── 21
├── Topological Sort/    ── 2
├── Tree/                ── 35
├── Two Pointers/        ── 33
└── Union Find/          ── 1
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

