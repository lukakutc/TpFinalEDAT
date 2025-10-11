package TpoRapido.Grafo;

public class TestGrafo {
    public static void main(String[] args) {
        System.out.println("=== INICIO PRUEBAS GRAFO ===");
        
        // 1. Crear grafo vacío
        Grafo grafo = new Grafo();
        System.out.println("1. Grafo vacío:");
        System.out.println(grafo.toString());
        
        // 2. Insertar vértices
        System.out.println("2. Insertar vértices:");
        System.out.println("Insertar 'Retiro': " + grafo.insertarVertice("Retiro"));
        System.out.println("Insertar 'Córdoba': " + grafo.insertarVertice("Córdoba"));
        System.out.println("Insertar 'Rosario': " + grafo.insertarVertice("Rosario"));
        System.out.println("Insertar 'Mendoza': " + grafo.insertarVertice("Mendoza"));
        System.out.println("Insertar 'Retiro' (duplicado): " + grafo.insertarVertice("Retiro")); // Debe dar false
        
        System.out.println("\nGrafo después de insertar vértices:");
        System.out.println(grafo.toString());
        
        // 3. Insertar arcos
        System.out.println("3. Insertar arcos:");
        System.out.println("Arco Retiro-Córdoba (400km): " + grafo.insertarArco("Retiro", "Córdoba", 400));
        System.out.println("Arco Retiro-Rosario (300km): " + grafo.insertarArco("Retiro", "Rosario", 300));
        System.out.println("Arco Córdoba-Mendoza (600km): " + grafo.insertarArco("Córdoba", "Mendoza", 600));
        System.out.println("Arco Rosario-Córdoba (350km): " + grafo.insertarArco("Rosario", "Córdoba", 350));
        
        // 4. Intentar insertar arcos duplicados
        System.out.println("Arco Retiro-Córdoba (duplicado): " + grafo.insertarArco("Retiro", "Córdoba", 500)); // Debe dar false
        
        // 5. Intentar insertar arcos con vértices inexistentes
        System.out.println("Arco con vértice inexistente: " + grafo.insertarArco("Retiro", "Buenos Aires", 100)); // Debe dar false
        
        System.out.println("\nGrafo después de insertar arcos:");
        System.out.println(grafo.toString());
        
        // 6. Verificar que los arcos son bidireccionales
        System.out.println("4. Verificar bidireccionalidad:");
        // Deberíamos ver en el toString que cada conexión aparece en ambos vértices
        
        // 7. Insertar más vértices y arcos para formar un grafo más complejo
        System.out.println("5. Grafo más complejo:");
        grafo.insertarVertice("Mar del Plata");
        grafo.insertarVertice("Bahía Blanca");
        grafo.insertarVertice("Bariloche");
        
        grafo.insertarArco("Rosario", "Mar del Plata", 700);
        grafo.insertarArco("Mar del Plata", "Bahía Blanca", 400);
        grafo.insertarArco("Bahía Blanca", "Bariloche", 800);
        grafo.insertarArco("Mendoza", "Bariloche", 900);
        
        System.out.println("\nGrafo complejo:");
        System.out.println(grafo.toString());
        
        System.out.println("=== FIN PRUEBAS GRAFO ===");
    }

}
