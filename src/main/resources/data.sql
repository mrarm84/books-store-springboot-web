-- Insert default roles
INSERT INTO t_role (id, name) VALUES (1, 'ROLE_USER');
INSERT INTO t_role (id, name) VALUES (2, 'ROLE_ADMIN');

-- Add sequences if needed for other tables
-- This will be used by Hibernate for generating IDs