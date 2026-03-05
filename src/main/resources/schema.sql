-- Drop table if exists
DROP TABLE IF EXISTS marcas;

-- Create table
CREATE TABLE marcas (
                           id SERIAL PRIMARY KEY,
                           nombre VARCHAR(255) NOT NULL,
                           precio NUMERIC(10, 2) NOT NULL
);

-- Insert some sample data
INSERT INTO marcas (nombre, precio)
VALUES
    ('Laptop Dell XPS 13', 1299.99),
    ('Huawei Matebook 16', 2299.99),
    ('Macbook Pro 16', 1299.99),
    ('Laptop Dell XPS 16', 1299.99);