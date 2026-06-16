//If a field in a table is optional, it is possible to insert or update a record without adding any value to this field. This way, the field will be saved with a NULL value.
//A NULL value represents an unknown, missing, or inapplicable data in a database field. It is not a value itself, but a placeholder to indicate the absence of data.

//A NULL value is different from zero (0) or an empty string (''). A field with a NULL value is one that has been left blank upon record creation.

//It is not possible to test for NULL values with comparison operators, such as =, <, or <>.
//We will have to use the IS NULL and IS NOT NULL operators instead.

//IS NULL

/*
SELECT column_names
FROM table_name
WHERE column_name IS NULL;
 */

//IS NOT NULL

/*
SELECT column_names
FROM table_name
WHERE column_name IS NOT NULL;
 */

//The IS NULL operator is used to test for empty values (NULL values).
//The following SQL lists all customers with a NULL value in the "Address" field:

/*
SELECT CustomerName, ContactName, Address
FROM Customers
WHERE Address IS NULL;
 */

//Always use IS NULL to look for NULL values.

//The IS NOT NULL operator is used to test for non-empty values (NOT NULL values).
//The following SQL lists all customers with a value in the "Address" field:

/*
SELECT CustomerName, ContactName, Address
FROM Customers
WHERE Address IS NOT NULL;
 */