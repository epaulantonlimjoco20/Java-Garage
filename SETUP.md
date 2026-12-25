# Application setup

![Garage preview](Preview.png)

Swing customer lookup, service and repair management. Run from this folder with JDK 23. Put JavaMail 1.6.2, javax.activation 1.2.0, Microsoft JDBC for SQL Server (JRE 11 variant) and H2 2.3.232 in lib. H2 is only for the isolated lookup test.

    javac -encoding UTF-8 -cp "lib/*" -d out src/project/*.java tests/LookupTest.java
    java -cp "out;lib/*" project.LookupTest
    java -cp "out;lib/*" project.MainWindow

The Windows commands above use semicolon classpaths. Configure GARAGE_DB_URL, GARAGE_DB_USERNAME and GARAGE_DB_PASSWORD locally for a compatible SQL Server development database. The original database and a complete schema are not included. GARAGE_MAIL_FROM and GARAGE_MAIL_PASSWORD are optional. Without them email delivery is disabled. The app uses fallback fonts. Do not redistribute trial fonts.

Verified compilation, customer window rendering and three synthetic lookup cases. SQL Server operations, email, repair tracking and admin workflows still need integration testing. Customer ID and email alone are insufficient authentication for production use.
