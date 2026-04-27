CREATE DATABASE IF NOT EXISTS freshmart;
USE freshmart;
DROP TABLE IF EXISTS SalesTransactions;
DROP TABLE IF EXISTS Products;
DROP TABLE IF EXISTS Categories;
CREATE TABLE Categories (
    CategoryID INT PRIMARY KEY,
    CategoryName VARCHAR(50)
);
CREATE TABLE Products (
    ProductID INT PRIMARY KEY,
    ProductName VARCHAR(100),
    CategoryID INT,
    ExpiryDate DATE,
    StockCount INT,
    FOREIGN KEY (CategoryID) REFERENCES Categories(CategoryID)
);
CREATE TABLE SalesTransactions (
    TransactionID INT PRIMARY KEY,
    ProductID INT,
    Quantity INT,
    SaleDate DATE,
    Amount DECIMAL(10, 2),
    FOREIGN KEY (ProductID) REFERENCES Products(ProductID)
);
INSERT INTO Categories
VALUES (1, 'Dairy'),
    (2, 'Snacks'),
    (3, 'Beverages');
INSERT INTO Products
VALUES (
        101,
        'Milk',
        1,
        CURRENT_DATE + INTERVAL 5 DAY,
        60
    ),
    (
        102,
        'Cheese',
        1,
        CURRENT_DATE + INTERVAL 15 DAY,
        40
    ),
    (
        103,
        'Chips',
        2,
        CURRENT_DATE + INTERVAL 3 DAY,
        80
    ),
    (
        104,
        'Juice',
        3,
        CURRENT_DATE + INTERVAL 20 DAY,
        100
    );
INSERT INTO SalesTransactions
VALUES (
        1,
        101,
        10,
        CURRENT_DATE - INTERVAL 10 DAY,
        200
    ),
    (
        2,
        103,
        5,
        CURRENT_DATE - INTERVAL 70 DAY,
        100
    ),
    (
        3,
        104,
        20,
        CURRENT_DATE - INTERVAL 5 DAY,
        500
    );
SELECT ProductID,
    ProductName,
    ExpiryDate,
    StockCount
FROM Products
WHERE ExpiryDate <= CURRENT_DATE + INTERVAL 7 DAY
    AND StockCount > 50;
SELECT p.ProductID,
    p.ProductName
FROM Products p
    LEFT JOIN SalesTransactions s ON p.ProductID = s.ProductID
    AND s.SaleDate >= CURRENT_DATE - INTERVAL 60 DAY
WHERE s.ProductID IS NULL;
SELECT c.CategoryName,
    SUM(s.Amount) AS TotalRevenue
FROM SalesTransactions s
    JOIN Products p ON s.ProductID = p.ProductID
    JOIN Categories c ON p.CategoryID = c.CategoryID
WHERE s.SaleDate >= DATE_FORMAT(CURRENT_DATE - INTERVAL 1 MONTH, '%Y-%m-01')
    AND s.SaleDate < DATE_FORMAT(CURRENT_DATE, '%Y-%m-01')
GROUP BY c.CategoryName
ORDER BY TotalRevenue DESC;