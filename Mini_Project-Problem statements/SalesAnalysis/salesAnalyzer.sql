/* 
   Database for Online Store
   Created by: Student
*/

-- First, create the Customers table
CREATE TABLE Customers (
    customer_id INT PRIMARY KEY,
    name VARCHAR(100),
    city VARCHAR(100)
);

-- Next, create the Products table
CREATE TABLE Products (
    product_id INT PRIMARY KEY,
    name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10, 2)
);

-- Create the Orders table
-- It has a foreign key to link to Customers
CREATE TABLE Orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    FOREIGN KEY (customer_id) REFERENCES Customers(customer_id)
);

-- Create the Order_Items table
-- This links orders and products together
CREATE TABLE Order_Items (
    order_id INT,
    product_id INT,
    quantity INT,
    PRIMARY KEY (order_id, product_id),
    FOREIGN KEY (order_id) REFERENCES Orders(order_id),
    FOREIGN KEY (product_id) REFERENCES Products(product_id)
);

-- Insert some test data so I can test my queries
INSERT INTO Customers VALUES (1, 'John Doe', 'New York');
INSERT INTO Customers VALUES (2, 'Jane Smith', 'Los Angeles');
INSERT INTO Customers VALUES (3, 'Mike Johnson', 'Chicago');
INSERT INTO Customers VALUES (4, 'Emily Davis', 'Houston'); -- She hasn't ordered anything yet

INSERT INTO Products VALUES (101, 'Gaming Laptop', 'Electronics', 1500.00);
INSERT INTO Products VALUES (102, 'Wireless Mouse', 'Electronics', 25.00);
INSERT INTO Products VALUES (103, 'Coffee Maker', 'Home Appliances', 80.00);
INSERT INTO Products VALUES (104, 'Office Chair', 'Furniture', 120.00);

INSERT INTO Orders VALUES (1001, 1, '2023-01-15');
INSERT INTO Orders VALUES (1002, 2, '2023-01-20');
INSERT INTO Orders VALUES (1003, 1, '2023-02-05');
INSERT INTO Orders VALUES (1004, 3, '2023-02-12');

INSERT INTO Order_Items VALUES (1001, 101, 1);
INSERT INTO Order_Items VALUES (1001, 102, 1);
INSERT INTO Order_Items VALUES (1002, 104, 2);
INSERT INTO Order_Items VALUES (1003, 103, 1);
INSERT INTO Order_Items VALUES (1004, 102, 3);

-- ==========================================
-- Key Tasks / Queries
-- ==========================================

-- Task 1: Find top-selling products
-- I am joining Products and Order_Items and summing the quantity
SELECT p.name, SUM(oi.quantity) AS total_sold
FROM Products p
JOIN Order_Items oi ON p.product_id = oi.product_id
GROUP BY p.name
ORDER BY total_sold DESC;

-- Task 2: Identify most valuable customers
-- Calculating total spent by multiplying quantity and price
SELECT c.name, SUM(oi.quantity * p.price) AS total_spent
FROM Customers c
JOIN Orders o ON c.customer_id = o.customer_id
JOIN Order_Items oi ON o.order_id = oi.order_id
JOIN Products p ON oi.product_id = p.product_id
GROUP BY c.name
ORDER BY total_spent DESC;

-- Task 3: Monthly revenue calculation
-- Grouping by the year and month of the order date
SELECT YEAR(o.order_date) AS order_year, MONTH(o.order_date) AS order_month, SUM(oi.quantity * p.price) AS revenue
FROM Orders o
JOIN Order_Items oi ON o.order_id = oi.order_id
JOIN Products p ON oi.product_id = p.product_id
GROUP BY YEAR(o.order_date), MONTH(o.order_date)
ORDER BY order_year, order_month;

-- Task 4: Category-wise sales analysis
-- Grouping by category to see which one makes the most money
SELECT p.category, SUM(oi.quantity * p.price) AS total_sales
FROM Products p
JOIN Order_Items oi ON p.product_id = oi.product_id
GROUP BY p.category
ORDER BY total_sales DESC;

-- Task 5: Detect inactive customers
-- Using a LEFT JOIN to find customers who do not have any matching orders
SELECT c.customer_id, c.name, c.city
FROM Customers c
LEFT JOIN Orders o ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;
