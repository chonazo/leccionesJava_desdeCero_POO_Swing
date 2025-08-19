package ficheros_directorios;

import java.io.File;

public class Pruebas_rutas {

    public void crearArchivos() {

        File archivo = new File("ejemplo_archivo");//creamos archivo 

        System.out.println(archivo.getAbsolutePath());//saber la ruta absoluta del archivo 

        System.out.println(archivo.exists());//saber si existe el archivo
    }

    public void ListarArchivos() {

        File ruta = new File("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba");
        System.out.println(ruta.getAbsolutePath());
        //creamos un vector para guardar la lista de archivos y carpetas existentes 
        String[] nombre_archivo = ruta.list();

        for (int i = 0; i < nombre_archivo.length; i++) {
            System.out.println(nombre_archivo[i]);
        }

    }

    public void ListarCarpetasSubCarpetas() {
        //especificamos la ruta a revisar
        File ruta = new File("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba");
        System.out.println(ruta.getAbsolutePath());// nos muetra la ruta absoluta del archivo
        String[] nombre_archivo = ruta.list(); //nos lista los arcivos de la carpeta

        //revisamos con un for la carpteta 
        for (int i = 0; i < nombre_archivo.length; i++) {
            System.out.println(nombre_archivo[i]);
            //con el constructor File especificamos la ruta y el array del archivo a revisar
            File f = new File(ruta.getAbsolutePath(), nombre_archivo[i]);

            if (f.isDirectory()) {

                String[] archivos_subcarpeta = f.list(); //creamos array para listar lpas subcarpetas

                for (int j = 0; j < archivos_subcarpeta.length; j++) {
                    System.out.println(archivos_subcarpeta[j]); //imprimimos
                }

            }

        }

    }

    public static void main(String[] args) {

        Pruebas_rutas pruebas_rutas = new Pruebas_rutas();
        pruebas_rutas.ListarCarpetasSubCarpetas();
    }
}
