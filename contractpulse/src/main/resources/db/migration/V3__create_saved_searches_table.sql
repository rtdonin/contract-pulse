CREATE TABLE saved_searches (
                                id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                                user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                                name VARCHAR(100) NOT NULL,
                                filters JSONB NOT NULL,
                                alert_enabled BOOLEAN NOT NULL DEFAULT FALSE,
                                alert_frequency VARCHAR(20) DEFAULT 'DAILY',
                                last_alerted_at TIMESTAMP,
                                last_result_count INTEGER,
                                is_active BOOLEAN NOT NULL DEFAULT TRUE,
                                created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_saved_searches_user_id ON saved_searches(user_id);
CREATE INDEX idx_saved_searches_alert_enabled ON saved_searches(alert_enabled);