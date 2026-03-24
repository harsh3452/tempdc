# Folder 3 Run Guide (Group Chat over Sockets)

## What this folder does
- `Server.java` starts a chat server on port `9001`.
- `master.java` is one client program.
- `Slave1.java` is another client program.
- `Slave2.java` is another client program.

All clients connect to the same server and receive broadcast messages.

## Prerequisite
Open terminals at workspace root.

## Open 4 terminals
- Terminal 1: server
- Terminal 2: master client
- Terminal 3: slave1 client
- Terminal 4: slave2 client

## Terminal 1: Compile and run server
1. Go to folder:
   - `cd three`
2. Compile:
   - `javac *.java`
3. If port 9001 is already in use, stop old process:
   - `netstat -ano | findstr :9001`
   - `taskkill /PID <PID> /F`
4. Run server:
   - `java Server`

Expected output:
- `The server is running at port 9001.`

## Terminal 2: Run master client
1. Go to folder:
   - `cd three`
2. Run:
   - `java master`
3. Enter name when prompted.

## Terminal 3: Run Slave1 client
1. Go to folder:
   - `cd three`
2. Run:
   - `java Slave1`
3. Enter name when prompted.

## Terminal 4: Run Slave2 client
1. Go to folder:
   - `cd three`
2. Run:
   - `java Slave2`
3. Enter name when prompted.

## How to test quickly
1. Start server first.
2. Start all clients and give different names.
3. Type messages in any client.
4. Confirm all other clients receive broadcast lines like:
   - `MESSAGE <name> : <text>`

## Java setup (generic)
If needed, set your own JDK path for the session:
- `$env:JAVA_HOME = "<path-to-your-jdk>"`
- `$env:Path = "$env:JAVA_HOME\\bin;" + [Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [Environment]::GetEnvironmentVariable("Path","User")`

Verify:
- `java -version`
- `javac -version`

## Common errors
- `Connection refused`
  - Cause: server is not running.
  - Fix: run `java Server` first in Terminal 1.

- `Address already in use: bind`
  - Cause: an old server process is still using port 9001.
  - Fix: use `netstat` + `taskkill` commands above, then restart server.

- `Could not find or load main class`
  - Cause: wrong directory or compile step skipped.
  - Fix: `cd` into folder three, run `javac *.java`, then run class again.
