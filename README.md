# Auth App

A full-stack authentication app.

- **Backend:** Spring Boot (Java) REST API with JWT access tokens, refresh tokens in an HttpOnly cookie, Google and GitHub OAuth2 login, roles, and Swagger docs.
- **Frontend:** React + TypeScript (Vite) with Tailwind CSS, React Router, Zustand and Axios.

## Project structure

```
auth-app/
├── backend/    Spring Boot API (Maven)
└── frontend/   React app (Vite)
```

## Features

- Register and log in with email and password
- Login with Google or GitHub
- Access token plus rotating refresh token (stored in an HttpOnly cookie)
- Automatic token refresh on 401 responses
- Enable or disable a user account
- Role-based access (ADMIN, GUEST)
- Protected dashboard and profile pages

## Requirements

- Java (version set in `backend/pom.xml`)
- Node.js 20 or newer and npm
- MySQL running on `localhost:3306`

## Run the backend

The backend reads its secrets from environment variables. Set these before starting:

| Variable | Purpose |
| --- | --- |
| `DB_PASSWORD` | MySQL password (user `root`) |
| `JWT_SECRET` | Long random string used to sign tokens |
| `GOOGLE_CLIENT_ID` / `GOOGLE_CLIENT_SECRET` | Google OAuth2 app |
| `GITHUB_CLIENT_ID` / `GITHUB_CLIENT_SECRET` | GitHub OAuth2 app |

Then run:

```
cd backend
./mvnw spring-boot:run
```

On Windows Command Prompt use `mvnw spring-boot:run`. The API starts on **http://localhost:8083** (dev profile), and the database `auth_app_java` is created automatically.

API docs (Swagger UI): http://localhost:8083/swagger-ui.html

## Run the frontend

```
cd frontend
npm install
npm run dev
```

The app opens on **http://localhost:5173**. To point it at a different API, create `frontend/.env` with:

```
VITE_API_BASE_URL=http://localhost:8083/api/v1
VITE_BASE_URL=http://localhost:8083
```

## Main API endpoints

| Method | Path | Description |
| --- | --- | --- |
| POST | `/api/v1/auth/register` | Create an account |
| POST | `/api/v1/auth/login` | Log in, returns access token and sets refresh cookie |
| POST | `/api/v1/auth/refresh` | Get a new access token |
| POST | `/api/v1/auth/logout` | Revoke the refresh token and clear the cookie |
| GET | `/api/v1/users/me` | Current user |
| GET/PUT/DELETE | `/api/v1/users/{id}` | Read, update or delete a user |

## OAuth2 setup

- Google redirect URI: `http://localhost:8083/login/oauth2/code/google`
- GitHub callback URL: `http://localhost:8083/login/oauth2/code/github`

## Security notes

Never commit real secrets. `.env` files and the `Client_Secret/` folder are ignored by git.
