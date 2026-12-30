CREATE TABLE states (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    code VARCHAR(20) NOT NULL UNIQUE,
    is_union_territory BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE departments (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(100) UNIQUE,
    government_level VARCHAR(30) NOT NULL,
    state_id BIGINT REFERENCES states(id),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    slug VARCHAR(120) NOT NULL UNIQUE,
    description TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE sources (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    website_url TEXT NOT NULL,
    source_type VARCHAR(50) NOT NULL,
    government_level VARCHAR(30) NOT NULL,
    state_id BIGINT REFERENCES states(id),
    department_id BIGINT REFERENCES departments(id),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE notifications (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(500) NOT NULL,
    slug VARCHAR(550) NOT NULL UNIQUE,
    summary TEXT,
    content TEXT,

    government_level VARCHAR(30) NOT NULL,
    state_id BIGINT REFERENCES states(id),
    department_id BIGINT REFERENCES departments(id),
    category_id BIGINT REFERENCES categories(id),
    source_id BIGINT REFERENCES sources(id),

    notification_type VARCHAR(50) NOT NULL,

    published_at TIMESTAMP,
    deadline TIMESTAMP,

    status VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    is_important BOOLEAN NOT NULL DEFAULT FALSE,

    official_url TEXT,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE documents (
    id BIGSERIAL PRIMARY KEY,
    notification_id BIGINT NOT NULL REFERENCES notifications(id) ON DELETE CASCADE,

    file_name VARCHAR(500) NOT NULL,
    storage_path TEXT NOT NULL,
    content_type VARCHAR(100),
    file_size BIGINT,

    uploaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    retention_until TIMESTAMP,
    deleted_at TIMESTAMP,

    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE'
);

CREATE INDEX idx_notifications_status
    ON notifications(status);

CREATE INDEX idx_notifications_published_at
    ON notifications(published_at);

CREATE INDEX idx_notifications_deadline
    ON notifications(deadline);

CREATE INDEX idx_notifications_state_id
    ON notifications(state_id);

CREATE INDEX idx_notifications_department_id
    ON notifications(department_id);

CREATE INDEX idx_notifications_category_id
    ON notifications(category_id);

CREATE INDEX idx_documents_notification_id
    ON documents(notification_id);
