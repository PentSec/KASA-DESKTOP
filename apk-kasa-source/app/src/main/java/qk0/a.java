package qk0;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.io.IOException;
import java.io.Reader;
import java.util.Hashtable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: KXmlParser.java */
/* JADX INFO: loaded from: classes8.dex */
public class a implements XmlPullParser {
    private int A;
    private boolean B;
    private String H;
    private String I;
    private String L;
    private boolean M;
    private int P;
    private String W;
    private int Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f87187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f87188b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f87189b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f87190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f87191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f87192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Hashtable f87193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f87194g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Reader f87198p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f87199p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f87200q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private char[] f87201r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f87202s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f87203v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f87204w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f87205x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f87207z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f87195i = new String[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String[] f87196k = new String[8];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int[] f87197o = new int[4];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private char[] f87206y = new char[128];
    private String[] Q = new String[16];
    private int[] X = new int[2];

    public a() {
        this.f87201r = new char[Runtime.getRuntime().freeMemory() >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED ? 8192 : 128];
    }

    private final boolean a() throws XmlPullParserException {
        int i11;
        String strSubstring;
        int i12 = 0;
        boolean z11 = false;
        while (true) {
            i11 = this.P;
            if (i12 >= (i11 << 2)) {
                break;
            }
            String str = this.Q[i12 + 2];
            int iIndexOf = str.indexOf(58);
            if (iIndexOf != -1) {
                String strSubstring2 = str.substring(0, iIndexOf);
                strSubstring = str.substring(iIndexOf + 1);
                str = strSubstring2;
            } else if (str.equals("xmlns")) {
                strSubstring = null;
            } else {
                i12 += 4;
            }
            if (str.equals("xmlns")) {
                int[] iArr = this.f87197o;
                int i13 = this.f87194g;
                int i14 = iArr[i13];
                iArr[i13] = i14 + 1;
                int i15 = i14 << 1;
                String[] strArrB = b(this.f87196k, i15 + 2);
                this.f87196k = strArrB;
                strArrB[i15] = strSubstring;
                String[] strArr = this.Q;
                int i16 = i12 + 3;
                strArrB[i15 + 1] = strArr[i16];
                if (strSubstring != null && strArr[i16].equals("")) {
                    c("illegal empty namespace");
                }
                String[] strArr2 = this.Q;
                int i17 = this.P - 1;
                this.P = i17;
                System.arraycopy(strArr2, i12 + 4, strArr2, i12, (i17 << 2) - i12);
                i12 -= 4;
            } else {
                z11 = true;
            }
            i12 += 4;
        }
        if (z11) {
            for (int i18 = (i11 << 2) - 4; i18 >= 0; i18 -= 4) {
                int i19 = i18 + 2;
                String str2 = this.Q[i19];
                int iIndexOf2 = str2.indexOf(58);
                if (iIndexOf2 == 0 && !this.f87192e) {
                    throw new RuntimeException("illegal attribute name: " + str2 + " at " + this);
                }
                if (iIndexOf2 != -1) {
                    String strSubstring3 = str2.substring(0, iIndexOf2);
                    String strSubstring4 = str2.substring(iIndexOf2 + 1);
                    String namespace = getNamespace(strSubstring3);
                    if (namespace == null && !this.f87192e) {
                        throw new RuntimeException("Undefined Prefix: " + strSubstring3 + " in " + this);
                    }
                    String[] strArr3 = this.Q;
                    strArr3[i18] = namespace;
                    strArr3[i18 + 1] = strSubstring3;
                    strArr3[i19] = strSubstring4;
                }
            }
        }
        int iIndexOf3 = this.L.indexOf(58);
        if (iIndexOf3 == 0) {
            c("illegal tag name: " + this.L);
        }
        if (iIndexOf3 != -1) {
            this.I = this.L.substring(0, iIndexOf3);
            this.L = this.L.substring(iIndexOf3 + 1);
        }
        String namespace2 = getNamespace(this.I);
        this.H = namespace2;
        if (namespace2 == null) {
            if (this.I != null) {
                c("undefined prefix: " + this.I);
            }
            this.H = "";
        }
        return z11;
    }

    private final String[] b(String[] strArr, int i11) {
        if (strArr.length >= i11) {
            return strArr;
        }
        String[] strArr2 = new String[i11 + 16];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    private final void c(String str) throws XmlPullParserException {
        if (!this.f87192e) {
            d(str);
        } else if (this.W == null) {
            this.W = "ERR: " + str;
        }
    }

    private final void d(String str) throws XmlPullParserException {
        if (str.length() >= 100) {
            str = str.substring(0, 100) + "\n";
        }
        throw new XmlPullParserException(str, this, null);
    }

    private final String e(int i11) {
        return new String(this.f87206y, i11, this.f87207z - i11);
    }

    private final boolean f(String str, boolean z11, String str2) {
        if (str.startsWith("http://xmlpull.org/v1/doc/")) {
            return z11 ? str.substring(42).equals(str2) : str.substring(40).equals(str2);
        }
        return false;
    }

    private final void g() throws XmlPullParserException, IOException {
        int iJ;
        if (this.f87198p == null) {
            d("No Input specified");
        }
        if (this.A == 3) {
            this.f87194g--;
        }
        do {
            this.P = -1;
            if (this.M) {
                this.M = false;
                this.A = 3;
                return;
            }
            if (this.W != null) {
                for (int i11 = 0; i11 < this.W.length(); i11++) {
                    n(this.W.charAt(i11));
                }
                this.W = null;
                this.A = 9;
                return;
            }
            this.I = null;
            this.L = null;
            this.H = null;
            int iM = m();
            this.A = iM;
            if (iM == 1) {
                return;
            }
            if (iM == 2) {
                k(false);
                return;
            }
            if (iM == 3) {
                i();
                return;
            }
            if (iM == 4) {
                p(60, !this.f87189b1);
                if (this.f87194g == 0 && this.B) {
                    this.A = 7;
                    return;
                }
                return;
            }
            if (iM == 6) {
                o();
                return;
            } else {
                iJ = j(this.f87189b1);
                this.A = iJ;
            }
        } while (iJ == 998);
    }

    private final void h(boolean z11) throws XmlPullParserException, IOException {
        int i11 = 1;
        boolean z12 = false;
        while (true) {
            int iQ = q();
            if (iQ == -1) {
                c("Unexpected EOF");
                return;
            }
            if (iQ == 39) {
                z12 = !z12;
            } else if (iQ != 60) {
                if (iQ == 62 && !z12 && i11 - 1 == 0) {
                    return;
                }
            } else if (!z12) {
                i11++;
            }
            if (z11) {
                n(iQ);
            }
        }
    }

    private final void i() throws XmlPullParserException, IOException {
        q();
        q();
        this.L = s();
        t();
        r('>');
        int i11 = this.f87194g;
        int i12 = (i11 - 1) << 2;
        if (i11 == 0) {
            c("element stack empty");
            this.A = 9;
            return;
        }
        if (this.f87192e) {
            return;
        }
        int i13 = i12 + 3;
        if (!this.L.equals(this.f87195i[i13])) {
            c("expected: /" + this.f87195i[i13] + " read: " + this.L);
        }
        String[] strArr = this.f87195i;
        this.H = strArr[i12];
        this.I = strArr[i12 + 1];
        this.L = strArr[i12 + 2];
    }

    private final int j(boolean z11) throws XmlPullParserException, IOException {
        String str;
        int i11;
        int i12;
        q();
        int iQ = q();
        if (iQ == 63) {
            if ((l(0) == 120 || l(0) == 88) && (l(1) == 109 || l(1) == 77)) {
                if (z11) {
                    n(l(0));
                    n(l(1));
                }
                q();
                q();
                if ((l(0) == 108 || l(0) == 76) && l(1) <= 32) {
                    if (this.f87204w != 1 || this.f87205x > 4) {
                        c("PI must not start with xml");
                    }
                    k(true);
                    int i13 = 2;
                    if (this.P < 1 || !LocalDBAbstractLightingEffect.VERSION.equals(this.Q[2])) {
                        c("version expected");
                    }
                    String[] strArr = this.Q;
                    this.f87188b = strArr[3];
                    if (1 >= this.P || !"encoding".equals(strArr[6])) {
                        i13 = 1;
                    } else {
                        this.f87200q = this.Q[7];
                    }
                    if (i13 < this.P) {
                        int i14 = i13 * 4;
                        if ("standalone".equals(this.Q[i14 + 2])) {
                            String str2 = this.Q[i14 + 3];
                            if ("yes".equals(str2)) {
                                this.f87190c = new Boolean(true);
                            } else if ("no".equals(str2)) {
                                this.f87190c = new Boolean(false);
                            } else {
                                c("illegal standalone value: " + str2);
                            }
                            i13++;
                        }
                    }
                    if (i13 != this.P) {
                        c("illegal xmldecl");
                    }
                    this.B = true;
                    this.f87207z = 0;
                    return 998;
                }
            }
            str = "";
            i12 = 8;
            i11 = 63;
        } else {
            if (iQ != 33) {
                c("illegal: <" + iQ);
                return 9;
            }
            if (l(0) == 45) {
                str = "--";
                i12 = 9;
                i11 = 45;
            } else if (l(0) == 91) {
                str = "[CDATA[";
                i12 = 5;
                i11 = 93;
                z11 = true;
            } else {
                str = "DOCTYPE";
                i11 = -1;
                i12 = 10;
            }
        }
        for (int i15 = 0; i15 < str.length(); i15++) {
            r(str.charAt(i15));
        }
        if (i12 == 10) {
            h(z11);
        } else {
            int i16 = 0;
            while (true) {
                int iQ2 = q();
                if (iQ2 == -1) {
                    c("Unexpected EOF");
                    return 9;
                }
                if (z11) {
                    n(iQ2);
                }
                if ((i11 == 63 || iQ2 == i11) && l(0) == i11 && l(1) == 62) {
                    if (i11 == 45 && i16 == 45 && !this.f87192e) {
                        c("illegal comment delimiter: --->");
                    }
                    q();
                    q();
                    if (z11 && i11 != 63) {
                        this.f87207z--;
                    }
                } else {
                    i16 = iQ2;
                }
            }
        }
        return i12;
    }

    private final void k(boolean z11) throws XmlPullParserException, IOException {
        if (!z11) {
            q();
        }
        this.L = s();
        this.P = 0;
        while (true) {
            t();
            int iL = l(0);
            if (!z11) {
                if (iL != 47) {
                    if (iL == 62 && !z11) {
                        q();
                        break;
                    }
                } else {
                    this.M = true;
                    q();
                    t();
                    r('>');
                    break;
                }
            } else if (iL == 63) {
                q();
                r('>');
                return;
            }
            if (iL == -1) {
                c("Unexpected EOF");
                return;
            }
            String strS = s();
            if (strS.length() == 0) {
                c("attr name expected");
                break;
            }
            int i11 = this.P;
            this.P = i11 + 1;
            int i12 = i11 << 2;
            String[] strArrB = b(this.Q, i12 + 4);
            this.Q = strArrB;
            int i13 = i12 + 1;
            strArrB[i12] = "";
            int i14 = i13 + 1;
            strArrB[i13] = null;
            int i15 = i14 + 1;
            strArrB[i14] = strS;
            t();
            if (l(0) != 61) {
                if (!this.f87192e) {
                    c("Attr.value missing f. " + strS);
                }
                this.Q[i15] = strS;
            } else {
                r('=');
                t();
                int iL2 = l(0);
                if (iL2 == 39 || iL2 == 34) {
                    q();
                } else {
                    if (!this.f87192e) {
                        c("attr value delimiter missing!");
                    }
                    iL2 = 32;
                }
                int i16 = this.f87207z;
                p(iL2, true);
                this.Q[i15] = e(i16);
                this.f87207z = i16;
                if (iL2 != 32) {
                    q();
                }
            }
        }
        int i17 = this.f87194g;
        this.f87194g = i17 + 1;
        int i18 = i17 << 2;
        String[] strArrB2 = b(this.f87195i, i18 + 4);
        this.f87195i = strArrB2;
        strArrB2[i18 + 3] = this.L;
        int i19 = this.f87194g;
        int[] iArr = this.f87197o;
        if (i19 >= iArr.length) {
            int[] iArr2 = new int[i19 + 4];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f87197o = iArr2;
        }
        int[] iArr3 = this.f87197o;
        int i21 = this.f87194g;
        iArr3[i21] = iArr3[i21 - 1];
        if (this.f87191d) {
            a();
        } else {
            this.H = "";
        }
        String[] strArr = this.f87195i;
        strArr[i18] = this.H;
        strArr[i18 + 1] = this.I;
        strArr[i18 + 2] = this.L;
    }

    private final int l(int i11) throws IOException {
        int i12;
        while (i11 >= this.Y) {
            char[] cArr = this.f87201r;
            if (cArr.length <= 1) {
                i12 = this.f87198p.read();
            } else {
                int i13 = this.f87202s;
                if (i13 < this.f87203v) {
                    this.f87202s = i13 + 1;
                    i12 = cArr[i13];
                } else {
                    int i14 = this.f87198p.read(cArr, 0, cArr.length);
                    this.f87203v = i14;
                    int i15 = i14 <= 0 ? -1 : this.f87201r[0];
                    this.f87202s = 1;
                    i12 = i15;
                }
            }
            if (i12 == 13) {
                this.Z = true;
                int[] iArr = this.X;
                int i16 = this.Y;
                this.Y = i16 + 1;
                iArr[i16] = 10;
            } else {
                if (i12 != 10) {
                    int[] iArr2 = this.X;
                    int i17 = this.Y;
                    this.Y = i17 + 1;
                    iArr2[i17] = i12;
                } else if (!this.Z) {
                    int[] iArr3 = this.X;
                    int i18 = this.Y;
                    this.Y = i18 + 1;
                    iArr3[i18] = 10;
                }
                this.Z = false;
            }
        }
        return this.X[i11];
    }

    private final int m() throws IOException {
        int iL = l(0);
        if (iL == -1) {
            return 1;
        }
        if (iL == 38) {
            return 6;
        }
        if (iL != 60) {
            return 4;
        }
        int iL2 = l(1);
        if (iL2 == 33) {
            return 999;
        }
        if (iL2 != 47) {
            return iL2 != 63 ? 2 : 999;
        }
        return 3;
    }

    private final void n(int i11) {
        this.B &= i11 <= 32;
        int i12 = this.f87207z;
        char[] cArr = this.f87206y;
        if (i12 == cArr.length) {
            char[] cArr2 = new char[((i12 * 4) / 3) + 4];
            System.arraycopy(cArr, 0, cArr2, 0, i12);
            this.f87206y = cArr2;
        }
        char[] cArr3 = this.f87206y;
        int i13 = this.f87207z;
        this.f87207z = i13 + 1;
        cArr3[i13] = (char) i11;
    }

    private final void o() throws XmlPullParserException, IOException {
        n(q());
        int i11 = this.f87207z;
        while (true) {
            int iL = l(0);
            if (iL == 59) {
                q();
                String strE = e(i11);
                this.f87207z = i11 - 1;
                if (this.f87189b1 && this.A == 6) {
                    this.L = strE;
                }
                if (strE.charAt(0) == '#') {
                    n(strE.charAt(1) == 'x' ? Integer.parseInt(strE.substring(2), 16) : Integer.parseInt(strE.substring(1)));
                    return;
                }
                String str = (String) this.f87193f.get(strE);
                boolean z11 = str == null;
                this.f87199p0 = z11;
                if (!z11) {
                    for (int i12 = 0; i12 < str.length(); i12++) {
                        n(str.charAt(i12));
                    }
                    return;
                } else {
                    if (this.f87189b1) {
                        return;
                    }
                    c("unresolved: &" + strE + ";");
                    return;
                }
            }
            if (iL < 128 && ((iL < 48 || iL > 57) && ((iL < 97 || iL > 122) && ((iL < 65 || iL > 90) && iL != 95 && iL != 45 && iL != 35)))) {
                if (!this.f87192e) {
                    c("unterminated entity ref");
                }
                System.out.println("broken entitiy: " + e(i11 - 1));
                return;
            }
            n(q());
        }
    }

    private final void p(int i11, boolean z11) throws XmlPullParserException, IOException {
        int iL = l(0);
        int i12 = 0;
        while (iL != -1 && iL != i11) {
            if (i11 == 32 && (iL <= 32 || iL == 62)) {
                return;
            }
            if (iL == 38) {
                if (!z11) {
                    return;
                } else {
                    o();
                }
            } else if (iL == 10 && this.A == 2) {
                q();
                n(32);
            } else {
                n(q());
            }
            if (iL == 62 && i12 >= 2 && i11 != 93) {
                c("Illegal: ]]>");
            }
            i12 = iL == 93 ? i12 + 1 : 0;
            iL = l(0);
        }
    }

    private final int q() throws IOException {
        int iL;
        if (this.Y == 0) {
            iL = l(0);
        } else {
            int[] iArr = this.X;
            int i11 = iArr[0];
            iArr[0] = iArr[1];
            iL = i11;
        }
        this.Y--;
        this.f87205x++;
        if (iL == 10) {
            this.f87204w++;
            this.f87205x = 1;
        }
        return iL;
    }

    private final void r(char c11) throws XmlPullParserException, IOException {
        int iQ = q();
        if (iQ != c11) {
            c("expected: '" + c11 + "' actual: '" + ((char) iQ) + "'");
        }
    }

    private final String s() throws XmlPullParserException, IOException {
        int i11 = this.f87207z;
        int iL = l(0);
        if ((iL < 97 || iL > 122) && ((iL < 65 || iL > 90) && iL != 95 && iL != 58 && iL < 192 && !this.f87192e)) {
            c("name expected");
        }
        while (true) {
            n(q());
            int iL2 = l(0);
            if (iL2 < 97 || iL2 > 122) {
                if (iL2 < 65 || iL2 > 90) {
                    if (iL2 < 48 || iL2 > 57) {
                        if (iL2 != 95 && iL2 != 45 && iL2 != 58 && iL2 != 46 && iL2 < 183) {
                            String strE = e(i11);
                            this.f87207z = i11;
                            return strE;
                        }
                    }
                }
            }
        }
    }

    private final void t() throws IOException {
        while (true) {
            int iL = l(0);
            if (iL > 32 || iL == -1) {
                return;
            } else {
                q();
            }
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void defineEntityReplacementText(String str, String str2) throws XmlPullParserException {
        Hashtable hashtable = this.f87193f;
        if (hashtable == null) {
            throw new RuntimeException("entity replacement text must be defined after setInput!");
        }
        hashtable.put(str, str2);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getAttributeCount() {
        return this.P;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeName(int i11) {
        if (i11 < this.P) {
            return this.Q[(i11 << 2) + 2];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeNamespace(int i11) {
        if (i11 < this.P) {
            return this.Q[i11 << 2];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributePrefix(int i11) {
        if (i11 < this.P) {
            return this.Q[(i11 << 2) + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeType(int i11) {
        return "CDATA";
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeValue(int i11) {
        if (i11 < this.P) {
            return this.Q[(i11 << 2) + 3];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getColumnNumber() {
        return this.f87205x;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getDepth() {
        return this.f87194g;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getEventType() throws XmlPullParserException {
        return this.A;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean getFeature(String str) {
        if (XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            return this.f87191d;
        }
        if (f(str, false, "relaxed")) {
            return this.f87192e;
        }
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getInputEncoding() {
        return this.f87200q;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getLineNumber() {
        return this.f87204w;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getName() {
        return this.L;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace(String str) {
        if ("xml".equals(str)) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        if ("xmlns".equals(str)) {
            return "http://www.w3.org/2000/xmlns/";
        }
        for (int namespaceCount = (getNamespaceCount(this.f87194g) << 1) - 2; namespaceCount >= 0; namespaceCount -= 2) {
            if (str == null) {
                String[] strArr = this.f87196k;
                if (strArr[namespaceCount] == null) {
                    return strArr[namespaceCount + 1];
                }
            } else if (str.equals(this.f87196k[namespaceCount])) {
                return this.f87196k[namespaceCount + 1];
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getNamespaceCount(int i11) {
        if (i11 <= this.f87194g) {
            return this.f87197o[i11];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespacePrefix(int i11) {
        return this.f87196k[i11 << 1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespaceUri(int i11) {
        return this.f87196k[(i11 << 1) + 1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPositionDescription() {
        int i11 = this.A;
        String[] strArr = XmlPullParser.TYPES;
        StringBuffer stringBuffer = new StringBuffer(i11 < strArr.length ? strArr[i11] : "unknown");
        stringBuffer.append(' ');
        int i12 = this.A;
        if (i12 == 2 || i12 == 3) {
            if (this.M) {
                stringBuffer.append("(empty) ");
            }
            stringBuffer.append('<');
            if (this.A == 3) {
                stringBuffer.append('/');
            }
            if (this.I != null) {
                stringBuffer.append("{" + this.H + "}" + this.I + SSLClient.COLON);
            }
            stringBuffer.append(this.L);
            int i13 = this.P << 2;
            for (int i14 = 0; i14 < i13; i14 += 4) {
                stringBuffer.append(' ');
                int i15 = i14 + 1;
                if (this.Q[i15] != null) {
                    stringBuffer.append("{" + this.Q[i14] + "}" + this.Q[i15] + SSLClient.COLON);
                }
                stringBuffer.append(this.Q[i14 + 2] + "='" + this.Q[i14 + 3] + "'");
            }
            stringBuffer.append('>');
        } else if (i12 != 7) {
            if (i12 != 4) {
                stringBuffer.append(getText());
            } else if (this.B) {
                stringBuffer.append("(whitespace)");
            } else {
                String text = getText();
                if (text.length() > 16) {
                    text = text.substring(0, 16) + "...";
                }
                stringBuffer.append(text);
            }
        }
        stringBuffer.append("@" + this.f87204w + SSLClient.COLON + this.f87205x);
        if (this.f87187a != null) {
            stringBuffer.append(" in ");
            stringBuffer.append(this.f87187a);
        } else if (this.f87198p != null) {
            stringBuffer.append(" in ");
            stringBuffer.append(this.f87198p.toString());
        }
        return stringBuffer.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getPrefix() {
        return this.I;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public Object getProperty(String str) {
        if (f(str, true, "xmldecl-version")) {
            return this.f87188b;
        }
        if (f(str, true, "xmldecl-standalone")) {
            return this.f87190c;
        }
        if (!f(str, true, FirebaseAnalytics.Param.LOCATION)) {
            return null;
        }
        Object obj = this.f87187a;
        return obj != null ? obj : this.f87198p.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getText() {
        int i11 = this.A;
        if (i11 < 4 || (i11 == 6 && this.f87199p0)) {
            return null;
        }
        return e(0);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public char[] getTextCharacters(int[] iArr) {
        int i11 = this.A;
        if (i11 < 4) {
            iArr[0] = -1;
            iArr[1] = -1;
            return null;
        }
        if (i11 == 6) {
            iArr[0] = 0;
            iArr[1] = this.L.length();
            return this.L.toCharArray();
        }
        iArr[0] = 0;
        iArr[1] = this.f87207z;
        return this.f87206y;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isAttributeDefault(int i11) {
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isEmptyElementTag() throws XmlPullParserException {
        if (this.A != 2) {
            d("Wrong event type");
        }
        return this.M;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isWhitespace() throws XmlPullParserException {
        int i11 = this.A;
        if (i11 != 4 && i11 != 7 && i11 != 5) {
            d("Wrong event type");
        }
        return this.B;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int next() throws XmlPullParserException, IOException {
        this.f87207z = 0;
        this.B = true;
        this.f87189b1 = false;
        int i11 = 9999;
        while (true) {
            g();
            int i12 = this.A;
            if (i12 < i11) {
                i11 = i12;
            }
            if (i11 <= 6 && (i11 < 4 || m() < 4)) {
                break;
            }
        }
        this.A = i11;
        if (i11 > 4) {
            this.A = 4;
        }
        return this.A;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextTag() throws XmlPullParserException, IOException {
        next();
        if (this.A == 4 && this.B) {
            next();
        }
        int i11 = this.A;
        if (i11 != 3 && i11 != 2) {
            d("unexpected type");
        }
        return this.A;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String nextText() throws XmlPullParserException, IOException {
        String text;
        if (this.A != 2) {
            d("precondition: START_TAG");
        }
        next();
        if (this.A == 4) {
            text = getText();
            next();
        } else {
            text = "";
        }
        if (this.A != 3) {
            d("END_TAG expected");
        }
        return text;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextToken() throws XmlPullParserException, IOException {
        this.B = true;
        this.f87207z = 0;
        this.f87189b1 = true;
        g();
        return this.A;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void require(int i11, String str, String str2) throws XmlPullParserException, IOException {
        if (i11 == this.A && ((str == null || str.equals(getNamespace())) && (str2 == null || str2.equals(getName())))) {
            return;
        }
        d("expected: " + XmlPullParser.TYPES[i11] + " {" + str + "}" + str2);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setFeature(String str, boolean z11) throws XmlPullParserException {
        if (XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            this.f87191d = z11;
            return;
        }
        if (f(str, false, "relaxed")) {
            this.f87192e = z11;
            return;
        }
        d("unsupported feature: " + str);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(Reader reader) throws XmlPullParserException {
        this.f87198p = reader;
        this.f87204w = 1;
        this.f87205x = 0;
        this.A = 0;
        this.L = null;
        this.H = null;
        this.M = false;
        this.P = -1;
        this.f87200q = null;
        this.f87188b = null;
        this.f87190c = null;
        if (reader == null) {
            return;
        }
        this.f87202s = 0;
        this.f87203v = 0;
        this.Y = 0;
        this.f87194g = 0;
        Hashtable hashtable = new Hashtable();
        this.f87193f = hashtable;
        hashtable.put("amp", "&");
        this.f87193f.put("apos", "'");
        this.f87193f.put("gt", SimpleComparison.GREATER_THAN_OPERATION);
        this.f87193f.put("lt", SimpleComparison.LESS_THAN_OPERATION);
        this.f87193f.put("quot", SSLClient.DOUBLE_QUOTATION);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setProperty(String str, Object obj) throws XmlPullParserException {
        if (f(str, true, FirebaseAnalytics.Param.LOCATION)) {
            this.f87187a = obj;
            return;
        }
        throw new XmlPullParserException("unsupported property: " + str);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getAttributeValue(String str, String str2) {
        for (int i11 = (this.P << 2) - 4; i11 >= 0; i11 -= 4) {
            if (this.Q[i11 + 2].equals(str2) && (str == null || this.Q[i11].equals(str))) {
                return this.Q[i11 + 3];
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public String getNamespace() {
        return this.H;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8 A[Catch: Exception -> 0x0101, TryCatch #0 {Exception -> 0x0101, blocks: (B:7:0x000c, B:9:0x0012, B:12:0x0019, B:13:0x0028, B:18:0x003f, B:21:0x0047, B:23:0x0056, B:25:0x0063, B:27:0x006b, B:29:0x0073, B:30:0x0076, B:41:0x00b0, B:43:0x00b8, B:55:0x00f2, B:46:0x00cb, B:47:0x00da, B:49:0x00e1, B:31:0x0085, B:32:0x008f, B:33:0x0096, B:35:0x00a0, B:37:0x00a4, B:38:0x00ab), top: B:62:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    @Override // org.xmlpull.v1.XmlPullParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setInput(java.io.InputStream r14, java.lang.String r15) throws org.xmlpull.v1.XmlPullParserException {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qk0.a.setInput(java.io.InputStream, java.lang.String):void");
    }
}
