# interview_app
SpringBoot API application with React UI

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
command to start Spring application - http://localhost:8080

for H2 console 
http://localhost:8080/h2-console
Field	Value Driver Class(org.h2.Driver), JDBC URL	(jdbc:h2:file:./data/employee_db), User Name	(sa), Password (Leave blank)
You can execute: SELECT * FROM EMPLOYEE;

Test API in Postman
GET request: http://localhost:8080/api/employees?name=Raj
