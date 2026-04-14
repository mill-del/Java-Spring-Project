CREATE TABLE t_permission (
                              permission_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                              t_name VARCHAR(255)
);

CREATE TABLE users (
                       user_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       username VARCHAR(255),
                       email VARCHAR(255),
                       password VARCHAR(255)
);

CREATE TABLE journalists (
                             journalist_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             first_name VARCHAR(255),
                             last_name VARCHAR(255)
);

CREATE TABLE posts (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       title VARCHAR(255),
                       content TEXT,
                       journalist_id BIGINT,
                       CONSTRAINT fk_posts_journalist FOREIGN KEY (journalist_id) REFERENCES journalists(journalist_id)
);

CREATE TABLE t_user_permissions (
                                    user_id BIGINT NOT NULL,
                                    permissions_id BIGINT NOT NULL,
                                    PRIMARY KEY (user_id, permissions_id),
                                    CONSTRAINT fk_user_permissions_user FOREIGN KEY (user_id) REFERENCES users(user_id),
                                    CONSTRAINT fk_user_permissions_permission FOREIGN KEY (permissions_id) REFERENCES t_permission(permission_id)
);