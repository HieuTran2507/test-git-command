create database demo_test2;

use demo_test2;

CREATE TABLE customer (
   id INT AUTO_INCREMENT PRIMARY KEY,
   name VARCHAR(100)
);

CREATE TABLE product (
   id INT AUTO_INCREMENT PRIMARY KEY,
   name VARCHAR(100),
   price DOUBLE
);

CREATE TABLE orders (
   id INT AUTO_INCREMENT PRIMARY KEY,
   customer_id INT,
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   FOREIGN KEY (customer_id) REFERENCES customer(id)
);

CREATE TABLE order_item (
   id INT AUTO_INCREMENT PRIMARY KEY,
   order_id INT,
   product_id INT,
   quantity INT,
   FOREIGN KEY (order_id) REFERENCES orders(id),
   FOREIGN KEY (product_id) REFERENCES product(id)
);


select o.id as order_id, 
	   c.name as customer_name, 
       p.name as product_name, 
       oi.quantity
from orders o 
inner join customer c on o.customer_id = c.id
inner join order_item oi on oi.order_id = o.id
inner join product p on p.id = oi.product_id;

SELECT 
oi.order_id,
SUM(p.price * oi.quantity) as total
FROM order_item oi
JOIN product p ON oi.product_id = p.id
WHERE oi.order_id = 5
group by oi.order_id;
