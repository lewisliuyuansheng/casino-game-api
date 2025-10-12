# Purpose

This project provides the REST API for Casino Games project

## System

- Java 21 with Maven
- SpringBoot 3.5.6
- H2Database
- JWT Authentication
- JUnit

## Start

- Git Clone project to local machine
  - `git clone https://github.com/lewisliuyuansheng/casino-game-api.git`
- Start Rest API project
  - Run Without Debug in VSCode (Ctrl + F5)
  - Run via command line
    - `mvn package`
    - `mvn spring-boot:run`
- API is running at localhost port 8080

## Verify API and Doc

- API Docs can be opened via http://localhost:8080/v3/api-docs
- Swagger UI can be opened via http://localhost:8080/swagger-ui/index.html

## Populate Games Data

- Json file is "./src/main/resource/static/casinogames.json"  
- Endpoint is "http://127.0.0.1:8080/api/games/upload", and this endpoint skips the authentication check for testing purpose
- Tools
  - using curl command as below
    - `curl.exe -X POST -F "file=@src\main\resources\static\casinogames.json" "http://127.0.0.1:8080/api/games/upload"`
  - or using PostMan to upload games json file via api, this file has 55 gaems with images Url
    - Key = file
    - Value = select file from local machine
- 55 games should be added into database

## Next Step

Run React Web Project from casino-game-web repository.
