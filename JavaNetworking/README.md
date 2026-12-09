# Java Networking Project

This folder contains the Java networking demonstrations described in the supplied PDF.

## Compile

Open a terminal in this folder and run:

```bat
javac *.java
```

## Run individual demos

```bat
java InetAddressDemo
java URLDemo
java URLConnectionDemo
java NetworkDemo
```

## TCP client-server

Open terminal 1:

```bat
java TCPServer
```

Open terminal 2:

```bat
java TCPClient
```

## UDP client-server

Open terminal 1:

```bat
java UDPServer
```

Open terminal 2:

```bat
java UDPClient
```

## Two-way chat mini project

Open terminal 1:

```bat
java ChatServer
```

Open terminal 2:

```bat
java ChatClient
```

Type `exit` in either chat terminal to end the chat.

## Ports used

- TCP demo: `5000`
- UDP demo: `5001`
- Chat mini project: `6000`

## Requirement notes

- `InetAddressDemo` needs DNS/network access for external hostname resolution.
- `URLConnectionDemo` needs an active Internet connection.
- Start the server before the corresponding client.
