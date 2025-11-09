package gui;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Plac extends Panel {
    EnergetskiSistem owner = null;
    Parcela selected = null;
    int n, m;
    int selectedRow, selectedColumn;
    Parcela parcele[][];

    public Plac(int n, int m) {
        parcele = new Parcela[n][m];
        this.n = n;
        this.m = m;
        populateWindow();
        

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getXOnScreen() - getX();
                int y = e.getYOnScreen() - getY();

                selectedColumn = x * m / getWidth();
                selectedRow = y * n / getHeight();

                if (selected != null) {
                    selected.setFont(new Font("Serif", Font.BOLD, 14));
                }

                selected = parcele[selectedRow][selectedColumn];
                selected.setFont(new Font("Serif", Font.BOLD, 20));
                repaint();
            }
            
        });
    }

    private void populateWindow() {
    	setLayout(new GridLayout(n, m, 5, 5));
        setVisible(true);

        for (int i = 0; i < m * n; i++) {
            TravnataPovrs par1 = new TravnataPovrs();
            VodenaPovrs par2 = new VodenaPovrs();

            if (Math.random() > 0.3) {
            	
                parcele[i / m][i % m] = par1;
                add(par1);
                par1.setOwner(this);
            } else {
    
                parcele[i / m][i % m] = par2;
                add(par2);
                par2.setOwner(this);
            }
        }

        repaint();
	}

	public void setOwner(EnergetskiSistem owner) {
        this.owner = owner;
    }

    public void dodajProizvodjaca(Proizvodjac proizvodjac) {
    	if(selected==null ) return;
    	 
    	parcele[selectedRow][selectedColumn]=proizvodjac;
    	parcele[selectedRow][selectedColumn].setBounds(selected.getBounds());
    	remove(selected);
    	add(parcele[selectedRow][selectedColumn]);
    	proizvodjac.setOwner(this);
    	
    	if(proizvodjac instanceof HidroElektrana) {
    		HidroElektrana hidro= (HidroElektrana) proizvodjac;
    		azurirajHidroElektrane(hidro);
    		}
    	
    	selected=null;

         repaint();

    }

	private void azurirajHidroElektrane(HidroElektrana proizvodjac) {
		int broj=0;
		boolean vodena=(selected instanceof VodenaPovrs? true:false);
		for(int i=-1; i<=1;i++)
			for(int j=-1; j<=1;j++) {
				int pomrow=i+selectedRow;
				int pomcol=j+selectedColumn;
				if(i==0 && j==0) continue;
				if(pomrow<0 || pomrow>=n || pomcol>=m || pomcol<0) continue;
				if(parcele[pomrow][pomcol] instanceof HidroElektrana && vodena) {
					HidroElektrana pom=(HidroElektrana) parcele[pomrow][pomcol];
					int pom1=pom.getBrojJedinica();
					pom.setBrojOkruzujucih(--pom1);
				}
				if(parcele[pomrow][pomcol] instanceof VodenaPovrs)
					broj++;
			}
		proizvodjac.setBrojOkruzujucih(broj);
		
  }

	public void ugasiElektrane() {
		for(int i=0;i<n;i++)
			for(int j=0;j<m;j++)
				if(parcele[i][j] instanceof Proizvodjac) {
					Proizvodjac pom= (Proizvodjac) parcele[i][j];
					pom.zaustavi();
				}
		
	}
}