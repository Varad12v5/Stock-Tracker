# Stock Tracker

A Spring Boot application for tracking real-time stock prices, managing favorite stocks, and retrieving historical stock data using the Alpha Vantage API.

## 🚀 Features

- **Real-time Stock Quotes**: Get current stock prices and market data
- **Stock Overview**: Retrieve comprehensive company information and financial metrics
- **Historical Data**: Access daily stock price history with customizable time ranges
- **Favorite Stocks**: Save and manage a personalized watchlist of favorite stocks
- **Caching**: Built-in caching mechanism for improved performance
- **H2 Database**: In-memory database for storing favorite stocks with H2 console access

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 4.0.2**
- **Spring Data JPA**
- **Spring Web MVC**
- **Spring Cache**
- **H2 Database**
- **MySQL Connector** (optional)
- **Lombok**
- **Maven**
- **Alpha Vantage API**

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Alpha Vantage API key (free tier available)

## 🚀 Quick Start

### 1. Clone the repository
```bash
git clone <repository-url>
cd stockTracker
```

### 2. Configure Alpha Vantage API Key

Get your free API key from [Alpha Vantage](https://www.alphavantage.co/support/#api-key) and update the `application.properties` file:

```properties
alpha.vantage.api.key=YOUR_API_KEY_HERE
```

### 3. Run the application
```bash
./mvnw spring-boot:run
```

Or using Maven directly:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📊 API Endpoints

### Stock Information
- `GET /api/v1/stocks/{symbol}` - Get current stock quote
- `GET /api/v1/stocks/{symbol}/overview` - Get stock overview and company information
- `GET /api/v1/stocks/{symbol}/history?days={days}` - Get historical stock data (default: 30 days)

### Favorite Stocks
- `POST /api/v1/stocks/favorites` - Add a stock to favorites
  ```json
  {
    "symbol": "AAPL"
  }
  ```
- `GET /api/v1/stocks/favorites` - Get all favorite stocks with current prices

### Database Console
- `GET /h2-console` - Access H2 database console (URL: `jdbc:h2:file:./data/stocktracker`, Username: `sa`, Password: empty)

## 🏗️ Project Structure

```
src/main/java/com/example/stocktracker/
├── StockTrackerApplication.java     # Main application class
├── client/
│   └── StockClient.java             # Alpha Vantage API client
├── config/
│   └── RestTemplateConfig.java      # RestTemplate configuration
├── controller/
│   └── StockController.java        # REST API endpoints
├── dto/                             # Data Transfer Objects
├── entity/
│   └── FavoriteStock.java          # JPA entity for favorite stocks
├── exception/                       # Custom exception handlers
├── repository/
│   └── FavoriteStockRepository.java # JPA repository
└── service/
    └── StockService.java            # Business logic layer
```

## ⚙️ Configuration

### Application Properties

Key configuration options in `src/main/resources/application.properties`:

```properties
# Alpha Vantage API
alpha.vantage.base.url=https://www.alphavantage.co/query
alpha.vantage.api.key=YOUR_API_KEY

# Database Configuration (H2)
spring.datasource.url=jdbc:h2:file:./data/stocktracker
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Cache Configuration
spring.cache.type=simple
```

### Database Switch

To switch from H2 to MySQL, update the database configuration:

```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/stocktracker
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

## 🧪 Testing

Run the test suite:
```bash
./mvnw test
```

Or using Maven directly:
```bash
mvn test
```

## 📝 Example Usage

### Get Stock Quote
```bash
curl http://localhost:8080/api/v1/stocks/AAPL
```

### Get Stock Overview
```bash
curl http://localhost:8080/api/v1/stocks/AAPL/overview
```

### Get Historical Data
```bash
curl http://localhost:8080/api/v1/stocks/AAPL/history?days=30
```

### Add to Favorites
```bash
curl -X POST http://localhost:8080/api/v1/stocks/favorites \
  -H "Content-Type: application/json" \
  -d '{"symbol": "AAPL"}'
```

### Get Favorite Stocks
```bash
curl http://localhost:8080/api/v1/stocks/favorites
```

## 🔧 Development

### Building the Application
```bash
./mvnw clean package
```

### Running with Specific Profile
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Code Style
This project uses Lombok to reduce boilerplate code. Make sure you have the Lombok plugin installed in your IDE.

## 📝 API Rate Limits

The Alpha Vantage free API tier has the following limitations:
- 5 calls per minute
- 500 calls per day

The application includes caching to minimize API calls and improve performance.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- [Alpha Vantage](https://www.alphavantage.co/) for providing the stock market API
- [Spring Boot](https://spring.io/projects/spring-boot) for the robust framework
- [H2 Database](https://www.h2database.com/) for the lightweight database solution
