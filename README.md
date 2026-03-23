# Weather Backend Application

This project is a Java backend application built using Maven and deployed on Tomcat. It provides weather data based on a given zipcode and includes a feature toggle to control the availability of the weather API.

## Project Structure

```
weather-backend-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           ├── WeatherServlet.java
│   │   │           ├── WeatherService.java
│   │   │           └── FeatureToggle.java
│   │   └── resources
│   │       └── feature-toggle.yaml
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── WeatherServiceTest.java
├── pom.xml
└── README.md
```

## Features

- **Weather API Integration**: The application makes downstream API calls to fetch weather data based on the provided zipcode.
- **Feature Toggle**: A YAML-based toggle file controls the availability of the weather feature. If the toggle is off, the API will return a "feature not available" error.

## Setup Instructions

1. **Clone the Repository**: 
   ```
   git clone <repository-url>
   cd weather-backend-app
   ```

2. **Build the Project**: 
   Use Maven to build the project.
   ```
   mvn clean install
   ```

3. **Deploy on Tomcat**: 
   Deploy the generated WAR file located in the `target` directory to your local Tomcat server.

4. **Run the Application**: 
   Access the application at `http://localhost:8080/weather-backend-app`.

## Usage

To get the weather data, send a GET request to the following endpoint:
```
http://localhost:8080/weather-backend-app/weather?zipcode={zipcode}
```

Replace `{zipcode}` with the desired zipcode.

## Feature Toggle

The feature toggle is controlled via the `src/main/resources/feature-toggle.yaml` file. Modify the `weatherFeatureEnabled` entry to enable or disable the weather API feature.

## Testing

Unit tests for the `WeatherService` class are located in `src/test/java/com/example/WeatherServiceTest.java`. Run the tests using:
```
mvn test
```

## Dependencies

The project uses the following dependencies:
- Servlet API
- Other necessary libraries for making HTTP requests and handling JSON responses.

## License

This project is licensed under the MIT License. See the LICENSE file for more details.