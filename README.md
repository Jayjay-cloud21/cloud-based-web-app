# Cloud-Based Full Stack Web Application

A cloud-native full-stack system using AWS services including S3, EC2, ECS, Lambda, API Gateway, and DynamoDB.

## 📌 Overview

This project is a cloud-based full-stack web application that allows users to interact with a frontend hosted on AWS S3, communicate with backend services deployed on AWS EC2 and AWS ECS, and execute serverless functions using AWS Lambda through API Gateway integration. Data is stored and managed using AWS DynamoDB.

## 🏗 Architecture

- Frontend: AWS S3 (Static Website Hosting)
- Backend: Java Spring Boot on AWS EC2 and AWS ECS
- Serverless: AWS Lambda via API Gateway
- Database: AWS DynamoDB
- API Layer: AWS API Gateway

## 🛠 Tech Stack

- Frontend: HTML, CSS, JavaScript
- Backend: Java Spring Boot
- Cloud: AWS (S3, EC2, Lambda, API Gateway, DynamoDB, ECS)
- API Design: REST / Serverless handlers via API Gateway

## 🧑‍💻 My Contributions

### Frontend & Deployment
- Developed the entire frontend using HTML, CSS, and JavaScript
- Deployed static frontend to AWS S3

### Backend Deployment (AWS EC2)
- Packaged the Spring Boot application into an executable JAR file
- Connected to an AWS EC2 instance using PuTTY (SSH)
- Transferred application artifacts to the server using WinSCP
- Configured AWS credentials on the instance to enable access to AWS services
- Deployed and executed the Spring Boot backend on EC2
- Integrated the deployed backend with the frontend and AWS cloud services

### Serverless & API Layer
- Developed AWS Lambda functions for serverless operations
- Configured AWS API Gateway to map frontend requests to Lambda handlers
- Designed and tested API endpoints used by the frontend

### Collaboration
- Worked in a 2-person team using Git for version control and feature coordination

## 📸 Screenshots

### Frontend (S3 Hosted Website)

Static frontend application developed using HTML, CSS, and JavaScript and hosted on AWS S3 for public access.

![Home Page](contributions/home.png)

### Backend (EC2)

Spring Boot backend deployed to an AWS EC2 instance and accessed via SSH using PuTTY.

![EC2 Instance Running](contributions/EC2.png)

### Serverless (AWS Lambda)

AWS Lambda function responsible for handling subscription-related operations and processing requests from the frontend.

![Lambda Function](contributions/lambda.png)

### API Gateway

API Gateway configuration showint GET and POST endpoints to the appropriate Lambda functions.

![API Gateway Routes](contributions/APIGateway.png)

### Database (DynamoDB)

DynamoDB table containing subscribed song records, demonstrating successful storage and retrieval of user subscription data through the serverless backend.

![DynamoDB Table](contributions/dynamoDB.png)
