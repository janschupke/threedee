# threedee

3D application using LWJGL 3 (Java 21, Maven).

https://ahbejarano.gitbook.io/lwjglgamedev

## Build and run

Maven doesn’t define phases named `build` or `run`. It uses a [lifecycle](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html) of phases: `validate` → `compile` → `test` → `package` → `verify` → `install` → `deploy`. Running an application is done via plugins (e.g. Exec Plugin), not a built-in phase.

For this project we use:

| What   | Maven command        | Also |
|--------|----------------------|------|
| **Build** | `mvn compile` (compile only) or `mvn package` (jar in `target/`) | `./build` |
| **Run**   | `mvn exec:java` (main class is set in `pom.xml`)                  | `./run`  |

So “build” = `mvn package`, “run” = `mvn exec:java`. The scripts `./build` and `./run` call these so you don’t have to remember the exact goals.

### Commands

```bash
# Build (compile and create jar)
./build
# or
mvn package

# Run (compile if needed, then run Main)
./run
# or
mvn exec:java
```

Other standard Maven commands: `mvn compile`, `mvn test`, `mvn clean package`, `mvn install`.

## Requirements

- Java 21
- Maven 3.6+

The repo includes `.mvn/jvm.config` with `-Dguice_custom_class_loading=CHILD` so Maven’s Guice uses a code path that doesn’t call deprecated `sun.misc.Unsafe` (avoids the “terminally deprecated” warning on JDK 23+). Do not remove it unless you’re fine with that warning.

## Editor (Cursor / VS Code)

The repo recommends the **Java Extension Pack** (`.vscode/extensions.json`). Install it so you get:

- **Click-through to implementation**
  - **Go to Definition**: `F12` or `Cmd+Click` (Mac) / `Ctrl+Click` (Windows/Linux) on a symbol.
  - **Go to Implementations**: right-click → “Go to Implementations”, or Command Palette (`Cmd+Shift+P` / `Ctrl+Shift+P`) → “Go to Implementations”.
  The language server will resolve interfaces → implementations and overrides.

- **Auto-imports**
  - **On completion**: Type a class name (e.g. `ArrayList`), pick the completion; the extension adds the import.
  - **On save**: With the recommended extensions, “Organize Imports” runs on save for `*.java` (see `.vscode/settings.json`: `source.organizeImports`).

Open the project root (where `pom.xml` is); the Java extension will load the Maven classpath and then navigation and completion work.
