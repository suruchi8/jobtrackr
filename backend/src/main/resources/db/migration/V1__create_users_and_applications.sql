CREATE TABLE users (
                       id    BIGSERIAL PRIMARY KEY,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password_hash VARCHAR(255) NOT NULL,
                       full_name     VARCHAR(100) NOT NULL,
                       created_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now()
                   );

CREATE TABLE job_applications (
                       id          BIGSERIAL PRIMARY KEY,
                       user_id     BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                       position   VARCHAR(150) NOT NULL,
                       company     VARCHAR(150) NOT NULL,
                       location    VARCHAR(150),
                       job_url      VARCHAR(500),
                       salary_range      VARCHAR(100),
                       status      VARCHAR(20) NOT NULL,
                       applied_date  DATE,
                       notes  TEXT,
                       created_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now(),
                       updated_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now()
                   );

CREATE INDEX idx_job_applications_user_status ON job_applications (user_id, status);