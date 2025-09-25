public class App {
    public static final String FONDO_AZUL = "\u001B[44m";
    public static final String RESET = "\033[0m";  // Text Reset
    public static void main(String[] args) throws Exception {


        
        System.out.println(FONDO_AZUL+"                                                                                                                        "+RESET);
        System.out.println();
        System.out.println("Rojo Polo Paella Inc.");
        System.out.println();
        System.out.println("Carretera Muelle 38");
        System.out.println("37531 Ávila, Ávila");
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.printf("%-30s%-30s%-30s%30s%n", "FACTURAR A", "ENVIAR A", "Nº DE FACTURA", "ES-001");
        System.out.printf("%-30s%-30s%-30s%30s%n", "Leda Villareal", "Leda Villareal", "FECHA", "29.01.2019");
        System.out.printf("%-30s%-30s%-30s%30s%n", "Virgen Blanca 63", "Cercas Bajas 68", "Nº DE PEDIDO", "1730/2019");
        System.out.printf("%-30s%-30s%-30s%30s%n", "08759 Burgos Burgos", "47300 Cádiz, Cádiz", "", "");
        System.out.printf("%-30s%-30s%-30s%30s%n", "","","FECHA VCTO", "29.01.2019");
        System.out.println();
        System.out.println();
        System.out.println("────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.printf("%-30s%90s%n","Total Factura", "199,65eu");
        System.out.println("────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.println();
        System.out.printf("%-20s%-60s%-20s%20s%n", "CANT.", "DESCRIPCIÓN", "PRECIO UNITARIO", "IMPORTE");
        System.out.println();
        System.out.printf("%-20s%-60s%-20s%20s%n", "1", "Talla pequeña traje de luces en rojo", "100.00", "100.00");
        System.out.println();
        System.out.printf("%-20s%-60s%-20s%20s%n", "2", "Mui grande churrolito", "25.00", "50.00");
        System.out.println();
        System.out.printf("%-20s%-60s%-20s%20s%n", "3", "Equipaje de Fútbol", "5.00", "15.00");
        System.out.println();
        System.out.printf("%-20s%-60s%-20s%20s%n", "", "", "Subtotal", "165.00");
        System.out.printf("%-20s%-60s%-20s%20s%n", "", "", "IVA 21.0%", "34.65");
    }
}
