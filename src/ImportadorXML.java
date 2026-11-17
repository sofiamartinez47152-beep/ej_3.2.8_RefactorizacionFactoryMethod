public class ImportadorXML implements Importador{
    @Override
    public void importarDatos(String archivo){
        System.out.println("Analizando nodos y atributos estructurados desde el archivo XML: " +archivo);
    }
}