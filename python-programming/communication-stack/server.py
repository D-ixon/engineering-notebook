
import socket

HOST = "127.0.0.1"
PORT = 5000

# Create a TCP socket
server_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

# Set socket options to allow reuse of the address
server_socket.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)

# Associate the socket with an address and port
server_socket.bind((HOST, PORT))

# Start listening for connections
server_socket.listen(1)

print(f"Server listening on {HOST}:{PORT}")

# Wait for a client connection
conn, addr = server_socket.accept()

print(f"Connected by {addr}")

try:
    while True:
        # Receive data from the client
        data = conn.recv(1024)

        # An empty result means the client has disconnected
        if not data:
            break

        # Process the message
        msg = data.decode() + "*"

        # Send the response
        conn.sendall(msg.encode())

finally:
    conn.close()
    server_socket.close()
    print("Connection closed.")
