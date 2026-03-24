# corba_orb Run Guide (CORBA/ORB)

## Install Java 8 (Required)
CORBA tools like `idlj` and `orbd` require JDK 8.

Windows options:
- Option 1 (recommended): `winget install EclipseAdoptium.Temurin.8.JDK`
- Option 2: Install any JDK 8 manually from your preferred vendor.

After install, open a new terminal and verify:
- `java -version`
- `javac -version`

If your terminal still points to a newer Java, set JDK 8 for current session:
- `$env:JAVA_HOME = "<path-to-jdk8>"`
- `$env:Path = "$env:JAVA_HOME\\bin;" + [Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [Environment]::GetEnvironmentVariable("Path","User")`

Then verify CORBA tools:
- `idlj -version`
- `Get-Command orbd`

## Scope
- `Hello.idl`: IDL definition
- `HelloApp/*.java`: generated stubs/skeletons
- `HelloImpl.java`: server implementation
- `HelloServer.java`: server bootstrap
- `orb.db/`: ORB registry data

## Prerequisite
Open terminals at workspace root.

## Java requirement
Use JDK 8 when running the commands in this guide.

## Build commands
1. `cd corba_orb`
2. `idlj -fall Hello.idl`
3. `javac HelloApp\*.java HelloImpl.java HelloServer.java`

## Run commands
Open 2 terminals.

Terminal 1 (ORB daemon):
1. `cd corba_orb`
2. `orbd -ORBInitialPort 1050 -ORBInitialHost localhost`

Terminal 2 (Server):
1. `cd corba_orb`
2. `java HelloServer -ORBInitialPort 1050 -ORBInitialHost localhost`

Expected server output:
- `Server ready`

## Cleanup
- Stop processes with `Ctrl+C`, or
- `jps -lv` then `taskkill /PID <PID> /F`

## Common errors
- `idlj is not recognized`
  - Terminal is not using JDK 8.
  - Set `JAVA_HOME`/`Path` for current session.

- `package org.omg... does not exist`
  - You are using newer JDK for compile/run.
  - Switch to JDK 8 and rebuild.
