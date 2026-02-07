-- Create monitoring views for database and connection pool statistics
CREATE OR REPLACE VIEW database_monitoring AS
SELECT 
    d.id,
    d.database_name,
    d.host,
    d.port,
    d.status,
    d.version,
    d.max_connections,
    d.current_connections,
    ROUND((d.current_connections::DECIMAL / d.max_connections::DECIMAL) * 100, 2) AS connection_usage_percentage,
    d.created_date,
    d.last_updated,
    COUNT(cp.id) AS total_connection_pools,
    COALESCE(SUM(cp.current_connections), 0) AS total_pool_connections
FROM database_info d
LEFT JOIN connection_pools cp ON d.id = cp.database_id
GROUP BY d.id, d.database_name, d.host, d.port, d.status, d.version, 
         d.max_connections, d.current_connections, d.created_date, d.last_updated;

-- Create view for connection pool monitoring
CREATE OR REPLACE VIEW connection_pool_monitoring AS
SELECT 
    cp.id,
    cp.pool_name,
    d.database_name,
    d.host,
    cp.min_connections,
    cp.max_connections,
    cp.current_connections,
    cp.active_connections,
    cp.idle_connections,
    cp.status,
    ROUND((cp.current_connections::DECIMAL / cp.max_connections::DECIMAL) * 100, 2) AS pool_usage_percentage,
    ROUND((cp.active_connections::DECIMAL / cp.current_connections::DECIMAL) * 100, 2) AS active_usage_percentage,
    cp.created_date,
    cp.last_updated
FROM connection_pools cp
JOIN database_info d ON cp.database_id = d.id;

-- Create view for high usage alerts
CREATE OR REPLACE VIEW high_usage_alerts AS
SELECT 
    'database' AS alert_type,
    d.id AS resource_id,
    d.database_name AS resource_name,
    d.host,
    d.current_connections,
    d.max_connections,
    ROUND((d.current_connections::DECIMAL / d.max_connections::DECIMAL) * 100, 2) AS usage_percentage,
    'High database connection usage' AS alert_message,
    d.last_updated
FROM database_info d
WHERE d.current_connections > d.max_connections * 0.8

UNION ALL

SELECT 
    'connection_pool' AS alert_type,
    cp.id AS resource_id,
    cp.pool_name AS resource_name,
    d.host,
    cp.current_connections,
    cp.max_connections,
    ROUND((cp.current_connections::DECIMAL / cp.max_connections::DECIMAL) * 100, 2) AS usage_percentage,
    'High connection pool usage' AS alert_message,
    cp.last_updated
FROM connection_pools cp
JOIN database_info d ON cp.database_id = d.id
WHERE cp.current_connections > cp.max_connections * 0.9;
