# URL Shortening Service

## Technical Exercise

You'll be asked to complete a technical exercise by pairing with a member of the MyPass team. You'll have around an hour to complete the technical test.

The purpose of this stage is to learn where you are on your journey as a Software Engineer.

### Notes

The provided functional requirements were written by a Product Manager. As a member of a software engineering team, **you would be responsible for the non-functional requirements** of the product. Please take them into consideration when working on your solution.

1. **You don't need to finish** the entire coding exercise.
2. It should be **your own work**.
3. **No ChatGPT**, Amazon Q Developer, GitHub Copilot or any other generative AI.
4. **Please do not complete ahead of time.**
5. You can use **any language or framework** of your choice.
6. **Tests are not required**, but preferable (you must at least be able to demonstrate your solution works).
7. The **shortened URLs do not need to be persisted to a database**. They can be kept within a suitable in-memory data structure for the purposes of this exercise.

## Getting Started

### Prerequisites

- [Python 3.12+](https://www.python.org/downloads/)

### Setup

```bash
python -m venv .venv
source .venv/bin/activate
pip install -e ".[dev]"
```

### Running

```bash
fastapi dev app/main.py
```

### Testing

```bash
pytest
```

## Requirements

### URL Shortening Service

We need a URL shortening service (API).

- The API should have an endpoint that accepts a URL and returns a shortened URL. For example: `https://docs.mypassglobal.com/api/index.html` might get shortened to `https://my.pass/123`.
- The API should have an endpoint that accepts a previously shortened URL and returns the original URL. For example: `https://my.pass/123` from above would return `https://docs.mypassglobal.com/api/index.html`.
- The shortened URLs should be followable.

There are no restrictions on how the encode or decode algorithms should work. We just need to ensure that a URL can be encoded to a short URL and the short URL can be decoded to the original URL.

### Encode

This endpoint should encode a URL to a shortened URL.

- Accepts a JSON body with a URL in the body.
- Returns a JSON response.
- Returns a response with a shortened URL in the body.
- Returns the same shortened URL for a URL that has already been shortened.

> Don't forget non-functional requirements.

### Decode

This endpoint should decode a previously shortened URL.

- Accepts a JSON body with a shortened URL in the body.
- Returns a JSON response.
- Returns a response with the original URL corresponding to the shortened URL in the body.

> Don't forget non-functional requirements.

### Follow

The last endpoint should allow me to follow a shortened URL to the original URL.

- Accepts requests to previously shortened URLs.
- Redirects responses to the original URL.

> Don't forget non-functional requirements.
