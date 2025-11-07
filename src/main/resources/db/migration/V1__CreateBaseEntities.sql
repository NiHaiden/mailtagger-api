CREATE TABLE email
(
    id           VARCHAR(255) NOT NULL,
    subject      VARCHAR(255),
    from_address VARCHAR(255),
    content      VARCHAR(255),
    created_at   TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at   TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT pk_email PRIMARY KEY (id)
);

CREATE TABLE email_tags
(
    email_id VARCHAR(255) NOT NULL,
    tag_id   VARCHAR(255) NOT NULL,
    CONSTRAINT pk_email_tags PRIMARY KEY (email_id, tag_id)
);

CREATE TABLE tag
(
    id         VARCHAR(255) NOT NULL,
    name       VARCHAR(255),
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    CONSTRAINT pk_tag PRIMARY KEY (id)
);

ALTER TABLE email_tags
    ADD CONSTRAINT fk_ematag_on_email FOREIGN KEY (email_id) REFERENCES email (id);

ALTER TABLE email_tags
    ADD CONSTRAINT fk_ematag_on_tag FOREIGN KEY (tag_id) REFERENCES tag (id);