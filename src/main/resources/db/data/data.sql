INSERT INTO vet (id, last_name) VALUES (1, 'Douglas') ON CONFLICT (id) DO NOTHING;

INSERT INTO speciality (id, vet_id) VALUES (1, 1) ON CONFLICT (id) DO NOTHING;
