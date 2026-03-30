package rk0;

import java.io.IOException;
import java.util.Vector;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: Element.java */
/* JADX INFO: loaded from: classes8.dex */
public class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f88382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f88383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Vector f88384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected b f88385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Vector f88386g;

    @Override // rk0.b
    public a c(String str, String str2) {
        b bVar = this.f88385f;
        return bVar == null ? super.c(str, str2) : bVar.c(str, str2);
    }

    @Override // rk0.b
    public void l(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        for (int namespaceCount = xmlPullParser.getNamespaceCount(xmlPullParser.getDepth() - 1); namespaceCount < xmlPullParser.getNamespaceCount(xmlPullParser.getDepth()); namespaceCount++) {
            z(xmlPullParser.getNamespacePrefix(namespaceCount), xmlPullParser.getNamespaceUri(namespaceCount));
        }
        for (int i11 = 0; i11 < xmlPullParser.getAttributeCount(); i11++) {
            x(xmlPullParser.getAttributeNamespace(i11), xmlPullParser.getAttributeName(i11), xmlPullParser.getAttributeValue(i11));
        }
        w();
        if (xmlPullParser.isEmptyElementTag()) {
            xmlPullParser.nextToken();
        } else {
            xmlPullParser.nextToken();
            super.l(xmlPullParser);
            if (e() == 0) {
                b(7, "");
            }
        }
        xmlPullParser.require(3, t(), s());
        xmlPullParser.nextToken();
    }

    @Override // rk0.b
    public void m(XmlSerializer xmlSerializer) throws IOException {
        if (this.f88386g != null) {
            for (int i11 = 0; i11 < this.f88386g.size(); i11++) {
                xmlSerializer.setPrefix(u(i11), v(i11));
            }
        }
        xmlSerializer.startTag(t(), s());
        int iO = o();
        for (int i12 = 0; i12 < iO; i12++) {
            xmlSerializer.attribute(q(i12), p(i12), r(i12));
        }
        n(xmlSerializer);
        xmlSerializer.endTag(t(), s());
    }

    public int o() {
        Vector vector = this.f88384e;
        if (vector == null) {
            return 0;
        }
        return vector.size();
    }

    public String p(int i11) {
        return ((String[]) this.f88384e.elementAt(i11))[1];
    }

    public String q(int i11) {
        return ((String[]) this.f88384e.elementAt(i11))[0];
    }

    public String r(int i11) {
        return ((String[]) this.f88384e.elementAt(i11))[2];
    }

    public String s() {
        return this.f88383d;
    }

    public String t() {
        return this.f88382c;
    }

    public String u(int i11) {
        return ((String[]) this.f88386g.elementAt(i11))[0];
    }

    public String v(int i11) {
        return ((String[]) this.f88386g.elementAt(i11))[1];
    }

    public void x(String str, String str2, String str3) {
        if (this.f88384e == null) {
            this.f88384e = new Vector();
        }
        if (str == null) {
            str = "";
        }
        for (int size = this.f88384e.size() - 1; size >= 0; size--) {
            String[] strArr = (String[]) this.f88384e.elementAt(size);
            if (strArr[0].equals(str) && strArr[1].equals(str2)) {
                if (str3 == null) {
                    this.f88384e.removeElementAt(size);
                    return;
                } else {
                    strArr[2] = str3;
                    return;
                }
            }
        }
        this.f88384e.addElement(new String[]{str, str2, str3});
    }

    protected void y(b bVar) {
        this.f88385f = bVar;
    }

    public void z(String str, String str2) {
        if (this.f88386g == null) {
            this.f88386g = new Vector();
        }
        this.f88386g.addElement(new String[]{str, str2});
    }

    public void w() {
    }
}
