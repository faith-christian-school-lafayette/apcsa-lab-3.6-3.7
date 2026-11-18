# Lab 3.6-3.7 — References and Class Members

In this lab you finish the class `RecyclingBin`: one classroom's bin in the
school's can drive. Some of its variables belong to each bin, and some are
shared by every bin. The instructions for each part are in the comment block
directly above the code in `RecyclingBin.java`, so read them there — this page
is just the map.

Plan on 30 to 45 minutes.

## What you will practice

- Declaring class (`static`) variables that every object shares.
- Writing class methods, and calling them with the class name.
- Passing an object to a method, and changing that object through the
  parameter.
- Returning a reference to an object instead of a new copy.

## Getting started

1. Open this folder in your editor.
1. Open `src/main/java/RecyclingBin.java`. That is the only file you turn in.
1. Work down the file. Each part is marked with a comment that starts with
   `TODO`; replace the placeholder line under it with your own code.

To run `RecyclingBinRunner`, which makes three bins and prints what your
methods return:

```sh
mvn -q compile exec:java
```

Your teacher will run a separate set of tests on your work when you turn it in.

## The parts

| Part | Code | What it is about |
| --- | --- | --- |
| 1 | `RecyclingBin(String)` and two get methods | setting and reading state |
| 2 | `binsMade`, `getId()`, `getBinsMade()` | a shared counter numbers bins |
| 3 | `addCans(int)` | never more than `CAPACITY` |
| 4 | `totalCollected` and its get method | a class variable every bin adds to |
| 5 | `pourInto(RecyclingBin)` | changing an object passed as a parameter |
| 6 | `fuller(RecyclingBin, RecyclingBin)` | returning a reference |

## Before you turn it in

- [ ] Every placeholder line under a `TODO` has been replaced with real code.
- [ ] `mvn -q compile exec:java` runs without errors.
- [ ] `binsMade` and `totalCollected` are `static`, and the first bin's id
      is 1.
- [ ] A bin never holds more than 200 cans.
- [ ] After `pourInto`, the other bin really has the cans, and
      `getTotalCollected()` did not change.
- [ ] `fuller` returns `a` or `b` itself, never a new bin.
- [ ] You did not rename any method, change any parameter list, or change any
      return type. The grader compiles against those exact signatures, so a
      rename means a zero even if your logic is perfect.

`RecyclingBinRunner.java` is not graded, so you may change it however you
like.

## Optional extension, not graded

1. In `RecyclingBinRunner`, try `RecyclingBin.CAPACITY = 500;`. What does the
   compiler say, and why?
1. Try to use `cans` inside `getBinsMade`. What does the compiler say? Why can
   `fuller` use `a.cans` when `getBinsMade` cannot use `cans`?
