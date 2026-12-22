CREATE TABLE videos (
    id VARCHAR(36) PRIMARY KEY,
    usuario_id VARCHAR(36) NOT NULL,
    nome_arquivo VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL,
    caminho_arquivo VARCHAR(500) NOT NULL,
    data_criacao TIMESTAMP NOT NULL,
    data_atualizacao TIMESTAMP NOT NULL,
    mensagem_erro TEXT
);

CREATE INDEX idx_videos_usuario_id ON videos(usuario_id);
