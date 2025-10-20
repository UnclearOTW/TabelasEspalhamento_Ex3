package view;

import controller.calculadoraDoce;
import Model.chocolate;

public class PrincipalChocolate {
    public static void main(String[] args) {
        calculadoraDoce calc = new calculadoraDoce();

        calc.adicionar(new chocolate(3, 4, 5));   
        calc.adicionar(new chocolate(5, 5, 4));    
        calc.adicionar(new chocolate(10, 4, 4));  
        calc.adicionar(new chocolate(10, 4, 5.5)); 
        calc.adicionar(new chocolate(10, 4, 7));   

        calc.listar();
    }
}

