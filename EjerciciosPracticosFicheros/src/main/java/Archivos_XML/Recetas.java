package Archivos_XML;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

public class Recetas {

    public static void main(String[] args) {

        File file = new File("archivos" + File.separator + "recetas.xml");
        try (FileInputStream fis = new FileInputStream(file); InputStreamReader isr = new InputStreamReader(fis, "UTF-8")) {
            //ahora podemos acceder a los nodos del document ‘doc’
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dB = factory.newDocumentBuilder();
            Document doc = dB.parse(new InputSource(isr));

            /*Obtener el elemento raíz <receta> </nombre>
            Este método devuelve un objeto de tipo Element, por lo que podemos aplicarle directamente el método getNodeName()*/
            // System.out.println("La Raíz es : < " + doc.getDocumentElement().getNodeName() + " >");

            /*Recorrer los nodos <nombre> 
            El método getElementsByTagName (etiqueta) va a devolver la lista de nodos que tienen esa etiqueta,
            y lo hará devolviendo un objeto de tipo NodeList. Podemos ver ese NodeList como una colección
            que podemos recorrer, utilizando sus métodos getLength() e item(n) como mostramos a continuación:*/
            /*NodeList listaRecetas = doc.getElementsByTagName("nombre");
            for (int i = 0; i < listaRecetas.getLength(); i++) {
                Node nodo = listaRecetas.item(i);
                System.out.println("Nombre de la receta <nombre> " + nodo.getTextContent() + " </nombre>");
            }*/

            /*Acceder al contenido de un Element
            El proceso anterior funciona correctamente para nodos que no tienen etiquetas dentro del mismo,
            pero si invoco al método getTextContent() sobre nodos que sí tienen otros nodos dentro, por ejemplo
            <ingredientes> no produciría el resultado esperado. En esos casos tenemos que hacer un casting
            del nodo a Element y podremos acceder a sus nodos internos mediante sus etiquetas, como vemos
            en el siguiente ejemplo.*/
       
           /* NodeList listaRecetas = doc.getElementsByTagName("receta");
            for (int i = 0; i < listaRecetas.getLength(); i++) {
                Element element = (Element) listaRecetas.item(i);
                //esto podemos enmarcarlo en un sout ya que retorna valores pero lo haremos con variables 
                String n = element.getElementsByTagName("nombre").item(0).getTextContent();
                String c = element.getElementsByTagName("calorias").item(0).getTextContent();
                String e = element.getElementsByTagName("elaboracion").item(0).getTextContent();
                String t = element.getElementsByTagName("tiempo").item(0).getTextContent();
                
                System.out.println("Nombre: " + n);
                System.out.println("Calorias: " + c);
                System.out.println("Eleboracion: " + e);
                System.out.println("Tiempo: " + t);
                
            Lo que hemos hecho en el bucle anterior tiene un problema grave: al poner item(0).getTexTContent()
            le estamos diciendo que nos muestre el texto del primer elemento que tenga esa etiqueta, sin
            comprobar previamente que dicha etiqueta existe. Si no existiese se produciría una excepción.
            Por ejemplo, si hubiésemos puesto:
            c = element.getElementsByTagName("dificultad").item(0).getTextContent();
            se produciría esa excepción ya que la segunda receta no tiene etiqueta <dificultad>. Se lo
            solucionaría preguntando antes si existe ese “ítem”:
               
                String d;
                if (element.getElementsByTagName("dificultad").item(0)!=null)
                d = element.getElementsByTagName("dificultad").item(0).getTextContent();
                else d = "Dificultad desconocida";
            
                System.out.println("Dificultad: " + d);
                System.out.println(""); 

            }*/
           
                       
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
