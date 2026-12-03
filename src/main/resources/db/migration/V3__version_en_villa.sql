-- V3: control optimista (@Version) en Villa
ALTER TABLE villa ADD COLUMN version bigint NOT NULL DEFAULT 0;
