package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Album;
import com.joysistvi.recordingapp.service.AlbumService;
import java.util.List;
import java.util.Scanner;

public class AlbumView {
    private final AlbumService albumService;
    private final Scanner scanner;

    public AlbumView(AlbumService albumService, Scanner scanner) {
        this.albumService = albumService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== ALBUM MANAGEMENT ===");
            System.out.println("1. View All Active Albums");
            System.out.println("2. Create Album");
            System.out.println("3. Update Album");
            System.out.println("4. Search Albums");
            System.out.println("5. Archive Album");
            System.out.println("6. Restore Album");
            System.out.println("7. Delete Album");
            System.out.println("0. Back");

            int choice = promptForInt("Choose an option: ");
            switch (choice) {
                case 1 -> { displayAllAlbums(); pressEnterToContinue(); }
                case 2 -> { promptCreateAlbum(); pressEnterToContinue(); }
                case 3 -> { promptUpdateAlbum(); pressEnterToContinue(); }
                case 4 -> { promptSearchAlbums(); pressEnterToContinue(); }
                case 5 -> { promptArchiveAlbum(); pressEnterToContinue(); }
                case 6 -> { promptRestoreAlbum(); pressEnterToContinue(); }
                case 7 -> { promptDeleteAlbum(); pressEnterToContinue(); }
                case 0 -> { return; }
                default -> { System.out.println("Invalid option. Please try again."); pressEnterToContinue(); }
            }
        }
    }

    public void displayAllAlbums() {
        printAlbumTable("\n----- Active Albums -----", albumService.getAllActiveAlbums(), "No active albums found.");
    }

    public void displayArchivedAlbums() {
        printAlbumTable("\n----- Archived Albums -----", albumService.getAllArchivedAlbums(), "No archived albums found.");
    }

    public void promptCreateAlbum() {
        System.out.println("\n=== CREATE Album ===");
        System.out.print("Enter album name: ");
        String name = scanner.nextLine();
        int year = promptForInt("Enter release year: ");
        int artistId = promptForInt("Enter artist ID: ");

        if (albumService.createAlbum(name, year, artistId)) {
            System.out.println("Album created successfully!");
        } else {
            System.out.println("Failed to create album.");
        }
    }

    public void promptUpdateAlbum() {
        System.out.println("\n=== UPDATE Album ===");
        displayAllAlbums();
        int id = promptForInt("Enter album ID to update: ");

        Album current = albumService.getAlbumById(id);
        if (current == null) {
            System.out.println("Album not found or invalid ID.");
            return;
        }

        System.out.print("Enter new name (Enter to keep [" + current.getName() + "]): ");
        String nameInput = scanner.nextLine().trim();
        String name = nameInput.isEmpty() ? current.getName() : nameInput;

        int year = promptForInt("Enter new year (current: " + current.getYear() + "): ");
        int artistId = promptForInt("Enter new artist ID (current: " + current.getArtistId() + "): ");

        if (albumService.updateAlbum(id, name, year, artistId)) {
            System.out.println("Album updated successfully!");
            displayAllAlbums();
        } else {
            System.out.println("No album updated.");
        }
    }

    public void promptDeleteAlbum() {
        System.out.println("\n=== DELETE Album ===");
        displayAllAlbums();
        int id = promptForInt("Enter album ID to delete: ");

        if (albumService.deleteAlbum(id)) {
            System.out.println("Album ID " + id + " deleted successfully!");
        } else {
            System.out.println("No album deleted.");
        }
    }

    public void promptArchiveAlbum() {
        System.out.println("\n=== ARCHIVE Album ===");
        displayAllAlbums();
        int id = promptForInt("Enter album ID to archive: ");

        if (albumService.archiveAlbum(id)) {
            System.out.println("Album ID " + id + " archived successfully!");
        } else {
            System.out.println("No album archived.");
        }
    }

    public void promptRestoreAlbum() {
        System.out.println("\n=== RESTORE Album ===");
        List<Album> archived = albumService.getAllArchivedAlbums();
        printAlbumTable("\n----- Archived Albums -----", archived, "No archived albums found.");

        if (archived == null || archived.isEmpty()) {
            return;
        }

        int id = promptForInt("Enter album ID to restore: ");
        if (albumService.restoreAlbum(id)) {
            System.out.println("Album ID " + id + " restored successfully!");
        } else {
            System.out.println("No archived album restored.");
        }
    }

    public void promptSearchAlbums() {
        System.out.println("\n=== SEARCH Albums ===");
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();

        List<Album> matches = albumService.searchAlbums(keyword);
        printAlbumTable("\n----- Search Results -----", matches, "No matching active albums found.");
    }

    private void printAlbumTable(String header, List<Album> albums, String emptyMessage) {
        String border = "+------+--------------------------+--------+----------------------+";
        System.out.println(header);
        System.out.println(border);
        System.out.printf("| %-4s | %-24s | %-6s | %-20s |%n", "ID", "Album Name", "Year", "Artist");
        System.out.println(border);

        if (albums == null || albums.isEmpty()) {
            System.out.printf("| %-65s |%n", emptyMessage);
            System.out.println(border);
            return;
        }

        for (Album a : albums) {
            System.out.printf("| %-4d | %-24s | %-6d | %-20s |%n",
                    a.getId(), a.getName(), a.getYear(), a.getArtistName());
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