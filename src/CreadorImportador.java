public abstract class CreadorImportador {
    public abstract Importador crearImportador(); //Metodo fábrica: Las subclases deciden el formato
    //Lógica principal completamente limpia, sin estructuras condicionales (if/switch)
    public void ejecutarImportacion(String archivo){
        System.out.println("Preparando búfer de lectura y validando cabeceras...");
        Importador importador = crearImportador(); //Pide el importador a la fábrica correspondiente
        importador.importarDatos(archivo); //Ejecuta la importación de forma polimórfica
    }
}
