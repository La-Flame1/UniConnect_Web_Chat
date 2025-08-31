Real-Time Chat Application
About the Project
This project is a real-time chat application that enables users to send and receive messages instantly over a WebSocket connection. It serves as a basic example of implementing real-time communication in a web environment, suitable for learning and experimentation.
Technologies Used

JavaScript: Core language for client-side logic, including WebSocket handling and DOM manipulation.
WebSocket: Used for real-time, bidirectional communication between the client and server.
HTML/CSS: Basic structure and styling for the chat interface (assumed to be present in the project).

Struggles Faced

WebSocket Connection Stability: Ensuring a stable connection and handling disconnections or errors was challenging, requiring additional event listeners for onerror and onclose.
Server Setup: Setting up and configuring a WebSocket server (e.g., on localhost:8080) proved difficult, especially aligning the client with server expectations.
Input Handling: Managing user input and preventing empty messages or sending before connection establishment required careful validation logic.
Real-Time Sync: Debugging the real-time message display to avoid lag or missed messages took significant effort.
