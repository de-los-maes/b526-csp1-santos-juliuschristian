package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.Album;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlbumRepositoryImpl implements AlbumRepository {
    private final DbConnection dbConnection;

    public AlbumRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    private Album mapRow(ResultSet rs) throws SQLException {
        return new Album(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("year"),
                rs.getInt("artist_id"),
                rs.getString("artist_name"),
                rs.getInt("is_archived") == 1
        );
    }

    @Override
    public List<Album> findAllActive() {
        List<Album> albums = new ArrayList<>();
        String sql = "SELECT albums.id, albums.name, albums.year, albums.artist_id, albums.is_archived, " +
                "artists.name AS artist_name " +
                "FROM albums JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0 ORDER BY albums.id ASC";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql);
             ResultSet rs = prep.executeQuery()) {
            while (rs.next()) {
                albums.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (Album findAllActive): " + e.getMessage());
        }
        return albums;
    }

    @Override
    public List<Album> findAllArchived() {
        List<Album> albums = new ArrayList<>();
        String sql = "SELECT albums.id, albums.name, albums.year, albums.artist_id, albums.is_archived, " +
                "artists.name AS artist_name " +
                "FROM albums JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1 ORDER BY albums.id ASC";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql);
             ResultSet rs = prep.executeQuery()) {
            while (rs.next()) {
                albums.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (Album findAllArchived): " + e.getMessage());
        }
        return albums;
    }

    @Override
    public boolean save(Album album) {
        String sql = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";
        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, album.getName());
            prep.setInt(2, album.getYear());
            prep.setInt(3, album.getArtistId());
            return prep.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (Album save): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Album album) {
        String sql = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";
        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, album.getName());
            prep.setInt(2, album.getYear());
            prep.setInt(3, album.getArtistId());
            prep.setInt(4, album.getId());
            return prep.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (Album update): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM albums WHERE id = ?";
        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setInt(1, id);
            return prep.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (Album deleteById): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean archiveById(int id) {
        String sql = "UPDATE albums SET is_archived = 1 WHERE id = ?";
        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setInt(1, id);
            return prep.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (Album archiveById): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean restoreById(int id) {
        String sql = "UPDATE albums SET is_archived = 0 WHERE id = ?";
        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setInt(1, id);
            return prep.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (Album restoreById): " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Album> searchByName(String keyword) {
        List<Album> albums = new ArrayList<>();
        String sql = "SELECT albums.id, albums.name, albums.year, albums.artist_id, albums.is_archived, " +
                "artists.name AS artist_name " +
                "FROM albums JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0 AND albums.name LIKE ? ORDER BY albums.id ASC";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, "%" + keyword + "%");
            try (ResultSet rs = prep.executeQuery()) {
                while (rs.next()) {
                    albums.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (Album searchByName): " + e.getMessage());
        }
        return albums;
    }

    @Override
    public Album findById(int id) {
        String sql = "SELECT albums.id, albums.name, albums.year, albums.artist_id, albums.is_archived, " +
                "artists.name AS artist_name " +
                "FROM albums JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.id = ?";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setInt(1, id);
            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (Album findById): " + e.getMessage());
        }
        return null;
    }
}