CREATE TABLE category (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL UNIQUE,
    description TEXT
);

CREATE TABLE product (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    descrip TEXT,
    image_url VARCHAR(2048),
    sku VARCHAR(120) NOT NULL UNIQUE,
    price NUMERIC(19, 2) NOT NULL,
    units INTEGER NOT NULL,
    category_id BIGINT NOT NULL,
    CONSTRAINT fk_product_category
        FOREIGN KEY (category_id) REFERENCES category (id)
);

CREATE TABLE app_user (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    email VARCHAR(120) NOT NULL,
    username VARCHAR(120) NOT NULL UNIQUE,
    password VARCHAR(120) NOT NULL,
    birth_date DATE
);

CREATE TABLE cart_item (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    quantity INTEGER NOT NULL,
    created_date TIMESTAMP,
    modified_date TIMESTAMP,
    user_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    CONSTRAINT fk_cart_item_user
        FOREIGN KEY (user_id) REFERENCES app_user (id),
    CONSTRAINT fk_cart_item_product
        FOREIGN KEY (product_id) REFERENCES product (id)
);

CREATE INDEX idx_product_category_id ON product (category_id);
CREATE INDEX idx_cart_item_user_id ON cart_item (user_id);
CREATE INDEX idx_cart_item_product_id ON cart_item (product_id);
