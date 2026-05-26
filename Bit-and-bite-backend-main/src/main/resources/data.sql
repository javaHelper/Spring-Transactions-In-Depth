INSERT INTO Customer(name, balance)
VALUES ('Customer One', 100);

INSERT INTO  Category(id, name)
VALUES (1, 'Pizza'),
       (2, 'Drinks');

INSERT INTO Product (category_id, name, image_url, price, size)
VALUES (1, 'Veggies Galore', '/assets/images/pizza-1.jpg', 6.99, 'Small'),
       (1, 'Pepperoni Z Slice!', '/assets/images/pizza-2.jpg', 1.2, NULL),
       (1, 'Yummy! Margherita', '/assets/images/pizza-3.jpg', 6, 'Small'),
       (1, 'Four Cheese Lovers', '/assets/images/pizza-4.jpg', 6.50, 'Small'),
       (1, 'Four Cheese Lovers', '/assets/images/pizza-4.jpg', 8.90, 'Medium'),
       (1, 'BBQ Chicken', '/assets/images/pizza-5.jpg', 8, 'Small'),
       (1, 'BBQ Chicken', '/assets/images/pizza-5.jpg', 13.5, 'Large'),
       (2, 'Apple Juice', '/assets/images/juice-1.jpg', 2.5, '350ml');
