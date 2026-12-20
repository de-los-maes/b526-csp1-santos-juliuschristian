package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.repository.PlaylistRepository;

import java.sql.SQLException;
import java.util.List;

public class PlaylistServiceImpl implements PlaylistService {
    private final PlaylistRepository playlistRepository;

    public PlaylistServiceImpl(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    @Override
    public List<Playlist> getAllActivePlaylists() {
        try {
            return playlistRepository.findAllActive();
        } catch (SQLException e) {
            System.out.println("Service Error (getAllActivePlaylists): " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Playlist> getAllArchivedPlaylists() {
        try {
            return playlistRepository.findAllArchived();
        } catch (SQLException e) {
            System.out.println("Service Error (getAllArchivedPlaylists): " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public boolean createPlaylist(String name, int userId) {
        String cleanName = name == null ? "" : name.trim();
        if (cleanName.isEmpty()) {
            System.out.println("Validation Error: Playlist name is required.");
            return false;
        }
        if (userId <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return false;
        }
        try {
            return playlistRepository.save(new Playlist(cleanName, userId, false));
        } catch (SQLException e) {
            System.out.println("Service Error (createPlaylist): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updatePlaylist(int id, String name, int userId) {
        String cleanName = name == null ? "" : name.trim();
        if (id <= 0) {
            System.out.println("Validation Error: Playlist ID must be greater than 0.");
            return false;
        }
        if (cleanName.isEmpty()) {
            System.out.println("Validation Error: Playlist name is required.");
            return false;
        }
        if (userId <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return false;
        }
        try {
            return playlistRepository.update(new Playlist(id, cleanName, userId, false));
        } catch (SQLException e) {
            System.out.println("Service Error (updatePlaylist): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deletePlaylist(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Playlist ID must be greater than 0.");
            return false;
        }
        try {
            return playlistRepository.deleteById(id);
        } catch (SQLException e) {
            System.out.println("Service Error (deletePlaylist): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean archivePlaylist(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Playlist ID must be greater than 0.");
            return false;
        }
        try {
            return playlistRepository.archiveById(id);
        } catch (SQLException e) {
            System.out.println("Service Error (archivePlaylist): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean restorePlaylist(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: Playlist ID must be greater than 0.");
            return false;
        }
        try {
            return playlistRepository.restoreById(id);
        } catch (SQLException e) {
            System.out.println("Service Error (restorePlaylist): " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Playlist> searchPlaylists(String keyword) {
        String cleanKeyword = keyword == null ? "" : keyword.trim();
        if (cleanKeyword.isEmpty()) {
            System.out.println("Validation Error: Search keyword is required.");
            return List.of();
        }
        try {
            return playlistRepository.searchByName(cleanKeyword);
        } catch (SQLException e) {
            System.out.println("Service Error (searchPlaylists): " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<String> getSongTitlesInPlaylist(int playlistId) {
        if (playlistId <= 0) {
            System.out.println("Validation Error: Playlist ID must be greater than 0.");
            return List.of();
        }
        try {
            return playlistRepository.findSongTitlesByPlaylistId(playlistId);
        } catch (SQLException e) {
            System.out.println("Service Error (getSongTitlesInPlaylist): " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public boolean addSongToPlaylist(int playlistId, int songId) {
        if (playlistId <= 0 || songId <= 0) {
            System.out.println("Validation Error: Playlist ID and Song ID must be greater than 0.");
            return false;
        }
        try {
            return playlistRepository.addSong(playlistId, songId);
        } catch (SQLException e) {
            System.out.println("Service Error (addSongToPlaylist): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean removeSongFromPlaylist(int playlistId, int songId) {
        if (playlistId <= 0 || songId <= 0) {
            System.out.println("Validation Error: Playlist ID and Song ID must be greater than 0.");
            return false;
        }
        try {
            return playlistRepository.removeSong(playlistId, songId);
        } catch (SQLException e) {
            System.out.println("Service Error (removeSongFromPlaylist): " + e.getMessage());
            return false;
        }
    }
}