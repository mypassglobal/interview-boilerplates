package handlers

import (
	"net/http"
)

func Encode(w http.ResponseWriter, r *http.Request) {
	http.Error(w, "Not implemented", http.StatusNotImplemented)
}
