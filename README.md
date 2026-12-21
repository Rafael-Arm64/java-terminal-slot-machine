# Java Terminal Slot Machine

Small Java console program that rolls three random digits (`0`-`9`) and prints a different message depending on whether they match.

## Running it

You just need a JDK installed (`javac` and `java`).

```bash
git clone [https://github.com/Rafael-Arm64/java-terminal-slot-machine.git](https://github.com/Rafael-Arm64/java-terminal-slot-machine.git)
cd java-terminal-slot-machine
javac app.java
java app
```

Enter `1` to play or `0` to exit.

## Example output

```text
WELCOME TO MY SLOT MACHINE. ENTER 1 TO play OR 0 TO EXIT
1
2 | 8 | 5
BETTER LUCK NEXT TIME ENTER 1 TO CONTINUE OR 0 TO EXIT
1
4 | 7 | 4
TWO OF A KIND!!
1
7 | 7 | 7
JACKPOT!!!!!!!!!!!!
0
9 | 1 | 3
BETTER LUCK NEXT TIME ENTER 1 TO CONTINUE OR 0 TO EXIT
THANKS FOR PLAYING
```

## Files

- `app.java`: game loop, random rolls, and console output

## Known quirks

- Entering `0` still runs one last spin before printing `THANKS FOR PLAYING` and exiting.
- Any non-zero integer spins again (not just `1`), and typing a non-number throws an `InputMismatchException`.
- After a `TWO OF A KIND!!` or `JACKPOT!!!!!!!!!!!!` roll, it waits for the next number without reprinting the `1`/`0` prompt.
