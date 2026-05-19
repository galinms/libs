package com.yellog;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class EMouseListener {
	private final List<Consumer<EMouseEvent>> mouseClickedListeners = new ArrayList<>();
	
	private final List<Consumer<EMouseEvent>> mousePressedListeners = new ArrayList<>();
	
	private final List<Consumer<EMouseEvent>> mouseReleasedListeners = new ArrayList<>();

	private final List<Consumer<EMouseEvent>> mouseEnteredListeners = new ArrayList<>();
	
	private final List<Consumer<EMouseEvent>> mouseExitedListeners = new ArrayList<>();
	
	public EMouseListener addMouseClickedListeners(Consumer<EMouseEvent> func) {
		this.mouseClickedListeners.add(func);
		return this;
	}
	
	public EMouseListener addMousePressedListeners(Consumer<EMouseEvent> func) {
		this.mousePressedListeners.add(func);
		return this;
	}
	
	public EMouseListener addMouseReleasedListeners(Consumer<EMouseEvent> func) {
		this.mouseReleasedListeners.add(func);
		return this;
	}
	
	public EMouseListener addMouseEnteredListeners(Consumer<EMouseEvent> func) {
		this.mouseEnteredListeners.add(func);
		return this;
	}
	
	public EMouseListener addMouseExitedListeners(Consumer<EMouseEvent> func) {
		this.mouseExitedListeners.add(func);
		return this;
	}
	
	public final void mouseClicked(EMouseEvent e) {
		for (Consumer<EMouseEvent> listener : this.mouseClickedListeners) listener.accept(e);
	}
	
	public final void mousePressed(EMouseEvent e) {
		for (Consumer<EMouseEvent> listener : this.mousePressedListeners) listener.accept(e);
	}

	public final void mouseReleased(EMouseEvent e) {
		for (Consumer<EMouseEvent> listener : this.mouseReleasedListeners) listener.accept(e);
	}
	
	public final void mouseEntered(EMouseEvent e) {
		for (Consumer<EMouseEvent> listener : this.mouseEnteredListeners) listener.accept(e);
	}
	
	public final void mouseExited(EMouseEvent e) {
		for (Consumer<EMouseEvent> listener : this.mouseExitedListeners) listener.accept(e);
	}
}
