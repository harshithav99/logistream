INSERT INTO drivers (name, phone)
SELECT 'Driver ' || g, '8' || lpad(g::text, 9, '0')
FROM generate_series(1, 100) g
ON CONFLICT (phone) DO NOTHING;

INSERT INTO orders (customer_name, pickup_address, delivery_address,
                    status, driver_id, created_at, updated_at)
SELECT 'Customer ' || g,
       'Pickup ' || g,
       'Delivery ' || g,
       CASE WHEN r < 0.90 THEN 'DELIVERED'
            WHEN r < 0.95 THEN 'CANCELLED'
            WHEN r < 0.97 THEN 'IN_TRANSIT'
            WHEN r < 0.99 THEN 'DISPATCHED'
            ELSE 'PENDING' END,
       ids[1 + (g % array_length(ids, 1))],
       now() - (random() * interval '90 days'),
       now()
FROM (SELECT g, random() AS r FROM generate_series(1, 100000) g) t,
     (SELECT array_agg(id) AS ids FROM drivers) d;

ANALYZE orders;