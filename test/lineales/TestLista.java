package test.lineales;

import estructuras.lineales.lista.Lista;

public class TestLista {
    public static void main(String[] args) {
        Lista lista = new Lista();
        System.out.println("Test: Lista vacía");
        System.out.println(lista.toString());
        System.out.println("esVacia: " + lista.esVacia());
        System.out.println("longitud: " + lista.longitud());

        System.out.println("\nTest: Insertar elementos");
        lista.insertar("A", 1);
        lista.insertar("B", 2);
        lista.insertar("C", 3);
        lista.insertar("D", 2); // Inserta en el medio
        System.out.println(lista); // Esperado: [A, D, B, C]
        System.out.println("longitud: " + lista.longitud());

        System.out.println("\nTest: Insertar en posición inválida");
        boolean res = lista.insertar("X", 0);
        System.out.println("Insertar en pos 0: " + res);
        res = lista.insertar("Y", 10);
        System.out.println("Insertar en pos 10: " + res);

        System.out.println("\nTest: Recuperar elementos");
        for (int i = 1; i <= lista.longitud(); i++) {
            System.out.println("Elemento en pos " + i + ": " + lista.recuperar(i));
        }
        System.out.println("Recuperar posición inválida: " + lista.recuperar(0));

        System.out.println("\nTest: Localizar elementos");
        System.out.println("Localizar 'A': " + lista.localizar("A"));
        System.out.println("Localizar 'C': " + lista.localizar("C"));
        System.out.println("Localizar 'Z': " + lista.localizar("Z"));

        System.out.println("\nTest: Eliminar elementos");
        lista.eliminar(2); // Elimina D
        System.out.println(lista); // Esperado: [A, B, C]
        lista.eliminar(1); // Elimina A
        System.out.println(lista); // Esperado: [B, C]
        lista.eliminar(lista.longitud()); // Elimina último (C)
        System.out.println(lista); // Esperado: [B]
        boolean elim = lista.eliminar(5); // Posición inválida
        System.out.println("Eliminar pos inválida: " + elim);

        System.out.println("\nTest: Clonar lista");
        lista.insertar("E", 2);
        Lista clon = lista.clone();
        System.out.println("Original: " + lista);
        System.out.println("Clon: " + clon.toString());
        clon.insertar("F", 1);
        System.out.println("Clon modificado: " + clon.toString());
        System.out.println("Original sin cambios: " + lista.toString());

        System.out.println("\nTest: Vaciar lista");
        lista.eliminar(1);
        lista.eliminar(1);
        System.out.println(lista.toString()); // Esperado: Lista vacía
        System.out.println("esVacia: " + lista.esVacia());
    }
}
