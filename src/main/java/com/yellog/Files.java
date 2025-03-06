package com.yellog;

public class Files {
	
	public static Class<?> mainClass = Files.class;
	
	public static String getProjectPath() {
		return mainClass.getProtectionDomain().getCodeSource().getLocation().getPath();
	}
	
}
