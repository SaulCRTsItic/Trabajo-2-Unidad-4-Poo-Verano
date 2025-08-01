/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes;

/**
 *
 * @author Saúl Cortés Reyes
 */
public class Procesador extends Componente {
     private int nucleos;
     private double velocidad;
    public Procesador(int nucleos, double velocidad,String nombre, String tipo) {
        super(nombre, tipo);
    }

    @Override
    public String getDetalles() {
        return nucleos+"nucleos,   "+velocidad+"  Ghz";
    }
    
}
