/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itspa.edu.mx.itics.fabricacomputadoras.controlador;

import itspa.edu.mx.itics.fabricacomputadoras.modelo.IComputadora;
import itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes.IComponente;
import itspa.edu.mx.itics.fabricacomputadoras.vista.computadoraVista;

/**
 *
 * @author Saúl Cortés Reyes
 */
public class computadoraControlador  {
    IComputadora modelo;
    computadoraVista vista;

    public computadoraControlador(IComputadora modelo, computadoraVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    
    public void agregarComponente(IComponente componente){
        modelo.agregarComponente(componente);
    }
    
    public void quitarComponente (IComponente componente){
        modelo.quitarComponente(componente);
    }
    
    public void mostrarConfiguracion (){
        modelo.obtenerConfiguracion();
    }
    
}
