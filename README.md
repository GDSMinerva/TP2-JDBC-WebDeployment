# Lab 2 – JDBC and Web Deployment (ISIMM ING1-GL)

- `TestJDBC/`: Java program using JDBC (PostgreSQL)
- `StudentWeb/`: web application deployed on Apache Tomcat
- `sql/create_db.sql`: script creating the database and the table

## How to run
1. Run `sql/create_db.sql` in PostgreSQL.
2. Replace `your_password` with your PostgreSQL password in `TestJDBC.java` and `students.jsp`.
3. TestJDBC (from the TestJDBC folder):
   javac -cp "lib/postgresql-42.7.15.jar" -d bin src/TestJDBC.java
   java -cp "bin;lib/postgresql-42.7.15.jar" TestJDBC
4. StudentWeb: copy the folder into the Tomcat `webapps` folder, start Tomcat, open http://localhost:8080/StudentWeb/