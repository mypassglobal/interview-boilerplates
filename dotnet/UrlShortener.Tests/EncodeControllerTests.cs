using System.Net;
using System.Net.Http.Json;
using Microsoft.AspNetCore.Mvc.Testing;

namespace UrlShortener.Tests;

public class EncodeControllerTests : IClassFixture<WebApplicationFactory<Program>>
{
    private readonly HttpClient _client;

    public EncodeControllerTests(WebApplicationFactory<Program> factory)
    {
        _client = factory.CreateClient();
    }

    [Fact]
    public async Task Encode_ReturnsOk()
    {
        var response = await _client.PostAsJsonAsync("/encode", new { url = "https://example.com" });

        Assert.Equal(HttpStatusCode.OK, response.StatusCode);
    }
}
