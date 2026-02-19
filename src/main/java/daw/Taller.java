package daw;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Taller {
    private int numTaller;
    private Set<Clientes> listaClientes;
    private Set<Coches> listaCoches;
    private Map<String, List<Coches>> cochesPorCliente;
    public Taller(int numTaller, List<Clientes> listaClientes, List<Coches> listaCoches) {
        this.numTaller = numTaller;
        this.listaClientes = new HashSet<>(listaClientes);
        this.listaCoches = new HashSet<>(listaCoches);
        this.cochesPorCliente = new HashMap<>();
    }
    public Taller() {
    }
    public int getNumTaller() {
        return numTaller;
    }
    public void setNumTaller(int numTaller) {
        this.numTaller = numTaller;
    }
    public Set<Clientes> getListaClientes() {
        return listaClientes;
    }
    public void setListaClientes(Set<Clientes> listaClientes) {
        this.listaClientes = listaClientes;
    }
    public Set<Coches> getListaCoches() {
        return listaCoches;
    }
    public void setListaCoches(Set<Coches> listaCoches) {
        this.listaCoches = listaCoches;
    }
    public Map<String, List<Coches>> getCochesPorCliente() {
        return cochesPorCliente;
    }
    public void setCochesPorCliente(Map<String, List<Coches>> cochesPorCliente) {
        this.cochesPorCliente = cochesPorCliente;
    }

    //si quisiera ordenar las listas por un string:
    public void ordenarClientes(){

        List<Clientes> setAList = new ArrayList<>(listaClientes);
        Collections.sort(setAList,(e1, e2)-> e1.getNif().compareTo(e2.getNif()));
    }

    //si quisiera ordenar las listas por un int:
    public void ordenarClientesPorEdad(){

        List<Clientes> setAList = new ArrayList<>(listaClientes);
        Collections.sort(setAList, Comparator.comparingInt(Clientes:: getEdad));
    }
    
    //  public int busquedaBinaria(String nif){
    //     Clientes clienteRef = new Clientes(nif);
    //     ordenarClientes();
    //     return Collections.binarySearch(listaClientes, clienteRef ,(p1, p2)-> Long.compare(p1.getNif(), p2.getNif()));
    // }
    
}
