CREATE TABLE Item (
  id INT PRIMARY KEY,
  name VARCHAR(100),
  price DECIMAL(10,2)
);

CREATE TABLE Inventory (
  id INT AUTO_INCREMENT PRIMARY KEY,
  item_id INT,
  qty INT,
  type CHAR(1)
);

CREATE TABLE Orders (
  order_no VARCHAR(20) PRIMARY KEY,
  item_id INT,
  qty INT
);
