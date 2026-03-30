package com.mchange.v2.util;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;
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
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/* JADX INFO: loaded from: classes3.dex */
public class XmlProperties extends Properties {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final String DTD_RSRC_PATH = "dtd/xml-properties.dtd";
    static final String DTD_SYSTEM_ID = "http://www.mchange.com/dtd/xml-properties.dtd";
    DocumentBuilder docBuilder;
    Transformer identityTransformer;

    class a implements EntityResolver {
        a() {
        }

        @Override // org.xml.sax.EntityResolver
        public InputSource resolveEntity(String str, String str2) {
            if (XmlProperties.DTD_SYSTEM_ID.equals(str2)) {
                return new InputSource(XmlProperties.class.getResourceAsStream(XmlProperties.DTD_RSRC_PATH));
            }
            return null;
        }
    }

    class b implements ErrorHandler {
        b() {
        }

        @Override // org.xml.sax.ErrorHandler
        public void error(SAXParseException sAXParseException) throws SAXException {
            System.err.println("[Error] " + sAXParseException.toString());
        }

        @Override // org.xml.sax.ErrorHandler
        public void fatalError(SAXParseException sAXParseException) throws SAXException {
            System.err.println("[Fatal Error] " + sAXParseException.toString());
        }

        @Override // org.xml.sax.ErrorHandler
        public void warning(SAXParseException sAXParseException) throws SAXException {
            System.err.println("[Warning] " + sAXParseException.toString());
        }
    }

    public XmlProperties() throws ParserConfigurationException, TransformerConfigurationException {
        a aVar = new a();
        b bVar = new b();
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setValidating(true);
        documentBuilderFactoryNewInstance.setCoalescing(true);
        documentBuilderFactoryNewInstance.setIgnoringComments(true);
        DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryNewInstance.newDocumentBuilder();
        this.docBuilder = documentBuilderNewDocumentBuilder;
        documentBuilderNewDocumentBuilder.setEntityResolver(aVar);
        this.docBuilder.setErrorHandler(bVar);
        Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
        this.identityTransformer = transformerNewTransformer;
        transformerNewTransformer.setOutputProperty("indent", "yes");
        this.identityTransformer.setOutputProperty("doctype-system", DTD_SYSTEM_ID);
    }

    private void extractProperty(Node node) {
        Element element = (Element) node;
        String attribute = element.getAttribute(AppMeasurementSdk.ConditionalUserProperty.NAME);
        boolean zBooleanValue = Boolean.valueOf(element.getAttribute("trim")).booleanValue();
        NodeList childNodes = element.getChildNodes();
        String nodeValue = childNodes.getLength() == 0 ? "" : ((Text) childNodes.item(0)).getNodeValue();
        if (zBooleanValue) {
            nodeValue = nodeValue.trim();
        }
        put(attribute, nodeValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0061 -> B:50:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void main(java.lang.String[] r5) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            r3 = 0
            r3 = r5[r3]     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4b
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            r4 = 1
            r5 = r5[r4]     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            com.mchange.v2.util.XmlProperties r5 = new com.mchange.v2.util.XmlProperties     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r5.<init>()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r5.loadXml(r1)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.io.PrintStream r0 = java.lang.System.out     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r5.list(r0)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            java.lang.String r0 = "This is the resaved test document."
            r5.storeXml(r2, r0)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r2.flush()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r1.close()     // Catch: java.lang.Exception -> L34
            goto L38
        L34:
            r5 = move-exception
            r5.printStackTrace()
        L38:
            r2.close()     // Catch: java.lang.Exception -> L60
            goto L64
        L3c:
            r5 = move-exception
            goto L42
        L3e:
            r5 = move-exception
            goto L46
        L40:
            r5 = move-exception
            r2 = r0
        L42:
            r0 = r1
            goto L66
        L44:
            r5 = move-exception
            r2 = r0
        L46:
            r0 = r1
            goto L4d
        L48:
            r5 = move-exception
            r2 = r0
            goto L66
        L4b:
            r5 = move-exception
            r2 = r0
        L4d:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L5a
            r0.close()     // Catch: java.lang.Exception -> L56
            goto L5a
        L56:
            r5 = move-exception
            r5.printStackTrace()
        L5a:
            if (r2 == 0) goto L64
            r2.close()     // Catch: java.lang.Exception -> L60
            goto L64
        L60:
            r5 = move-exception
            r5.printStackTrace()
        L64:
            return
        L65:
            r5 = move-exception
        L66:
            if (r0 == 0) goto L70
            r0.close()     // Catch: java.lang.Exception -> L6c
            goto L70
        L6c:
            r0 = move-exception
            r0.printStackTrace()
        L70:
            if (r2 == 0) goto L7a
            r2.close()     // Catch: java.lang.Exception -> L76
            goto L7a
        L76:
            r0 = move-exception
            r0.printStackTrace()
        L7a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mchange.v2.util.XmlProperties.main(java.lang.String[]):void");
    }

    public synchronized void loadXml(InputStream inputStream) throws SAXException, IOException {
        NodeList elementsByTagName = this.docBuilder.parse(inputStream).getElementsByTagName("property");
        int length = elementsByTagName.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            extractProperty(elementsByTagName.item(i11));
        }
    }

    public synchronized void saveXml(OutputStream outputStream) throws TransformerException, IOException {
        storeXml(outputStream, null);
    }

    public synchronized void storeXml(OutputStream outputStream, String str) throws TransformerException, IOException {
        Document documentNewDocument = this.docBuilder.newDocument();
        if (str != null) {
            documentNewDocument.appendChild(documentNewDocument.createComment(str));
        }
        Element elementCreateElement = documentNewDocument.createElement("xml-properties");
        for (String str2 : keySet()) {
            Element elementCreateElement2 = documentNewDocument.createElement("property");
            String str3 = (String) get(str2);
            elementCreateElement2.setAttribute(AppMeasurementSdk.ConditionalUserProperty.NAME, str2);
            elementCreateElement2.appendChild(documentNewDocument.createTextNode(str3));
            elementCreateElement.appendChild(elementCreateElement2);
        }
        documentNewDocument.appendChild(elementCreateElement);
        this.identityTransformer.transform(new DOMSource(documentNewDocument), new StreamResult(outputStream));
    }
}
