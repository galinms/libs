package com.yellog;

public class Files {
	
	public Class<?> mainClass = Files.class;
	
	public String getProjectPath() {
		return mainClass.getProtectionDomain().getCodeSource().getLocation().getPath();
	}
	
}
