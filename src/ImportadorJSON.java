public class ImportadorJSON implements Importador {
    @Override
    public void importarDatos(String archivo){
        System.out.println("Mapeando objetos y colecciones desde el archivo JSON: " +archivo);
    }
}