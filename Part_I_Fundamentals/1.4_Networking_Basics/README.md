# 1.4 Networking Basics

## Overview
Understanding networking fundamentals is crucial for system design interviews and building distributed systems. This section covers essential networking concepts that form the backbone of modern web applications and distributed architectures.

---

## 1.4.1 TCP/IP Protocol Suite

### What is TCP/IP?
TCP/IP (Transmission Control Protocol/Internet Protocol) is the fundamental communication protocol suite that powers the internet and most network communications.

#### IP (Internet Protocol)
- **Purpose**: Handles addressing and routing of data packets
- **IP Addresses**: Unique identifiers for devices on a network
  - IPv4: 32-bit addresses (e.g., 192.168.1.1)
  - IPv6: 128-bit addresses (e.g., 2001:0db8:85a3:0000:0000:8a2e:0370:7334)
- **Packet Structure**: Contains source/destination IP addresses and data payload
- **Routing**: Determines the best path for data to travel across networks

#### TCP (Transmission Control Protocol)
- **Purpose**: Ensures reliable, ordered delivery of data
- **Key Features**:
  - **Connection-oriented**: Establishes connection before data transfer
  - **Reliable**: Guarantees delivery and order of packets
  - **Flow control**: Manages data transmission rate
  - **Error detection**: Checksums and acknowledgments

#### TCP Three-Way Handshake
```
Client                    Server
  |                         |
  |-------- SYN ----------->|  (1. Client requests connection)
  |<----- SYN-ACK ----------|  (2. Server acknowledges and responds)
  |-------- ACK ----------->|  (3. Client acknowledges server response)
  |                         |
  |    Connection Established
```

#### UDP vs TCP
| Feature | TCP | UDP |
|---------|-----|-----|
| Reliability | Reliable | Unreliable |
| Connection | Connection-oriented | Connectionless |
| Speed | Slower | Faster |
| Overhead | Higher | Lower |
| Use Cases | Web browsing, file transfer | Gaming, streaming, DNS |

---

## 1.4.2 HTTP/HTTPS Protocols

### HTTP (HyperText Transfer Protocol)
HTTP is the foundation of data communication on the World Wide Web.

#### HTTP Request Structure
```
GET /api/users/123 HTTP/1.1
Host: example.com
User-Agent: Mozilla/5.0
Accept: application/json
Content-Type: application/json
Authorization: Bearer token123

{request body if applicable}
```

#### HTTP Response Structure
```
HTTP/1.1 200 OK
Content-Type: application/json
Content-Length: 156
Cache-Control: max-age=3600

{
  "id": 123,
  "name": "John Doe",
  "email": "john@example.com"
}
```

#### HTTP Status Codes
| Code Range | Category | Common Examples |
|------------|----------|-----------------|
| 1xx | Informational | 100 Continue |
| 2xx | Success | 200 OK, 201 Created, 204 No Content |
| 3xx | Redirection | 301 Moved Permanently, 304 Not Modified |
| 4xx | Client Error | 400 Bad Request, 401 Unauthorized, 404 Not Found |
| 5xx | Server Error | 500 Internal Server Error, 503 Service Unavailable |

#### HTTP Methods
- **GET**: Retrieve data (idempotent, cacheable)
- **POST**: Create new resources (not idempotent)
- **PUT**: Update/replace entire resource (idempotent)
- **PATCH**: Partial update of resource
- **DELETE**: Remove resource (idempotent)
- **HEAD**: Get headers only (like GET without body)
- **OPTIONS**: Get allowed methods for resource

### HTTPS (HTTP Secure)
HTTPS is HTTP over SSL/TLS, providing encryption and security.

#### SSL/TLS Handshake Process
```
Client                    Server
  |                         |
  |--- Client Hello ------->|  (1. Supported cipher suites)
  |<-- Server Hello --------|  (2. Chosen cipher, certificate)
  |<-- Certificate ---------|  (3. Server's public key)
  |--- Key Exchange ------->|  (4. Pre-master secret)
  |--- Change Cipher ------>|  (5. Switch to encrypted)
  |--- Finished ----------->|  (6. Handshake complete)
  |                         |
  |    Encrypted Communication
```

#### Benefits of HTTPS
- **Encryption**: Data is encrypted in transit
- **Authentication**: Verifies server identity
- **Integrity**: Prevents data tampering
- **SEO Benefits**: Search engines favor HTTPS sites
- **Browser Trust**: Modern browsers warn about HTTP sites

---

## 1.4.3 REST APIs and HTTP Methods

### REST (Representational State Transfer)
REST is an architectural style for designing networked applications, particularly web services.

