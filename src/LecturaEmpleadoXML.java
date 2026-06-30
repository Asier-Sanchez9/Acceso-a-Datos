import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;

public class LecturaEmpleadoXML {
    public static void main(String[] args) throws ParserConfigurationException, IOException, SAXException {
        DocumentBuilderFactory factory= DocumentBuilderFactory.newInstance();
        DocumentBuilder builder= factory.newDocumentBuilder();
        Document document= builder.parse(new File("Empleados.XML"));
        document.getDocumentElement().normalize();
        System.out.printf("Elemento raiz: %s %n", document.getDocumentElement().getNodeName());
        NodeList empleados = document.getElementsByTagName("empleado");
        System.out.println("Nº de empleados: "+empleados.getLength());
        for (int i=0;i< empleados.getLength();i++){
            Node emp = empleados.item(i);
            if (emp.getNodeType()==Node.ELEMENT_NODE){
                Element element= (Element) emp;
                System.out.println("ID: "+element.getElementsByTagName("id").item(0).getTextContent());
                System.out.println("Apellido: "+element.getElementsByTagName("apellido").item(0).getTextContent());
                System.out.println("Departamento: "+element.getElementsByTagName("dep").item(0).getTextContent());
                System.out.println("Salario: "+element.getElementsByTagName("salario").item(0).getTextContent());
            }
        }
    }
}