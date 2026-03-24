# Folder 6 Run Guide (Server.java and Client.java)

## What this folder does
- `Server.java` listens on port `25000`.
- `Client.java` sends one number to server.
- Server doubles that number and sends the result back.

## Prerequisite
Open terminals at workspace root.

## Open 2 terminals
- Terminal 1: server
- Terminal 2: client

## Terminal 1: Compile and run server
1. Go to folder:
   - `cd 6`
2. Compile:
   - `javac *.java`
3. If port 25000 is already in use, find and stop old process:
   - `netstat -ano | findstr :25000`
   - `taskkill /PID <PID> /F`
4. Start server:
   - `java Server`

Expected server output:
- `Server started and listening on port 25000`
- Then after client request:
  - `Message received from client: <number>`
  - `Message sent to client: <result>`

## Terminal 2: Run client
1. Go to folder:
   - `cd 6`
2. Run client:
   - `java Client`
3. Enter a number when prompted.

Example:
- Input: `15`
- Output from server to client: `30`

## Java setup (generic)
If needed, set your own JDK path for the session:
- `$env:JAVA_HOME = "<path-to-your-jdk>"`
- `$env:Path = "$env:JAVA_HOME\\bin;" + [Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [Environment]::GetEnvironmentVariable("Path","User")`

Then verify:
- `java -version`
- `javac -version`

## Common errors
- `Connection refused`
  - Cause: server is not running.
  - Fix: start `java Server` in Terminal 1 first.

- `Address already in use: bind`
  - Cause: old server process still using port 25000.
  - Fix: use `netstat` and `taskkill` commands above, then restart server.

- `Could not find or load main class`
  - Cause: wrong folder or not compiled.
  - Fix: `cd` into folder 6, run `javac *.java`, then run again.
