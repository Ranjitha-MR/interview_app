# interview_app
SpringBoot API application with React UI

H2 database is used as file datasource.

PRE Requisites 
---------------------------------------------------------------------------------------------------------------------
C:\Users\Admin>node -v
v26.15.1

C:\Users\Admin>npm -v
11.21.3

C:\Users\Admin>java -version
openjdk version "21.0.13.1" 2026-11-17 LTS
OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS, mixed mode, sharing)

Test application
---------------------------------------------------------------------------------------------------------------------
download code and start application.
command to start Spring application - http://localhost:8080

for H2 console 
http://localhost:8080/h2-console
Field	Value Driver Class(org.h2.Driver), JDBC URL	(jdbc:h2:file:./data/product_db), User Name	(sa), Password (Leave blank)
You can execute: SELECT * FROM products;

Test API in Postman
GET request: http://localhost:8080/api/products/search?page=0&size=10
GET request: http://localhost:8080/api/products/search?name=alpha&category=TOOLS&page=0&size=10
GET request: http://localhost:8080/api/products/search?name=alpha&page=0&size=10


React app
---------------------------------------------------------------------------------------------------------------------
1. download the code and run npm install
2. cd product-search-ui
3. npm run dev
4. http://localhost:5173/



additional records can be generated using below 
---------------------------------------------------------------------------------------------------------------------

INSERT INTO products (name, category, price, active)
SELECT
    'Product ' || X,
    CASE MOD(X, 3)
        WHEN 0 THEN 'TOOLS'
        WHEN 1 THEN 'OFFICE'
        ELSE 'ELECTRONICS'
    END,
    100 + MOD(X, 1000),
    TRUE
FROM SYSTEM_RANGE(1, 50000);
