CREATE
EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE refresh_token
(
    id                    UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id               UUID NOT NULL,
    expires_at            TIMESTAMP    NOT NULL,
    hashed_token          VARCHAR(255) NOT NULL,
    creation_timestamp    TIMESTAMP    NOT NULL,
    last_update_timestamp TIMESTAMP    NOT NULL
);
