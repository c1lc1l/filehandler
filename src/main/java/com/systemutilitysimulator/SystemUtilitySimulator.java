package com.systemutilitysimulator;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

/**
 * System Utility Simulator
 * Demonstrates system utilities and their impact on operating system
 * Author: Student
 * Course: College of Informatics - PCU Dasma
 */
public class SystemUtilitySimulator {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static SystemMonitor monitor = new SystemMonitor();
    private static FileManager fileManager = new FileManager();
    private static DiskOptimizer diskOptimizer = new DiskOptimizer();
    private static SystemCleaner systemCleaner = new SystemCleaner();
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("    SYSTEM UTILITY SIMULATOR");
        System.out.println("    College of Informatics - PCU Dasma");
        System.out.println("=".repeat(60));
        
        // Initialize system state
        monitor.initializeSystem();
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getUserChoice(1, 7);
            
            switch (choice) {
                case 1:
                    runFileManager();
                    break;
                case 2:
                    runDiskOptimization();
                    break;
                case 3:
                    runSystemCleaning();
                    break;
                case 4:
                    runSystemMonitoring();
                    break;
                case 5:
                    displaySystemInfo();
                    break;
                case 6:
                    simulateSystemImpact();
                    break;
                case 7:
                    running = false;
                    System.out.println("\nThank you for using System Utility Simulator!");
                    break;
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("MAIN MENU - System Utilities");
        System.out.println("=".repeat(50));
        System.out.println("1. File Manager Operations");
        System.out.println("2. Disk Optimization");
        System.out.println("3. System Cleaning");
        System.out.println("4. System Monitoring");
        System.out.println("5. Display System Information");
        System.out.println("6. Simulate System Impact");
        System.out.println("7. Exit");
        System.out.print("\nEnter your choice (1-7): ");
    }
    
    private static int getUserChoice(int min, int max) {
        while (true) {
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.print("Invalid choice. Please enter " + min + "-" + max + ": ");
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.nextLine(); // consume invalid input
            }
        }
    }
    
    private static void runFileManager() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("FILE MANAGER OPERATIONS");
        System.out.println("-".repeat(40));
        
        System.out.println("1. Create File");
        System.out.println("2. Delete File");
        System.out.println("3. Copy File");
        System.out.println("4. List Files");
        System.out.print("Choose operation (1-4): ");
        
        int choice = getUserChoice(1, 4);
        
        switch (choice) {
            case 1:
                fileManager.createFile();
                break;
            case 2:
                fileManager.deleteFile();
                break;
            case 3:
                fileManager.copyFile();
                break;
            case 4:
                fileManager.listFiles();
                break;
        }
    }
    
    private static void runDiskOptimization() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("DISK OPTIMIZATION");
        System.out.println("-".repeat(40));
        
        diskOptimizer.analyzeDisk();
        diskOptimizer.defragmentDisk();
        monitor.updateSystemPerformance(15); // Optimization improves performance
    }
    
    private static void runSystemCleaning() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("SYSTEM CLEANING");
        System.out.println("-".repeat(40));
        
        systemCleaner.cleanTempFiles();
        systemCleaner.cleanRecycleBin();
        systemCleaner.cleanRegistry();
        monitor.updateSystemPerformance(10); // Cleaning improves performance
    }
    
    private static void runSystemMonitoring() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("SYSTEM MONITORING");
        System.out.println("-".repeat(40));
        
        monitor.displayRealTimeStats();
        monitor.generatePerformanceReport();
    }
    
    private static void displaySystemInfo() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("SYSTEM INFORMATION");
        System.out.println("-".repeat(40));
        
        monitor.displaySystemInfo();
    }
    
    private static void simulateSystemImpact() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("SYSTEM IMPACT SIMULATION");
        System.out.println("-".repeat(40));
        
        System.out.println("Simulating various system utilities and their impacts...\n");
        
        // Simulate heavy file operations
        System.out.println("Running heavy file operations...");
        monitor.simulateLoad("High disk I/O", -20);
        
        // Simulate antivirus scan
        System.out.println("Running antivirus scan...");
        monitor.simulateLoad("Antivirus scan", -15);
        
        // Simulate system optimization
        System.out.println("Running system optimization...");
        monitor.simulateLoad("System optimization", +25);
        
        monitor.displayCurrentStatus();
    }
}

/**
 * System Monitor Class - Monitors system performance and resources
 */
class SystemMonitor {
    private int cpuUsage;
    private int memoryUsage;
    private int diskUsage;
    private int systemPerformance;
    private List<String> systemLogs;
    
    public SystemMonitor() {
        this.systemLogs = new ArrayList<>();
        initializeSystem();
    }
    
    public void initializeSystem() {
        this.cpuUsage = ThreadLocalRandom.current().nextInt(20, 40);
        this.memoryUsage = ThreadLocalRandom.current().nextInt(30, 50);
        this.diskUsage = ThreadLocalRandom.current().nextInt(40, 70);
        this.systemPerformance = 75;
        
        logEvent("System initialized successfully");
    }
    