#### REST Principles
1. **Stateless**: Each request contains all necessary information
2. **Client-Server**: Separation of concerns
3. **Cacheable**: Responses should be cacheable when appropriate
4. **Uniform Interface**: Consistent API design
5. **Layered System**: Architecture can have multiple layers
6. **Code on Demand**: Optional - server can send executable code

#### RESTful API Design Best Practices

##### Resource Naming
```
Good Examples:
GET /users              # Get all users
GET /users/123          # Get specific user
POST /users             # Create new user
PUT /users/123          # Update entire user
PATCH /users/123        # Partial update
DELETE /users/123       # Delete user

Nested Resources:
GET /users/123/orders   # Get orders for user 123
POST /users/123/orders  # Create order for user 123
```

##### HTTP Status Code Usage
```
POST /users
201 Created             # Successfully created
Location: /users/456    # Header with new resource location

GET /users/123
200 OK                  # Resource found and returned
404 Not Found          # Resource doesn't exist

PUT /users/123
200 OK                  # Updated existing resource
201 Created            # Created new resource

DELETE /users/123
204 No Content         # Successfully deleted
404 Not Found          # Resource didn't exist
```

#### API Versioning Strategies
1. **URL Path**: `/api/v1/users`, `/api/v2/users`
2. **Query Parameter**: `/api/users?version=1`
3. **Header**: `Accept: application/vnd.api+json;version=1`
4. **Content Type**: `application/vnd.company.v1+json`

#### Error Response Format
```json
{
  "error": {
    "code": "VALIDATION_ERROR",
    "message": "Invalid input data",
    "details": [
      {
        "field": "email",
        "message": "Invalid email format"
      }
    ],
    "timestamp": "2024-01-15T10:30:00Z",
    "request_id": "req_123456"
  }
}
```

---

## 1.4.4 Load Balancing Concepts

### What is Load Balancing?
Load balancing distributes incoming network traffic across multiple servers to ensure no single server becomes overwhelmed.

#### Types of Load Balancers

##### Layer 4 (Transport Layer) Load Balancing
- **Works at**: TCP/UDP level
- **Decisions based on**: IP addresses and ports
- **Pros**: Fast, low latency, protocol agnostic
- **Cons**: Limited routing intelligence
- **Use case**: High-performance scenarios

##### Layer 7 (Application Layer) Load Balancing
- **Works at**: HTTP/HTTPS level
- **Decisions based on**: HTTP headers, URLs, cookies
- **Pros**: Intelligent routing, content-based decisions
- **Cons**: Higher latency, more resource intensive
- **Use case**: Complex routing requirements

#### Load Balancing Algorithms

##### Round Robin
```
Request 1 → Server A
Request 2 → Server B
Request 3 → Server C
Request 4 → Server A (cycle repeats)
```
- **Pros**: Simple, fair distribution
- **Cons**: Doesn't consider server capacity

##### Weighted Round Robin
```
Server A (weight: 3) gets 3 requests
Server B (weight: 2) gets 2 requests
Server C (weight: 1) gets 1 request
```
- **Pros**: Accounts for different server capacities
- **Cons**: Static weights may not reflect real-time load

##### Least Connections
- Routes to server with fewest active connections
- **Pros**: Better for long-lived connections
- **Cons**: Requires tracking connection state

##### Least Response Time
- Routes to server with fastest response time
- **Pros**: Optimizes for performance
- **Cons**: Complex to implement, requires monitoring

##### IP Hash
```python
server_index = hash(client_ip) % number_of_servers
```
- **Pros**: Session affinity (same client → same server)
- **Cons**: Uneven distribution possible

#### Health Checks
```yaml
health_check:
  path: "/health"
  interval: 30s
  timeout: 5s
  healthy_threshold: 2
  unhealthy_threshold: 3
  expected_codes: [200, 201]
```

#### Session Persistence (Sticky Sessions)
- **Cookie-based**: Load balancer sets cookie to track sessions
- **IP-based**: Route based on client IP
- **Trade-offs**: 
  - Pros: Maintains session state
  - Cons: Uneven load distribution, server dependency

---

## 1.4.5 CDN (Content Delivery Network) Fundamentals

### What is a CDN?
A CDN is a geographically distributed network of servers that deliver web content to users based on their location.

#### How CDNs Work
```
User Request Flow:
1. User requests content (e.g., image.jpg)
2. DNS resolves to nearest CDN edge server
3. Edge server checks cache:
   - If cached: Return content (cache hit)
   - If not cached: Fetch from origin server (cache miss)
4. Content delivered to user
5. Content cached at edge server for future requests
```

#### CDN Architecture Components

