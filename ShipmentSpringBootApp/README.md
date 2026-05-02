# Shipment Spring Boot Application

## Task
Develop a Spring Boot application using POST and PUT requests with JPA on a Shipment entity.

## Package
`com.klef.fsad.exam`

## Database
Database name: `fsadendexam`

Create database in MySQL:

```sql
CREATE DATABASE fsadendexam;
```

## Update MySQL Credentials
Open:

```text
src/main/resources/application.properties
```

Change username/password if needed:

```properties
spring.datasource.username=root
spring.datasource.password=root
```

## Run Project

```bash
mvn spring-boot:run
```

## Postman Testing

### 1. Add Shipment

Method:

```text
POST
```

URL:

```text
http://localhost:8080/shipment/add
```

Body -> raw -> JSON:

```json
{
  "shipmentId": 101,
  "name": "Mobile Shipment",
  "date": "2026-05-02",
  "status": "Pending",
  "sourceLocation": "Hyderabad",
  "destinationLocation": "Chennai",
  "weight": 12.5,
  "receiverName": "Santosh"
}
```

Expected Output:

```text
Shipment Added Successfully
```

### 2. Update Shipment

Method:

```text
PUT
```

URL:

```text
http://localhost:8080/shipment/update/101
```

Body -> raw -> JSON:

```json
{
  "name": "Laptop Shipment",
  "date": "2026-05-03",
  "status": "Delivered",
  "sourceLocation": "Hyderabad",
  "destinationLocation": "Bangalore",
  "weight": 18.0,
  "receiverName": "Ravi"
}
```

Expected Output:

```text
Shipment Updated Successfully
```
