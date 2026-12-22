# Contact Book Management System

Java Swing + Microsoft SQL Server Express + JDBC. Open this Maven project in NetBeans using **File > Open Project** and select the folder containing `pom.xml`.

## Required design patterns implemented
1. **Singleton (mandatory):** `database/DatabaseConnection.java` provides one shared JDBC connection manager.
2. **Factory (mandatory):** `factory/ContactFactory.java` creates `PersonalContact` or `BusinessContact`.
3. **Observer:** `observer/ContactSubject.java` notifies `MainFrame` after successful database changes so the table refreshes.
4. **Prototype:** `model/Contact.java` implements `clone()`. The **Duplicate Selected** button clones the selected contact, then lets the user review/edit the copy before saving it as a new database row.
5. **Decorator:** `decorator/FavoriteContactDecorator.java` adds a star to favorite contact names in the table without changing the underlying Contact object.

## SQL Server Express setup
1. In SSMS connect to ` .\SQLEXPRESS` (without the leading space).
2. Open and execute `database/contactbook.sql`.
3. Enable SQL Server Authentication / Mixed Mode and create or enable a SQL login (for example `sa`) with a password, or update the app to use credentials for an existing SQL login.
4. Set Windows environment variables before launching NetBeans: `CONTACT_DB_HOST=localhost`, `CONTACT_DB_INSTANCE=SQLEXPRESS`, `CONTACT_DB_NAME=ContactBookDB`, `CONTACT_DB_USER=sa`, `CONTACT_DB_PASSWORD=your_actual_password`.
5. Ensure SQL Server Express TCP/IP is enabled if connecting through JDBC. The project JDBC URL uses `instanceName=SQLEXPRESS`; SQL Server Browser may be needed for named-instance discovery.

Do not use the sample password in production.

## Run
- JDK 17 or later.
- NetBeans with Maven support.
- Run the Maven project main class `com.contactbook.Main`.
- Maven downloads the Microsoft SQL Server JDBC driver from `pom.xml`.
