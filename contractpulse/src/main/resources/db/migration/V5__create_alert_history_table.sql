CREATE TABLE alert_history (
                               id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                               saved_search_id UUID NOT NULL REFERENCES saved_searches(id) ON DELETE CASCADE,
                               sent_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                               opportunity_count INTEGER NOT NULL,
                               status VARCHAR(20) NOT NULL,
                               error_message TEXT
);

CREATE INDEX idx_alert_history_saved_search_id ON alert_history(saved_search_id);
CREATE INDEX idx_alert_history_sent_at ON alert_history(sent_at);