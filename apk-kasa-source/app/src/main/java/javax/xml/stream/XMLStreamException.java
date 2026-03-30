package javax.xml.stream;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes5.dex */
public class XMLStreamException extends Exception {
    protected b location;
    protected Throwable nested;

    public XMLStreamException() {
    }

    public b getLocation() {
        return null;
    }

    public Throwable getNestedException() {
        return this.nested;
    }

    public XMLStreamException(String str) {
        super(str);
    }

    public XMLStreamException(Throwable th2) {
        this.nested = th2;
    }

    public XMLStreamException(String str, Throwable th2) {
        super(str);
        this.nested = th2;
    }

    public XMLStreamException(String str, b bVar, Throwable th2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ParseError at [row,col]:[");
        stringBuffer.append(bVar.getLineNumber());
        stringBuffer.append(SSLClient.COMMA);
        stringBuffer.append(bVar.getColumnNumber());
        stringBuffer.append("]\n");
        stringBuffer.append("Message: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
        this.nested = th2;
    }

    public XMLStreamException(String str, b bVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ParseError at [row,col]:[");
        stringBuffer.append(bVar.getLineNumber());
        stringBuffer.append(SSLClient.COMMA);
        stringBuffer.append(bVar.getColumnNumber());
        stringBuffer.append("]\n");
        stringBuffer.append("Message: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }
}
