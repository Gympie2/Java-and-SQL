/*
SELECT * FROM Customers
WHERE NOT Country = 'Spain';
 */

//Selects only the customers that are NOT from Spain

//In the example above, the NOT operator is used in combination with the = operator
//The NOT operator is also used in combination with other operators to exclude data, such as:
//NOT LIKE
//NOT BETWEEN
//NOT IN
//IS NOT NULL
//NOT EXIST

//Select customers that does not start with the letter 'A':

/*
SELECT * FROM Customers
WHERE CustomerName NOT LIKE 'A%';
 */

//There are two wildcards often used in conjunction with the NOT LIKE operator:
//A percent sign % - represents zero, one, or multiple characters
//A underscore sign _ - represents a single character

//Select customers with a customerID not between 10 and 60:

/*
SELECT * FROM Customers
WHERE CustomerID NOT BETWEEN 10 AND 60;
 */

//The NOT BETWEEN operator is used in the WHERE clause to select rows where a value falls outside a specified inclusive range.
//The NOT BETWEEN operator can be used with numeric, text, or date values.

//Select customers that are not from Paris or London:

/*
SELECT * FROM Customers
WHERE City NOT IN ('Paris', 'London');
 */

//The NOT IN operator is used in the WHERE clause to exclude rows that match any value in a specified list or a subquery result set.

//Select customers with a CustomerId not greater than 50:

/*
SELECT * FROM Customers
WHERE NOT CustomerID > 50;
 */

//In SQL, the "NOT Greater Than" condition is most often expressed with the standard greater than or equal to (>=) operator.

//Select customers with a CustomerID not less than 50:

/*
SELECT * FROM Customers
WHERE NOT CustomerID < 50;
 */

//In SQL, the "NOT Less Than" condition is most often expressed with the standard less than or equal to (<=) operator.
