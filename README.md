# Humlang
A very readable compiled language for scripting and configuration made for fun and personal use.

## Goals:
Humlang is intentionally made to be similar to Java but there is a few differences.

Unlike Java Humlang is compiled to a binary and is much faster then Java.

Instead of something like Gradle Humlang uses its own manifest file named Humfile and use the 'humlang' command to build and run.

Styling is much more simplified and everything uses camelCase. 

Since Humlang is new and made by 1 single guy it doesn't have much libraries. To make the language more useful you can call C code in Humlang using the C bridge and C bindings can be optionally created with the file extension .humclib.

Humlang is made to be very readable even by a rookie programmer. Instead of abstract named keywords (Class, Enum, abstract) it replaces them with keywords that describe itself.
## File Extensions:
- .huml - Source Code
- .humlc - Configuration File
- .humlib - Humlang Libraries
- .humclib - Humlang C Bindings
## Project Structure:
Humlang files are in project format or single .huml file:

``` 
humlProject
├── build
│   └── humlProject
├── config.humlc
├── debug
│   ├── App.out
│   └── Main.c
└── src
    └── Main.huml

~/.huml-session (C:\Users\User\AppData\.huml-session on Windows)
│
└── captcha-session
``` 

config.humlc is like a manifest file and it is written in Humlang too.
## Keywords
Keywords in Humlang is supposed to describe what they are actually are instead of being a abstract name.

|    Java    |   Huml   |
| :--------: | :------: |
|   Class    |  object  |
|    Enum    | category |
|  extends   | inherits |
|  abstract  | template |
| implements |   uses   |
|    void    |  return  |
|   Import   |   add    |

Humlang also has some unique keywords

| Keyword  |          Purpose          |
| :------: | :-----------------------: |
| override | Used to override methods. |
|  ignore  | Used to supress warnings. |
## Example Code:

``` 
add console;
add car;

object main {
	return main(string arguments[]) {
		ignore unusedWarning {
			String helloMessage = "Welcome to Humlang!";
		}
		if (arguments.length() != 2) {
			Console.writeLine("Error! Program takes 2 arguments");
			return;
		}
		if ((arguments[0] == "-o" and arguments[1] == true) or sportCar.isOptimized()) {
			console.writeLine("Enabling optimized mod");
		}
	}
}

Object sportCar inherits car {
	override return tick() {
		wheel.spin();
	}
}
```

## Humlang Manifest:
In Humlang project there is a manifest file called config.humlc in this file you select the target os and architecture, select repos and libraries, give name and description to the project.

### Example Configuration:
```
name = "humlProject"
description = "A example Humlang project"
version = "1.0.0"

add repo github.com/humlang/consolelib

entryPoint = "main";

target linux-x86_64 {
    output = "build/bin/{name}"
    debug = "build/debug/linux"
}

target windows-x86_64 {
    output = "build/bin/{name}.exe"
    debug = "build/debug/windows"
}
```

## Humlang Compiler:
'humlang' is the cli program to run or compile humlang.

### Usage
- **humlang build (path)**:
	Builds the Humlang program specified in path. Path is .huml file for single files and the project directory for project files. Uses the current directory if path is not specified.

- **humlang run (path):**
	Runs the Humlang code in the specified path without generating a file.
- **humlang resetCaptcha:**
	Reset the captcha for debugging purposes.
- **humlang newProject (path):**
	Creates a new Humlang project in the specified directory.

## Backend:

Humlang is written in Java and is a compiled language.

Compiler converts Humlang code to C and compiles it with gcc to a binary.

**Lexer:** Tokenizes .huml files.
**Parser:** Builds an Abstract Syntax Tree (AST).
**Type Checker:** Validates types, inheritance, and interfaces.
**C Code Generator:** Translates AST into C code.
**GCC:** Compile C code to binary.

