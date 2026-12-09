# Two-Computer Java Chat

Both computers must be able to reach each other.

## 1. Compile on both computers

```powershell
cd "C:\Users\Student\OneDrive\Desktop\MF_KHAN\PROJECTS AND CODES\DAY7\JavaNetworking\mini project"
javac ChatServer.java ChatClient.java
```

## 2. Start the server computer

Find the server computer's IPv4 address:

```powershell
ipconfig
```

Start the server:

```powershell
java ChatServer
```

The default port is `6000`. You can select another port, for example:

```powershell
java ChatServer 6001
```

Allow Java through Windows Defender Firewall for private networks if prompted.

## 3. Start the client on the friend's computer

Replace the example IP with the server computer's IPv4 address:

```powershell
java ChatClient 172.10.8.217
```

If the server uses another port:

```powershell
java ChatClient 172.10.8.217 6001
```

## 4. Chat

Type a message and press Enter. Enter `exit` in either terminal to close the chat.

## Network requirements

- The simplest setup is both computers on the same Wi-Fi or LAN.
- Use the server computer's local IPv4 address, not `127.0.0.1`.
- For different networks or the Internet, configure port forwarding/NAT and share the public IP only if permitted by the network administrator. This project does not add authentication or encryption.
