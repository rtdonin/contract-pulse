CREATE TABLE sync_logs (
                           id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                           started_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                           completed_at TIMESTAMP,
                           status VARCHAR(20) NOT NULL,
                           records_fetched INTEGER DEFAULT 0,
                           records_created INTEGER DEFAULT 0,
                           records_updated INTEGER DEFAULT 0,
                           error_message TEXT
);

CREATE INDEX idx_sync_logs_status ON sync_logs(status);
CREATE INDEX idx_sync_logs_started_at ON sync_logs(started_at);