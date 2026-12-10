CREATE TABLE IF NOT EXISTS companies (
                                         id          BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         name        VARCHAR(255)  NOT NULL,
    logo        VARCHAR(255),
    industry    VARCHAR(100),
    size        VARCHAR(50),
    rating      DECIMAL(2,1),
    locations   VARCHAR(500),
    founded     INT,
    description VARCHAR(2000),
    employees   INT,
    website     VARCHAR(255),
    created_at  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by  VARCHAR(100)  NOT NULL,
    updated_at  TIMESTAMP,
    updated_by  VARCHAR(100)
    );