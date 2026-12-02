CREATE TABLE drivers (
                         id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         name       VARCHAR(100) NOT NULL,
                         phone      VARCHAR(20)  NOT NULL UNIQUE,
                         status     VARCHAR(20)  NOT NULL DEFAULT 'AVAILABLE',
                         created_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
                         updated_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE orders (
                        id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        customer_name    VARCHAR(100) NOT NULL,
                        pickup_address   VARCHAR(255) NOT NULL,
                        delivery_address VARCHAR(255) NOT NULL,
                        status           VARCHAR(20)  NOT NULL DEFAULT 'PENDING',
                        driver_id        BIGINT REFERENCES drivers (id),
                        version          BIGINT       NOT NULL DEFAULT 0,
                        created_at       TIMESTAMPTZ  NOT NULL DEFAULT now(),
                        updated_at       TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE INDEX idx_orders_status_created_at ON orders (status, created_at DESC);

CREATE INDEX idx_orders_driver_id ON orders (driver_id);