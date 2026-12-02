CREATE TABLE IF NOT EXISTS produtos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL UNIQUE,
    descricao VARCHAR(255) NOT NULL,
    preco NUMERIC(10, 2) NOT NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL
);

INSERT INTO produtos (nome, descricao, preco)
VALUES
    ('Notebook', 'Notebook para trabalho e estudos.', 3500.00),
    ('Mouse', 'Mouse óptico USB.', 80.00),
    ('Teclado Mecânico', 'Teclado mecânico para produtividade.', 250.00),
    ('Monitor', 'Monitor para estação de trabalho.', 1200.00),
    ('Headset', 'Headset para aulas e reuniões.', 180.00)
ON CONFLICT (nome) DO NOTHING;

INSERT INTO usuarios (nome, email, senha)
VALUES
    ('Millena', 'millena@gmail.com', '123asdf'),
    ('Carlos Lima', 'carloslima@gmail.com', 'mel'),
    ('Ana Beatriz Santos', 'anaanana@gmail.com', 'ana1234')
ON CONFLICT (email) DO NOTHING;