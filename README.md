# Simple Calculator

Reads two numbers and an operator and prints the result. Supports `+`, `-`, `*`, `/` and `%`. Written while learning `switch` on strings in Java.

## Run

Needs JDK 8 or later. It is an IntelliJ IDEA project, or from a terminal:

```bash
cd calculator
javac -d out src/Main.java
java -cp out Main
```

## Known issues

- The prompt mentions `**`, but there is no case for it, and an unknown operator prints nothing.
- Dividing by zero prints `Infinity` or `NaN` instead of an error.

## License

MIT, see [LICENSE](LICENSE).

---

One of my first Java exercises, kept as a record of where I started. My current projects are on my [GitHub profile](https://github.com/SuleymanKilincc).
