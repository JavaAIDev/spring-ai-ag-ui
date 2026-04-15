#!/bin/bash
set -e

# Start Next.js frontend
cd /app/apps/web
PORT=${PORT:-3000} npx next start --port ${PORT:-3000} &
NEXT_PID=$!
cd /app

wait -n $NEXT_PID
EXIT_CODE=$?
kill $NEXT_PID 2>/dev/null || true
exit $EXIT_CODE
