-- Create database_info table
CREATE TABLE IF NOT EXISTS database_info (
    id BIGSERIAL PRIMARY KEY,
    database_name VARCHAR(255) NOT NULL,
    host VARCHAR(255) NOT NULL,
    port INTEGER NOT NULL,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    version VARCHAR(50),
    max_connections INTEGER DEFAULT 100,
    current_connections INTEGER DEFAULT 0,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_database_info_status ON database_info(status);
CREATE INDEX IF NOT EXISTS idx_database_info_host ON database_info(host);
CREATE INDEX IF NOT EXISTS idx_database_info_database_name ON database_info(database_name);

-- Create trigger for updating last_updated timestamp
CREATE OR REPLACE FUNCTION update_last_updated_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.last_updated = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

CREATE TRIGGER update_database_info_last_updated 
    BEFORE UPDATE ON database_info 
    FOR EACH ROW EXECUTE FUNCTION update_last_updated_column();
