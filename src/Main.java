public class Main {
    public static void main(String[] args){
        System.out.println("\nEjecutando importación mediante formato CSV...");
        CreadorImportador gestorCSV = new CreadorCSV();
        gestorCSV.ejecutarImportacion("clientes.csv");

        System.out.println("\nEjecutando importación mediante formato XML...");
        CreadorImportador gestorXML = new CreadorXML();
        gestorXML.ejecutarImportacion("facturas.xml");

        System.out.println("\nEjecutando importación mediante formato JSON...");
        CreadorImportador gestorJSON = new CreadorJSON();
        gestorJSON.ejecutarImportacion("productos.json");
    }
}