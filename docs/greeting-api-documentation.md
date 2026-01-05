# Greeting API

This API provides a simple greeting message.

## GET /greet

Returns a personalized greeting message.

### Parameters

| Name | Type | Description | Required | Default |
| :--- | :--- | :--- | :--- | :--- |
| `name` | `string` | The name of the person to greet. | No | `World` |

### Response (200 OK)

| Field | Type | Description |
| :--- | :--- | :--- |
| `body` | `string` | The greeting message, e.g., "Hello, [name]!" |

### Example Request

```bash
curl -X GET "http://localhost:8080/greet?name=Manus"
```

### Example Response

```
Hello, Manus!
```

---
**MCP Server Integration Note:**

This documentation is structured to be consumed by a readme.io MCP Server. The server will use this Markdown content, combined with the underlying code context, to provide intelligent API assistance. The core functionality is exposed via the `/greet` endpoint.
