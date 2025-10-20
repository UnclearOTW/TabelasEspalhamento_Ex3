package controller;

import bibliotecaGen_Lista.ListaGenerica;
import Model.chocolate;

public class calculadoraDoce {
    private ListaGenerica<chocolate> chocolates = new ListaGenerica<>();

    public void adicionar(chocolate c) {
        chocolates.addLast(c);
    }

    public String identificarTipo(chocolate c) {
        double v = c.calcularVolume();
        if (v >= 50 && v <= 60) return "Bombom (60g)";
        if (v >= 100 && v <= 110) return "Pavê (115g)";
        if (v >= 150 && v <= 165) return "Brigadeiro (160g)";
        if (v >= 200 && v <= 220) return "Bolo (215g)";
        if (v >= 260 && v <= 280) return "Ovo de Páscoa (280g)";
        return "Volume fora das faixas conhecidas.";
    }

    public void listar() {
        for (int i = 0; i < chocolates.size(); i++) {
            chocolate c = chocolates.get(i);
            System.out.println(c + " → " + identificarTipo(c));
        }
    }
}
