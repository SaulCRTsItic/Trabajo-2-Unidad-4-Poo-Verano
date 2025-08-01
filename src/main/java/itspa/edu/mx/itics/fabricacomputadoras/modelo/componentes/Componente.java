/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes;

/**
 *
 * @author Saúl Cortés Reyes
 */
public abstract class Componente implements IComponente{
    private String nombre;
    private String tipo;

    public Componente(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return "Componente{" + "nombre=" + nombre + ", tipo=" + tipo + '}';
    }

    
    
    
}
