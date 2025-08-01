/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes;

/**
 *
 * @author Saúl Cortés Reyes
 */
public class DiscoDuro extends Componente {
    private int capacidadGB;
    private String tipoDisco;

    public DiscoDuro(int capacidad, String tipoDisco,String nombre, String tipo) {
        super(nombre, tipo);
        this.capacidadGB = capacidadGB;
        this.tipoDisco = tipoDisco;
    }

    @Override
    public String getDetalles() {
        return capacidadGB+ "GB  "+tipoDisco;
    }
    
}
