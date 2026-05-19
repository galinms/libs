package com.yellog;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.Objects;

public class ERobot extends java.awt.Robot {

	private static final String[] serviceCommands = new String[] {
			"enter", "ctrl", "shift", "alt", "tab", "caps", "backspace", "esc", "f1", "f2",
			"f3", "f4", "f5", "f6", "f7", "f8", "f9", "f10", "f11", "f12",
			"insert", "print screen", "home", "scroll lock", "page up", "pause", "delete", "end", "page down", "left",
			"down", "right", "up", "right shift" };
	
	public ERobot() throws AWTException {}
	
	public void mouseMove(int x, int y, boolean click, int button, double speed, long delay) {
		Point mousePosition = MouseInfo.getPointerInfo().getLocation();
		int mouseX = mousePosition.x;
		int mouseY = mousePosition.y;
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		if (x >= screenSize.width || y >= screenSize.height || x < 0 || y < 0)
			return;
		if (click)
			mousePress(button);
		double dx = (x - mouseX) / 1000.0D;
		double dy = (y - mouseY) / 1000.0D;
		double step;
		for (step = 0.0D; step <= 1000.0D; step += speed) {
			sleep(delay);
			mouseMove((int)(mouseX + dx * step), (int)(mouseY + dy * step));
		}
		if (click)
			mouseRelease(button);
	}
	
	public synchronized void mousePress(int button) {
		if (button == 0) {
			super.mousePress(1024);
		} else if (button == 1) {
			super.mousePress(2048);
		} else if (button == 2) {
			super.mousePress(4096);
		}
	}
	
	public synchronized void mouseRelease(int button) {
		if (button == 0) {
			super.mouseRelease(1024);
		} else if (button == 1) {
			super.mouseRelease(2048);
		} else if (button == 2) {
			super.mouseRelease(4096);
		}
	}
	
	public void mouseClick(int button, long delay) {
		if (button > 2 || button < 0)
			return;
		mousePress(button);
		sleep(delay);
		mouseRelease(button);
	}
	
	public void enterText(String text, long delay) {
		StringBuilder s = new StringBuilder();
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		for (char c : text.toCharArray()) {
			int i = getSymbol(c);
			if (i != 0 && s.toString().isEmpty()) {
				enterSymbol(c, delay);
			} else if (i == 0) {
				s.append(c);
			} else {
				clipboard.setContents(new StringSelection(s.toString()), null);
				sleep(5L);
				s = new StringBuilder();
				commandPress("ctrl");
				keyPress('v');
				keyRelease('v');
				commandRelease("ctrl");
				enterSymbol(c, delay);
			}
		}
		if (!s.toString().isEmpty()) {
			clipboard.setContents(new StringSelection(s.toString()), null);
			sleep(5L);
			commandPress("ctrl");
			keyPress('v');
			keyRelease('v');
			commandRelease("ctrl");
		}
	}
	
	public void enterSymbol(char symbol, long delay) {
		if (String.valueOf(symbol).isEmpty())
			return;
		keyPress(symbol);
		sleep(delay);
		keyRelease(symbol);
	}
	
	public void keyPress(char symbol) {
		keyPress(getSymbol(symbol));
	}
	
	public void keyRelease(char symbol) {
		keyRelease(getSymbol(symbol));
	}
	
	public void enterCommand(String command, long delay) {
		if (command.isEmpty())
			return;
		commandPress(command);
		sleep(delay);
		commandRelease(command);
	}
	
	public void commandPress(String command) {
		int keyCommand = getCommand(command);
		if (keyCommand == 0)
			throw new IllegalArgumentException("Unknown command");
		keyPress(keyCommand);
	}
	
	public void commandRelease(String command) {
		int keyCommand = getCommand(command);
		if (keyCommand == 0)
			throw new IllegalArgumentException("Unknown command");
		keyRelease(keyCommand);
	}
	
