package com.example.icsr;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public final class AppPaths {
    private static final Path APP_DIR = Paths.get(System.getProperty("user.home"), ".icsr");
    private static final Path DATA_FILE = APP_DIR.resolve("Data.txt");
    private static final Path PAST_DATA_FILE = APP_DIR.resolve("pastData.txt");
    private static final Path CART_FILE = APP_DIR.resolve("toCart.txt");

    static {
        try {
            ensureSeedFile("Data.txt", DATA_FILE, true);
            ensureSeedFile("pastData.txt", PAST_DATA_FILE, true);
            ensureSeedFile("toCart.txt", CART_FILE, false);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private AppPaths() {
    }

    private static void ensureSeedFile(String resourceName, Path target, boolean copySeed) throws IOException {
        Files.createDirectories(APP_DIR);
        if (Files.exists(target)) {
            return;
        }
        if (copySeed) {
            try (InputStream in = AppPaths.class.getResourceAsStream("/com/example/icsr/" + resourceName)) {
                if (in != null) {
                    Files.copy(in, target);
                    return;
                }
            }
        }
        Files.createFile(target);
    }

    public static String dataFile() {
        return DATA_FILE.toString();
    }

    public static String pastDataFile() {
        return PAST_DATA_FILE.toString();
    }

    public static String cartFile() {
        return CART_FILE.toString();
    }

    public static void clearCartFile() throws IOException {
        Files.createDirectories(APP_DIR);
        Files.newBufferedWriter(CART_FILE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING).close();
    }
}
