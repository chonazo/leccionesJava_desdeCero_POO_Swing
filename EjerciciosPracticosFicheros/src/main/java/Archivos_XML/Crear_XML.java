package Archivos_XML;

import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class Crear_XML {

    public static void main(String[] args) {
        try {
            String ruta = "C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\archivo.xml";
            File file = new File(ruta);
            String tagPrincipal = "RegistroAutos";//tag principal
            //creamos el documento
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.newDocument();
            //creamos la raiz a la raiz un 
            Element rootElement = doc.createElement(tagPrincipal);
            doc.appendChild(rootElement);

            TransformerFactory tf = TransformerFactory.newDefaultInstance();
            Transformer t = tf.newTransformer();

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(file);
            t.transform(source, result);

        } catch (ParserConfigurationException | TransformerException ex) {
            System.out.println(ex.getMessage());
        }
    }

}
