package qk0;

import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: KXmlSerializer.java */
/* JADX INFO: loaded from: classes8.dex */
public class b implements XmlSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Writer f87208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f87209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f87211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f87212e = new String[12];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f87213f = new int[4];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f87214g = new String[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean[] f87215h = new boolean[4];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f87216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f87217j;

    private final void a(boolean z11) throws IOException {
        if (!this.f87209b) {
            return;
        }
        int i11 = this.f87211d + 1;
        this.f87211d = i11;
        this.f87209b = false;
        boolean[] zArr = this.f87215h;
        if (zArr.length <= i11) {
            boolean[] zArr2 = new boolean[i11 + 4];
            System.arraycopy(zArr, 0, zArr2, 0, i11);
            this.f87215h = zArr2;
        }
        boolean[] zArr3 = this.f87215h;
        int i12 = this.f87211d;
        zArr3[i12] = zArr3[i12 - 1];
        int i13 = this.f87213f[i12 - 1];
        while (true) {
            int[] iArr = this.f87213f;
            int i14 = this.f87211d;
            if (i13 >= iArr[i14]) {
                if (iArr.length <= i14 + 1) {
                    int[] iArr2 = new int[i14 + 8];
                    System.arraycopy(iArr, 0, iArr2, 0, i14 + 1);
                    this.f87213f = iArr2;
                }
                int[] iArr3 = this.f87213f;
                int i15 = this.f87211d;
                iArr3[i15 + 1] = iArr3[i15];
                this.f87208a.write(z11 ? " />" : SimpleComparison.GREATER_THAN_OPERATION);
                return;
            }
            this.f87208a.write(32);
            this.f87208a.write("xmlns");
            int i16 = i13 * 2;
            if (!"".equals(this.f87214g[i16])) {
                this.f87208a.write(58);
                this.f87208a.write(this.f87214g[i16]);
            } else if ("".equals(getNamespace()) && !"".equals(this.f87214g[i16 + 1])) {
                throw new IllegalStateException("Cannot set default namespace for elements in no namespace");
            }
            this.f87208a.write("=\"");
            c(this.f87214g[i16 + 1], 34);
            this.f87208a.write(34);
            i13++;
        }
    }

    private final String b(String str, boolean z11, boolean z12) throws IOException {
        int i11 = this.f87213f[this.f87211d + 1] * 2;
        while (true) {
            i11 -= 2;
            String str2 = null;
            String str3 = "";
            if (i11 < 0) {
                if (!z12) {
                    return null;
                }
                if (!"".equals(str)) {
                    do {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("n");
                        int i12 = this.f87210c;
                        this.f87210c = i12 + 1;
                        sb2.append(i12);
                        String string = sb2.toString();
                        int i13 = (this.f87213f[this.f87211d + 1] * 2) - 2;
                        while (true) {
                            if (i13 < 0) {
                                str3 = string;
                                break;
                            }
                            if (string.equals(this.f87214g[i13])) {
                                str3 = null;
                                break;
                            }
                            i13 -= 2;
                        }
                    } while (str3 == null);
                }
                boolean z13 = this.f87209b;
                this.f87209b = false;
                setPrefix(str3, str);
                this.f87209b = z13;
                return str3;
            }
            if (this.f87214g[i11 + 1].equals(str) && (z11 || !this.f87214g[i11].equals(""))) {
                String str4 = this.f87214g[i11];
                int i14 = i11 + 2;
                while (true) {
                    if (i14 >= this.f87213f[this.f87211d + 1] * 2) {
                        str2 = str4;
                        break;
                    }
                    if (this.f87214g[i14].equals(str4)) {
                        break;
                    }
                    i14++;
                }
                if (str2 != null) {
                    return str2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void c(java.lang.String r6, int r7) throws java.io.IOException {
        /*
            r5 = this;
            r0 = 0
        L1:
            int r1 = r6.length()
            if (r0 >= r1) goto Lac
            char r1 = r6.charAt(r0)
            r2 = 9
            java.lang.String r3 = "&#"
            if (r1 == r2) goto L86
            r2 = 10
            if (r1 == r2) goto L86
            r2 = 13
            if (r1 == r2) goto L86
            r2 = 34
            if (r1 == r2) goto L47
            r4 = 60
            if (r1 == r4) goto L3f
            r4 = 62
            if (r1 == r4) goto L37
            r4 = 38
            if (r1 == r4) goto L2e
            r4 = 39
            if (r1 == r4) goto L47
            goto L56
        L2e:
            java.io.Writer r1 = r5.f87208a
            java.lang.String r2 = "&amp;"
            r1.write(r2)
            goto La8
        L37:
            java.io.Writer r1 = r5.f87208a
            java.lang.String r2 = "&gt;"
            r1.write(r2)
            goto La8
        L3f:
            java.io.Writer r1 = r5.f87208a
            java.lang.String r2 = "&lt;"
            r1.write(r2)
            goto La8
        L47:
            if (r1 != r7) goto L56
            java.io.Writer r3 = r5.f87208a
            if (r1 != r2) goto L50
            java.lang.String r1 = "&quot;"
            goto L52
        L50:
            java.lang.String r1 = "&apos;"
        L52:
            r3.write(r1)
            goto La8
        L56:
            r2 = 32
            if (r1 < r2) goto L6c
            r2 = 64
            if (r1 == r2) goto L6c
            r2 = 127(0x7f, float:1.78E-43)
            if (r1 < r2) goto L66
            boolean r2 = r5.f87216i
            if (r2 == 0) goto L6c
        L66:
            java.io.Writer r2 = r5.f87208a
            r2.write(r1)
            goto La8
        L6c:
            java.io.Writer r2 = r5.f87208a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r4.append(r1)
            java.lang.String r1 = ";"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r2.write(r1)
            goto La8
        L86:
            r2 = -1
            if (r7 != r2) goto L8f
            java.io.Writer r2 = r5.f87208a
            r2.write(r1)
            goto La8
        L8f:
            java.io.Writer r2 = r5.f87208a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r4.append(r1)
            r1 = 59
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r2.write(r1)
        La8:
            int r0 = r0 + 1
            goto L1
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qk0.b.c(java.lang.String, int):void");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer attribute(String str, String str2, String str3) throws IOException {
        if (!this.f87209b) {
            throw new IllegalStateException("illegal position for attribute");
        }
        if (str == null) {
            str = "";
        }
        String strB = "".equals(str) ? "" : b(str, false, true);
        this.f87208a.write(32);
        if (!"".equals(strB)) {
            this.f87208a.write(strB);
            this.f87208a.write(58);
        }
        this.f87208a.write(str2);
        this.f87208a.write(61);
        int i11 = str3.indexOf(34) != -1 ? 39 : 34;
        this.f87208a.write(i11);
        c(str3, i11);
        this.f87208a.write(i11);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void cdsect(String str) throws IOException {
        a(false);
        this.f87208a.write("<![CDATA[");
        this.f87208a.write(str);
        this.f87208a.write("]]>");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void comment(String str) throws IOException {
        a(false);
        this.f87208a.write("<!--");
        this.f87208a.write(str);
        this.f87208a.write("-->");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void docdecl(String str) throws IOException {
        this.f87208a.write("<!DOCTYPE");
        this.f87208a.write(str);
        this.f87208a.write(SimpleComparison.GREATER_THAN_OPERATION);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void endDocument() throws IOException {
        while (true) {
            if (this.f87211d <= 0) {
                flush();
                return;
            } else {
                String[] strArr = this.f87212e;
                endTag(strArr[(r0 * 3) - 3], strArr[(r0 * 3) - 1]);
            }
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer endTag(String str, String str2) throws IOException {
        if (!this.f87209b) {
            this.f87211d--;
        }
        if ((str == null && this.f87212e[this.f87211d * 3] != null) || ((str != null && !str.equals(this.f87212e[this.f87211d * 3])) || !this.f87212e[(this.f87211d * 3) + 2].equals(str2))) {
            throw new IllegalArgumentException("</{" + str + "}" + str2 + "> does not match start");
        }
        if (this.f87209b) {
            a(true);
            this.f87211d--;
        } else {
            if (this.f87215h[this.f87211d + 1]) {
                this.f87208a.write(SSLClient.NEW_LINE);
                for (int i11 = 0; i11 < this.f87211d; i11++) {
                    this.f87208a.write("  ");
                }
            }
            this.f87208a.write("</");
            String str3 = this.f87212e[(this.f87211d * 3) + 1];
            if (!"".equals(str3)) {
                this.f87208a.write(str3);
                this.f87208a.write(58);
            }
            this.f87208a.write(str2);
            this.f87208a.write(62);
        }
        int[] iArr = this.f87213f;
        int i12 = this.f87211d;
        iArr[i12 + 1] = iArr[i12];
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(String str) throws IOException {
        a(false);
        this.f87208a.write(38);
        this.f87208a.write(str);
        this.f87208a.write(59);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() throws IOException {
        a(false);
        this.f87208a.flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public int getDepth() {
        return this.f87209b ? this.f87211d + 1 : this.f87211d;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public boolean getFeature(String str) {
        if ("http://xmlpull.org/v1/doc/features.html#indent-output".equals(str)) {
            return this.f87215h[this.f87211d];
        }
        return false;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getName() {
        if (getDepth() == 0) {
            return null;
        }
        return this.f87212e[(getDepth() * 3) - 1];
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getNamespace() {
        if (getDepth() == 0) {
            return null;
        }
        return this.f87212e[(getDepth() * 3) - 3];
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getPrefix(String str, boolean z11) {
        try {
            return b(str, false, z11);
        } catch (IOException e11) {
            throw new RuntimeException(e11.toString());
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public Object getProperty(String str) {
        throw new RuntimeException("Unsupported property");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void ignorableWhitespace(String str) throws IOException {
        text(str);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void processingInstruction(String str) throws IOException {
        a(false);
        this.f87208a.write("<?");
        this.f87208a.write(str);
        this.f87208a.write("?>");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setFeature(String str, boolean z11) {
        if (!"http://xmlpull.org/v1/doc/features.html#indent-output".equals(str)) {
            throw new RuntimeException("Unsupported Feature");
        }
        this.f87215h[this.f87211d] = z11;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(Writer writer) {
        this.f87208a = writer;
        int[] iArr = this.f87213f;
        iArr[0] = 2;
        iArr[1] = 2;
        String[] strArr = this.f87214g;
        strArr[0] = "";
        strArr[1] = "";
        strArr[2] = "xml";
        strArr[3] = "http://www.w3.org/XML/1998/namespace";
        this.f87209b = false;
        this.f87210c = 0;
        this.f87211d = 0;
        this.f87216i = false;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setPrefix(String str, String str2) throws IOException {
        a(false);
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str.equals(b(str2, true, false))) {
            return;
        }
        int[] iArr = this.f87213f;
        int i11 = this.f87211d + 1;
        int i12 = iArr[i11];
        iArr[i11] = i12 + 1;
        int i13 = i12 << 1;
        String[] strArr = this.f87214g;
        int i14 = i13 + 1;
        if (strArr.length < i14) {
            String[] strArr2 = new String[strArr.length + 16];
            System.arraycopy(strArr, 0, strArr2, 0, i13);
            this.f87214g = strArr2;
        }
        String[] strArr3 = this.f87214g;
        strArr3[i13] = str;
        strArr3[i14] = str2;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setProperty(String str, Object obj) {
        throw new RuntimeException("Unsupported Property:" + obj);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void startDocument(String str, Boolean bool) throws IOException {
        this.f87208a.write("<?xml version='1.0' ");
        if (str != null) {
            this.f87217j = str;
            if (str.toLowerCase().startsWith("utf")) {
                this.f87216i = true;
            }
        }
        if (this.f87217j != null) {
            this.f87208a.write("encoding='");
            this.f87208a.write(this.f87217j);
            this.f87208a.write("' ");
        }
        if (bool != null) {
            this.f87208a.write("standalone='");
            this.f87208a.write(bool.booleanValue() ? "yes" : "no");
            this.f87208a.write("' ");
        }
        this.f87208a.write("?>");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer startTag(String str, String str2) throws IOException {
        a(false);
        if (this.f87215h[this.f87211d]) {
            this.f87208a.write(SSLClient.NEW_LINE);
            for (int i11 = 0; i11 < this.f87211d; i11++) {
                this.f87208a.write("  ");
            }
        }
        int i12 = this.f87211d * 3;
        String[] strArr = this.f87212e;
        if (strArr.length < i12 + 3) {
            String[] strArr2 = new String[strArr.length + 12];
            System.arraycopy(strArr, 0, strArr2, 0, i12);
            this.f87212e = strArr2;
        }
        String strB = str == null ? "" : b(str, true, true);
        if ("".equals(str)) {
            for (int i13 = this.f87213f[this.f87211d]; i13 < this.f87213f[this.f87211d + 1]; i13++) {
                int i14 = i13 * 2;
                if ("".equals(this.f87214g[i14]) && !"".equals(this.f87214g[i14 + 1])) {
                    throw new IllegalStateException("Cannot set default namespace for elements in no namespace");
                }
            }
        }
        String[] strArr3 = this.f87212e;
        int i15 = i12 + 1;
        strArr3[i12] = str;
        strArr3[i15] = strB;
        strArr3[i15 + 1] = str2;
        this.f87208a.write(60);
        if (!"".equals(strB)) {
            this.f87208a.write(strB);
            this.f87208a.write(58);
        }
        this.f87208a.write(str2);
        this.f87209b = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(String str) throws IOException {
        a(false);
        this.f87215h[this.f87211d] = false;
        c(str, -1);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(char[] cArr, int i11, int i12) throws IOException {
        text(new String(cArr, i11, i12));
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(OutputStream outputStream, String str) throws IOException {
        if (outputStream != null) {
            setOutput(str == null ? new OutputStreamWriter(outputStream) : new OutputStreamWriter(outputStream, str));
            this.f87217j = str;
            if (str == null || !str.toLowerCase().startsWith("utf")) {
                return;
            }
            this.f87216i = true;
            return;
        }
        throw new IllegalArgumentException();
    }
}
