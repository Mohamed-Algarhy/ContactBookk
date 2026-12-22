# Contact Book Management System – Project Documentation

## 1. Introduction
A desktop contact manager built with Java Swing and Microsoft SQL Server. It supports adding, editing, deleting, duplicating, listing, and searching personal and business contacts.

## 2. Technologies
- Java 17
- Java Swing GUI
- Microsoft SQL Server Express
- JDBC (Microsoft SQL Server JDBC Driver)
- Maven / NetBeans

## 3. Main features
- Add, edit, and delete contacts.
- Search by name, phone, or email.
- Categorize contacts and mark favorites.
- Duplicate an existing contact using the Prototype Pattern, review the copied fields, and save it as a new record.
- Automatically refresh the contacts table after successful database changes.

## 4. Architecture and class descriptions
- `Main`: application entry point; creates the Swing window on the Event Dispatch Thread.
- `model.Contact`: contact data model; includes clone support for Prototype.
- `model.PersonalContact`: specialized personal contact.
- `model.BusinessContact`: specialized business contact.
- `model.ContactType`: enum distinguishing PERSONAL and BUSINESS.
- `database.DatabaseConnection`: Singleton JDBC connection manager.
- `repository.ContactRepository`: DAO/repository containing SQL CRUD statements and row mapping.
- `factory.ContactFactory`: creates the correct Contact subclass.
- `controller.ContactController`: coordinates UI requests, repository operations, factory creation, searching, and observer notification.
- `observer.ContactObserver`: observer interface for components interested in contact changes.
- `observer.ContactSubject`: stores observers and notifies them after successful changes.
- `view.MainFrame`: main Swing window; displays and searches contacts and observes changes.
- `view.ContactDialog`: reusable add/edit/duplicate dialog with input validation.
- `decorator.ContactPresentation`: component interface for contact display labels.
- `decorator.BasicContactPresentation`: basic display implementation.
- `decorator.ContactDecorator`: abstract wrapper that delegates to another presentation.
- `decorator.FavoriteContactDecorator`: adds a star marker to favorite contact names.

## 5. Design patterns and justification

### 5.1 Singleton (Mandatory)
**Classes:** `DatabaseConnection`.
**Implementation:** private constructor, one static final instance, and `getInstance()`. The connection is opened lazily and reused while valid.
**Justification:** centralizes JDBC connection configuration and avoids creating multiple connection-manager objects throughout this small desktop application.

### 5.2 Factory (Mandatory)
**Classes:** `ContactFactory`, `PersonalContact`, `BusinessContact`.
**Implementation:** `ContactFactory.createContact()` chooses the concrete subclass based on `ContactType`.
**Justification:** the controller does not need to know which concrete subclass to instantiate; object creation is centralized.

### 5.3 Observer (Selected Pattern 1)
**Classes:** `ContactSubject`, `ContactObserver`, `MainFrame`.
**Implementation:** MainFrame registers as an observer. After a successful insert, update, or delete, the controller calls `notifyObservers()`, and MainFrame reloads the table.
**Justification:** separates data-change events from the UI refresh behavior and keeps the table synchronized after database operations.

### 5.4 Prototype (Selected Pattern 2)
**Class:** `Contact` (implements `Cloneable`).
**Implementation:** `clone()` returns a new Contact object containing the same field values. The Duplicate Selected button clones the selected contact, resets its ID, adds a copy suffix, and opens the dialog so the user can adjust the values before inserting a new row.
**Justification:** creates a new contact based on an existing object's state without rebuilding every field manually. Resetting the ID ensures the database generates a new primary key.

### 5.5 Decorator (Selected Pattern 3)
**Classes:** `ContactPresentation`, `BasicContactPresentation`, `ContactDecorator`, `FavoriteContactDecorator`.
**Implementation:** the favorite decorator wraps a basic contact presentation and adds a star to its display name. The original Contact model and database values remain unchanged.
**Justification:** adds optional display behavior dynamically without modifying Contact or creating subclasses for every display variation.

## 6. Database design
Database: `ContactBookDB`. Table: `dbo.Contacts`. Columns: `ContactId` (identity primary key), `FullName`, `Phone` (unique), `Email`, `Category`, `ContactType`, and `IsFavorite`. See `database/contactbook.sql`.

## 7. Setup and execution
1. Install JDK 17+ and NetBeans.
2. Install SQL Server Express and SSMS.
3. Connect in SSMS using ` .\SQLEXPRESS` (without the leading space).
4. Execute `database/contactbook.sql`.
5. Configure SQL Server Authentication and set environment variables `CONTACT_DB_HOST`, `CONTACT_DB_INSTANCE`, `CONTACT_DB_NAME`, `CONTACT_DB_USER`, and `CONTACT_DB_PASSWORD`.
6. In NetBeans choose File > Open Project and select the folder containing `pom.xml`.
7. Allow Maven to download dependencies and run `com.contactbook.Main`.

## 8. Testing checklist
- Connect to SQL Server Express.
- Add personal and business contacts.
- Verify duplicate phone numbers are rejected by the database.
- Edit and delete contacts.
- Search by name, phone, and email.
- Duplicate a contact and verify the copy receives a new database ID.
- Mark a contact favorite and verify the star is displayed.
- Verify the table refreshes after successful database changes.

## 9. Scope note
The three additional patterns selected from the instructor's list are Observer, Prototype, and Decorator. Strategy and Command have been removed so the submission clearly matches the revised requested pattern set.
