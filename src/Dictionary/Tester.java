package Dictionary;

public class Tester {

	public static void main(String[] args) {
		LinkedDictionary<String, Integer> dic = new LinkedDictionary<String, Integer>();

        System.out.println("Agregando elementos...");
        dic.put("Uno", 1);
        imprimirDiccionario(dic);
        
        dic.put("Uno", 5);
        imprimirDiccionario(dic);

        dic.put("Dos", 2);
        imprimirDiccionario(dic);

        dic.put("Tres", 3);
        imprimirDiccionario(dic);

        dic.put("Dos", 4); // misma clave, agrega un valor extra
        imprimirDiccionario(dic);

        System.out.println("\nEliminando clave 'Dos'...");
        dic.remove("Dos");
        imprimirDiccionario(dic);

        System.out.println("\nAgregando clave 'Cuatro'...");
        dic.put("Cuatro", 4);
        imprimirDiccionario(dic);

        System.out.println("\nProbando get('Tres'):");
        Object[] valoresTres = dic.get("Tres");
        if (valoresTres != null) {
            for (int i = 0; i<valoresTres.length;i++) {
            	Integer valor = (Integer)valoresTres[i];
                System.out.println(" Tres -> " + valor);
            }
        }
        
        System.out.println("\nEliminando clave 1 de 'Uno'");
        dic.remove("Uno",1);
        imprimirDiccionario(dic);

	}
	public static <K, V> void imprimirDiccionario(Dictionary<K, V> dic) {
        System.out.println("Diccionario (size=" + dic.size() + "):");
        Entry<K, V[]>[] entries = dic.entries();
        for (Entry<K, V[]> e : entries) {
            System.out.print("  " + e.getKey() + " -> [");
            V[] valores = e.getValue();
            for (int i = 0; i < valores.length; i++) {
                System.out.print(valores[i]);
                if (i < valores.length - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
        System.out.println("----------------------------");
    }

}
