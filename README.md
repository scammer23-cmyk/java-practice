# Java practice

86 exercises in Java, from working with individual digits to printing patterns with nested loops. Each topic links to its problem list. The pattern exercises include sample output for `n = 4`.

| Problems | Topic | Java package |
| --- | --- | --- |
| 1–8 | [Fundamentals & Operators](src/fundamentals/) | `fundamentals` |
| 9–18 | [Conditional Statements](src/conditions/) | `conditions` |
| 19–28 | [Basic Loops](src/loops/) | `loops` |
| 29–40 | [Digit Manipulation](src/digits/) | `digits` |
| 41–54 | [Mathematical Algorithms](src/math/) | `math` |
| 55–64 | [Special Numbers](src/numbers/) | `numbers` |
| 65–74 | [Advanced Loops](src/advancedloops/) | `advancedloops` |
| 75–86 | [Pattern Printing](src/patterns/) | `patterns` |

## Add a solution in IntelliJ IDEA

1. Open the repository folder and select a JDK as the project SDK.
2. Right-click `src` and choose **Mark Directory as → Sources Root** if it isn't already marked.
3. Create a Java class in the matching package. For example, problem 9 could go in `src/conditions/EvenOdd.java` with `package conditions;` on the first line.
4. Run the class from its `main` method. For even or odd, try zero, a negative odd number and a positive even number.

## Run from PowerShell

After adding the example class above, run these commands from the repository root with a JDK on your PATH.

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/conditions/EvenOdd.java
java -cp out conditions.EvenOdd
```

## Save a solution

Review the staged changes before committing.

```powershell
git add src/conditions/EvenOdd.java
git diff --cached
git commit -m "Solve problem 9 using a bitwise parity check"
git push
```
