# Folder 2 Run Guide (RMI)

## Scope
- `AddService.java`: Remote interface
- `Add.java`: Remote implementation
- `Server.java`: Binds object to RMI registry
- `Client.java`: Looks up service and calls `sum(10, 2)`

## Prerequisite
Open terminals at workspace root.

## Open 3 terminals
- Terminal 1: registry
- Terminal 2: server
- Terminal 3: client

## Terminal 1: Compile and start RMI registry
1. Go to folder:
   - `cd two`
2. Compile:
   - `javac *.java`
3. Start registry:
   - `rmiregistry`

Keep this terminal running.

## Terminal 2: Start server
1. Go to folder:
   - `cd two`
2. Run server:
   - `java Server`

Expected output:
- `Server is connected and waiting for client...`

## Terminal 3: Run client
1. Go to folder:
   - `cd two`
2. Run client:
   - `java Client`

Expected output:
- `The Sum of 2 numbers is: 12`

## If registry/server already running
Check Java processes:
- `jps -lv`

Kill old process by PID:
- `taskkill /PID <PID> /F`

Then restart Terminal 1 and Terminal 2 in order.

## Java setup (generic)
If needed, set your own JDK path for the session:
- `$env:JAVA_HOME = "<path-to-your-jdk>"`
- `$env:Path = "$env:JAVA_HOME\\bin;" + [Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [Environment]::GetEnvironmentVariable("Path","User")`

Verify:
- `java -version`
- `javac -version`

## Common errors
- `java.rmi.ConnectException: Connection refused`
  - Cause: `rmiregistry` is not running.
  - Fix: Start Terminal 1 first with `rmiregistry`.

- `AlreadyBoundException` or registry conflicts
  - Cause: old server/registry still running.
  - Fix: stop old Java processes, then restart registry and server.
