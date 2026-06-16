//The INSERT INTO statement is used to insert new records in a table.
//INSERT INTO can be written in two ways:

/*
INSERT INTO table_name (column1, column2, column3, ...)
VALUES (value1, value2, value3, ...);
 */

//If you insert values for ALL the columns of the table, you can omit the column names.
//However, the order of the values must be in the same order as the columns in the table:

/*
INSERT INTO table_name
VALUES (value1, value2, value3, ...);
 */

//We'll insert for ALL the values of the table here:

/*
INSERT INTO Customers
VALUE ('Cardinal', 'Tom B. Erichsen', 'Skagen 21', 'Stavanger', '4006', 'Norway');
 */

//The table would look such as this:
//CustomerID	CustomerName   ContactName	   Address	    City	  PostalCode	Country
//   92	         Cardinal	  Tom B. Erichsen	Skagen 21  Stavanger	4006	     Norway

//The CustomerID is an automatic increment which will be automatically generated when a new record is inserted.

//Here we'll insert values in specific columns of the table:

/*
INSERT INTO Customers (CustomerName, City, Country)
VALUES ('Cardinal', 'Stavanger', 'Norway');
 */

//The table would look like this:
//CustomerID	CustomerName	ContactName	 Address	City	PostalCode	Country
//  92	         Cardinal	       null	       null	  Stavanger	   null	     Norway

//To insert multiple rows of data, we use the same INSERT INTO statement, but with multiple values:
//The following SQL inserts three new records in the "Customers" table:

/*
INSERT INTO Customers (CustomerName, ContactName, Address, City, PostalCode, Country)
VALUES
('Cardinal', 'Tom B. Erichsen', 'Skagen 21', 'Stavanger', '4006', 'Norway'),
('Greasy Burger', 'Per Olsen', 'Gateveien 15', 'Sandnes', '4306', 'Norway'),
('Tasty Tee', 'Finn Egan', 'Streetroad 19B', 'Liverpool', 'L1 0AA', 'UK');
 */

//Always separate each set of value with a ( , ) Comma