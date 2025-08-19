package Archivos_XML;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class LeerXML {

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
            System.out.println("Numeros de registros: " + nList.getLength());
            for (int i = 0; nList.getLength() < 10; i++) {
                Node nNode = nList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    System.out.println("ID: " + eElement.getAttribute("id"));
                    System.out.println("Elemento: " +eElement.getElementsByTagName("marca").item(0).getTextContent());
                    System.out.println("Modelo: " +eElement.getElementsByTagName("modelo").item(0).getTextContent());
                    System.out.println("Elemento: " +eElement.getElementsByTagName("cilidrada").item(0).getTextContent());

                }
            }
            System.out.println("");

        } catch (ParserConfigurationException | IOException | SAXException ex) {
            System.out.println("Terminado...");
        }

    }

}
