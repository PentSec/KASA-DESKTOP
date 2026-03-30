package ii0;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.h1;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class d0 extends org.bouncycastle.asn1.l {
    public static final org.bouncycastle.asn1.m A;
    public static final org.bouncycastle.asn1.m B;
    public static final org.bouncycastle.asn1.m H;
    public static final org.bouncycastle.asn1.m I;
    public static final org.bouncycastle.asn1.m L;
    public static final org.bouncycastle.asn1.m M;
    public static final org.bouncycastle.asn1.m M1;
    public static final org.bouncycastle.asn1.m P;
    public static final org.bouncycastle.asn1.m Q;
    public static final org.bouncycastle.asn1.m V1;
    public static final Hashtable V2;
    public static final org.bouncycastle.asn1.m W;
    public static final org.bouncycastle.asn1.m X;
    public static final org.bouncycastle.asn1.m Y;
    public static final org.bouncycastle.asn1.m Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78411b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78412b2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78413g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78414i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78415i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public static boolean f78416i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78417k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final Boolean f78418m4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78419o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78420p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78421p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78422p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final Hashtable f78423p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public static final Hashtable f78424p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78426r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78427s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78428v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78429v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public static final Hashtable f78430v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final Boolean f78431v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78432w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78433x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78434x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final Hashtable f78435x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78436y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78437y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final Hashtable f78438y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final org.bouncycastle.asn1.m f78439z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Vector f78440a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector f78441b = new Vector();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Vector f78442c = new Vector();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private org.bouncycastle.asn1.q f78443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f78444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f78445f;

    static {
        org.bouncycastle.asn1.m mVar = new org.bouncycastle.asn1.m("2.5.4.6");
        f78413g = mVar;
        org.bouncycastle.asn1.m mVar2 = new org.bouncycastle.asn1.m("2.5.4.10");
        f78414i = mVar2;
        org.bouncycastle.asn1.m mVar3 = new org.bouncycastle.asn1.m("2.5.4.11");
        f78417k = mVar3;
        org.bouncycastle.asn1.m mVar4 = new org.bouncycastle.asn1.m("2.5.4.12");
        f78419o = mVar4;
        org.bouncycastle.asn1.m mVar5 = new org.bouncycastle.asn1.m("2.5.4.3");
        f78420p = mVar5;
        org.bouncycastle.asn1.m mVar6 = new org.bouncycastle.asn1.m("2.5.4.5");
        f78425q = mVar6;
        org.bouncycastle.asn1.m mVar7 = new org.bouncycastle.asn1.m("2.5.4.9");
        f78426r = mVar7;
        f78427s = mVar6;
        org.bouncycastle.asn1.m mVar8 = new org.bouncycastle.asn1.m("2.5.4.7");
        f78428v = mVar8;
        org.bouncycastle.asn1.m mVar9 = new org.bouncycastle.asn1.m("2.5.4.8");
        f78432w = mVar9;
        org.bouncycastle.asn1.m mVar10 = new org.bouncycastle.asn1.m("2.5.4.4");
        f78433x = mVar10;
        org.bouncycastle.asn1.m mVar11 = new org.bouncycastle.asn1.m("2.5.4.42");
        f78436y = mVar11;
        org.bouncycastle.asn1.m mVar12 = new org.bouncycastle.asn1.m("2.5.4.43");
        f78439z = mVar12;
        org.bouncycastle.asn1.m mVar13 = new org.bouncycastle.asn1.m("2.5.4.44");
        A = mVar13;
        org.bouncycastle.asn1.m mVar14 = new org.bouncycastle.asn1.m("2.5.4.45");
        B = mVar14;
        org.bouncycastle.asn1.m mVar15 = new org.bouncycastle.asn1.m("2.5.4.15");
        H = mVar15;
        org.bouncycastle.asn1.m mVar16 = new org.bouncycastle.asn1.m("2.5.4.17");
        I = mVar16;
        org.bouncycastle.asn1.m mVar17 = new org.bouncycastle.asn1.m("2.5.4.46");
        L = mVar17;
        org.bouncycastle.asn1.m mVar18 = new org.bouncycastle.asn1.m("2.5.4.65");
        M = mVar18;
        org.bouncycastle.asn1.m mVar19 = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.9.1");
        P = mVar19;
        org.bouncycastle.asn1.m mVar20 = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.9.2");
        Q = mVar20;
        org.bouncycastle.asn1.m mVar21 = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.9.3");
        W = mVar21;
        org.bouncycastle.asn1.m mVar22 = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.9.4");
        X = mVar22;
        org.bouncycastle.asn1.m mVar23 = new org.bouncycastle.asn1.m("1.3.6.1.5.5.7.9.5");
        Y = mVar23;
        org.bouncycastle.asn1.m mVar24 = new org.bouncycastle.asn1.m("1.3.36.8.3.14");
        Z = mVar24;
        org.bouncycastle.asn1.m mVar25 = new org.bouncycastle.asn1.m("2.5.4.16");
        f78421p0 = mVar25;
        f78411b1 = new org.bouncycastle.asn1.m("2.5.4.54");
        org.bouncycastle.asn1.m mVar26 = e0.f78455g;
        f78415i1 = mVar26;
        org.bouncycastle.asn1.m mVar27 = e0.f78456h;
        f78422p1 = mVar27;
        org.bouncycastle.asn1.m mVar28 = ai0.g.D0;
        f78429v1 = mVar28;
        org.bouncycastle.asn1.m mVar29 = ai0.g.E0;
        f78434x1 = mVar29;
        org.bouncycastle.asn1.m mVar30 = ai0.g.K0;
        f78437y1 = mVar30;
        M1 = mVar28;
        org.bouncycastle.asn1.m mVar31 = new org.bouncycastle.asn1.m("0.9.2342.19200300.100.1.25");
        V1 = mVar31;
        org.bouncycastle.asn1.m mVar32 = new org.bouncycastle.asn1.m("0.9.2342.19200300.100.1.1");
        f78412b2 = mVar32;
        f78416i2 = false;
        Hashtable hashtable = new Hashtable();
        f78423p2 = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f78430v2 = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        f78435x2 = hashtable3;
        Hashtable hashtable4 = new Hashtable();
        f78438y2 = hashtable4;
        V2 = hashtable;
        f78424p3 = hashtable4;
        f78431v3 = new Boolean(true);
        f78418m4 = new Boolean(false);
        hashtable.put(mVar, "C");
        hashtable.put(mVar2, "O");
        hashtable.put(mVar4, ExifInterface.GPS_DIRECTION_TRUE);
        hashtable.put(mVar3, "OU");
        hashtable.put(mVar5, "CN");
        hashtable.put(mVar8, "L");
        hashtable.put(mVar9, "ST");
        hashtable.put(mVar6, "SERIALNUMBER");
        hashtable.put(mVar28, ExifInterface.LONGITUDE_EAST);
        hashtable.put(mVar31, "DC");
        hashtable.put(mVar32, "UID");
        hashtable.put(mVar7, "STREET");
        hashtable.put(mVar10, "SURNAME");
        hashtable.put(mVar11, "GIVENNAME");
        hashtable.put(mVar12, "INITIALS");
        hashtable.put(mVar13, "GENERATION");
        hashtable.put(mVar30, "unstructuredAddress");
        hashtable.put(mVar29, "unstructuredName");
        hashtable.put(mVar14, "UniqueIdentifier");
        hashtable.put(mVar17, "DN");
        hashtable.put(mVar18, "Pseudonym");
        hashtable.put(mVar25, "PostalAddress");
        hashtable.put(mVar24, "NameAtBirth");
        hashtable.put(mVar22, "CountryOfCitizenship");
        hashtable.put(mVar23, "CountryOfResidence");
        hashtable.put(mVar21, "Gender");
        hashtable.put(mVar20, "PlaceOfBirth");
        hashtable.put(mVar19, "DateOfBirth");
        hashtable.put(mVar16, "PostalCode");
        hashtable.put(mVar15, "BusinessCategory");
        hashtable.put(mVar26, "TelephoneNumber");
        hashtable.put(mVar27, "Name");
        hashtable2.put(mVar, "C");
        hashtable2.put(mVar2, "O");
        hashtable2.put(mVar3, "OU");
        hashtable2.put(mVar5, "CN");
        hashtable2.put(mVar8, "L");
        hashtable2.put(mVar9, "ST");
        hashtable2.put(mVar7, "STREET");
        hashtable2.put(mVar31, "DC");
        hashtable2.put(mVar32, "UID");
        hashtable3.put(mVar, "C");
        hashtable3.put(mVar2, "O");
        hashtable3.put(mVar3, "OU");
        hashtable3.put(mVar5, "CN");
        hashtable3.put(mVar8, "L");
        hashtable3.put(mVar9, "ST");
        hashtable3.put(mVar7, "STREET");
        hashtable4.put("c", mVar);
        hashtable4.put("o", mVar2);
        hashtable4.put("t", mVar4);
        hashtable4.put("ou", mVar3);
        hashtable4.put("cn", mVar5);
        hashtable4.put("l", mVar8);
        hashtable4.put("st", mVar9);
        hashtable4.put("sn", mVar6);
        hashtable4.put("serialnumber", mVar6);
        hashtable4.put("street", mVar7);
        hashtable4.put("emailaddress", mVar28);
        hashtable4.put("dc", mVar31);
        hashtable4.put("e", mVar28);
        hashtable4.put(AuthenticationConstants.FACET_UID, mVar32);
        hashtable4.put("surname", mVar10);
        hashtable4.put("givenname", mVar11);
        hashtable4.put("initials", mVar12);
        hashtable4.put("generation", mVar13);
        hashtable4.put("unstructuredaddress", mVar30);
        hashtable4.put("unstructuredname", mVar29);
        hashtable4.put("uniqueidentifier", mVar14);
        hashtable4.put("dn", mVar17);
        hashtable4.put("pseudonym", mVar18);
        hashtable4.put("postaladdress", mVar25);
        hashtable4.put("nameofbirth", mVar24);
        hashtable4.put("countryofcitizenship", mVar22);
        hashtable4.put("countryofresidence", mVar23);
        hashtable4.put("gender", mVar21);
        hashtable4.put("placeofbirth", mVar20);
        hashtable4.put("dateofbirth", mVar19);
        hashtable4.put("postalcode", mVar16);
        hashtable4.put("businesscategory", mVar15);
        hashtable4.put("telephonenumber", mVar26);
        hashtable4.put(AppMeasurementSdk.ConditionalUserProperty.NAME, mVar27);
    }

    protected d0() {
    }

    private void g(StringBuffer stringBuffer, Hashtable hashtable, org.bouncycastle.asn1.m mVar, String str) {
        String strR = (String) hashtable.get(mVar);
        if (strR == null) {
            strR = mVar.r();
        }
        stringBuffer.append(strR);
        stringBuffer.append('=');
        int length = stringBuffer.length();
        stringBuffer.append(str);
        int length2 = stringBuffer.length();
        if (str.length() >= 2 && str.charAt(0) == '\\' && str.charAt(1) == '#') {
            length += 2;
        }
        while (length < length2 && stringBuffer.charAt(length) == ' ') {
            stringBuffer.insert(length, SSLClient.ESCAPE);
            length += 2;
            length2++;
        }
        while (true) {
            length2--;
            if (length2 <= length || stringBuffer.charAt(length2) != ' ') {
                break;
            } else {
                stringBuffer.insert(length2, '\\');
            }
        }
        while (length <= length2) {
            char cCharAt = stringBuffer.charAt(length);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                switch (cCharAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        length++;
                        break;
                }
            }
            stringBuffer.insert(length, SSLClient.ESCAPE);
            length += 2;
            length2++;
        }
    }

    private String h(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i11 = 0; i11 != length; i11++) {
            cArr[i11] = (char) (bArr[i11] & 255);
        }
        return new String(cArr);
    }

    private String i(String str) {
        String strF = org.bouncycastle.util.i.f(str.trim());
        if (strF.length() <= 0 || strF.charAt(0) != '#') {
            return strF;
        }
        ASN1Encodable aSN1EncodableJ = j(strF);
        return aSN1EncodableJ instanceof org.bouncycastle.asn1.v ? org.bouncycastle.util.i.f(((org.bouncycastle.asn1.v) aSN1EncodableJ).getString().trim()) : strF;
    }

    private ASN1Primitive j(String str) {
        try {
            return ASN1Primitive.j(org.bouncycastle.util.encoders.d.a(str.substring(1)));
        } catch (IOException e11) {
            throw new IllegalStateException("unknown encoding in name: " + e11);
        }
    }

    private boolean k(String str, String str2) {
        String strI = i(str);
        String strI2 = i(str2);
        return strI.equals(strI2) || m(strI).equals(m(strI2));
    }

    public static d0 l(Object obj) {
        return (obj == null || (obj instanceof d0)) ? (d0) obj : obj instanceof gi0.c ? new d0(org.bouncycastle.asn1.q.n(((gi0.c) obj).c())) : new d0(org.bouncycastle.asn1.q.n(obj));
    }

    private String m(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char cCharAt = str.charAt(0);
            stringBuffer.append(cCharAt);
            int i11 = 1;
            while (i11 < str.length()) {
                char cCharAt2 = str.charAt(i11);
                if (cCharAt != ' ' || cCharAt2 != ' ') {
                    stringBuffer.append(cCharAt2);
                }
                i11++;
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        if (this.f78443d == null) {
            org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
            org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e();
            if (this.f78440a.size() != 0) {
                new org.bouncycastle.asn1.e().a((org.bouncycastle.asn1.m) this.f78440a.elementAt(0));
                throw null;
            }
            eVar.a(new b1(eVar2));
            this.f78443d = new z0(eVar);
        }
        return this.f78443d;
    }

    @Override // org.bouncycastle.asn1.l
    public boolean equals(Object obj) {
        int i11;
        int i12;
        int i13;
        boolean z11;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d0) && !(obj instanceof org.bouncycastle.asn1.q)) {
            return false;
        }
        if (c().equals(((ASN1Encodable) obj).c())) {
            return true;
        }
        try {
            d0 d0VarL = l(obj);
            int size = this.f78440a.size();
            if (size != d0VarL.f78440a.size()) {
                return false;
            }
            boolean[] zArr = new boolean[size];
            if (this.f78440a.elementAt(0).equals(d0VarL.f78440a.elementAt(0))) {
                i13 = 1;
                i12 = size;
                i11 = 0;
            } else {
                i11 = size - 1;
                i12 = -1;
                i13 = -1;
            }
            while (i11 != i12) {
                org.bouncycastle.asn1.m mVar = (org.bouncycastle.asn1.m) this.f78440a.elementAt(i11);
                String str = (String) this.f78441b.elementAt(i11);
                int i14 = 0;
                while (true) {
                    if (i14 >= size) {
                        z11 = false;
                        break;
                    }
                    if (!zArr[i14] && mVar.equals((org.bouncycastle.asn1.m) d0VarL.f78440a.elementAt(i14)) && k(str, (String) d0VarL.f78441b.elementAt(i14))) {
                        zArr[i14] = true;
                        z11 = true;
                        break;
                    }
                    i14++;
                }
                if (!z11) {
                    return false;
                }
                i11 += i13;
            }
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // org.bouncycastle.asn1.l
    public int hashCode() {
        if (this.f78444e) {
            return this.f78445f;
        }
        this.f78444e = true;
        for (int i11 = 0; i11 != this.f78440a.size(); i11++) {
            String strM = m(i((String) this.f78441b.elementAt(i11)));
            int iHashCode = this.f78445f ^ this.f78440a.elementAt(i11).hashCode();
            this.f78445f = iHashCode;
            this.f78445f = strM.hashCode() ^ iHashCode;
        }
        return this.f78445f;
    }

    public String n(boolean z11, Hashtable hashtable) {
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        StringBuffer stringBuffer2 = null;
        for (int i11 = 0; i11 < this.f78440a.size(); i11++) {
            if (((Boolean) this.f78442c.elementAt(i11)).booleanValue()) {
                stringBuffer2.append('+');
                g(stringBuffer2, hashtable, (org.bouncycastle.asn1.m) this.f78440a.elementAt(i11), (String) this.f78441b.elementAt(i11));
            } else {
                stringBuffer2 = new StringBuffer();
                g(stringBuffer2, hashtable, (org.bouncycastle.asn1.m) this.f78440a.elementAt(i11), (String) this.f78441b.elementAt(i11));
                vector.addElement(stringBuffer2);
            }
        }
        boolean z12 = true;
        if (z11) {
            for (int size = vector.size() - 1; size >= 0; size--) {
                if (z12) {
                    z12 = false;
                } else {
                    stringBuffer.append(StringUtil.COMMA);
                }
                stringBuffer.append(vector.elementAt(size).toString());
            }
        } else {
            for (int i12 = 0; i12 < vector.size(); i12++) {
                if (z12) {
                    z12 = false;
                } else {
                    stringBuffer.append(StringUtil.COMMA);
                }
                stringBuffer.append(vector.elementAt(i12).toString());
            }
        }
        return stringBuffer.toString();
    }

    public String toString() {
        return n(f78416i2, f78423p2);
    }

    public d0(org.bouncycastle.asn1.q qVar) {
        Vector vector;
        this.f78443d = qVar;
        Enumeration enumerationR = qVar.r();
        while (enumerationR.hasMoreElements()) {
            org.bouncycastle.asn1.s sVarO = org.bouncycastle.asn1.s.o(((ASN1Encodable) enumerationR.nextElement()).c());
            int i11 = 0;
            while (i11 < sVarO.size()) {
                org.bouncycastle.asn1.q qVarN = org.bouncycastle.asn1.q.n(sVarO.r(i11).c());
                if (qVarN.size() != 2) {
                    throw new IllegalArgumentException("badly sized pair");
                }
                this.f78440a.addElement(org.bouncycastle.asn1.m.s(qVarN.q(0)));
                ASN1Encodable aSN1EncodableQ = qVarN.q(1);
                if (!(aSN1EncodableQ instanceof org.bouncycastle.asn1.v) || (aSN1EncodableQ instanceof h1)) {
                    try {
                        this.f78441b.addElement("#" + h(org.bouncycastle.util.encoders.d.b(aSN1EncodableQ.c().f("DER"))));
                    } catch (IOException unused) {
                        throw new IllegalArgumentException("cannot encode value");
                    }
                } else {
                    String string = ((org.bouncycastle.asn1.v) aSN1EncodableQ).getString();
                    if (string.length() <= 0 || string.charAt(0) != '#') {
                        vector = this.f78441b;
                    } else {
                        vector = this.f78441b;
                        string = SSLClient.ESCAPE + string;
                    }
                    vector.addElement(string);
                }
                this.f78442c.addElement(i11 != 0 ? f78431v3 : f78418m4);
                i11++;
            }
        }
    }
}
