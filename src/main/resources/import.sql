INSERT INTO security.roles ("id", "name") VALUES (1, 'ADMIN_ROLE');
INSERT INTO security.roles ("id", "name") VALUES (2, 'MGR_ROLE');

INSERT INTO security.permissions ("role_id", "permission_id") VALUES (1, 0);
INSERT INTO security.permissions ("role_id", "permission_id") VALUES (1, 1);
INSERT INTO security.permissions ("role_id", "permission_id") VALUES (2, 1);

-- Passwords are same as corresponding usernames
INSERT INTO security.users ("id", "name", "password_hash")
VALUES (1, 'admin', '$2a$10$vqjSFNSRKdTczpm.xTKZJuoiJ4VXPhmKII2rJ9FOGgNlGa1yBZ2C6');
INSERT INTO security.users ("id", "name", "password_hash")
VALUES (2, 'mgr', '$2a$10$RWMNFYSY2Ps.YdoZJMw2/O9W7x7a52w8w5jwvwOSRnmy51i.Lwzmq');
INSERT INTO security.users ("id", "name", "password_hash")
VALUES (3, 'user', '$2a$10$2LDzugB6LyO9dHT9po8Y2Otq2bBbeiCuBdGO.rakto62r1xVgZ2/a');

INSERT INTO security.jt_roles ("user_id", "role_id") VALUES (1, 1);
INSERT INTO security.jt_roles ("user_id", "role_id") VALUES (2, 2);