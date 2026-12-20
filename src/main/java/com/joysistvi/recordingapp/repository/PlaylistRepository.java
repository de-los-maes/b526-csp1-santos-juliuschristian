package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.model.Playlist;
import java.sql.SQLException;
import java.util.List;

public interface PlaylistRepository {
    List<Playlist> findAllActive() throws SQLException;
    List<Playlist> findAllArchived() throws SQLException;
    boolean save(Playlist playlist) throws SQLException;
    boolean update(Playlist playlist) throws SQLException;
    boolean deleteById(int id) throws SQLException;
    boolean archiveById(int id) throws SQLException;
    boolean restoreById(int id) throws SQLException;
    List<Playlist> searchByName(String keyword) throws SQLException;
    List<String> findSongTitlesByPlaylistId(int playlistId) throws SQLException;
    boolean addSong(int playlistId, int songId) throws SQLException;
    boolean removeSong(int playlistId, int songId) throws SQLException;
}