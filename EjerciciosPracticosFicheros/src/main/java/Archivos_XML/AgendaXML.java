package Archivos_XML;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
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
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class AgendaXML {

    static String ruta = "C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\agenda.xml";
    static File file = new File(ruta);
    static String tagPrincipal = "Personas";//tag principal

    public static void eliminaContacto(String coincidencia) throws ParserConfigurationException, SAXException, IOException, TransformerConfigurationException, TransformerException {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(file);
        doc.getDocumentElement().normalize();
        doc = db.parse(file);

        NodeList nList = doc.getElementsByTagName("contacto");
        System.out.println("Numeros de registros: " + nList.getLength());

        for (int i = 0; i < nList.getLength(); i++) {
            Node nNode = nList.item(i);
            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element eElement = (Element) nNode;
                if (eElement.getElementsByTagName("nombre").item(0).getTextContent().equals(coincidencia)) {
                    nNode.getParentNode().removeChild(nNode);
                    System.out.println("**** El Contacto fue eliminado ****");
                }
            }

        }
        TransformerFactory tf = TransformerFactory.newDefaultInstance();
        Transformer t = tf.newTransformer();
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(file);
        t.transform(source, result);

    }

    public static void aniadirRegistro(String nombre, String numero) throws ParserConfigurationException, SAXException, IOException, TransformerConfigurationException, TransformerException {

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(file);
        doc.getDocumentElement().normalize();

        NodeList nList = doc.getElementsByTagName("contacto");
        doc = db.parse(file);

        Element eRaiz = doc.getDocumentElement();
        Element eAuto = doc.createElement("contacto");

        Element eMarca = doc.createElement(("nombre"));
        eMarca.appendChild(doc.createTextNode(nombre));
        eAuto.appendChild(eMarca);

        Element eModelo = doc.createElement(("numero"));
        eModelo.appendChild(doc.createTextNode(numero));
        eAuto.appendChild(eModelo);

        eRaiz.appendChild(eAuto);

        TransformerFactory tf = TransformerFactory.newDefaultInstance();
        Transformer t = tf.newTransformer();
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(file);
        t.transform(source, result);
    }

    public static void crearArchivo(String tagPrincipal, String ruta) throws ParserConfigurationException, TransformerConfigurationException, TransformerException {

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

    }

    public static void verArchivo(String tipoDeRegistros, String tag1, String tag2) throws ParserConfigurationException, SAXException, IOException {

        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(file);
        doc.getDocumentElement().normalize();

        NodeList nList = doc.getElementsByTagName(tipoDeRegistros);
        System.out.println("");
        System.out.println("Numeros de registros: " + nList.getLength());
        System.out.println("**************************************************");
        for (int i = 0; i < nList.getLength(); i++) {
            Node nNode = nList.item(i);
            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                Element eElement = (Element) nNode;
                System.out.println(tag1.toUpperCase() + ": " + eElement.getElementsByTagName(tag1).item(0).getTextContent());
                System.out.println(tag2.toUpperCase() + ": " + eElement.getElementsByTagName(tag2).item(0).getTextContent());

            }

            System.out.println("**************************");
            System.out.println("");
        }
    }

    public static void main(String[] args) throws ParserConfigurationException, SAXException, TransformerException, IOException {

        Scanner Teclado = new Scanner(System.in);
        Scanner entrada = new Scanner(System.in);
        String nombre, numero, eliminar;

        int opcion;

        do {
            System.out.println("***MENU***");
            System.out.println("1. Cargar contacto");
            System.out.println("2. Ver contacto");
            System.out.println("3. Eliminar Contacto");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opcion = Teclado.nextInt();

            switch (opcion) {

                case 1:
                
                    System.out.print("Ingresar Nombre del Contacto: ");
                    nombre = entrada.next();

                    System.out.print("Ingresar Numero del Contacto: ");
                    numero = entrada.next();
                    
                    aniadirRegistro(nombre, numero);
                break;
                
                case 2:
                    System.out.println("");
                    System.out.println("Contactos disponibles");
                    try {
                        verArchivo("contacto", "nombre", "numero");
                    } catch (FileNotFoundException ex) {
                        crearArchivo(tagPrincipal, ruta);
                        AgendaXML.main(args);
                    }

                    break;

                case 3:

                    System.out.print("Que contacto desea eliminar: ");
                    eliminar = entrada.next();
                    eliminaContacto(eliminar);

                    break;

                case 4:
                    System.out.println("Gracias por participar");
                    opcion = 4;
                    break;

                default:
                    System.out.println("La opcion no existe, vuelva a intentar");
                    break;

            }

        } while (opcion != 4);

    }

}
