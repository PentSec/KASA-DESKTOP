package javax.xml.stream;

import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: compiled from: XMLInputFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    protected d() {
    }

    public static d c() throws FactoryConfigurationError {
        return (d) a.c("javax.xml.stream.XMLInputFactory", "com.bea.xml.stream.MXParserFactory");
    }

    public abstract c a(InputStream inputStream) throws XMLStreamException;

    public abstract c b(Reader reader) throws XMLStreamException;
}
