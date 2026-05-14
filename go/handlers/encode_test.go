package handlers_test

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/mypass/url-shortener/handlers"
)

func TestEncode(t *testing.T) {
	body := strings.NewReader(`{"url": "https://example.com"}`)
	req := httptest.NewRequest(http.MethodPost, "/encode", body)
	req.Header.Set("Content-Type", "application/json")

	rr := httptest.NewRecorder()
	handlers.Encode(rr, req)

	if rr.Code != http.StatusOK {
		t.Errorf("expected status %d, got %d", http.StatusOK, rr.Code)
	}
}
