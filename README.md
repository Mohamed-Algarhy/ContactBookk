# Contact Book Management System

Java Swing + Microsoft SQL Server Express + JDBC. Open this Maven project in NetBeans using **File > Open Project** and select the folder containing `pom.xml`.

## Required design patterns implemented
1. **Singleton (mandatory):** `database/DatabaseConnection.java` provides one shared JDBC connection manager.
2. **Factory (mandatory):** `factory/ContactFactory.java` creates `PersonalContact` or `BusinessContact`.
3. **Observer:** `observer/ContactSubject.java` notifies `MainFrame` after successful database changes so the table refreshes.
4. **Prototype:** `model/Contact.java` implements `clone()`. The **Duplicate Selected** button clones the selected contact, then lets the user review/edit the copy before saving it as a new database row.
5. **Decorator:** `decorator/FavoriteContactDecorator.java` adds a star to favorite contact names in the table without changing the underlying Contact object.

## SQL Server Express setup
1. In SSMS connect to ` .\\SQLEXPRESS` (without the leading space).
2. Open and execute `database/contactbook.sql`.
3. Configure SQL Server Authentication / Mixed Mode and use a SQL login with a password. The application currently uses SQL authentication.
4. Set these Windows environment variables before launching NetBeans:
   - `CONTACT_DB_HOST=localhost`
   - `CONTACT_DB_INSTANCE=SQLEXPRESS`
   - `CONTACT_DB_NAME=ContactBookDB`
   - `CONTACT_DB_USER=your_sql_login`
   - `CONTACT_DB_PASSWORD=your_sql_password`
5. Ensure TCP/IP is enabled for SQL Server Express. SQL Server Browser may be required for named-instance discovery. Alternatively configure a fixed TCP port and adjust the JDBC URL in `DatabaseConnection.java`.

Do not commit real database passwords to source control.

## Run
- JDK 17 or later.
- NetBeans with Maven support.
- Open the project folder containing `pom.xml`.
- Allow Maven to download the Microsoft SQL Server JDBC driver.
- Run `com.contactbook.Main`.
