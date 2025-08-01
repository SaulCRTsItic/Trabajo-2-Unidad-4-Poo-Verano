/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package itspa.edu.mx.itics.fabricacomputadoras;

import itspa.edu.mx.itics.fabricacomputadoras.controlador.computadoraControlador;
import itspa.edu.mx.itics.fabricacomputadoras.controlador.ensambladorComputadora;
import itspa.edu.mx.itics.fabricacomputadoras.modelo.Computadora;
import itspa.edu.mx.itics.fabricacomputadoras.modelo.IComputadora;
import itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes.IComponente;
import itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes.Procesador;
import itspa.edu.mx.itics.fabricacomputadoras.vista.computadoraVista;

/**
 *
 * @author Saúl Cortés Reyes
 */
public class Fabricacomputadoras {

    public static void main(String[] args) {
        Procesador procesadorBasico = new Procesador(4, 2.5, "Intel", "I5");
        Procesador procesadorPremium = new Procesador(8, 3.6, "Intel", "I9");
        
        Computadora modelo = new Computadora("Dell", "XP5", procesadorBasico);
        computadoraVista vista = new computadoraVista();
        computadoraControlador controlador = new computadoraControlador(modelo, vista);
        
        ensambladorComputadora ensamblador = new ensambladorComputadora (modelo);
        
        ensamblador.ensamblarBasica();
        
        vista.mostrarMensaje("Configuracion basica");
        controlador.mostrarConfiguracion();
    }
}
