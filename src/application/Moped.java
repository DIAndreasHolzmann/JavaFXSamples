package application;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Moped {
	
	// <Type>Property anstatt Type verwenden
    private StringProperty name;
    private IntegerProperty baujahr;
    private IntegerProperty ps;
    private IntegerProperty hubraum;
    
    public Moped() {
        this.name = new SimpleStringProperty("-");
        this.baujahr = new SimpleIntegerProperty(-1);
        this.ps = new SimpleIntegerProperty(-1);
        this.hubraum = new SimpleIntegerProperty(-1);
    }

    /**
     * Constructs a new Moped instance with the specified name, baujahr, ps, and hubraum.
     *
     * @param name the name of the moped
     * @param baujahr the year of manufacture of the moped
     * @param ps the horsepower of the moped
     * @param hubraum the engine displacement of the moped
     */
    public Moped(String name, int baujahr, int ps, int hubraum) {
        this.name = new SimpleStringProperty(name);
        this.baujahr = new SimpleIntegerProperty(baujahr);
        this.ps = new SimpleIntegerProperty(ps);
        this.hubraum = new SimpleIntegerProperty(hubraum);
    }

    // Nur Getter für Properties
    public StringProperty nameProperty() {
        if (name == null) name = new SimpleStringProperty("-");
        return name;
    }
    public IntegerProperty hubraumProperty() {
        if (hubraum == null) hubraum = new SimpleIntegerProperty(-1);
        return hubraum;
    }
    public IntegerProperty psProperty() {
        if (ps == null) ps = new SimpleIntegerProperty(-1);
        return ps;
    }
    public IntegerProperty baujahrProperty() {
        if (baujahr == null) baujahr = new SimpleIntegerProperty(-1);
        return baujahr;
    }
    
    // Getter/Setter für Werte
    public int getHubraum() {
        return hubraum.get();
    }
    public void setHubraum(int hubraum) {
        this.hubraum.set(hubraum);
    }
    
    public int getPs() {
        return ps.get();
    }
    public void setPs(int ps) {
        this.ps.set(ps);
    }
    
    public int getBaujahr() {
        return baujahr.get();
    }
    public void setBaujahr(int baujahr) {
        this.baujahr.set(baujahr);
    }
   
    public String getName() {
        return name.get();
    }

	public void setName(String name) {
		this.name.set(name);
	}
	
	/**
	 * Returns a string representation of the moped's name and year of manufacture.
	 *
	 * @return a string in the format "name (baujahr)"
	 */
	public String getNameAndBaujahr() {
		return name.get() + " (" + baujahr.get() + ")";
	}
	
	@Override
	public String toString() {
		return "Moped [name=" + name + ", baujahr=" + baujahr + ", ps=" + ps + ", hubraum=" + hubraum + "]";
	}
} 
