# Task Management ZK UI

Spring Boot + ZK Framework CE web application for task management with AI assistant.

## Features

- User authentication (login/register)
- Task CRUD operations
- Real-time statistics dashboard
- AI Assistant with natural language queries
- Built with ZK Framework CE (server-side UI)

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- ZK Framework CE 10.0.0
- Maven

## Prerequisites

- JDK 17 or higher
- Maven 3.6+
- Task Management API running on localhost:8080

## Installation & Running

1. Navigate to project directory:
```bash
cd task-management-zk
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8081`

## Usage

1. Open http://localhost:8081 in your browser
2. Register a new account or login
3. Manage your tasks with full CRUD operations
4. Use the AI Assistant to query your task data

## AI Assistant

Ask questions like:
- "How many tasks are overdue?"
- "Show me completed tasks"
- "What's the database structure?"
- "Show API endpoints"

## Architecture

- **ZUL Pages**: Server-side UI markup (index.zul, dashboard.zul)
- **ViewModels**: MVVM pattern with ZK binding
- **ApiService**: HTTP client to communicate with REST API
- **Models**: Task and User POJOs

## Notes

- Runs on port 8081 (API runs on 8080)
- Requires task-management-api to be running
- Uses ZK's MVVM pattern with data binding
- All UI rendering happens server-side
