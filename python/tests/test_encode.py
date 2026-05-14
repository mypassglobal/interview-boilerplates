from fastapi.testclient import TestClient

from app.main import app

client = TestClient(app)


def test_encode():
    response = client.post("/encode", json={"url": "https://example.com"})
    assert response.status_code == 200
