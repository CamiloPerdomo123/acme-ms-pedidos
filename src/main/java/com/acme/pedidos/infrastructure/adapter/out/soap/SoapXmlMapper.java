package com.acme.pedidos.infrastructure.adapter.out.soap;

import com.acme.pedidos.domain.model.EnvioPedidoRespuesta;
import com.acme.pedidos.domain.model.Pedido;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.StringReader;

@Component
public class SoapXmlMapper {

    public String toSoapXml(Pedido pedido) {
        return """
                <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
                   <soapenv:Header/>
                   <soapenv:Body>
                      <env:EnvioPedidoAcme>
                         <EnvioPedidoRequest>
                            <pedido>%s</pedido>
                            <Cantidad>%s</Cantidad>
                            <EAN>%s</EAN>
                            <Producto>%s</Producto>
                            <Cedula>%s</Cedula>
                            <Direccion>%s</Direccion>
                         </EnvioPedidoRequest>
                      </env:EnvioPedidoAcme>
                   </soapenv:Body>
                </soapenv:Envelope>
                """.formatted(
                pedido.numPedido(),
                pedido.cantidadPedido(),
                pedido.codigoEAN(),
                pedido.nombreProducto(),
                pedido.numDocumento(),
                pedido.direccion()
        );
    }

    public EnvioPedidoRespuesta fromSoapXml(String xml) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            Document document = factory.newDocumentBuilder().parse(new InputSource(new StringReader(xml)));
            XPath xpath = XPathFactory.newInstance().newXPath();
            String codigo = (String) xpath.evaluate("//*[local-name()='Codigo']/text()", document, XPathConstants.STRING);
            String mensaje = (String) xpath.evaluate("//*[local-name()='Mensaje']/text()", document, XPathConstants.STRING);
            return new EnvioPedidoRespuesta(codigo, mensaje);
        } catch (Exception e) {
            throw new SoapParseException("Error parsing SOAP response", e);
        }
    }
}
