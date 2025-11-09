package gui;

import java.awt.Color;
import java.awt.HeadlessException;

public class HidroElektrana extends Proizvodjac implements Runnable {

	int brojOkruzujucih;

	static char oznaka='H';
	public HidroElektrana(Baterija bat) throws HeadlessException {
		super(oznaka, Color.BLUE, 1500, bat);
		brojOkruzujucih=0;
	}

	public void setBrojOkruzujucih(int broj) {
		brojOkruzujucih=broj;
	}
	@Override
	protected int getBrojJedinica() {
		
		return brojOkruzujucih;
	}

	@Override
	protected boolean uspesnaProizvodnja() {
		if(brojOkruzujucih!=0) return true;
		return false;
	}


}
