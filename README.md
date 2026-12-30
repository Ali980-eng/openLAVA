# Lava 1.0 (Pre-Alpha) 🌋

![lava_logo](documentation/logo.png)

**Lava** is a lightweight, zero-overhead language layout and productivity preprocessor (transpiler) built on top of **Java**.

It is designed to strip away Java's verbose boilerplate code (like mandatory `public static void main` structures, redundant access modifiers, and rigid class nesting) and replace it with a sleek, composable, and rapid syntax.

Because **Lava** operates as a smart text formatter rather than a heavy Abstract Syntax Tree (AST) compiler, it guarantees **100% backward compatibility** with standard Java syntax and libraries while preserving native JVM performance.

---

## 🚀 The Philosophy: Orthogonal & Composable

In Lava, you don't write boilerplate; you write intent. The language assumes **`public static`** as the implicit default layout for everything (classes and functions). You only intervene when you want to change this natural state using short, composable keywords:

### 🧩 Core Modifiers

* **Implicit Default:** If left empty, everything is `public static`.
* **`pri`**: Overrides `public` to make the element `private`.
* **`pro`**: Overrides `public` to make the element `protected`.
* **`dyn`**: Overrides `static` to make the element instance-based (non-static).

### 🎚️ How Keywords Compose

| Your Lava Code | Internal Preprocessing | Final Java Output |
| :--- | :--- | :--- |
| *Leave Empty* | `Default` + `Default` | `public static` |
| `pri` | `private` + `Default` | `private static` |
| `pro` | `protected` + `Default` | `protected static` |
| `dyn` | `Default` + `instance` | `public` |
| `pri dyn` | `private` + `instance` | `private` |
| `pro dyn` | `protected` + `instance` | `protected` |

---

## 📝 Syntax Showcase (Lava vs Java)

### 1. Implicit Classes and Functions

Any new block `{}` without parentheses `()` is recognized as a class. Functions without explicit return types default to `void`.

**Lava Style (`App.lava`)**

```java
App {
    // Implicit 'public static void main'
    main() {
        System.out.println("Hello from Lava! 🌋");
        
        // Using a static method implicitly
        int result = sum(5, 10);
    }

    // Implicit 'public static int'
    int sum(int a, int b) {
        return a + b;
    }

    // Composed: Private and Instance-based method
    pri dyn double multiply(double x, double y) {
        return x * y;
    }
}
```

## Build and test

Install JDK 16 or newer, then run the build script from PowerShell:

```powershell
.\build.ps1
```

The script compiles the Java library and its tests, runs the in-project test suite, and compiles any Java examples. Test classes are written to `outputs/tests`; example classes are written to `outputs/examples`. The project test suite uses the testing utilities in `lava/lite.java` and requires no external test dependencies.

## 📜 License

This project is licensed under its respective terms - see the [GNU-GENERAL-PUBLIC-LICENSE](LICENSE) file for details.
