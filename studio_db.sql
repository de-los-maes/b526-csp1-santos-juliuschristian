-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Dec 21, 2026 at 05:00 PM
-- Server version: 10.11.19-MariaDB
-- PHP Version: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `studio_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `albums`
--

CREATE TABLE `albums` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `year` int(11) NOT NULL,
  `artist_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `albums`
--

INSERT INTO `albums` (`id`, `name`, `year`, `artist_id`, `is_archived`) VALUES
(1, 'MEDISINA', 2022, 1, 0),
(2, 'Andalucia', 2025, 2, 0),
(3, 'Nine', 2026, 3, 0),
(4, 'Kolorcoaster', 2025, 4, 0),
(5, 'After Hours', 2020, 5, 0);

-- --------------------------------------------------------

--
-- Table structure for table `artists`
--

CREATE TABLE `artists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `artists`
--

INSERT INTO `artists` (`id`, `name`, `is_archived`) VALUES
(1, 'ZILD', 0),
(2, 'IV OF SPADES', 0),
(3, 'Ben & Ben', 0),
(4, 'Maki', 0),
(5, 'The Weeknd', 0),
(23, 'Arthur Nery', 0);

-- --------------------------------------------------------

--
-- Table structure for table `playlists`
--

CREATE TABLE `playlists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `date_created` timestamp NOT NULL DEFAULT current_timestamp(),
  `user_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `playlists`
--

INSERT INTO `playlists` (`id`, `name`, `date_created`, `user_id`, `is_archived`) VALUES
(1, 'Regret', '2026-12-17 02:37:28', 1, 0),
(2, 'Halo-halo', '2026-12-17 02:37:28', 2, 0),
(3, 'Love', '2026-12-17 02:37:28', 3, 0),
(4, 'Trending', '2026-12-17 02:37:28', 4, 0),
(5, 'sdfhsh', '2026-12-17 02:37:28', 5, 0);

-- --------------------------------------------------------

--
-- Table structure for table `playlist_songs`
--

CREATE TABLE `playlist_songs` (
  `id` int(11) NOT NULL,
  `playlist_id` int(11) NOT NULL,
  `song_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `playlist_songs`
--

INSERT INTO `playlist_songs` (`id`, `playlist_id`, `song_id`) VALUES
(1, 2, 23),
(2, 2, 3),
(3, 2, 2),
(4, 1, 7),
(5, 1, 8),
(6, 1, 12),
(7, 3, 22),
(8, 3, 6),
(9, 3, 1),
(10, 4, 13),
(11, 4, 18),
(12, 4, 16),
(13, 5, 25),
(14, 5, 14),
(15, 5, 5);

-- --------------------------------------------------------

--
-- Table structure for table `songs`
--

