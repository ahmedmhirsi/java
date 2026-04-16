-- Script de vérification et création des tables essentielles
-- Exécutez ce script dans MySQL si les tables n'existent pas

-- Table: meeting
CREATE TABLE IF NOT EXISTS meeting (
    id_meeting INT AUTO_INCREMENT PRIMARY KEY,
    titre VARCHAR(150) NOT NULL,
    date_debut DATETIME NOT NULL,
    duree INT NOT NULL,
    agenda LONGTEXT,
    statut VARCHAR(20) NOT NULL,
    google_meet_link VARCHAR(255),
    id_channel_vocal INT,
    id_channel_message INT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table: message
CREATE TABLE IF NOT EXISTS message (
    id_message INT AUTO_INCREMENT PRIMARY KEY,
    contenu LONGTEXT NOT NULL,
    date_envoi DATETIME NOT NULL,
    statut VARCHAR(20) NOT NULL,
    visibility VARCHAR(20) NOT NULL,
    attachment VARCHAR(255),
    attachment_type VARCHAR(50),
    id_channel INT NOT NULL,
    deleted_at DATETIME,
    is_moderated TINYINT(4) NOT NULL DEFAULT 0,
    author_name VARCHAR(100),
    type VARCHAR(20) NOT NULL DEFAULT 'user'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table: channel
CREATE TABLE IF NOT EXISTS channel (
    id_channel INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL,
    description LONGTEXT,
    statut VARCHAR(20) NOT NULL,
    max_participants INT,
    is_locked TINYINT(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Vérification
SELECT 'Tables créées avec succès' AS result;
SHOW TABLES;
