package com.yellog;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Key implements KeyListener {
	private final List<Listener> listeners = new ArrayList<>();
	
	private final List<String> keysList = new ArrayList<>();
	
	public void addListener(Listener listener) {
		this.listeners.add(listener);
	}
	
	public final void keyTyped(KeyEvent e) {}
	
	public final void keyPressed(KeyEvent e) {
		String str = KeyEvent.getKeyText(e.getKeyCode());
		this.keysList.add(str);
	}
	
	public final void keyReleased(KeyEvent e) {
		for (Listener c : this.listeners) {
			if (this.keysList.size() == c.keysCount)
				c.consumer.accept(new ArrayList<>(this.keysList));
		}
		String str = KeyEvent.getKeyText(e.getKeyCode());
		this.keysList.remove(str);
	}
	
	public static class Listener {
		private final int keysCount;
		
		private final Consumer<List<String>> consumer;
		
		public Listener(Consumer<List<String>> consumer) {
			this(consumer, 1);
		}
		
		public Listener(Consumer<List<String>> consumer, int keysCount) {
			this.consumer = consumer;
			this.keysCount = keysCount;
		}
	}
}
