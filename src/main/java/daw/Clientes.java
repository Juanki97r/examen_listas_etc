package daw;

public class Clientes {
    private String nif;
    private String nombre;
    private int edad;
    private int numTelf;
    
    public Clientes(String nif, String nombre, int edad, int numTelf) {
        this.nif = nif;
        this.nombre = nombre;
        this.edad = edad;
        this.numTelf = numTelf;
    }

    public Clientes() {
    }

    public Clientes(String nif) {
        this.nif = nif;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getNumTelf() {
        return numTelf;
    }

    public void setNumTelf(int numTelf) {
        this.numTelf = numTelf;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((nif == null) ? 0 : nif.hashCode());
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
        Clientes other = (Clientes) obj;
        if (nif == null) {
            if (other.nif != null)
                return false;
        } else if (!nif.equals(other.nif))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Clientes [nif=" + nif + ", nombre=" + nombre + ", edad=" + edad + ", numTelf=" + numTelf + "]";
    }

    
}