##### Edge Servers (PoPs - Points of Presence)
- **Location**: Distributed globally
- **Purpose**: Cache and serve content to nearby users
- **Benefits**: Reduced latency, improved performance

##### Origin Server
- **Purpose**: Source of truth for all content
- **Role**: Serves content to CDN when not cached
- **Location**: Usually centralized

##### CDN Management System
- **Functions**: 
  - Cache invalidation
  - Analytics and monitoring
  - Configuration management
  - Traffic routing

#### CDN Caching Strategies

##### Cache-Control Headers
```http
# Cache for 1 hour
Cache-Control: public, max-age=3600

# Don't cache sensitive data
Cache-Control: private, no-cache

# Cache but always validate
Cache-Control: public, must-revalidate, max-age=0

# Cache for 1 year (for static assets)
Cache-Control: public, max-age=31536000, immutable
```

##### TTL (Time To Live) Configuration
```yaml
cache_rules:
  - path: "*.css"
    ttl: 86400  # 1 day
  - path: "*.js"
    ttl: 86400  # 1 day
  - path: "*.jpg"
    ttl: 604800  # 1 week
  - path: "/api/*"
    ttl: 300    # 5 minutes
```

#### CDN Benefits
1. **Performance**: Reduced latency through geographic proximity
2. **Scalability**: Handles traffic spikes and global distribution
3. **Reliability**: Redundancy and failover capabilities
4. **Cost**: Reduces origin server bandwidth costs
5. **Security**: DDoS protection and security features

#### CDN Use Cases
- **Static Assets**: Images, CSS, JavaScript files
- **Video Streaming**: Adaptive bitrate streaming
- **API Responses**: Cacheable API endpoints
- **Software Distribution**: Downloads and updates
- **Website Acceleration**: Full page caching

#### Popular CDN Providers
- **CloudFlare**: Global network, security features
- **Amazon CloudFront**: AWS integration, edge computing
- **Akamai**: Enterprise-focused, extensive network
- **Google Cloud CDN**: GCP integration, global infrastructure
- **Azure CDN**: Microsoft Azure integration

---

## 1.4.6 Network Security Basics

### Common Security Threats
1. **Man-in-the-Middle (MITM)**: Intercepting communication
2. **DDoS Attacks**: Overwhelming servers with traffic
3. **SQL Injection**: Malicious database queries
4. **Cross-Site Scripting (XSS)**: Injecting malicious scripts
5. **Cross-Site Request Forgery (CSRF)**: Unauthorized actions

### Security Best Practices
1. **Use HTTPS**: Encrypt all communications
2. **Input Validation**: Sanitize all user inputs
3. **Rate Limiting**: Prevent abuse and attacks
4. **Authentication**: Verify user identity
5. **Authorization**: Control access to resources
6. **Security Headers**: Implement protective HTTP headers

---

## 1.4.7 Performance Optimization

### Network Performance Metrics
- **Latency**: Time for request to reach server
- **Bandwidth**: Amount of data transferred per unit time
- **Throughput**: Actual data transfer rate achieved
- **Round Trip Time (RTT)**: Time for request-response cycle

### Optimization Techniques
1. **Minimize HTTP Requests**: Combine files, use sprites
2. **Enable Compression**: Gzip/Brotli for text content
3. **Optimize Images**: Use appropriate formats and sizes
4. **Leverage Browser Caching**: Set appropriate cache headers
5. **Use CDN**: Distribute content globally
6. **Minify Resources**: Remove unnecessary characters from code

---

## Key Takeaways

1. **TCP/IP** forms the foundation of internet communication with reliable, ordered delivery
2. **HTTP/HTTPS** protocols enable web communication with HTTPS providing essential security
3. **REST APIs** follow architectural principles for scalable, maintainable web services
4. **Load balancing** distributes traffic across servers using various algorithms and strategies
5. **CDNs** improve performance through geographic distribution and caching
6. **Security** must be considered at every layer of network communication
7. **Performance optimization** requires understanding of network characteristics and bottlenecks

## Interview Tips

### Common Questions
1. "Explain the difference between TCP and UDP"
2. "How does HTTPS work?"
3. "Design a REST API for a user management system"
4. "What load balancing algorithm would you choose for X scenario?"
5. "How do CDNs improve website performance?"

### Key Points to Remember
- Always consider trade-offs (performance vs. reliability, simplicity vs. features)
- Understand when to use different protocols and technologies
- Be able to explain concepts with real-world examples
- Know the basics of how major internet technologies work together
- Understand security implications of networking decisions

---

*This section provides the networking foundation necessary for system design interviews and understanding distributed systems architecture.*