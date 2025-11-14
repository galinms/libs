package com.yellog;

import java.io.File;
import java.io.IOException;
import java.net.URL;

public final class Files {

    private Files() {
    }

    public static Class<?> mainClass = Files.class;

    public static String getProjectPath() {
        return new File(mainClass.getProtectionDomain().getCodeSource().getLocation().getPath()).getParent() + "\\";
    }

    public static URL getProjectFileAsURL(String path, String name) {
        return getProjectFileAsURL(path + "/" + name);
    }

    public static URL getProjectFileAsURL(String both) {
        return Thread.currentThread().getContextClassLoader().getResource(both);
    }

    public static File getProjectFile(String path, String name) {
        return new File(getProjectFileAsURL(path, name).getPath());
    }

    public static File getProjectFile(String both) {
        return new File(getProjectFileAsURL(both).getPath());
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
