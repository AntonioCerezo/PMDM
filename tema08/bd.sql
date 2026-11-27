SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS pmdm
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE pmdm;

CREATE TABLE videojuegos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    plataforma VARCHAR(50) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO videojuegos (titulo, plataforma, imagen) VALUES
('Resident Evil 4', 'PS5', 'https://cdn.akamai.steamstatic.com/steam/apps/2050650/header.jpg'),
('God of War Ragnarok', 'PS5', 'https://shared.akamai.steamstatic.com/store_item_assets/steam/apps/2322010/header.jpg'),
('Super Mario Odyssey', 'Switch', 'https://upload.wikimedia.org/wikipedia/en/8/8d/Super_Mario_Odyssey.jpg'),
('Hollow Knight', 'Multiplataforma', 'https://cdn.akamai.steamstatic.com/steam/apps/367520/header.jpg'),
('Final Fantasy VII Remake', 'PS5', 'https://cdn.akamai.steamstatic.com/steam/apps/1462040/header.jpg'),
('Uncharted 4', 'PS5', 'https://cdn.akamai.steamstatic.com/steam/apps/1659420/header.jpg'),
('Titanfall 2', 'PC', 'https://cdn.akamai.steamstatic.com/steam/apps/1237970/header.jpg'),
('Blasphemous', 'PC', 'https://cdn.akamai.steamstatic.com/steam/apps/774361/header.jpg');