-- Create connection_pools table
CREATE TABLE IF NOT EXISTS connection_pools (
    id BIGSERIAL PRIMARY KEY,
    pool_name VARCHAR(255) NOT NULL,
    database_id BIGINT NOT NULL,
    min_connections INTEGER DEFAULT 5,
    max_connections INTEGER DEFAULT 50,
    current_connections INTEGER DEFAULT 0,
    active_connections INTEGER DEFAULT 0,
    idle_connections INTEGER DEFAULT 0,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (database_id) REFERENCES database_info(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_connection_pools_database_id ON connection_pools(database_id);
CREATE INDEX IF NOT EXISTS idx_connection_pools_status ON connection_pools(status);
CREATE INDEX IF NOT EXISTS idx_connection_pools_pool_name ON connection_pools(pool_name);

-- Create trigger for updating last_updated timestamp
CREATE TRIGGER update_connection_pools_last_updated 
    BEFORE UPDATE ON connection_pools 
    FOR EACH ROW EXECUTE FUNCTION update_last_updated_column();
