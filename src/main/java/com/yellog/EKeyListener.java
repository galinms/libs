package com.yellog;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class EKeyListener implements java.awt.event.KeyListener {

	private final List<Function<KeyEvent, Boolean>> keyTypedListeners = new ArrayList<>();
	
	private final List<Function<KeyEvent, Boolean>> keyPressedListeners = new ArrayList<>();
	
	private final List<Function<KeyEvent, Boolean>> keyReleasedListeners = new ArrayList<>();

    public EKeyListener addKeyTypedListener(Function<KeyEvent, Boolean> listener) {
        if (listener == null) throw new NullPointerException("Listener cannot be null");
		this.keyTypedListeners.add(listener);
		return this;
	}

    public EKeyListener addKeyPressedListener(Function<KeyEvent, Boolean> listener) {
        if (listener == null) throw new NullPointerException("Listener cannot be null");
		this.keyPressedListeners.add(listener);
		return this;
	}

    public EKeyListener addKeyReleasedListener(Function<KeyEvent, Boolean> listener) {
        if (listener == null) throw new NullPointerException("Listener cannot be null");
		this.keyReleasedListeners.add(listener);
		return this;
	}
	
	public final void keyTyped(KeyEvent e) {
        for (Function<KeyEvent, Boolean> l : this.keyTypedListeners) if (!l.apply(e)) return;
	}
	
	public final void keyPressed(KeyEvent e) {
        for (Function<KeyEvent, Boolean> l : this.keyPressedListeners) if (!l.apply(e)) return;
	}
	
	public final void keyReleased(KeyEvent e) {
        for (Function<KeyEvent, Boolean> l : this.keyReleasedListeners) if (!l.apply(e)) return;
	}

}
