# client.py

import socket

# Create socket
client_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

# Get server details
server_host = socket.gethostname()
port = 12345

# Connect to server
client_socket.connect((server_host, port))

# Send message
message = "Hello!"
client_socket.send(message.encode())

# Receive acknowledgment
ack = client_socket.recv(1024).decode()
print("Server response:", ack)

# Close connection
client_socket.close()
