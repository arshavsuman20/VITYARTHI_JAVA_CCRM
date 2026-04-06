<<<<<<< HEAD
package edu.ccrm.io;
=======
package io;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Stream;

public class BackupService {
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    
    public Path createBackup(Path sourceDir, Path backupRoot) throws IOException {
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);
        Path backupDir = backupRoot.resolve("backup_" + timestamp);
        
        Files.createDirectories(backupDir);
        copyDirectory(sourceDir, backupDir);
        
        return backupDir;
    }
    
    private void copyDirectory(Path source, Path target) throws IOException {
        try (Stream<Path> paths = Files.walk(source)) {
            paths.forEach(sourcePath -> {
                try {
                    Path targetPath = target.resolve(source.relativize(sourcePath));
                    if (Files.isDirectory(sourcePath)) {
                        Files.createDirectories(targetPath);
                    } else {
                        Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
                    }
                } catch (IOException e) {
                    throw new RuntimeException("Failed to copy: " + sourcePath, e);
                }
            });
        }
    }
    
    public long calculateBackupSize(Path backupDir) throws IOException {
        try (Stream<Path> paths = Files.walk(backupDir)) {
            return paths.filter(Files::isRegularFile)
                       .mapToLong(this::getFileSize)
                       .sum();
        }
    }
    
    private long getFileSize(Path path) {
        try {
            return Files.size(path);
        } catch (IOException e) {
            return 0;
        }
    }
    
    // Recursive method to calculate directory size
    public long calculateDirectorySizeRecursive(Path directory) {
        assert Files.exists(directory) : "Directory must exist";
        assert Files.isDirectory(directory) : "Path must be a directory";
        
        try (Stream<Path> paths = Files.list(directory)) {
            return paths.mapToLong(path -> {
                if (Files.isDirectory(path)) {
                    return calculateDirectorySizeRecursive(path);
                } else {
                    return getFileSize(path);
                }
            }).sum();
        } catch (IOException e) {
            return 0;
        }
    }
}