package com.yellog;

import java.io.File;
import java.io.IOException;

public class EFile extends File {
	
	public EFile(String fileName) {
		super(EFiles.getProjectPath() + fileName);
		create();
	}
	
	public EFile(String parent, String child) {
		this(parent + "\\" + child);
	}

    public EFile(File parent, String child) {
        super(parent, child);
        create();
    }
	
	private EFile create() {
		if (!this.exists()) {
			try {
				super.createNewFile();
			} catch (IOException ignored) {}
		}
		return this;
	}
	
}
