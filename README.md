# Java Terminal Slot Machine

Small Java console program that rolls three random digits (`0`-`9`) and prints a different message depending on whether any of them match.

## Running it

You just need a JDK installed (`javac` and `java`).

```bash
git clone [https://github.com/Rafael-Arm64/java-terminal-slot-machine.git](https://github.com/Rafael-Arm64/java-terminal-slot-machine.git)
cd java-terminal-slot-machine
javac app.java
java app
```

Enter `1` to spin again or `0` to exit.

## Example output

```text
WELCOME TO MY SLOT MACHINE. ENTER 1 TO play OR 0 TO EXIT
1
2 | 8 | 5
BETTER LUCK NEXT TIME ENTER 1 TO CONTINUE OR 0 TO EXIT
1
4 | 7 | 4
TWO OF A KIND!!
0
9 | 1 | 3
BETTER LUCK NEXT TIME ENTER 1 TO CONTINUE OR 0 TO EXIT
THANKS FOR PLAYING
```

## Files

- `app.java`: entire game loop, random rolls, and console output

## Known quirks

- Entering `0` still runs one final spin before printing `THANKS FOR PLAYING` and quitting, because `input.nextInt()` happens inside a `do-while` loop.
- Any non-zero integer spins again, not just `1`. Typing something that isn't an integer throws an `InputMismatchException`.
- The `JACKPOT!!!!!!!!!!!!` message can't currently trigger because the two-of-a-kind `if` check runs before the three-of-a-kind `else if` check (and catches three matching numbers too). `slot1 == slot3` is also checked twice in that condition.
- After a `TWO OF A KIND!!` roll, the loop waits for the next number without reprinting the `1`/`0` prompt.
