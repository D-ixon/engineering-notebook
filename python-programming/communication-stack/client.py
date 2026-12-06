
import socket

HOST = "127.0.0.1"
PORT = 5000

# Create a TCP socket
client_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

# Connect to the server
client_socket.connect((HOST, PORT))

# Compose a message
msg = "Hello World"

# Send the message
client_socket.sendall(msg.encode())

# Receive the server's response
data = client_socket.recv(1024)

print("Server response:", data.decode())

# Close the connection
client_socket.close()
