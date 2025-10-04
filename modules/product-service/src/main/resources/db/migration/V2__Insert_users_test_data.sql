INSERT INTO users (username)
VALUES ('admin'),
       ('testuser'),
       ('guest')
ON CONFLICT (username) DO NOTHING;