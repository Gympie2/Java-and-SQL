/*
SELECT * FROM Customers
WHERE Country = 'Spain' OR Country = 'Germany';
 */

//OR inputs display a record if **ANY** of the values are true
//At least one condition must be true

/*
SELECT * FROM Customers
WHERE City = 'Berlin' OR CustomerName LIKE 'G%' OR Country = 'Norway';
 */

//The AND operator displays a record if all the conditions are TRUE.
//The OR operator displays a record if any of the conditions are TRUE.

//AND with OR can be combined:

/*
SELECT * FROM Customers
WHERE Country = 'Spain' AND (CustomerName LIKE 'G%' OR CustomerName LIKE 'R%');
 */

//Without parenthesis, the SQL above will return all customers from Spain that starts with a "G", plus all customers that starts with an "R", regardless of the country value:

/*
SELECT * FROM Customers
WHERE Country = 'Spain' AND (CustomerName LIKE 'G%' OR CustomerName LIKE 'R%');
 */