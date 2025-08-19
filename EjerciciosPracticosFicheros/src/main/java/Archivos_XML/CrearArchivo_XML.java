
package Archivos_XML;

import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

public class CrearArchivo_XML {

    public static void main(String[] args) {
       
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newDefaultInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            DOMImplementation implementation = builder.getDOMImplementation();
            
            Document documento = implementation.createDocument(null, "concesionario", null);
            
            Element coches = documento.createElement("coches");
            Element coche = documento.createElement("coche");
           
            Element matricula = documento.createElement("matricula");
            Text textMatricula = documento.createTextNode("111AAA");
            matricula.appendChild(textMatricula);
            coche.appendChild(matricula);
            
            
            Element marca = documento.createElement("marca");
            Text textMarca = documento.createTextNode("Audi");
            marca.appendChild(textMarca);
            coche.appendChild(marca);
            
            Element precio = documento.createElement("precio");
            Text textPrecio = documento.createTextNode("30000");
            precio.appendChild(textPrecio);
            coche.appendChild(precio);
            
            coches.appendChild(coche);
            
            documento.getDocumentElement().appendChild(coches);
            
            Source source = new DOMSource(documento);
            Result result = new StreamResult(new File("concesionario.xml"));
            
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.transform(source, result);
        
        
        } catch (ParserConfigurationException | TransformerException ex) {
            System.out.println(ex.getMessage());
        }
        
        
        
        
    }
    
}
