# Product Hibernate Maven Project

## Task
Develop a Maven Hibernate project using a persistent object on a Product entity class.

## Package
Both classes are in:

```text
com.klef.fsad.exam
```

## Classes
- `Product.java`
- `ClientDemo.java`

## Database
Database name:

```text
fsadendexam
```

Create database in MySQL:

```sql
CREATE DATABASE fsadendexam;
```

## MySQL Configuration
Open:

```text
src/main/resources/hibernate.cfg.xml
```

Change username/password if required:

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">root</property>
```

## Operations Included

### I. Insert Product
The Product ID is generated automatically using:

```java
@GeneratedValue(strategy = GenerationType.IDENTITY)
```

### II. Update Product Based on ID
The `ClientDemo` class updates fields such as:

```text
Name
Status
```

based on Product ID.

## Run the Project

Open the project in Eclipse / Spring Tool Suite / IntelliJ as a Maven project.

Run:

```text
ClientDemo.java
```

Expected output:

```text
Product Inserted Successfully
Generated Product ID: 1
Product Updated Successfully
```

## Note
If product ID 1 is not available, change this line in `ClientDemo.java`:

```java
updateProduct(sessionFactory, 1, "Updated Laptop", "Out of Stock");
```
