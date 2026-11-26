# subscription-renewals

Calculate the next monthly renewal from the original billing day.

Each row contains a subscription name, original start and as-of date. A renewal strictly after the as-of date is returned. Short months clamp to month end. Use plain comma-separated fields without embedded commas or header rows.

## Run

Requires a JDK 17 or newer. From the project directory:

```sh
java Main.java example.txt
```

Expected console output:

```text
Plan,2024-03-31
```

To regression-test on Linux or macOS, run `java Main.java example.txt > actual.txt && diff -u expected.txt actual.txt`. The example and expected output are included for Windows users as well.
