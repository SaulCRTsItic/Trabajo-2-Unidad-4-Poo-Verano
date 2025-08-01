/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itspa.edu.mx.itics.fabricacomputadoras.controlador;

import itspa.edu.mx.itics.fabricacomputadoras.modelo.IComputadora;
import itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes.DiscoDuro;
import itspa.edu.mx.itics.fabricacomputadoras.modelo.componentes.MemoriaRAM;

/**
 *
 * @author Saúl Cortés Reyes
 */
public class ensambladorComputadora {
    IComputadora computadora;

    public ensambladorComputadora(IComputadora computadora) {
        this.computadora = computadora;
    }
    
    public void ensamblarBasica (){
        computadora.agregarComponente(new MemoriaRAM(8, "Kingston", "ssd"));
         computadora.agregarComponente (new DiscoDuro(250, "Samsung", "Nic", "SSD"));       
    }
    
    public void ensamblarPremium(){
        computadora.agregarComponente(new MemoriaRAM(4, "Asus", "DDr4"));
        computadora.agregarComponente(new DiscoDuro(200,"A-data","mic", "Sata"));
    }
    
}
