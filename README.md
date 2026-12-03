

# Corporate Text Converter

A full-stack web application that converts text into a more professional, corporate tone.

## Features

- Enter text and request a corporate-style version.
- React-based frontend.
- Java Spring Boot backend.
- Text processing with rule-based replacements and OpenNLP tokenization.

> **Note:** The current converter uses predefined text-processing rules. It may not correctly rewrite every sentence or preserve every nuance.

## Technologies Used

**Frontend**
- React
- Vite
- Tailwind CSS

**Backend**
- Java 21
- Spring Boot
- Maven
- Apache OpenNLP

## Project Structure

```text
CorporateTextConverter/
├── backend/       # Spring Boot application
└── frontend/      # React application
```

## Requirements

Install the following before running the project:

- Java 21
- Node.js and npm
- Git

## Run the Application

### 1. Start the backend

Open a terminal and run:

```bash
cd backend
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8081
```

### 2. Start the frontend

Open a **second terminal** from the project root and run:

```bash
cd frontend
npm install
npm run dev
```

Open the local URL displayed by Vite, usually:

```text
http://localhost:5173
```

## API

**Endpoint**

```http
POST http://localhost:8081/api/convert
```

The endpoint accepts a text-conversion request containing the text and conversion level.

## Future Improvements

- Improve conversion quality for a wider range of sentences.
- Add more tone and formality options.
- Improve handling of context and sentence meaning.

## Author

Apurva Varude

