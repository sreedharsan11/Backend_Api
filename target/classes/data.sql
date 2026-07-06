INSERT INTO users (name, email, password, role, created_at) VALUES
('Admin','admin@hostel.com','$2a$10$3uYVL4hQpZ1y5e3a0k1mAuK8vGq5xHq2mFQyO8CqgQ9B6qf2v9rK6','ADMIN', NOW());

-- Note: password above is bcrypt for "admin123" if you want to pre-seed.