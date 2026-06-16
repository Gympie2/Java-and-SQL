/*
SELECT * FROM Customers
WHERE Country = 'Spain' AND CustomerName LIKE 'G%;
 */

//Select all customers where Country is "Spain" AND CustomerName starts with the letter 'G'

/*
SELECT * FROM Customers
WHERE Country = 'Brazil'
AND City = 'Rio De Janeiro'
AND CustomerID = > 50;
 */

//with the AND input, **ALL** values must be true. OR is different:

/*
SELECT * FROM Customers
WHERE Country = 'Spain' AND (CustomerName LIKE G% OR CustomerName LIKE R%);
 */

//Selects the country Spain where all customers' name start with either a G or and R
//Without parenthesis, the SQL above will return all customers from Spain that starts with a "G", plus all customers that starts with an "R", regardless of the country value:

/*
SELECT * FROM Customers
WHERE Country = 'Spain' AND CustomerName LIKE G% OR CustomerName LIKE R%;
 */