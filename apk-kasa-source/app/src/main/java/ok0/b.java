package ok0;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: SoapEnvelope.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f84209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f84210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public rk0.a[] f84211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public rk0.a[] f84212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f84213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f84214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f84215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f84216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f84217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f84218j;

    public b(int i11) {
        this.f84214f = i11;
        if (i11 == 100) {
            this.f84217i = "http://www.w3.org/1999/XMLSchema-instance";
            this.f84218j = "http://www.w3.org/1999/XMLSchema";
        } else {
            this.f84217i = "http://www.w3.org/2001/XMLSchema-instance";
            this.f84218j = "http://www.w3.org/2001/XMLSchema";
        }
        if (i11 < 120) {
            this.f84216h = "http://schemas.xmlsoap.org/soap/encoding/";
            this.f84215g = "http://schemas.xmlsoap.org/soap/envelope/";
        } else {
            this.f84216h = "http://www.w3.org/2003/05/soap-encoding";
            this.f84215g = "http://www.w3.org/2003/05/soap-envelope";
        }
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.trim().toLowerCase();
        return lowerCase.equals("1") || lowerCase.equals("true");
    }

    public void a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.nextTag();
        xmlPullParser.require(2, this.f84215g, "Envelope");
        this.f84213e = xmlPullParser.getAttributeValue(this.f84215g, "encodingStyle");
        xmlPullParser.nextTag();
        if (xmlPullParser.getEventType() == 2 && xmlPullParser.getNamespace().equals(this.f84215g) && xmlPullParser.getName().equals("Header")) {
            c(xmlPullParser);
            xmlPullParser.require(3, this.f84215g, "Header");
            xmlPullParser.nextTag();
        }
        xmlPullParser.require(2, this.f84215g, "Body");
        this.f84213e = xmlPullParser.getAttributeValue(this.f84215g, "encodingStyle");
        b(xmlPullParser);
        xmlPullParser.require(3, this.f84215g, "Body");
        xmlPullParser.nextTag();
        xmlPullParser.require(3, this.f84215g, "Envelope");
    }

    public void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        throw null;
    }

    public void c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.nextTag();
        rk0.b bVar = new rk0.b();
        bVar.l(xmlPullParser);
        int i11 = 0;
        for (int i12 = 0; i12 < bVar.e(); i12++) {
            if (bVar.f(i12) != null) {
                i11++;
            }
        }
        this.f84211c = new rk0.a[i11];
        int i13 = 0;
        for (int i14 = 0; i14 < bVar.e(); i14++) {
            rk0.a aVarF = bVar.f(i14);
            if (aVarF != null) {
                this.f84211c[i13] = aVarF;
                i13++;
            }
        }
    }

    public void d(Object obj) {
        this.f84210b = obj;
    }

    public void f(XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.setPrefix("i", this.f84217i);
        xmlSerializer.setPrefix("d", this.f84218j);
        xmlSerializer.setPrefix("c", this.f84216h);
        xmlSerializer.setPrefix("v", this.f84215g);
        xmlSerializer.startTag(this.f84215g, "Envelope");
        xmlSerializer.startTag(this.f84215g, "Header");
        h(xmlSerializer);
        xmlSerializer.endTag(this.f84215g, "Header");
        xmlSerializer.startTag(this.f84215g, "Body");
        g(xmlSerializer);
        xmlSerializer.endTag(this.f84215g, "Body");
        xmlSerializer.endTag(this.f84215g, "Envelope");
    }

    public void g(XmlSerializer xmlSerializer) throws IOException {
        throw null;
    }

    public void h(XmlSerializer xmlSerializer) throws IOException {
        if (this.f84212d == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            rk0.a[] aVarArr = this.f84212d;
            if (i11 >= aVarArr.length) {
                return;
            }
            aVarArr[i11].m(xmlSerializer);
            i11++;
        }
    }
}
