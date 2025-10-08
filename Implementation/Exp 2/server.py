# server.py

import socket

# Create a socket object
server_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

# Get local machine name and bind to port 12345
host = socket.gethostname()
port = 12345
server_socket.bind((host, port))

# Listen for up to 5 clients
server_socket.listen(5)
print(f"Server listening on {host}:{port}...")

while True:
    client_socket, addr = server_socket.accept()
    print(f"Connection received from {addr}")

    # Receive message
    message = client_socket.recv(1024).decode()
    print("Message from client:", message)

    # Send acknowledgment
    ack_message = "Message received"
    client_socket.send(ack_message.encode())

    # Close connection
    client_socket.close()
