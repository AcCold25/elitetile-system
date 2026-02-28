CREATE TABLE project_registrations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    service_type VARCHAR(50),
    estimated_sqft VARCHAR(30),
    vision_text TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);