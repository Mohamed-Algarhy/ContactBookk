-- Run this script in SQL Server Management Studio (SSMS).
IF DB_ID(N'ContactBookDB') IS NULL CREATE DATABASE ContactBookDB;
GO
USE ContactBookDB;
GO
IF OBJECT_ID(N'dbo.Contacts', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.Contacts (
        ContactId INT IDENTITY(1,1) PRIMARY KEY,
        FullName NVARCHAR(100) NOT NULL,
        Phone NVARCHAR(30) NOT NULL,
        Email NVARCHAR(120) NULL,
        Category NVARCHAR(30) NOT NULL,
        ContactType NVARCHAR(20) NOT NULL,
        IsFavorite BIT NOT NULL CONSTRAINT DF_Contacts_IsFavorite DEFAULT 0,
        CONSTRAINT UQ_Contacts_Phone UNIQUE (Phone),
        CONSTRAINT CK_Contacts_Category CHECK (Category IN ('Family','Friends','Work','Other')),
        CONSTRAINT CK_Contacts_Type CHECK (ContactType IN ('PERSONAL','BUSINESS'))
    );
END;
GO
