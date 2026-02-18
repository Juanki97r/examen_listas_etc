package daw;

public class Coches {
    private String matricula;
    private int ruedas;
    private String color;
    private int puertas;
    private int asientos;
    
    public Coches(String matricula,int ruedas, String color, int puertas, int asientos) {
        this.matricula=matricula;
        this.ruedas = ruedas;
        this.color = color;
        this.puertas = puertas;
        this.asientos = asientos;
    }

    public Coches() {
    }

    public Coches(String matricula) {
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getRuedas() {
        return ruedas;
    }

    public void setRuedas(int ruedas) {
        this.ruedas = ruedas;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

    public int getAsientos() {
        return asientos;
    }

    public void setAsientos(int asientos) {
        this.asientos = asientos;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((matricula == null) ? 0 : matricula.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Coches other = (Coches) obj;
        if (matricula == null) {
            if (other.matricula != null)
                return false;
        } else if (!matricula.equals(other.matricula))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Coches [matricula=" + matricula + ", ruedas=" + ruedas + ", color=" + color + ", puertas=" + puertas
                + ", asientos=" + asientos + "]";
    }
    
    
}
