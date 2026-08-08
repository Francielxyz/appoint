CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE users
(
    id       UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email    VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE tenants
(
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name         VARCHAR(255) NOT NULL,
    hours_notice INTEGER      NOT NULL
);

CREATE TABLE schedules
(
    id                    UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name                  VARCHAR(255) NOT NULL,
    telephone             VARCHAR(11)  NOT NULL,
    scheduling_date_time  TIMESTAMP    NOT NULL,
    status                VARCHAR(10)  NOT NULL,
    creation_timestamp    TIMESTAMP    NOT NULL,
    last_update_timestamp TIMESTAMP    NOT NULL,
    id_tenant             UUID         NOT NULL,
    CONSTRAINT schedules_tenants_fkey FOREIGN KEY (id_tenant) references tenants (id)
        MATCH SIMPLE ON UPDATE NO ACTION ON DELETE NO ACTION
);