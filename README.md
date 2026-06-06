# BookStoreApplication

A simple Spring Boot based Book Store Application that allows users to place book orders through REST APIs. The application supports order creation, retrieval, asynchronous processing, and automatic email notifications for order confirmation.

## Features

* Create book orders using REST APIs
* Retrieve order details using GET APIs
* Place new orders using POST APIs
* Automatic order confirmation emails
* Asynchronous email processing using `@Async`
* Environment specific configuration using Spring Profiles
* Tested using Postman

## Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Mail
* Spring Profiles
* Asynchronous Processing (`@Async`)
* Maven
* Postman

## How to Run

1. Clone the repository
2. Configure email credentials in `application.properties`
3. Run the Spring Boot application
4. Test APIs using Postman

## Future Improvements

* Database integration (MySQL)
* User authentication and authorization
* Book inventory management
* Order history tracking
* Swagger API documentation
