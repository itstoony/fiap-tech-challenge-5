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

CREATE TABLE outbox (
    id BIGSERIAL PRIMARY KEY,
    video_id VARCHAR(36) NOT NULL,
    evento VARCHAR(50) NOT NULL,
    payload JSONB NOT NULL,
    publicado BOOLEAN DEFAULT FALSE,
    data_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_publicacao TIMESTAMP
);

CREATE INDEX idx_outbox_publicado ON outbox(publicado);
CREATE INDEX idx_outbox_video_id ON outbox(video_id);