CREATE TABLE `songs` (
  `id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `genre` varchar(50) NOT NULL,
  `length` varchar(10) NOT NULL,
  `album_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `songs`
--

INSERT INTO `songs` (`id`, `title`, `genre`, `length`, `album_id`, `is_archived`) VALUES
(1, 'Lumang Kanta', 'Pinoy Rock', '3:50', 1, 0),
(2, 'Isang Anghel', 'Pinoy Rock', '4:05', 1, 0),
(3, 'Medesina', 'Pinoy Rock', '3:40', 1, 0),
(4, 'Duda', 'Pinoy Rock', '3:25', 1, 0),
(5, 'Oh Lunes Nanaman', 'Pinoy Rock', '3:35', 1, 0),
(6, 'Kabisado', 'OPM', '3:55', 2, 0),
(7, 'Aura', 'OPM', '4:10', 2, 0),
(8, 'Konsensya', 'OPM', '3:45', 2, 0),
(9, 'Paru-Paro', 'OPM', '4:00', 2, 0),
(10, 'Tamis ng Pagkakamali', 'OPM', '3:50', 2, 0),
(11, '9', 'Folk Pop', '4:15', 3, 0),
(12, 'Lifetime (Reimagined)', 'Folk Pop', '4:05', 3, 0),
(13, 'Saranggola', 'Folk Pop', '4:30', 3, 0),
(14, 'Harinawa', 'Folk Pop', '4:00', 3, 0),
(15, 'Autumn (Reimagined)', 'Folk Pop', '4:20', 3, 0),
(16, 'Namumula', 'OPM Pop', '3:30', 4, 0),
(17, 'Kahel na Langit', 'OPM Pop', '3:45', 4, 0),
(18, 'Dilaw', 'OPM Pop', '3:12', 4, 0),
(19, 'Bughaw', 'OPM Pop', '3:25', 4, 0),
(20, 'ROYGIBIV', 'OPM Pop', '3:40', 4, 0),
(21, 'Save Your Tears', 'Synth-Pop', '3:35', 5, 0),
(22, 'Blinding Lights', 'Synth-Pop', '3:20', 5, 0),
(23, 'After Hours', 'Synth-Pop', '6:01', 5, 0),
(24, 'Faith', 'Synth-Pop', '4:43', 5, 0),
(25, 'Heartless', 'R&B', '3:18', 5, 0);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `role` varchar(10) NOT NULL DEFAULT 'USER',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `is_archived` tinyint(4) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `email`, `role`, `created_at`, `is_archived`) VALUES
(1, 'alter', '12345678', 'Alert@gmail.com', 'USER', '2026-12-17 02:28:54', 0),
(2, 'Rj45', 'adfshhfvcxag', 'Net@gmail.com', 'USER', '2026-12-17 02:28:54', 0),
(3, 'PUK', 'nvcjkv kbnailn', 'Secret@yahoo.com', 'USER', '2026-12-17 02:28:54', 0),
(4, 'Cath', 'Catherin0000', 'Cat@yahoo.com', 'USER', '2026-12-17 02:28:54', 0),
(5, 'Doom', 'doofin2222', 'Doctor@gmail.com', 'USER', '2026-12-17 02:28:54', 0),
(6, 'Zildian', '$2a$10$8Sqd2hpkkEV.UQVh2emE3OZ7qM1cepzrCPLJp225r6XNXbgbgMYeq', 'zild@gmail.com', 'USER', '2026-12-19 01:43:03', 0),
(7, 'Guard', '$2a$10$fJ9JzlxllsqW0DEYnHHx4.JD/KmmJoAPKoNx8H9Fh8gnykoy0mMcO', 'SG@gmail.com', 'ADMIN', '2026-12-20 03:15:59', 0);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `albums`
--
ALTER TABLE `albums`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_artist_album_id` (`artist_id`);

--
-- Indexes for table `artists`
--
ALTER TABLE `artists`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `playlists`
--
ALTER TABLE `playlists`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_id` (`user_id`);

--
-- Indexes for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_playlist_songs_playlist_id` (`playlist_id`),
  ADD KEY `fk_playlist_songs_song_id` (`song_id`);

--
-- Indexes for table `songs`
--
ALTER TABLE `songs`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_songs_album_id` (`album_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `albums`
--
ALTER TABLE `albums`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `artists`
--
ALTER TABLE `artists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT for table `playlists`
--
ALTER TABLE `playlists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- AUTO_INCREMENT for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `songs`
--
ALTER TABLE `songs`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `albums`
--
ALTER TABLE `albums`
  ADD CONSTRAINT `fk_artist_album_id` FOREIGN KEY (`artist_id`) REFERENCES `artists` (`id`) ON UPDATE CASCADE;

--
-- Constraints for table `playlists`
--
ALTER TABLE `playlists`
  ADD CONSTRAINT `fk_playlist_users_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Constraints for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  ADD CONSTRAINT `fk_playlist_songs_playlist_id` FOREIGN KEY (`playlist_id`) REFERENCES `playlists` (`id`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_playlist_songs_song_id` FOREIGN KEY (`song_id`) REFERENCES `songs` (`id`) ON UPDATE CASCADE;

--
-- Constraints for table `songs`
--
ALTER TABLE `songs`
  ADD CONSTRAINT `fk_songs_album_id` FOREIGN KEY (`album_id`) REFERENCES `albums` (`id`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
