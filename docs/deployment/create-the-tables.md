# Create the tables

Create Cloudeko IAM's tables, and the tables of the OpenFGA service that holds the grants, before Cloudeko IAM writes its first
declaration.

## Before you begin

- A PostgreSQL, MariaDB, SQL Server or SQLite database.
- Flyway, with the module of your database, such as `org.flywaydb:flyway-database-postgresql`, or another tool that
  runs SQL migrations.

Cloudeko IAM does not store your application's resources, so your types need no tables in Cloudeko IAM. Your application keeps
its resources in its own tables, with its own migrations.

## Create Cloudeko IAM's tables

The JAR holds Cloudeko IAM's migrations under `cloudeko/iam/migration`: one directory per migration, and in it one directory per
database, `postgresql`, `mariadb`, `sqlserver` and `sqlite`.

1. Run the migrations of your database, with a history table of their own:

   ```java
   Flyway.configure()
       .dataSource("jdbc:postgresql://localhost:5432/app", "app", "secret")
       .locations("classpath:cloudeko/iam/migration/**/postgresql")
       .table("iam_schema_history")
       .baselineOnMigrate(true)
       .load()
       .migrate();
   ```

2. Run them again after each upgrade of Cloudeko IAM, which can add migrations.

## Create the tables of OpenFGA

Cloudeko IAM keeps its grants in an OpenFGA service, through a client of OpenFGA's gRPC API. With Cloudeko OpenFGA, which Cloudeko IAM
depends on, the grants live in the same database. Run Cloudeko OpenFGA's migrations the same way, with their own history
table:

```java
Flyway.configure()
    .dataSource("jdbc:postgresql://localhost:5432/app", "app", "secret")
    .locations("classpath:cloudeko/openfga/migration/**/postgresql")
    .table("openfga_schema_history")
    .baselineOnMigrate(true)
    .load()
    .migrate();
```

With an OpenFGA server in place of Cloudeko OpenFGA, skip this step: the server keeps its own tables.

## Verify

The database has the nine tables `iam_account`, `iam_declaration`, `iam_factor`, `iam_exchange`,
`iam_identifier`, `iam_key`, `iam_key_version`, `iam_node` and `iam_session`, all empty, and
`iam_schema_history` lists each migration as a success. Without the tables, every call of Cloudeko IAM fails with
`INTERNAL`. See [Troubleshooting deployment](troubleshooting-deployment.md#internal-error).

## Related

- [Tables](tables.md)
- [Serve the services](serve-the-services.md)
- [Cloudeko OpenFGA](https://github.com/cloudeko/cloudeko-openfga)
