-- Music Store Database Initialization Script

-- Grant privileges to the user
GRANT ALL PRIVILEGES ON musicstore.* TO 'musicstore_user'@'%';
FLUSH PRIVILEGES;

-- Use the database
USE musicstore;

-- This file is executed when the MySQL container is first created
-- Tables will be automatically created by Spring Boot JPA with ddl-auto=update