	public static int getSymbol(char s) {
		switch (s) {
			case '1':
			
			case '2':
			
			case '3':
			
			case '4':
			
			case '5':
			
			case '6':
			
			case '7':
			
			case '8':
			
			case '9':
			
			case '0':
			
			case 'q':
			
			case 'w':
			
			case 'e':
			
			case 'r':
			
			case 't':
			
			case 'y':
			
			case 'u':
			
			case 'i':
			
			case 'o':
			
			case 'p':
			
			case 'a':
			
			case 's':
			
			case 'd':
			
			case 'f':
			
			case 'g':
			
			case 'h':
			
			case 'j':
			
			case 'k':
			
			case 'l':
			
			case 'z':
			
			case 'x':
			
			case 'c':
			
			case 'v':
			
			case 'b':
			
			case 'n':
			
			case 'm':
			
			case ',':
			
			case '.':
			
			case '<':
			
			case '>':
			
			case '\\':
			
			case ']':
			
			case '[':
			
			case '~':
			
			case '!':
			
			case '@':
			
			case '#':
			
			case '$':
			
			case '^':
			
			case '&':
			
			case '*':
			
			case '(':
			
			case ')':
			
			case '-':
			
			case '=':
			
			case '_':
			
			case '+':
			
			case '/':
			
			case ' ':
			
		}
		return
				
				0;
	}
	
	public static int getCommand(String command) {
		int k = 0;
		if (Objects.equals(command, serviceCommands[0])) {
			k = 10;
		} else if (Objects.equals(command, serviceCommands[1])) {
			k = 17;
		} else if (Objects.equals(command, serviceCommands[2])) {
			k = 16;
		} else if (Objects.equals(command, serviceCommands[3])) {
			k = 18;
		} else if (Objects.equals(command, serviceCommands[4])) {
			k = 9;
		} else if (Objects.equals(command, serviceCommands[5])) {
			k = 20;
		} else if (Objects.equals(command, serviceCommands[6])) {
			k = 8;
		} else if (Objects.equals(command, serviceCommands[7])) {
			k = 27;
		} else if (Objects.equals(command, serviceCommands[8])) {
			k = 112;
		} else if (Objects.equals(command, serviceCommands[9])) {
			k = 113;
		} else if (Objects.equals(command, serviceCommands[10])) {
			k = 114;
		} else if (Objects.equals(command, serviceCommands[11])) {
			k = 115;
		} else if (Objects.equals(command, serviceCommands[12])) {
			k = 116;
		} else if (Objects.equals(command, serviceCommands[13])) {
			k = 117;
		} else if (Objects.equals(command, serviceCommands[14])) {
			k = 118;
		} else if (Objects.equals(command, serviceCommands[15])) {
			k = 119;
		} else if (Objects.equals(command, serviceCommands[16])) {
			k = 120;
		} else if (Objects.equals(command, serviceCommands[17])) {
			k = 121;
		} else if (Objects.equals(command, serviceCommands[18])) {
			k = 122;
		} else if (Objects.equals(command, serviceCommands[19])) {
			k = 123;
		} else if (Objects.equals(command, serviceCommands[20])) {
			k = 155;
		} else if (Objects.equals(command, serviceCommands[21])) {
			k = 154;
		} else if (Objects.equals(command, serviceCommands[22])) {
			k = 36;
		} else if (Objects.equals(command, serviceCommands[23])) {
			k = 145;
		} else if (Objects.equals(command, serviceCommands[24])) {
			k = 33;
		} else if (Objects.equals(command, serviceCommands[25])) {
			k = 19;
		} else if (Objects.equals(command, serviceCommands[26])) {
			k = 127;
		} else if (Objects.equals(command, serviceCommands[27])) {
			k = 35;
		} else if (Objects.equals(command, serviceCommands[28])) {
			k = 34;
		} else if (Objects.equals(command, serviceCommands[29])) {
			k = 37;
		} else if (Objects.equals(command, serviceCommands[30])) {
			k = 40;
		} else if (Objects.equals(command, serviceCommands[31])) {
			k = 39;
		} else if (Objects.equals(command, serviceCommands[32])) {
			k = 38;
		} else if (Objects.equals(command, serviceCommands[33])) {
			k = 16;
		}
		return k;
	}
	
	public static void sleep(long delay) {
		if (delay > 0L)
			try {
				Thread.sleep(delay);
			} catch (InterruptedException ignored) {}
	}
}
