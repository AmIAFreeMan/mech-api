CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

CREATE TABLE materials (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    category VARCHAR(80) NOT NULL,
    tensile_strength_rm DOUBLE PRECISION NOT NULL,   -- Rm [MPa]
    yield_strength_rp02 DOUBLE PRECISION NOT NULL,  -- Rp0.2 [MPa]
    density DOUBLE PRECISION NOT NULL               -- rho [kg/m^3]
);

CREATE TABLE projects (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    project_name VARCHAR(150) NOT NULL,
    description TEXT,
    material_id BIGINT REFERENCES materials(id),
    input_parameters JSONB NOT NULL,
    computed_results JSONB NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW()
);

-- Seed standard mechanical materials (Manuale di Meccanica)
INSERT INTO materials (code, name, category, tensile_strength_rm, yield_strength_rp02, density) VALUES
('C40', 'Carbon Steel C40 (Normalized)', 'Steel', 600.0, 350.0, 7850.0),
('39NiCrMo3', 'Alloy Steel 39NiCrMo3 (Quenched & Tempered)', 'Alloy Steel', 980.0, 785.0, 7850.0),
('GJL-250', 'Grey Cast Iron EN-GJL-250', 'Cast Iron', 250.0, 165.0, 7200.0),
('CuSn12', 'Phosphor Bronze CuSn12', 'Bronze', 280.0, 140.0, 8800.0),
('AlSi1MgMn', 'Aluminum Alloy 6082-T6', 'Aluminum', 310.0, 260.0, 2700.0);