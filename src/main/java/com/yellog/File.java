package com.yellog;

import java.io.IOException;

public class File extends java.io.File {
	
	public File(String fileName) {
		super(Files.getProjectPath() + fileName);
		create();
	}
	
	public File(String parent, String child) {
		this(parent + "\\" + child);
	}
	
	private File create() {
		if (!this.exists()) {
			try {
				super.createNewFile();
			} catch (IOException ignored) {}
		}
		return this;
	}
	
}
