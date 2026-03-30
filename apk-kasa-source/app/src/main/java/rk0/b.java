package rk0;

import java.io.IOException;
import java.util.Vector;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: Node.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Vector f88387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected StringBuffer f88388b;

    public void a(int i11, int i12, Object obj) {
        obj.getClass();
        if (this.f88387a == null) {
            this.f88387a = new Vector();
            this.f88388b = new StringBuffer();
        }
        if (i12 == 2) {
            if (!(obj instanceof a)) {
                throw new RuntimeException("Element obj expected)");
            }
            ((a) obj).y(this);
        } else if (!(obj instanceof String)) {
            throw new RuntimeException("String expected");
        }
        this.f88387a.insertElementAt(obj, i11);
        this.f88388b.insert(i11, (char) i12);
    }

    public void b(int i11, Object obj) {
        a(e(), i11, obj);
    }

    public a c(String str, String str2) {
        a aVar = new a();
        if (str == null) {
            str = "";
        }
        aVar.f88382c = str;
        aVar.f88383d = str2;
        return aVar;
    }

    public Object d(int i11) {
        return this.f88387a.elementAt(i11);
    }

    public int e() {
        Vector vector = this.f88387a;
        if (vector == null) {
            return 0;
        }
        return vector.size();
    }

    public a f(int i11) {
        Object objD = d(i11);
        if (objD instanceof a) {
            return (a) objD;
        }
        return null;
    }

    public a g(String str, String str2) {
        int iJ = j(str, str2, 0);
        int iJ2 = j(str, str2, iJ + 1);
        if (iJ != -1 && iJ2 == -1) {
            return f(iJ);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Element {");
        sb2.append(str);
        sb2.append("}");
        sb2.append(str2);
        sb2.append(iJ == -1 ? " not found in " : " more than once in ");
        sb2.append(this);
        throw new RuntimeException(sb2.toString());
    }

    public String h(int i11) {
        if (k(i11)) {
            return (String) d(i11);
        }
        return null;
    }

    public int i(int i11) {
        return this.f88388b.charAt(i11);
    }

    public int j(String str, String str2, int i11) {
        int iE = e();
        while (i11 < iE) {
            a aVarF = f(i11);
            if (aVarF != null && str2.equals(aVarF.s()) && (str == null || str.equals(aVarF.t()))) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public boolean k(int i11) {
        int i12 = i(i11);
        return i12 == 4 || i12 == 7 || i12 == 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(org.xmlpull.v1.XmlPullParser r5) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r4 = this;
            r0 = 0
        L1:
            int r1 = r5.getEventType()
            r2 = 1
            if (r1 == r2) goto L46
            r3 = 2
            if (r1 == r3) goto L33
            r3 = 3
            if (r1 == r3) goto L46
            java.lang.String r2 = r5.getText()
            r3 = 6
            if (r2 == 0) goto L20
            if (r1 != r3) goto L18
            r1 = 4
        L18:
            java.lang.String r2 = r5.getText()
            r4.b(r1, r2)
            goto L2f
        L20:
            if (r1 != r3) goto L2f
            java.lang.String r1 = r5.getName()
            if (r1 == 0) goto L2f
            java.lang.String r1 = r5.getName()
            r4.b(r3, r1)
        L2f:
            r5.nextToken()
            goto L47
        L33:
            java.lang.String r1 = r5.getNamespace()
            java.lang.String r2 = r5.getName()
            rk0.a r1 = r4.c(r1, r2)
            r4.b(r3, r1)
            r1.l(r5)
            goto L47
        L46:
            r0 = r2
        L47:
            if (r0 == 0) goto L1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rk0.b.l(org.xmlpull.v1.XmlPullParser):void");
    }

    public void m(XmlSerializer xmlSerializer) throws IOException {
        n(xmlSerializer);
        xmlSerializer.flush();
    }

    public void n(XmlSerializer xmlSerializer) throws IOException {
        Vector vector = this.f88387a;
        if (vector == null) {
            return;
        }
        int size = vector.size();
        for (int i11 = 0; i11 < size; i11++) {
            int i12 = i(i11);
            Object objElementAt = this.f88387a.elementAt(i11);
            switch (i12) {
                case 2:
                    ((a) objElementAt).m(xmlSerializer);
                    break;
                case 3:
                default:
                    throw new RuntimeException("Illegal type: " + i12);
                case 4:
                    xmlSerializer.text((String) objElementAt);
                    break;
                case 5:
                    xmlSerializer.cdsect((String) objElementAt);
                    break;
                case 6:
                    xmlSerializer.entityRef((String) objElementAt);
                    break;
                case 7:
                    xmlSerializer.ignorableWhitespace((String) objElementAt);
                    break;
                case 8:
                    xmlSerializer.processingInstruction((String) objElementAt);
                    break;
                case 9:
                    xmlSerializer.comment((String) objElementAt);
                    break;
                case 10:
                    xmlSerializer.docdecl((String) objElementAt);
                    break;
            }
        }
    }
}
