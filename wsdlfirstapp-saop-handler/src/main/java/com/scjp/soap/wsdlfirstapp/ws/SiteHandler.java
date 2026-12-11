package com.scjp.soap.wsdlfirstapp.ws;

import jakarta.xml.soap.*;
import jakarta.xml.ws.handler.MessageContext;
import jakarta.xml.ws.handler.soap.SOAPHandler;
import jakarta.xml.ws.handler.soap.SOAPMessageContext;

import javax.xml.namespace.QName;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

public class SiteHandler implements SOAPHandler<SOAPMessageContext> {
    @Override
    public Set<QName> getHeaders() {
        return Collections.emptySet();
    }

    @Override
    public boolean handleMessage(SOAPMessageContext context) {
        Boolean isResponse = (Boolean) context.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);

        if (!isResponse) {
            SOAPMessage soapMsg = context.getMessage();
            try {
                SOAPEnvelope envelope = soapMsg.getSOAPPart().getEnvelope();
                SOAPHeader soapHeader = envelope.getHeader();
                if (soapHeader != null) {
                    Iterator<Node> childElements = soapHeader.getChildElements();
                    while (childElements.hasNext()) {
                        Node eachNode = childElements.next();
                        String nodeName = eachNode.getLocalName();
                        if ("SiteName".equals(nodeName)) {
                            System.out.println("Site Name is===>" + eachNode.getValue());
                        }
                    }
                }
            } catch (SOAPException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Response on the way");
        }

        return true;
    }

    @Override
    public boolean handleFault(SOAPMessageContext context) {
        System.out.println("handleFault");

        return false;
    }

    @Override
    public void close(MessageContext context) {
        System.out.println("close");


    }
}