    public void displayRealTimeStats() {
        System.out.println("Real-time System Statistics:");
        System.out.println("CPU Usage: " + cpuUsage + "%");
        System.out.println("Memory Usage: " + memoryUsage + "%");
        System.out.println("Disk Usage: " + diskUsage + "%");
        System.out.println("System Performance Index: " + systemPerformance + "/100");
        
        // Simulate fluctuating values
        updateStats();
    }
    
    public void displaySystemInfo() {
        System.out.println("Operating System: Windows 10 Simulation");
        System.out.println("Processor: Intel Core i7-9700K @ 3.60GHz (Simulated)");
        System.out.println("Total RAM: 16 GB (Simulated)");
        System.out.println("Available RAM: " + (16 - (memoryUsage * 16 / 100)) + " GB");
        System.out.println("Total Disk Space: 1 TB (Simulated)");
        System.out.println("Available Disk Space: " + (1000 - (diskUsage * 10)) + " GB");
        System.out.println("System Uptime: " + generateUptime());
    }
    
    public void generatePerformanceReport() {
        System.out.println("\n--- SYSTEM PERFORMANCE REPORT ---");
        System.out.println("Report Generated: " + getCurrentTimestamp());
        System.out.println("Performance Index: " + systemPerformance + "/100");
        
        if (systemPerformance >= 80) {
            System.out.println("Status: EXCELLENT - System running optimally");
        } else if (systemPerformance >= 60) {
            System.out.println("Status: GOOD - Minor optimizations recommended");
        } else if (systemPerformance >= 40) {
            System.out.println("Status: FAIR - System cleanup recommended");
        } else {
            System.out.println("Status: POOR - Immediate optimization required");
        }
        
        System.out.println("\nRecommendations:");
        if (cpuUsage > 80) System.out.println("• High CPU usage detected - close unnecessary programs");
        if (memoryUsage > 80) System.out.println("• High memory usage - consider adding more RAM");
        if (diskUsage > 85) System.out.println("• Low disk space - run disk cleanup utility");
    }
    
    public void updateSystemPerformance(int change) {
        systemPerformance = Math.max(0, Math.min(100, systemPerformance + change));
        logEvent("System performance updated: " + (change > 0 ? "+" : "") + change + " points");
    }
    
    public void simulateLoad(String operation, int performanceImpact) {
        System.out.println("Processing: " + operation + "...");
        
        // Simulate processing time
        for (int i = 0; i <= 100; i += 20) {
            try {
                Thread.sleep(300);
                System.out.print("\rProgress: " + i + "% ");
                System.out.print("█".repeat(i / 5) + "▒".repeat(20 - i / 5));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        System.out.println("\n" + operation + " completed!");
        updateSystemPerformance(performanceImpact);
        updateStats();
    }
    
    public void displayCurrentStatus() {
        System.out.println("\n--- CURRENT SYSTEM STATUS ---");
        displayRealTimeStats();
    }
    
    private void updateStats() {
        // Simulate natural fluctuation in system resources
        cpuUsage = Math.max(10, Math.min(95, 
            cpuUsage + ThreadLocalRandom.current().nextInt(-5, 6)));
        memoryUsage = Math.max(20, Math.min(90, 
            memoryUsage + ThreadLocalRandom.current().nextInt(-3, 4)));
        diskUsage = Math.max(30, Math.min(95, 
            diskUsage + ThreadLocalRandom.current().nextInt(-1, 2)));
    }
    
    private void logEvent(String event) {
        String timestamp = getCurrentTimestamp();
        systemLogs.add(timestamp + " - " + event);
    }
    
    private String getCurrentTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }
    
    private String generateUptime() {
        int hours = ThreadLocalRandom.current().nextInt(1, 168);
        int minutes = ThreadLocalRandom.current().nextInt(0, 60);
        return String.format("%d hours, %d minutes", hours, minutes);
    }
}

/**
 * File Manager Class - Handles file operations
 */
class FileManager {
    private List<String> files;
    
    public FileManager() {
        this.files = new ArrayList<>();
        // Initialize with some sample files
        files.add("document1.txt");
        files.add("presentation.pptx");
        files.add("photo.jpg");
        files.add("music.mp3");
    }
    
    public void createFile() {
        System.out.print("Enter filename to create: ");
        String filename = new Scanner(System.in).nextLine();
        
        if (files.contains(filename)) {
            System.out.println("File already exists!");
        } else {
            files.add(filename);
            System.out.println("File '" + filename + "' created successfully!");
            simulateFileOperation("Creating file");
        }
    }
    
