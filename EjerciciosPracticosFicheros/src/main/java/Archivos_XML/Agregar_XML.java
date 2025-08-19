package Archivos_XML;

import java.io.File;
import java.io.IOException;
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
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class Agregar_XML {

    public static void main(String[] args) {

        try {
            String ruta = "C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\archivo.xml";
            File file = new File(ruta);
            String tagPrincipal = "RegistroAutos";

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(file);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("auto");
            doc = db.parse(file);

            Element eRaiz = doc.getDocumentElement();
            Element eAuto = doc.createElement("auto");

            //creamos el id del auto que va ir aumentando de uno en uno id=1 , id=2..
            Attr attr = doc.createAttribute("id");
            int siguiente = nList.getLength() + 1;
            attr.setValue("" + siguiente);
            eAuto.setAttributeNode(attr);

            Element eMarca = doc.createElement(("marca"));
            eMarca.appendChild(doc.createTextNode("TOYOTA"));
            eAuto.appendChild(eMarca);

            Element eModelo = doc.createElement(("modelo"));
            eModelo.appendChild(doc.createTextNode("Corolla"));
            eAuto.appendChild(eModelo);

            Element eCilindrada = doc.createElement(("cilidrada"));
            eCilindrada.appendChild(doc.createTextNode("5200"));
            eAuto.appendChild(eCilindrada);

            eRaiz.appendChild(eAuto);

            TransformerFactory tf = TransformerFactory.newDefaultInstance();
            Transformer t = tf.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(file);
            t.transform(source, result);

        } catch (ParserConfigurationException | SAXException | IOException | TransformerException ex) {
            System.out.println(ex.getMessage());
        }
    }

}
