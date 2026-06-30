-- AI Baby Backend - Initial Database Schema
-- Migration: 001_initial_schema

-- Enable UUID extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Users table
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    phone VARCHAR(20) UNIQUE,
    wechat_openid VARCHAR(128) UNIQUE,
    nickname VARCHAR(100),
    avatar_url VARCHAR(500),
    password_hash VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Families table
CREATE TABLE families (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Family members junction table
CREATE TABLE family_members (
    family_id UUID NOT NULL REFERENCES families(id) ON DELETE CASCADE,
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    role VARCHAR(50) NOT NULL DEFAULT 'member',
    joined_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    PRIMARY KEY (family_id, user_id)
);

-- Babies table
CREATE TABLE babies (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    family_id UUID NOT NULL REFERENCES families(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    birth_date DATE,
    gender VARCHAR(20),
    avatar_url VARCHAR(500),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Growth records table
CREATE TABLE growth_records (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    baby_id UUID NOT NULL REFERENCES babies(id) ON DELETE CASCADE,
    record_date DATE NOT NULL,
    height_cm DECIMAL(5, 2),
    weight_kg DECIMAL(5, 2),
    head_circumference DECIMAL(5, 2),
    notes TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Vaccines table
CREATE TABLE vaccines (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    baby_id UUID NOT NULL REFERENCES babies(id) ON DELETE CASCADE,
    vaccine_name VARCHAR(200) NOT NULL,
    vaccine_date DATE NOT NULL,
    dose_number VARCHAR(50),
    batch_no VARCHAR(100),
    hospital VARCHAR(200),
    notes TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Checkups table
CREATE TABLE checkups (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    baby_id UUID NOT NULL REFERENCES babies(id) ON DELETE CASCADE,
    checkup_date DATE NOT NULL,
    age_months INTEGER,
    weight_kg DECIMAL(5, 2),
    height_cm DECIMAL(5, 2),
    head_circumference DECIMAL(5, 2),
    development_status VARCHAR(100),
    doctor_name VARCHAR(100),
    hospital VARCHAR(200),
    notes TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Pregnancies table
CREATE TABLE pregnancies (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    family_id UUID NOT NULL REFERENCES families(id) ON DELETE CASCADE,
    mother_name VARCHAR(100) NOT NULL,
    expected_due_date DATE,
    last_period_date DATE,
    ultrasounds JSONB DEFAULT '[]'::jsonb,
    status VARCHAR(50) DEFAULT 'active',
    ended_at TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Fetal movements table
CREATE TABLE fetal_movements (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    pregnancy_id UUID NOT NULL REFERENCES pregnancies(id) ON DELETE CASCADE,
    record_date DATE NOT NULL,
    count INTEGER,
    duration INTEGER,
    notes TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Reminders table
CREATE TABLE reminders (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    family_id UUID NOT NULL REFERENCES families(id) ON DELETE CASCADE,
    reminder_type VARCHAR(50) NOT NULL,
    title VARCHAR(200) NOT NULL,
    scheduled_at TIMESTAMP WITH TIME ZONE NOT NULL,
    is_completed BOOLEAN DEFAULT FALSE,
    metadata JSONB DEFAULT '{}'::jsonb,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Articles table
CREATE TABLE articles (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    title VARCHAR(300) NOT NULL,
    summary VARCHAR(500),
    content TEXT,
    cover_image_url VARCHAR(500),
    category VARCHAR(50),
    tags VARCHAR(200),
    source VARCHAR(100),
    published_at TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Indexes for performance
CREATE INDEX idx_users_phone ON users(phone);
CREATE INDEX idx_users_wechat_openid ON users(wechat_openid);
CREATE INDEX idx_family_members_user_id ON family_members(user_id);
CREATE INDEX idx_babies_family_id ON babies(family_id);
CREATE INDEX idx_growth_records_baby_id ON growth_records(baby_id);
CREATE INDEX idx_growth_records_record_date ON growth_records(record_date);
CREATE INDEX idx_vaccines_baby_id ON vaccines(baby_id);
CREATE INDEX idx_vaccines_vaccine_date ON vaccines(vaccine_date);
CREATE INDEX idx_checkups_baby_id ON checkups(baby_id);
CREATE INDEX idx_checkups_checkup_date ON checkups(checkup_date);
CREATE INDEX idx_pregnancies_family_id ON pregnancies(family_id);
CREATE INDEX idx_pregnancies_status ON pregnancies(status);
CREATE INDEX idx_fetal_movements_pregnancy_id ON fetal_movements(pregnancy_id);
CREATE INDEX idx_fetal_movements_record_date ON fetal_movements(record_date);
CREATE INDEX idx_reminders_family_id ON reminders(family_id);
CREATE INDEX idx_reminders_scheduled_at ON reminders(scheduled_at);
CREATE INDEX idx_reminders_is_completed ON reminders(is_completed);
CREATE INDEX idx_articles_category ON articles(category);
CREATE INDEX idx_articles_published_at ON articles(published_at);
