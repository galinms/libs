package com.yellog;

import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MouseListener implements java.awt.event.MouseListener {
	private final List<Function<MouseEvent, Boolean>> mouseClickedListeners = new ArrayList<>();
	
	private final List<Function<MouseEvent, Boolean>> mousePressedListeners = new ArrayList<>();
	
	private final List<Function<MouseEvent, Boolean>> mouseReleasedListeners = new ArrayList<>();
	
	private final List<Function<MouseEvent, Boolean>> mouseEnteredListeners = new ArrayList<>();
	
	private final List<Function<MouseEvent, Boolean>> mouseExitedListeners = new ArrayList<>();
	
	public MouseListener addMouseClickedListeners(Function<MouseEvent, Boolean> func) {
		this.mouseClickedListeners.add(func);
		return this;
	}
	
	public MouseListener addMousePressedListeners(Function<MouseEvent, Boolean> func) {
		this.mousePressedListeners.add(func);
		return this;
	}
	
	public MouseListener addMouseReleasedListeners(Function<MouseEvent, Boolean> func) {
		this.mouseReleasedListeners.add(func);
		return this;
	}
	
	public MouseListener addMouseEnteredListeners(Function<MouseEvent, Boolean> func) {
		this.mouseEnteredListeners.add(func);
		return this;
	}
	
	public MouseListener addMouseExitedListeners(Function<MouseEvent, Boolean> func) {
		this.mouseExitedListeners.add(func);
		return this;
	}
	
	public final void mouseClicked(MouseEvent e) {
		for (Function<MouseEvent, Boolean> listener : this.mouseClickedListeners) {
			if (((Boolean)listener.apply(e)).equals(Boolean.valueOf(false)))
				return;
		}
	}
	
	public final void mousePressed(MouseEvent e) {
		for (Function<MouseEvent, Boolean> listener : this.mousePressedListeners) {
			if (((Boolean)listener.apply(e)).equals(Boolean.valueOf(false)))
				return;
		}
	}
	
	public final void mouseReleased(MouseEvent e) {
		for (Function<MouseEvent, Boolean> listener : this.mouseReleasedListeners) {
			if (((Boolean)listener.apply(e)).equals(Boolean.valueOf(false)))
				return;
		}
	}
	
	public final void mouseEntered(MouseEvent e) {
		for (Function<MouseEvent, Boolean> listener : this.mouseEnteredListeners) {
			if (((Boolean)listener.apply(e)).equals(Boolean.valueOf(false)))
				return;
		}
	}
	
	public final void mouseExited(MouseEvent e) {
		for (Function<MouseEvent, Boolean> listener : this.mouseExitedListeners) {
			if (((Boolean)listener.apply(e)).equals(Boolean.valueOf(false)))
				return;
		}
	}
}
