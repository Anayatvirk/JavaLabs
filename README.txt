JAVA LABS (Labs 1 to 20)  -  Programming in Java

HOW TO OPEN IN ECLIPSE
1. File > Import > General > Existing Projects into Workspace
2. Choose this folder (or the zip file) and click Finish.
3. Every lab is in its own package: src/lab01 ... src/lab20
4. Right click a lab file > Run As > Java Application.

LABS 10 TO 16 (JDBC) - ONE TIME SETUP
1. Install MySQL and run database_setup.sql (creates database "college").
2. Download MySQL Connector/J (the .jar file) from mysql.com.
3. In Eclipse: right click project > Build Path > Configure Build Path >
   Libraries > Classpath > Add External JARs > select the connector jar.
4. In each JDBC file, change the 3 lines at the top if needed:
      URL = "jdbc:mysql://localhost:3306/college"
      USER = "root"
      PASSWORD = "root"

LABS 11 AND 13 take input from the keyboard (type in the Eclipse Console).
LAB 20 reads students.csv from the project root folder (already provided).
