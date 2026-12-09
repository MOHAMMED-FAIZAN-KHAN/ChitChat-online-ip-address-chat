# ChitChat — Java IP Address Chat

A simple Java TCP client-server demo that connects two computers on the same local network using IPv4 addresses.

## Files

- `TCPServer.java` — starts the server and listens on port `5000`
- `TCPClient.java` — connects to the server IP address

## Requirements

- Java JDK 8 or newer
- Both computers on the same Wi-Fi, Ethernet, hotspot, or local network
- Windows Defender Firewall must allow Java network access

## 1. Find the Server IP Address

On the server computer, open PowerShell and run:

```powershell
ipconfig
```

Copy the IPv4 address of the active Wi-Fi or Ethernet adapter.

Example:

```text
172.10.8.222
```

## 2. Compile the Java Programs

On both computers, open a terminal in the project folder and run:

```powershell
javac TCPServer.java TCPClient.java
```

## 3. Start the Server

Run this on the server computer:

```powershell
java TCPServer
```

Expected output:

```text
TCP Server Started!
Waiting for client...
```

Keep this terminal open.

## 4. Configure the Client

Open `TCPClient.java` on the client computer and set:

```java
String serverIP = "172.10.8.222";
```

Replace `172.10.8.222` with the server computer's actual IPv4 address.

## 5. Start the Client

Run this on the client computer:

```powershell
java TCPClient
```

Expected client output:

```text
Connected to Server!
Server says: Hello Client! Message received.
```

Expected server output:

```text
TCP Server Started!
Waiting for client...
Client Connected!
Client says: Hello Server!
```

## Test the Connection

On the client computer, test whether port `5000` is reachable:

```powershell
Test-NetConnection -ComputerName 172.10.8.222 -Port 5000
```

`TcpTestSucceeded` should be `True`.

## Windows Firewall Setup

If the client cannot connect:

1. Open **Windows Defender Firewall**.
2. Select **Allow an app through firewall**.
3. Allow Java/`java.exe` on **Private** networks.
4. Open port `5000` with TCP if needed.

## Troubleshooting

- Run `TCPServer` before `TCPClient`.
- Use the active network adapter IP, not `127.0.0.1`.
- Both computers must be on the same local network.
- Make sure both devices use the same port: `5000`.
- Disable VPN temporarily if it changes the active route.
- Allow Java in the server computer's firewall.

## Important Limitation

This is a LAN demonstration. It does not provide authentication or encryption, and it may not work across different networks without VPN, port forwarding, or a public relay server.
