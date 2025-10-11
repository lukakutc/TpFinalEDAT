package TpoRapido.Grafo;

public class TestGrafoCompleto {
    public static void main(String[] args) {
        System.out.println("=== TEST COMPLETO DEL GRAFO ===");
        
        Grafo grafo = new Grafo();
        
        // 1. PRUEBAS DE VÉRTICES
        System.out.println("\n1. PRUEBAS DE INSERCIÓN DE VÉRTICES:");
        
        // Insertar vértices simples
        System.out.println("Insertar 'A': " + grafo.insertarVertice("A"));
        System.out.println("Insertar 'B': " + grafo.insertarVertice("B"));
        System.out.println("Insertar 'C': " + grafo.insertarVertice("C"));
        System.out.println("Insertar 'D': " + grafo.insertarVertice("D"));
        System.out.println("Insertar 'E': " + grafo.insertarVertice("E"));
        
        // Intentar insertar duplicados
        System.out.println("Insertar 'A' (duplicado): " + grafo.insertarVertice("A"));
        System.out.println("Insertar 'B' (duplicado): " + grafo.insertarVertice("B"));
        
        System.out.println("\nGrafo después de insertar vértices:");
        System.out.println(grafo.toString());
        
        // 2. PRUEBAS DE ARCOS
        System.out.println("\n2. PRUEBAS DE INSERCIÓN DE ARCOS:");
        
        // Insertar arcos normales
        System.out.println("Arco A-B (10km): " + grafo.insertarArco("A", "B", 10));
        System.out.println("Arco A-C (20km): " + grafo.insertarArco("A", "C", 20));
        System.out.println("Arco B-D (15km): " + grafo.insertarArco("B", "D", 15));
        System.out.println("Arco C-D (25km): " + grafo.insertarArco("C", "D", 25));
        System.out.println("Arco D-E (30km): " + grafo.insertarArco("D", "E", 30));
        
        // Verificar bidireccionalidad automática
        System.out.println("Arco B-A (debería ser automático): " + grafo.insertarArco("B", "A", 10));
        
        System.out.println("\nGrafo después de insertar arcos:");
        System.out.println(grafo.toString());
        
        // 3. PRUEBAS DE ARCOS DUPLICADOS E INVÁLIDOS
        System.out.println("\n3. PRUEBAS DE ARCOS DUPLICADOS E INVÁLIDOS:");
        
        // Intentar insertar arcos duplicados
        System.out.println("Arco A-B duplicado (50km): " + grafo.insertarArco("A", "B", 50));
        System.out.println("Arco C-A duplicado (60km): " + grafo.insertarArco("C", "A", 60));
        
        // Intentar insertar arcos con vértices inexistentes
        System.out.println("Arco A-X (vértice inexistente): " + grafo.insertarArco("A", "X", 100));
        System.out.println("Arco Y-Z (ambos vértices inexistentes): " + grafo.insertarArco("Y", "Z", 200));
        
        System.out.println("\nGrafo (debe permanecer igual):");
        System.out.println(grafo.toString());
        
        // 4. PRUEBAS DE ELIMINACIÓN DE ARCOS
        System.out.println("\n4. PRUEBAS DE ELIMINACIÓN DE ARCOS:");
        
        // Eliminar arcos existentes
        System.out.println("Eliminar arco A-B: " + grafo.eliminarArco("A", "B"));
        System.out.println("Eliminar arco C-D: " + grafo.eliminarArco("C", "D"));
        
        // Verificar que se eliminan en ambas direcciones
        System.out.println("Intentar eliminar arco B-A (ya eliminado): " + grafo.eliminarArco("B", "A"));
        
        System.out.println("\nGrafo después de eliminar arcos A-B y C-D:");
        System.out.println(grafo.toString());
        
        // 5. PRUEBAS DE ELIMINACIÓN DE ARCOS INEXISTENTES
        System.out.println("\n5. PRUEBAS DE ELIMINACIÓN DE ARCOS INEXISTENTES:");
        
        // Eliminar arcos que nunca existieron
        System.out.println("Eliminar arco A-E (nunca existió): " + grafo.eliminarArco("A", "E"));
        System.out.println("Eliminar arco B-C (nunca existió): " + grafo.eliminarArco("B", "C"));
        
        // Eliminar con vértices inexistentes
        System.out.println("Eliminar arco A-X (vértice inexistente): " + grafo.eliminarArco("A", "X"));
        System.out.println("Eliminar arco Y-Z (ambos vértices inexistentes): " + grafo.eliminarArco("Y", "Z"));
        
        System.out.println("\nGrafo (debe permanecer igual):");
        System.out.println(grafo.toString());
        
        // 6. PRUEBAS DE ESTRUCTURA COMPLEJA
        System.out.println("\n6. PRUEBAS DE ESTRUCTURA COMPLEJA:");
        
        // Crear una estructura más compleja
        System.out.println("Arco A-D (40km): " + grafo.insertarArco("A", "D", 40));
        System.out.println("Arco B-E (35km): " + grafo.insertarArco("B", "E", 35));
        System.out.println("Arco C-E (45km): " + grafo.insertarArco("C", "E", 45));
        
        // Reinsertar arcos previamente eliminados
        System.out.println("Reinsertar arco A-B (nuevos 55km): " + grafo.insertarArco("A", "B", 55));
        System.out.println("Reinsertar arco C-D (nuevos 65km): " + grafo.insertarArco("C", "D", 65));
        
        System.out.println("\nGrafo complejo final:");
        System.out.println(grafo.toString());
        
        // 7. VERIFICACIÓN DE CONSISTENCIA
        System.out.println("\n7. VERIFICACIÓN DE CONSISTENCIA:");
        
        // Verificar que todos los arcos son bidireccionales
        System.out.println("Verificación manual de bidireccionalidad:");
        verificarBidireccionalidad(grafo, "A", "B");
        verificarBidireccionalidad(grafo, "A", "C");
        verificarBidireccionalidad(grafo, "A", "D");
        verificarBidireccionalidad(grafo, "B", "D");
        verificarBidireccionalidad(grafo, "B", "E");
        verificarBidireccionalidad(grafo, "C", "D");
        verificarBidireccionalidad(grafo, "C", "E");
        verificarBidireccionalidad(grafo, "D", "E");
        
        System.out.println("\n=== FIN DEL TEST ===");
    }
    
    // Método auxiliar para verificar bidireccionalidad
    private static void verificarBidireccionalidad(Grafo grafo, String vertice1, String vertice2) {
        // Esta es una verificación visual - en un test real usarías métodos de consulta
        System.out.println(" - Arco " + vertice1 + "-" + vertice2 + ": debe aparecer en ambas listas de adyacencia");
    }
}