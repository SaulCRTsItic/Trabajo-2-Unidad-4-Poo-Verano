/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package itspa.edu.mx.itics.fabricacomputadoras.modelo;

import itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes.IComponente;

/**
 *
 * @author Saúl Cortés Reyes
 */
public interface IComputadora {
    void agregarComponente (IComponente componente);
    void quitarComponente (IComponente componente);
    String obtenerConfiguracion();    
    
}
