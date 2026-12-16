# Otragh account page

Responsive React sign-in and sign-up page for the Otragh backend.

## Run locally

```sh
npm install
npm run dev
```

By default, the Vite development server proxies registration and login through the backend context path `/otragh` to `http://localhost:8080`. If the backend runs elsewhere, set `VITE_API_BASE_URL` to its origin. Set `VITE_API_CONTEXT_PATH` if its context path differs from `/otragh`.

```sh
VITE_API_BASE_URL=http://localhost:8081 VITE_API_CONTEXT_PATH=/otragh npm run dev
```

Sign-up submits JSON to `POST /otragh/public/api/v1/user`. Sign-in posts the standard `username` and `password` fields to Spring Security's `/otragh/login` endpoint. For a different backend origin, allow the frontend origin for cross-origin sign-up requests. Login uses a regular browser form submission so Spring Security can manage its session cookie.
