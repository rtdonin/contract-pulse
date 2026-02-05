CREATE TABLE opportunities (
                               id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                               sam_opportunity_id VARCHAR(100) NOT NULL UNIQUE,
                               notice_id VARCHAR(100),
                               title VARCHAR(500) NOT NULL,
                               description TEXT,
                               agency VARCHAR(255),
                               sub_agency VARCHAR(255),
                               office VARCHAR(255),
                               naics_code VARCHAR(10),
                               naics_description VARCHAR(255),
                               psc_code VARCHAR(10),
                               set_aside_type VARCHAR(100),
                               set_aside_code VARCHAR(20),
                               notice_type VARCHAR(50) NOT NULL,
                               response_deadline TIMESTAMP,
                               archive_date TIMESTAMP,
                               posted_date TIMESTAMP,
                               modified_date TIMESTAMP,
                               place_of_performance_city VARCHAR(100),
                               place_of_performance_state VARCHAR(50),
                               place_of_performance_zip VARCHAR(20),
                               place_of_performance_country VARCHAR(100),
                               estimated_value_low DECIMAL(15,2),
                               estimated_value_high DECIMAL(15,2),
                               award_amount DECIMAL(15,2),
                               awardee_name VARCHAR(255),
                               source_url VARCHAR(500),
                               status VARCHAR(50) NOT NULL DEFAULT 'ACTIVE',
                               created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                               updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_opportunities_sam_id ON opportunities(sam_opportunity_id);
CREATE INDEX idx_opportunities_naics ON opportunities(naics_code);
CREATE INDEX idx_opportunities_set_aside ON opportunities(set_aside_code);
CREATE INDEX idx_opportunities_agency ON opportunities(agency);
CREATE INDEX idx_opportunities_posted_date ON opportunities(posted_date);
CREATE INDEX idx_opportunities_status ON opportunities(status);