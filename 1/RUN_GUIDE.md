# Folder 1 Run Guide (server.java and client.java)

## Scope
- `server.java` starts a server on port `1200`.
- `client.java` connects, sends 2 integers, and receives their sum.

## Prerequisite
Open terminals at workspace root (the folder that contains `1`, `6`, `two`, `three`, `miscs`, `corba_orb`).

## Terminal 1 (Server)
1. `cd 1`
2. `javac *.java`
3. If port is busy:
   - `netstat -ano | findstr :1200`
   - `taskkill /PID <PID> /F`
4. `java server`

Expected output includes:
- `Server Process Started`
- `Server is Ready and waiting to receive data from Client process on port 1200`

## Terminal 2 (Client)
1. `cd 1`
2. `java client`
3. Enter two numbers when prompted.

Example: `10` and `20` -> output includes `The Addition of 10 and 20 is 30`.

## Java setup (generic)
If the wrong Java is used, set your local JDK path for the session:
- `$env:JAVA_HOME = "<path-to-your-jdk>"`
- `$env:Path = "$env:JAVA_HOME\\bin;" + [Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [Environment]::GetEnvironmentVariable("Path","User")`

Verify:
- `java -version`
- `javac -version`
