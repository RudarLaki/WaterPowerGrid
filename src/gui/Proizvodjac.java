package gui;

import java.awt.Color;
import java.awt.HeadlessException;
import java.util.Random;

public abstract class  Proizvodjac extends Parcela implements Runnable {
	Baterija baterija;
	int vreme;
	Thread thread;

	public Proizvodjac(char oznaka, Color boja, int vreme, Baterija bat) throws HeadlessException {
		super(oznaka, boja);
		baterija=bat;
		this.vreme=vreme + (new Random().nextInt(300));
		thread= new Thread(this);
		thread.start();
	}

	

//	@Override
//	public void paint(Graphics g) {
//		super.paint(g);
//		thread= new Thread();
//		thread.start();
//	}
	
	
	@Override
	public void run() {
		try {
			while(!Thread.interrupted()) {
			
				Thread.sleep(vreme);
				
				if(uspesnaProizvodnja()) {
					baterija.dopuni(getBrojJedinica());
					setForeground(Color.RED);
				    Thread.sleep(300);
				    }
				setForeground(Color.WHITE);;
				}
			} catch (InterruptedException e) {}
		synchronized (this) {
			thread=null;
			notify();
		}
		
	}

	
	
	protected abstract boolean uspesnaProizvodnja();



	protected abstract int getBrojJedinica();



	protected synchronized void zaustavi() {
		if(thread!=null)
			thread.interrupt();
		try {
			while(thread!=null)
				wait();	
			} catch (InterruptedException e) {}
		
	}


}
