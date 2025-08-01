/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itspa.edu.mx.itics.fabricacomputadoras.modelo;

import itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes.IComponente;
import itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes.Procesador;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Saúl Cortés Reyes
 */
public class Computadora implements IComputadora{
    private String marca;
    private String modelo;
    private Procesador procesador;
    private List <IComponente> componentes;

    public Computadora(String marca, String modelo, Procesador procesador) {
        this.marca = marca;
        this.modelo = modelo;
        this.procesador = procesador;
        this.componentes = new ArrayList<IComponente>();
    }

    public Computadora(String marca, String modelo,Procesador procesador, List<IComponente> componentes) {
        this.marca = marca;
        this.modelo = modelo;
        this.procesador = procesador;
        this.componentes = componentes;
    }

    @Override
    public void agregarComponente(IComponente componente) {
        componentes.add(componente);
    }

    @Override
    public void quitarComponente(IComponente componente) {
        componentes.remove(componente);
    }

    @Override
    public String obtenerConfiguracion() {
       StringBuilder sb = new StringBuilder();
       sb.append("Computadora").append(marca).append("").append(modelo).append("\n");
       sb.append("Configuracion\n");
       sb.append("1. ").append(procesador).append("\n");
       
        for (int i = 0; i < componentes.size(); i++) {
            sb.append((i+2)).append(". ").append(componentes.get(i)).append("\n");
            
        }
        return sb.toString();
    }
    
    
}
