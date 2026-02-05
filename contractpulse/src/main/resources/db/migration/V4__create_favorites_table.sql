CREATE TABLE favorites (
                           id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                           user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                           opportunity_id UUID NOT NULL REFERENCES opportunities(id) ON DELETE CASCADE,
                           notes TEXT,
                           created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                           UNIQUE(user_id, opportunity_id)
);

CREATE INDEX idx_favorites_user_id ON favorites(user_id);
CREATE INDEX idx_favorites_opportunity_id ON favorites(opportunity_id);