# miscs Run Guide

This folder has 3 independent programs:
- 7load.java (class name: classLoad, no package)
- Berkeley.java (package: miscs)
- BullyAlgo.java (package: miscs)

## Prerequisite
Open terminal at workspace root.

## Java setup (generic)
If needed, set your own JDK path for the session:
- `$env:JAVA_HOME = "<path-to-your-jdk>"`
- `$env:Path = "$env:JAVA_HOME\\bin;" + [Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [Environment]::GetEnvironmentVariable("Path","User")`

Verify:
- java -version
- javac -version

## Run 7load.java
Because this file has no package and its class is named classLoad, run it from inside miscs folder.

1. cd miscs
2. javac 7load.java
3. java classLoad

## Run Berkeley.java
Because this file is in package miscs, run from project root.

1. cd .
2. javac miscs\Berkeley.java
3. java miscs.Berkeley

## Run BullyAlgo.java
Because this file is in package miscs, run from project root.

1. cd .
2. javac miscs\BullyAlgo.java
3. java miscs.BullyAlgo

## Quick troubleshooting
- Error: Could not find or load main class
  - Check class name and package in run command.
  - 7load uses: java classLoad
  - Berkeley uses: java miscs.Berkeley
  - BullyAlgo uses: java miscs.BullyAlgo

- Error: file not found for javac
  - Make sure you are in the correct folder before running commands.
