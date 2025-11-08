package com.yellog;

import java.io.File;
import java.io.IOException;

public final class Files {

    private Files() {
    }

    public static Class<?> mainClass = Files.class;

    public static String getProjectPath() {
        return new File(mainClass.getProtectionDomain().getCodeSource().getLocation().getPath()).getParent() + "\\";
    }

    public static File createFolder(File file) {
        if (!file.exists()) {
            try {
                java.nio.file.Files.createDirectory(file.toPath());
            } catch (IOException ignored) {
            }
        }
        return file;
    }

}
