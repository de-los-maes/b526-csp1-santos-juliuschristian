package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.service.PlaylistService;

import java.util.List;
import java.util.Scanner;

public class PlaylistView {
    private final PlaylistService playlistService;
    private final Scanner scanner;

    public PlaylistView(PlaylistService playlistService, Scanner scanner) {
        this.playlistService = playlistService;
        this.scanner = scanner;
    }

    public void handleMenu(int currentUserId) {
        while (true) {
            System.out.println("\n=== PLAYLIST MANAGEMENT ===");
            System.out.println("1. View My Active Playlists");
            System.out.println("2. Create Playlist");
            System.out.println("3. Update Playlist");
            System.out.println("4. Search Playlists");
            System.out.println("5. Archive Playlist");
            System.out.println("6. Restore Playlist");
            System.out.println("7. Permanently Delete Playlist");
            System.out.println("0. Back");

            int choice = promptForInt("Choose an option: ");
            switch (choice) {
                case 1 -> printPlaylists("My Active Playlists", playlistService.getAllActivePlaylists());
                case 2 -> promptCreate(currentUserId);
                case 3 -> promptUpdate(currentUserId);
                case 4 -> promptSearch();
                case 5 -> promptArchive();
                case 6 -> promptRestore();
                case 7 -> promptDelete();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public void handleMenu() {
        handleMenu(0);
    }

    public void handleManageSongsInPlaylist(int currentUserId) {
        while (true) {
            System.out.println("\n=== MANAGE SONGS IN PLAYLIST ===");
            System.out.println("1. View Songs in Playlist");
            System.out.println("2. Add Song to Playlist");
            System.out.println("3. Remove Song from Playlist");
            System.out.println("0. Back");

            int choice = promptForInt("Choose an option: ");
            switch (choice) {
                case 1 -> {
                    int playlistId = promptForInt("Enter playlist ID: ");
                    List<String> songs = playlistService.getSongTitlesInPlaylist(playlistId);
                    System.out.println("\n--- Songs in Playlist #" + playlistId + " ---");
                    if (songs.isEmpty()) {
                        System.out.println("No songs in this playlist.");
                    } else {
                        songs.forEach(s -> System.out.println("- " + s));
                    }
                }
                case 2 -> {
                    int playlistId = promptForInt("Enter playlist ID: ");
                    int songId = promptForInt("Enter song ID to add: ");
                    System.out.println(playlistService.addSongToPlaylist(playlistId, songId)
                            ? "Song added to playlist."
                            : "Failed to add song.");
                }
                case 3 -> {
                    int playlistId = promptForInt("Enter playlist ID: ");
                    int songId = promptForInt("Enter song ID to remove: ");
                    System.out.println(playlistService.removeSongFromPlaylist(playlistId, songId)
                            ? "Song removed from playlist."
                            : "Failed to remove song.");
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void promptCreate(int currentUserId) {
        System.out.print("Enter playlist name: ");
        String name = scanner.nextLine();
        System.out.println(playlistService.createPlaylist(name, currentUserId)
                ? "Playlist created successfully."
                : "Failed to create playlist.");
    }

    private void promptUpdate(int currentUserId) {
        int id = promptForInt("Enter playlist ID to update: ");
        System.out.print("Enter new playlist name: ");
        String name = scanner.nextLine();
        System.out.println(playlistService.updatePlaylist(id, name, currentUserId)
                ? "Playlist updated successfully."
                : "Failed to update playlist.");
    }

    private void promptSearch() {
        System.out.print("Enter playlist name keyword: ");
        String keyword = scanner.nextLine();
        printPlaylists("Search Results", playlistService.searchPlaylists(keyword));
    }

    private void promptArchive() {
        int id = promptForInt("Enter playlist ID to archive: ");
        System.out.println(playlistService.archivePlaylist(id)
                ? "Playlist archived."
                : "Failed to archive playlist.");
    }

    private void promptRestore() {
        List<Playlist> archived = playlistService.getAllArchivedPlaylists();
        if (archived.isEmpty()) {
            System.out.println("No archived playlists found.");
            return;
        }
        printPlaylists("Archived Playlists", archived);
        int id = promptForInt("Enter playlist ID to restore: ");
        System.out.println(playlistService.restorePlaylist(id)
                ? "Playlist restored."
                : "Failed to restore playlist.");
    }

    private void promptDelete() {
        int id = promptForInt("Enter playlist ID to permanently delete: ");
        System.out.println(playlistService.deletePlaylist(id)
                ? "Playlist deleted."
                : "Failed to delete playlist.");
    }

    private void printPlaylists(String title, List<Playlist> playlists) {
        System.out.println("\n--- " + title + " ---");
        if (playlists.isEmpty()) {
            System.out.println("No playlists found.");
            return;
        }
        for (Playlist p : playlists) {
            String owner = (p.getUsername() == null || p.getUsername().isBlank())
                    ? "user#" + p.getUserId()
                    : p.getUsername() + " (#" + p.getUserId() + ")";
            System.out.printf("ID: %d | Name: %s | Owner: %s | Archived: %s%n",
                    p.getId(), p.getName(), owner, p.isArchived() ? "YES" : "NO");
        }
    }

    private int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}