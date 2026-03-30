package b6;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpmediastatistics.SSLClient;
import i6.g;
import java.io.InputStream;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: C3P0ConfigXmlUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f1033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f1034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f1035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f1036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f1037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f1038f;

    static {
        String property = SSLClient.NEW_LINE;
        f1033a = i6.d.e(d.class);
        f1035c = new String[]{"/c3p0", "/c3pO", "/c3po", "/C3P0", "/C3PO"};
        f1036d = new char[]{'-', '_'};
        f1037e = new String[]{"config", "CONFIG"};
        f1038f = new String[]{"xml", "XML"};
        try {
            property = System.getProperty("line.separator", SSLClient.NEW_LINE);
        } catch (Exception unused) {
        }
        f1034b = property;
    }

    private d() {
    }

    public static a a(Document document) throws Exception {
        Element documentElement = document.getDocumentElement();
        if (!documentElement.getTagName().equals("c3p0-config")) {
            throw new Exception("Root element of c3p0 config xml should be 'c3p0-config', not '" + documentElement.getTagName() + "'.");
        }
        HashMap map = new HashMap();
        Element elementD = y5.a.d(documentElement, "default-config");
        f fVarC = elementD != null ? c(elementD) : new f();
        NodeList nodeListC = y5.a.c(documentElement, "named-config");
        int length = nodeListC.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            Element element = (Element) nodeListC.item(i11);
            String attribute = element.getAttribute(AppMeasurementSdk.ConditionalUserProperty.NAME);
            if (attribute == null || attribute.length() <= 0) {
                f1033a.a("Configuration XML contained named-config element without name attribute: " + element);
            } else {
                map.put(attribute, c(element));
            }
        }
        return new a(fVarC, map);
    }

    private static HashMap b(Element element) {
        HashMap map = new HashMap();
        NodeList nodeListC = y5.a.c(element, "extensions");
        int length = nodeListC.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            map.putAll(d((Element) nodeListC.item(i11)));
        }
        return map;
    }

    private static f c(Element element) {
        HashMap mapD = d(element);
        HashMap map = new HashMap();
        NodeList nodeListC = y5.a.c(element, "user-overrides");
        int length = nodeListC.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            Element element2 = (Element) nodeListC.item(i11);
            String attribute = element2.getAttribute("user");
            if (attribute == null || attribute.length() <= 0) {
                f1033a.a("Configuration XML contained user-overrides element without user attribute: " + f1034b + element2);
            } else {
                map.put(attribute, d(element2));
            }
        }
        return new f(mapD, map, b(element));
    }

    private static HashMap d(Element element) {
        HashMap map = new HashMap();
        try {
            NodeList nodeListC = y5.a.c(element, "property");
            int length = nodeListC.getLength();
            for (int i11 = 0; i11 < length; i11++) {
                Element element2 = (Element) nodeListC.item(i11);
                String attribute = element2.getAttribute(AppMeasurementSdk.ConditionalUserProperty.NAME);
                if (attribute == null || attribute.length() <= 0) {
                    f1033a.a("Configuration XML contained property element without name attribute: " + f1034b + element2);
                } else {
                    map.put(attribute, y5.a.a(element2, true));
                }
            }
        } catch (Exception e11) {
            f1033a.i(i6.c.f77867l, "An exception occurred while reading config XML. Some configuration information has probably been ignored.", e11);
        }
        return map;
    }

    public static a e(boolean z11) throws Exception {
        InputStream resourceAsStream;
        InputStream inputStream = null;
        try {
            resourceAsStream = c.class.getResourceAsStream("/c3p0-config.xml");
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (resourceAsStream != null) {
                a aVarF = f(resourceAsStream, z11);
                try {
                    resourceAsStream.close();
                } catch (Exception e11) {
                    if (f1033a.f(i6.c.f77861f)) {
                        f1033a.i(i6.c.f77861f, "Exception on resource InputStream close.", e11);
                    }
                }
                return aVarF;
            }
            g();
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (Exception e12) {
                    if (f1033a.f(i6.c.f77861f)) {
                        f1033a.i(i6.c.f77861f, "Exception on resource InputStream close.", e12);
                    }
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = resourceAsStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e13) {
                    if (f1033a.f(i6.c.f77861f)) {
                        f1033a.i(i6.c.f77861f, "Exception on resource InputStream close.", e13);
                    }
                }
            }
            throw th;
        }
    }

    public static a f(InputStream inputStream, boolean z11) throws Exception {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setExpandEntityReferences(z11);
        return a(documentBuilderFactoryNewInstance.newDocumentBuilder().parse(inputStream));
    }

    private static final void g() {
        if (f1033a.f(i6.c.f77867l)) {
            int length = f1035c.length;
            for (int i11 = 0; i11 < length; i11++) {
                StringBuffer stringBuffer = new StringBuffer(16);
                stringBuffer.append(f1035c[i11]);
                int length2 = f1036d.length;
                for (int i12 = 0; i12 < length2; i12++) {
                    stringBuffer.append(f1036d[i12]);
                    int length3 = f1037e.length;
                    for (int i13 = 0; i13 < length3; i13++) {
                        stringBuffer.append(f1037e[i13]);
                        stringBuffer.append('.');
                        int length4 = f1038f.length;
                        for (int i14 = 0; i14 < length4; i14++) {
                            stringBuffer.append(f1038f[i14]);
                            String string = stringBuffer.toString();
                            if (!string.equals("/c3p0-config.xml") && d.class.getResource(string) != null) {
                                f1033a.a("POSSIBLY MISSPELLED c3p0-conf.xml RESOURCE FOUND. Please ensure the file name is c3p0-config.xml, all lower case, with the digit 0 (NOT the letter O) in c3p0. It should be placed  in the top level of c3p0's effective classpath.");
                                return;
                            }
                        }
                    }
                }
            }
        }
    }
}
