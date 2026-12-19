package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.service.SongService;
import java.util.List;
import java.util.Scanner;

public class SongView {
    private final SongService songService;
    private final Scanner scanner;

    public SongView(SongService songService, Scanner scanner) {
        this.songService = songService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== SONG MANAGEMENT ===");
            System.out.println("1. View All Active Songs");
            System.out.println("2. Create Song");
            System.out.println("3. Update Song");
            System.out.println("4. Search Songs");
            System.out.println("5. Archive Song");
            System.out.println("6. Restore Song");
            System.out.println("7. Delete Song");
            System.out.println("0. Back");

            int choice = promptForInt("Choose an option: ");
            switch (choice) {
                case 1 -> { displayAllSongs(); pressEnterToContinue(); }
                case 2 -> { promptCreateSong(); pressEnterToContinue(); }
                case 3 -> { promptUpdateSong(); pressEnterToContinue(); }
                case 4 -> { promptSearchSongs(); pressEnterToContinue(); }
                case 5 -> { promptArchiveSong(); pressEnterToContinue(); }
                case 6 -> { promptRestoreSong(); pressEnterToContinue(); }
                case 7 -> { promptDeleteSong(); pressEnterToContinue(); }
                case 0 -> { return; }
                default -> { System.out.println("Invalid option. Please try again."); pressEnterToContinue(); }
            }
        }
    }

    public void displayAllSongs() {
        printSongTable("\n----- Active Songs -----", songService.getAllActiveSongs(), "No active songs found.");
    }

    public void displayArchivedSongs() {
        printSongTable("\n----- Archived Songs -----", songService.getAllArchivedSongs(), "No archived songs found.");
    }

    public void promptCreateSong() {
        System.out.println("\n=== CREATE Song ===");
        System.out.print("Enter song title: ");
        String title = scanner.nextLine();
        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();
        System.out.print("Enter length (e.g. 3:45): ");
        String length = scanner.nextLine();
        int albumId = promptForInt("Enter album ID: ");

        if (songService.createSong(title, genre, length, albumId)) {
            System.out.println("Song created successfully!");
        } else {
            System.out.println("Failed to create song.");
        }
    }

    public void promptUpdateSong() {
        System.out.println("\n=== UPDATE Song ===");
        displayAllSongs();
        int id = promptForInt("Enter song ID to update: ");

        Song current = songService.getSongById(id);
        if (current == null) {
            System.out.println("Song not found or invalid ID.");
            return;
        }

        System.out.print("Enter new title (Enter to keep [" + current.getTitle() + "]): ");
        String titleInput = scanner.nextLine().trim();
        String title = titleInput.isEmpty() ? current.getTitle() : titleInput;

        System.out.print("Enter new genre (Enter to keep [" + current.getGenre() + "]): ");
        String genreInput = scanner.nextLine().trim();
        String genre = genreInput.isEmpty() ? current.getGenre() : genreInput;

        System.out.print("Enter new length (Enter to keep [" + current.getLength() + "]): ");
        String lengthInput = scanner.nextLine().trim();
        String length = lengthInput.isEmpty() ? current.getLength() : lengthInput;

        int albumId = promptForInt("Enter new album ID (current: " + current.getAlbumId() + "): ");

        if (songService.updateSong(id, title, genre, length, albumId)) {
            System.out.println("Song updated successfully!");
            displayAllSongs();
        } else {
            System.out.println("No song updated.");
        }
    }

    public void promptDeleteSong() {
        System.out.println("\n=== DELETE Song ===");
        displayAllSongs();
        int id = promptForInt("Enter song ID to delete: ");

        if (songService.deleteSong(id)) {
            System.out.println("Song ID " + id + " deleted successfully!");
        } else {
            System.out.println("No song deleted.");
        }
    }

    public void promptArchiveSong() {
        System.out.println("\n=== ARCHIVE Song ===");
        displayAllSongs();
        int id = promptForInt("Enter song ID to archive: ");

        if (songService.archiveSong(id)) {
            System.out.println("Song ID " + id + " archived successfully!");
        } else {
            System.out.println("No song archived.");
        }
    }

    public void promptRestoreSong() {
        System.out.println("\n=== RESTORE Song ===");
        List<Song> archived = songService.getAllArchivedSongs();
        printSongTable("\n----- Archived Songs -----", archived, "No archived songs found.");

        if (archived == null || archived.isEmpty()) {
            return;
        }

        int id = promptForInt("Enter song ID to restore: ");
        if (songService.restoreSong(id)) {
            System.out.println("Song ID " + id + " restored successfully!");
        } else {
            System.out.println("No archived song restored.");
        }
    }

    public void promptSearchSongs() {
        System.out.println("\n=== SEARCH Songs ===");
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();

        List<Song> matches = songService.searchSongs(keyword);
        printSongTable("\n----- Search Results -----", matches, "No matching active songs found.");
    }

    private void printSongTable(String header, List<Song> songs, String emptyMessage) {
        String border = "+------+----------------------+--------------+--------+----------------------+";
        System.out.println(header);
        System.out.println(border);
        System.out.printf("| %-4s | %-20s | %-12s | %-6s | %-20s |%n", "ID", "Title", "Genre", "Length", "Album");
        System.out.println(border);

        if (songs == null || songs.isEmpty()) {
            System.out.printf("| %-72s |%n", emptyMessage);
            System.out.println(border);
            return;
        }

        for (Song s : songs) {
            System.out.printf("| %-4d | %-20s | %-12s | %-6s | %-20s |%n",
                    s.getId(), s.getTitle(), s.getGenre(), s.getLength(), s.getAlbumName());
        }
        System.out.println(border);
    }

    private void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private int promptForInt(String promptMessage) {
        while (true) {
            System.out.print(promptMessage);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}