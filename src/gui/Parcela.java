package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.Label;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public abstract class Parcela extends Label {

	char oznaka;
	Plac owner;
	public Parcela(char c, Color color) throws HeadlessException {
		oznaka=c;
		this.setAlignment(Label.CENTER);
		setBackground(color);
		this.setFont(new Font("Serif", Font.BOLD, 14));
		this.setForeground(Color.WHITE);
		setText(String.valueOf(c));
		
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				getParent().dispatchEvent(e);
			}
			}
		);}
	
	public void setOwner(Plac owner) {
		this.owner=owner;
	}
	
	public void promeniBoju(Color color) {
		setBackground(color);
	}
		

}
