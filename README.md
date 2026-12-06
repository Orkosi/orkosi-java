# Orkosi Java library

The official Java library for the [Orkosi](https://orkosi.com) API. Create products, run tasks, publish to social
networks, manage ads and read analytics from your own code or from an agent you run.

- Java 11 or later. One dependency: Jackson (`jackson-databind`), because Java has no JSON in its standard library.
- Answers are Jackson `JsonNode` values, exactly as the API sent them.
- Every route of the public API is a method: see the [method reference](API.md).

## Install

The library is not on Maven Central yet. Until it is, build it from this repository with a JDK (11 or later) and
Maven; the build puts it in your local Maven repository:

```bash
git clone https://github.com/Orkosi/orkosi-java.git
cd orkosi-java
mvn install
```

Then name it in the project that uses it. Maven:

```xml
<dependency>
  <groupId>com.orkosi</groupId>
  <artifactId>orkosi-java</artifactId>
  <version>0.1.0</version>
</dependency>
```

Gradle, with `mavenLocal()` among the `repositories`:

```kotlin
implementation("com.orkosi:orkosi-java:0.1.0")
```

## First call

Get an API key ([how](https://orkosi.com/docs/ai-agents)) and keep it in the `ORKOSI_API_KEY` environment variable.

```java
import com.fasterxml.jackson.databind.JsonNode;
import com.orkosi.Orkosi;
import java.util.Map;

public class Example {
    public static void main(String[] args) {
        Orkosi orkosi = new Orkosi(); // reads ORKOSI_API_KEY

        JsonNode me = orkosi.account().me().get("data");
        System.out.println(me);

        JsonNode products = orkosi.products().listProducts(Map.of("limit", 10)).get("data");

        JsonNode task = orkosi.tasks()
                .createTask(Map.of(
                        "product_id", products.get(0).get("id"),
                        "title", "Add a pricing page with three plans"))
                .get("data");
        System.out.println(task.get("id") + " " + task.get("status").asText());
    }
}
```

The key can be passed instead of read from the environment:

```java
Orkosi orkosi = new Orkosi(System.getenv("MY_ORKOSI_KEY"));
```

## How a method is shaped

One accessor per area of the API (`account()`, `products()`, `tasks()`, `social()`, `ads()`, `billing()`,
`bookings()`, `radar()`, `tools()` and more), one method per route. The arguments are always in the same order:

1. the values of the route, in order (`getProduct(id)`, `updateAdSet(id, setId, body)`): a number or a string;
2. `body`, the JSON to send, when the route takes one: a `Map`, a `JsonNode` or any object Jackson can write;
3. `query`, the query parameters, when the route has any: a `Map<String, Object>`. It can be left out.

Every method returns the parsed JSON answer as a `JsonNode`, as the API sent it: `{ data, meta }` for a list,
`{ data }` for one item. An answer without content is `null`.

```java
orkosi.social().createSocialPost(Map.of("content", "We are live", "platforms", List.of("linkedin")));
orkosi.products().getProductAnalytics(42, Map.of("period", "30d"));
orkosi.products().listProducts(); // the same call without query parameters
```

A route this version does not name yet is one call away:

```java
orkosi.request("GET", "/products", Map.of("limit", 1), null);
orkosi.request("GET", Orkosi.path("/products/{id}/status", 42), null, null);
```

## Errors

A status outside 2xx throws an `OrkosiException`. It is unchecked, so a call needs no `throws` clause:

```java
import com.orkosi.OrkosiException;

try {
    orkosi.products().getProduct(999);
} catch (OrkosiException e) {
    e.getStatus(); // 404
    e.getCode(); // "NOT_FOUND", the stable code of the API
    e.getMessage(); // "GET /products/999: 404 Product not found"
    e.getRequestId(); // quote it when you ask for support
    e.getBody(); // the answer as the API sent it, a JsonNode
}
```

When no answer arrives (network, timeout) the exception is an `OrkosiConnectionException`, a kind of
`OrkosiException` with status 0.

## Configuration

```java
Orkosi orkosi = Orkosi.builder()
        .apiKey("ak_...") // default: ORKOSI_API_KEY
        .baseUrl("https://orkosi.com") // default: ORKOSI_API_URL, then https://orkosi.com
        .timeout(Duration.ofSeconds(60)) // per attempt
        .maxRetries(2) // see below
        .transport(myTransport) // bring your own HTTP client: one method, Transport.send
        .build();
```

Retries: a rate limit (429) is waited out and repeated for any call, following the `Retry-After` header. An
unreachable gateway (502, 503, 504) or a network failure is repeated for a read (GET) only, so a write is never
sent twice.

A client is immutable and safe to share between threads: create one and keep it.

## Other ways to use Orkosi

- From an AI assistant: the [MCP server](https://orkosi.com/build-with) at `https://orkosi.com/api/v1/public/mcp`.
- The API document: [OpenAPI 3.1](https://orkosi.com/api/v1/public/openapi.json).
- Documentation: [orkosi.com/docs](https://orkosi.com/docs).

## Support

Questions and problems: [orkosi.com/support](https://orkosi.com/support). Service state:
[status.orkosi.com](https://status.orkosi.com).

## License

[MIT](LICENSE)
