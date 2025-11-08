package com.yellog;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class KeyListener implements java.awt.event.KeyListener {
	private final List<Function<KeyEvent, Boolean>> keyTypedListeners = new ArrayList<>();
	
	private final List<Function<KeyEvent, Boolean>> keyPressedListeners = new ArrayList<>();
	
	private final List<Function<KeyEvent, Boolean>> keyReleasedListeners = new ArrayList<>();
	
	public KeyListener addKeyTypedListener(Function<KeyEvent, Boolean> listener) {
		if (listener == null)
			throw new NullPointerException();
		this.keyTypedListeners.add(listener);
		return this;
	}
	
	public KeyListener addKeyPressedListener(Function<KeyEvent, Boolean> listener) {
		if (listener == null)
			throw new NullPointerException();
		this.keyPressedListeners.add(listener);
		return this;
	}
	
	public KeyListener addKeyReleasedListener(Function<KeyEvent, Boolean> listener) {
		if (listener == null)
			throw new NullPointerException();
		this.keyReleasedListeners.add(listener);
		return this;
	}
	
	public final void keyTyped(KeyEvent e) {
		for (Function<KeyEvent, Boolean> l : this.keyTypedListeners) {
			if (((Boolean)l.apply(e)).equals(Boolean.valueOf(false)))
				return;
		}
	}
	
	public final void keyPressed(KeyEvent e) {
		for (Function<KeyEvent, Boolean> l : this.keyPressedListeners) {
			if (((Boolean)l.apply(e)).equals(Boolean.valueOf(false)))
				return;
		}
	}
	
	public final void keyReleased(KeyEvent e) {
		for (Function<KeyEvent, Boolean> l : this.keyReleasedListeners) {
			if (((Boolean)l.apply(e)).equals(Boolean.valueOf(false)))
				return;
		}
	}
}
