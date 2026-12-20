package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.Playlist;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlaylistRepositoryImpl implements PlaylistRepository {
    private final DbConnection db;

    public PlaylistRepositoryImpl(DbConnection db) {
        this.db = db;
    }

    private Playlist mapRow(ResultSet rs) throws SQLException {
        return new Playlist(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("user_id"),
                rs.getString("username"),
                rs.getTimestamp("date_created"),
                rs.getInt("is_archived") == 1
        );
    }

    @Override
    public List<Playlist> findAllActive() throws SQLException {
        String sql = """
                SELECT p.id, p.name, p.user_id, u.username, p.date_created, p.is_archived
                FROM playlists p
                LEFT JOIN users u ON p.user_id = u.id
                WHERE p.is_archived = 0
                ORDER BY p.id ASC
                """;
        List<Playlist> list = new ArrayList<>();
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public List<Playlist> findAllArchived() throws SQLException {
        String sql = """
                SELECT p.id, p.name, p.user_id, u.username, p.date_created, p.is_archived
                FROM playlists p
                LEFT JOIN users u ON p.user_id = u.id
                WHERE p.is_archived = 1
                ORDER BY p.id ASC
                """;
        List<Playlist> list = new ArrayList<>();
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public boolean save(Playlist playlist) throws SQLException {
        String sql = "INSERT INTO playlists (name, user_id, is_archived) VALUES (?, ?, ?)";
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, playlist.getName());
            ps.setInt(2, playlist.getUserId());
            ps.setInt(3, playlist.isArchived() ? 1 : 0);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(Playlist playlist) throws SQLException {
        String sql = "UPDATE playlists SET name = ?, user_id = ? WHERE id = ?";
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, playlist.getName());
            ps.setInt(2, playlist.getUserId());
            ps.setInt(3, playlist.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM playlists WHERE id = ?";
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean archiveById(int id) throws SQLException {
        String sql = "UPDATE playlists SET is_archived = 1 WHERE id = ?";
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean restoreById(int id) throws SQLException {
        String sql = "UPDATE playlists SET is_archived = 0 WHERE id = ?";
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Playlist> searchByName(String keyword) throws SQLException {
        String sql = """
                SELECT p.id, p.name, p.user_id, u.username, p.date_created, p.is_archived
                FROM playlists p
                LEFT JOIN users u ON p.user_id = u.id
                WHERE p.is_archived = 0 AND p.name LIKE ?
                ORDER BY p.id ASC
                """;
        List<Playlist> list = new ArrayList<>();
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    @Override
    public List<String> findSongTitlesByPlaylistId(int playlistId) throws SQLException {
        String sql = """
            SELECT s.title
            FROM playlist_songs ps
            JOIN songs s ON ps.song_id = s.id
            WHERE ps.playlist_id = ?
            ORDER BY ps.id ASC
            """;
        List<String> titles = new ArrayList<>();
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playlistId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    titles.add(rs.getString("title"));
                }
            }
        }
        return titles;
    }

    @Override
    public boolean addSong(int playlistId, int songId) throws SQLException {
        String sql = "INSERT INTO playlist_songs (playlist_id, song_id) VALUES (?, ?)";
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playlistId);
            ps.setInt(2, songId);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean removeSong(int playlistId, int songId) throws SQLException {
        String sql = "DELETE FROM playlist_songs WHERE playlist_id = ? AND song_id = ?";
        try (Connection conn = db.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playlistId);
            ps.setInt(2, songId);
            return ps.executeUpdate() > 0;
        }
    }
}