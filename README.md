## Micronaut Demo APIs

This is a demo project built with Micronaut that exposes simple REST APIs including authentication, hello endpoints, and user-related endpoints with custom exceptions. This README provides instructions to run, test, and understand the API endpoints.


## Project Overview

    This project demonstrates:
        - JWT-based authentication
        - Basic REST endpoints (/hello, /hello/config, /hello/translation)
        - User-related endpoints (/users/count, /users/custom-exception)
        - Custom exception handling in Micronaut
        - It is suitable for understanding how to structure a simple Micronaut project with security and exception handling.

## Prerequisites

    Java 17+ (or compatible version)    
    Micronaut 3.x     
    H2 DB
    Maven     
    Postman (for API testing), (login.json) file in the root folder   
    Running the Project

## Build the project:

    ./mvnw clean install
    
    Run the project:
    
    ./mvnw mn:run
    
    The application will start at http://localhost:8080


## API Endpoints
        Public Endpoints
        Endpoint	        Method	Description
        /hello	            GET	    Returns a simple greeting message
        /hello/config	    GET	    Returns configuration details
        /hello/translation	GET	    Returns translated greetings

        Secured Endpoints (JWT required)
        Endpoint	            Method	Description
        /login	                POST	Authenticate user and retrieve JWT token
        /users/count	        GET	    Returns the number of users (requires JWT)
        /users/status	        GET	    Returns the custom claims set in the jwt
        /users/custom-exception	GET	    Endpoint to demonstrate custom exception handling
        

## To access secured endpoints:

    Make a POST request to /login with the following body:
    
    {
        "username": "hello@sm.com",
        "password": "hello"
    }
    
    The response will contain a JWT token:
    
    {
        "access_token": "<JWT_TOKEN>"
    }

## Use this token in the Authorization header for secured requests:

    Authorization: Bearer <JWT_TOKEN>
    Testing the APIs with Postman

## Import the Postman collection from Micronaut Demo APIs login.json.

    - Set the environment variable baseUrl to http://localhost:8080.

    - Start by calling the Login endpoint to retrieve the JWT token. 
      Postman automatically saves the token in the collection variable accessToken.

    - Call secured endpoints (/users/count, /users/custom-exception) using the saved token.

    - Custom Exceptions
        The /users/custom-exception endpoint demonstrates Micronaut custom exception handling:

    - Throws a custom exception when a specific condition occurs

