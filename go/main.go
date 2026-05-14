package main

import (
	"fmt"
	"log"
	"net/http"

	"github.com/mypass/url-shortener/handlers"
)

func main() {
	mux := http.NewServeMux()

	mux.HandleFunc("POST /encode", handlers.Encode)

	port := ":3000"
	fmt.Printf("Server is running at http://localhost%s\n", port)
	log.Fatal(http.ListenAndServe(port, mux))
}
