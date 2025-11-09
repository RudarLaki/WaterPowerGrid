package gui;

public class Baterija {

	int kapacitet;
	int trenutno;
	public Baterija(int kapacitet) {
		this.kapacitet=kapacitet;
		trenutno=kapacitet;
	}
	public void isprazni() {
		trenutno=0;
	}
	public void dopuni(int dopuna) {
		trenutno=(trenutno+dopuna>=kapacitet?kapacitet: trenutno+dopuna);
	}
	public boolean puna() {
		return (trenutno==kapacitet);
	}

}
