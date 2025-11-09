package gui;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Scanner;
import java.awt.Panel;


public class EnergetskiSistem extends Frame {

	int n, m;
	Button dugme;
	Panel sever;
	Plac plac;
	Baterija baterija;
	public EnergetskiSistem(int n, int m, int kapacitet) {
		this.n=n;
		this.m=m;
		baterija= new Baterija(kapacitet);
		//Dimension dim= new Dimension(500,500);
		setBounds(0,0,500,500);
		setVisible(true);
		setResizable(false);
		setTitle("Energetski sistem");
		populateWindow();
		
		
		revalidate();
		dugme.addActionListener(ae->plac.dodajProizvodjaca(new HidroElektrana(baterija)) );
		
	}
	
	private void populateWindow() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				plac.ugasiElektrane();
				dispose();
			}
		});
		plac= new Plac(n,m);
		plac.setOwner(this);
		//plac.setPreferredSize(new Dimension(500, 500));
		plac.setBackground(Color.WHITE);
		add(plac, BorderLayout.CENTER);
		
		dugme= new Button(); 
		dugme.setLabel("dodaj");
		sever= new Panel();
		sever.add(dugme);
		add(sever, BorderLayout.NORTH); 
		
	}

	public static void main(String arg[]) {
		int n, m;
		Scanner scanner= new Scanner(System.in);
		n= scanner.nextInt();
		m= scanner.nextInt();
		new EnergetskiSistem(n, m,500);
		scanner.close();
		
		
		System.out.println("ne radi mi deo kad miniminiziram ekran, promeni mi se redosled"
				+ "i bolje da skontam tredove, revalidate i repaint" );
	}

}
