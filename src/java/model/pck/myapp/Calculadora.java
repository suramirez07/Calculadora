/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.pck.myapp;

/**
 *
 * @author rrami
 */
public class Calculadora {
    int n1;
    int n2;
    String operacion;
    
    public Calculadora(int _n1, int _n2, String _operacion){
        this.n1 = _n1;
        this.n2 = _n2;
        this.operacion = _operacion;
    }
    public double calcular(){
        //calcular() es el que se usa para mostrar cualquier resultado.
    double resultado = 0;
    
    switch(operacion.toLowerCase()){
        // switch(operacion.toLowerCase()) para hacerlo a minuscula 
        case "suma":
            resultado = n1 + n2;
            break;
        case "resta":
            resultado = n1 - n2;
            break;
        case "multiplicacion":
            resultado = n1 * n2;
            break;
        case "division":
            resultado = (double) n1 / n2;
            break;
        default:
            resultado = 0;
    }
    return resultado;
    }    
    public String mostrarResultado(){//esto va en el servlet para enseñarlo
        return "La operación es: " + operacion + 
               " entre los siguentes valores " + n1 + 
               " y " + n2 + 
               " el resultado es: " + calcular();
    }
    
}