    public void deleteFile() {
        if (files.isEmpty()) {
            System.out.println("No files to delete.");
            return;
        }
        
        listFiles();
        System.out.print("Enter filename to delete: ");
        String filename = new Scanner(System.in).nextLine();
        
        if (files.remove(filename)) {
            System.out.println("File '" + filename + "' deleted successfully!");
            simulateFileOperation("Deleting file");
        } else {
            System.out.println("File not found!");
        }
    }
    
    public void copyFile() {
        if (files.isEmpty()) {
            System.out.println("No files to copy.");
            return;
        }
        
        listFiles();
        System.out.print("Enter filename to copy: ");
        String source = new Scanner(System.in).nextLine();
        
        if (files.contains(source)) {
            System.out.print("Enter new filename: ");
            String destination = new Scanner(System.in).nextLine();
            
            files.add(destination);
            System.out.println("File copied from '" + source + "' to '" + destination + "'");
            simulateFileOperation("Copying file");
        } else {
            System.out.println("Source file not found!");
        }
    }
    
    public void listFiles() {
        System.out.println("\n--- FILE LISTING ---");
        if (files.isEmpty()) {
            System.out.println("No files found.");
        } else {
            for (int i = 0; i < files.size(); i++) {
                System.out.printf("%d. %s\n", i + 1, files.get(i));
            }
        }
        System.out.println("Total files: " + files.size());
    }
    
    private void simulateFileOperation(String operation) {
        System.out.print(operation + "... ");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Done!");
    }
}

/**
 * Disk Optimizer Class - Handles disk optimization operations
 */
class DiskOptimizer {
    
    public void analyzeDisk() {
        System.out.println("Analyzing disk structure...");
        
        // Simulate disk analysis
        String[] analysisSteps = {
            "Scanning file allocation table...",
            "Checking for fragmented files...",
            "Analyzing disk clusters...",
            "Calculating optimization potential..."
        };
        
        for (String step : analysisSteps) {
            System.out.println(step);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        int fragmentationLevel = ThreadLocalRandom.current().nextInt(15, 45);
        System.out.println("Disk fragmentation level: " + fragmentationLevel + "%");
        
        if (fragmentationLevel > 30) {
            System.out.println("Recommendation: Defragmentation needed");
        } else {
            System.out.println("Recommendation: Disk is in good condition");
        }
    }
    
    public void defragmentDisk() {
        System.out.println("\nStarting disk defragmentation...");
        
        // Simulate defragmentation progress
        for (int progress = 0; progress <= 100; progress += 10) {
            try {
                Thread.sleep(300);
                System.out.print("\rDefragmentation Progress: " + progress + "% ");
                System.out.print("█".repeat(progress / 5) + "░".repeat(20 - progress / 5));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println("\nDefragmentation completed successfully!");
        System.out.println("• Relocated " + ThreadLocalRandom.current().nextInt(500, 2000) + " file fragments");
        System.out.println("• Consolidated " + ThreadLocalRandom.current().nextInt(50, 200) + " MB of free space");
        System.out.println("• Expected performance improvement: 5-15%");
    }
}

/**
 * System Cleaner Class - Handles system cleaning operations
 */
class SystemCleaner {
    
    public void cleanTempFiles() {
        System.out.println("Cleaning temporary files...");
        
        int filesFound = ThreadLocalRandom.current().nextInt(50, 500);
        int sizeFreed = ThreadLocalRandom.current().nextInt(100, 1000);
        
        simulateCleaningProgress("temp files");
        
        System.out.println("Temporary files cleanup completed:");
        System.out.println("• Files removed: " + filesFound);
        System.out.println("• Space freed: " + sizeFreed + " MB");
    }
    
    public void cleanRecycleBin() {
        System.out.println("Emptying Recycle Bin...");
        
        int itemsFound = ThreadLocalRandom.current().nextInt(10, 100);
        int sizeFreed = ThreadLocalRandom.current().nextInt(50, 2000);
        
        simulateCleaningProgress("recycle bin");
        
        System.out.println("Recycle Bin cleanup completed:");
        System.out.println("• Items removed: " + itemsFound);
        System.out.println("• Space freed: " + sizeFreed + " MB");
    }
    
    public void cleanRegistry() {
        System.out.println("Cleaning system registry...");
        
        int entriesFound = ThreadLocalRandom.current().nextInt(20, 150);
        
        String[] registryTasks = {
            "Scanning for invalid entries...",
            "Checking application references...",
            "Validating system paths...",
            "Removing obsolete entries..."
        };
        
        for (String task : registryTasks) {
            System.out.println(task);
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        System.out.println("Registry cleanup completed:");
        System.out.println("• Invalid entries removed: " + entriesFound);
        System.out.println("• Registry optimization: Complete");
    }
    
    private void simulateCleaningProgress(String operation) {
        for (int i = 0; i <= 100; i += 25) {
            try {
                Thread.sleep(200);
                System.out.println("Cleaning " + operation + "... " + i + "%");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}