# slf4j-jansi

A tiny [SLF4J](https://www.slf4j.org/) 2.x logging provider that prints to the console using
[JAnsi](https://github.com/fusesource/jansi) so your logs can be nicely readable (and colored)
on ANSI-capable terminals.

This project is intentionally minimal: add it to your runtime classpath and (optionally) set one
system property to control the log level.

## Features

- SLF4J 2.x provider
- Suitable for Java 8+
- Console output with optional ANSI colors (when supported by the terminal)
- Simple level control via a single system property
- Prints exceptions/stack traces

## Requirements

- **Runtime:** Java 8+
- **Compile/build:** Java 11+ (see the Maven enforcer rules in `pom.xml`)
- SLF4J API 2.x

## Installation / Usage

### Maven

Add the following Maven dependency to your project:

```xml
<dependency>
  <groupId>org.jurr.java.slf4j.jansi</groupId>
  <artifactId>slf4j-jansi</artifactId>
  <version>...</version> <!-- Replace with latest available version -->
</dependency>
```

### Using it in your application

SLF4J will automatically pick up this provider when the JAR is on the runtime classpath.
A typical application will just use SLF4J as usual:

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Example {
  private static final Logger LOG = LoggerFactory.getLogger(Example.class);

  public static void main(String[] args) {
    LOG.info("Hello {}", "world");
    LOG.warn("Something might be wrong");
    try {
      throw new RuntimeException("boom");
    } catch (Exception e) {
      LOG.error("It failed", e);
    }
  }
}
```

Important notes:

- SLF4J expects **exactly one** provider/binding on the classpath. If you have multiple (e.g. `slf4j-simple`, Logback, etc.), SLF4J will warn and behavior may be undefined.
- Output is written to **stdout**.

## Configuration

### Log level

Control which messages are emitted using the system property:

- Key: `org.jurr.java.slf4j.jansi.ConsoleLogger.level`
- Values: `TRACE`, `DEBUG`, `INFO`, `WARN`, `ERROR`, `NONE`
- Default: `INFO`

The level is inclusive. For example, `DEBUG` enables `DEBUG`, `INFO`, `WARN`, and `ERROR`.
`NONE` silences everything.

Example:

```sh
java -Dorg.jurr.java.slf4j.jansi.ConsoleLogger.level=DEBUG -jar yourapp.jar
```

You can also set this property in your Java code:

```java
System.setProperty("org.jurr.java.slf4j.jansi.ConsoleLogger.level", "DEBUG");
```

## Output format

The console logger currently emits lines similar to:

```
HH:mm:ss:SSSS LEVEL: <threadId> (<threadName>) <message>
```

If a `Throwable` is present, its stack trace is printed after the message.

## ANSI / colored output

When the terminal supports ANSI escape codes, log levels are rendered in different colors (e.g. `WARN` in yellow, `ERROR` in red).

JAnsi does its best to detect terminal capabilities. If your terminal does not support ANSI (or output is redirected), you will see plain text instead.

## Compiling yourself

It's a regular Maven project, so just do `mvn verify`.
Note that some plugins used require Java 11+, so you should compile with Java 11 or higher.
The output JAR will be Java 8 compatible.

## License

MIT (see `pom.xml` and `LICENSE`).
