import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.*;

public class CrearEmpleadoXML {
    public static void main(String[] args) {
        File fichero = new File("FicheroAleatorio.dat");
        try {
            RandomAccessFile file = new RandomAccessFile(fichero,"r");
            int id, dep, posicion=0;
            Double salario;
            char apellido[]= new char[10], aux;
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            try {
                DocumentBuilder builder= factory.newDocumentBuilder();
                DOMImplementation implementation= builder.getDOMImplementation();
                Document documento = implementation.createDocument(null,"Empleados",null);
                documento.setXmlVersion("1.0");
                for (;;){
                    try {
                        file.seek(posicion);
                        id= file.readInt();
                        //recuperar el String completo caracter a caracter
                        for (int i=0;i<apellido.length;i++){
                            apellido[i]=file.readChar();
                        }
                        String apellidoN = new String(apellido);
                        dep=file.readInt();
                        salario=file.readDouble();
                        //escribir en el xml
                        if (id>0){
                            Element raiz =documento.createElement("empleado");
                            //agregamos el nodo a la raiz
                            documento.getDocumentElement().appendChild(raiz);
                            //agregamos los elementos de cada empleado
                            CrearElemento("id",Integer.toString(id),raiz,documento);
                            CrearElemento("apellido",apellidoN.trim(),raiz,documento);
                            CrearElemento("dep",Integer.toString(dep),raiz,documento);
                            CrearElemento("salario",Double.toString(salario),raiz,documento);
                        }
                        //fin escribir en el xml
                        posicion+=36;
                        if (file.getFilePointer()==file.length()){
                            break;
                        }
                    } catch (EOFException ex){
                        break;
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    file.close();
                    DOMSource source = new DOMSource(documento);
                    Result result = new StreamResult(new java.io.File("Empleados.xml"));
                    Transformer transformer = TransformerFactory.newInstance().newTransformer();
                    transformer.transform(source,result);



                } catch (IOException e) {
                    System.out.println(e.getMessage());
                } catch (TransformerConfigurationException e) {
                    throw new RuntimeException(e);
                } catch (TransformerException e) {
                    throw new RuntimeException(e);
                }

            } catch (ParserConfigurationException e) {
                System.out.println(e.getMessage());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichero no encontrado");
        }
    }
    //metodo para insertar etiquetas de empleado
    private static void CrearElemento(String datoEmpleado,String valor, Element raiz, Document documento){
        Element elem = documento.createElement(datoEmpleado);
        Text texto = documento.createTextNode(valor);
        raiz.appendChild(elem);
        elem.appendChild(texto);
    }
}
