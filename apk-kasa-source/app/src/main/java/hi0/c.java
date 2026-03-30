package hi0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.h1;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.v;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    public static void a(StringBuffer stringBuffer, gi0.b bVar, Hashtable hashtable) {
        if (!bVar.j()) {
            if (bVar.g() != null) {
                b(stringBuffer, bVar.g(), hashtable);
                return;
            }
            return;
        }
        gi0.a[] aVarArrI = bVar.i();
        boolean z11 = true;
        for (int i11 = 0; i11 != aVarArrI.length; i11++) {
            if (z11) {
                z11 = false;
            } else {
                stringBuffer.append('+');
            }
            b(stringBuffer, aVarArrI[i11], hashtable);
        }
    }

    public static void b(StringBuffer stringBuffer, gi0.a aVar, Hashtable hashtable) {
        String strR = (String) hashtable.get(aVar.h());
        if (strR == null) {
            strR = aVar.h().r();
        }
        stringBuffer.append(strR);
        stringBuffer.append('=');
        stringBuffer.append(q(aVar.i()));
    }

    private static boolean c(gi0.a aVar, gi0.a aVar2) {
        if (aVar == aVar2) {
            return true;
        }
        return aVar != null && aVar2 != null && aVar.h().equals(aVar2.h()) && e(q(aVar.i())).equals(e(q(aVar2.i())));
    }

    private static String d(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i11 = 0; i11 != length; i11++) {
            cArr[i11] = (char) (bArr[i11] & 255);
        }
        return new String(cArr);
    }

    public static String e(String str) {
        String strF = i.f(str);
        int i11 = 0;
        if (strF.length() > 0 && strF.charAt(0) == '#') {
            ASN1Encodable aSN1EncodableH = h(strF);
            if (aSN1EncodableH instanceof v) {
                strF = i.f(((v) aSN1EncodableH).getString());
            }
        }
        if (strF.length() > 1) {
            while (true) {
                int i12 = i11 + 1;
                if (i12 >= strF.length() || strF.charAt(i11) != '\\' || strF.charAt(i12) != ' ') {
                    break;
                }
                i11 += 2;
            }
            int length = strF.length() - 1;
            while (true) {
                int i13 = length - 1;
                if (i13 <= 0 || strF.charAt(i13) != '\\' || strF.charAt(length) != ' ') {
                    break;
                }
                length -= 2;
            }
            if (i11 > 0 || length < strF.length() - 1) {
                strF = strF.substring(i11, length + 1);
            }
        }
        return l(strF);
    }

    private static int f(char c11) {
        if ('0' > c11 || c11 > '9') {
            return (('a' > c11 || c11 > 'f') ? c11 - 'A' : c11 - 'a') + 10;
        }
        return c11 - '0';
    }

    public static m g(String str, Hashtable hashtable) {
        if (i.j(str).startsWith("OID.")) {
            return new m(str.substring(4));
        }
        if (str.charAt(0) >= '0' && str.charAt(0) <= '9') {
            return new m(str);
        }
        m mVar = (m) hashtable.get(i.f(str));
        if (mVar != null) {
            return mVar;
        }
        throw new IllegalArgumentException("Unknown object id - " + str + " - passed to distinguished name");
    }

    private static ASN1Primitive h(String str) {
        try {
            return ASN1Primitive.j(org.bouncycastle.util.encoders.d.a(str.substring(1)));
        } catch (IOException e11) {
            throw new IllegalStateException("unknown encoding in name: " + e11);
        }
    }

    private static boolean i(char c11) {
        return ('0' <= c11 && c11 <= '9') || ('a' <= c11 && c11 <= 'f') || ('A' <= c11 && c11 <= 'F');
    }

    public static boolean j(gi0.b bVar, gi0.b bVar2) {
        if (!bVar.j()) {
            if (bVar2.j()) {
                return false;
            }
            return c(bVar.g(), bVar2.g());
        }
        if (!bVar2.j()) {
            return false;
        }
        gi0.a[] aVarArrI = bVar.i();
        gi0.a[] aVarArrI2 = bVar2.i();
        if (aVarArrI.length != aVarArrI2.length) {
            return false;
        }
        for (int i11 = 0; i11 != aVarArrI.length; i11++) {
            if (!c(aVarArrI[i11], aVarArrI2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static gi0.b[] k(String str, gi0.e eVar) {
        e eVar2 = new e(str);
        gi0.d dVar = new gi0.d(eVar);
        while (eVar2.a()) {
            String strB = eVar2.b();
            if (strB.indexOf(43) > 0) {
                e eVar3 = new e(strB, '+');
                e eVar4 = new e(eVar3.b(), '=');
                String strB2 = eVar4.b();
                if (!eVar4.a()) {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
                String strB3 = eVar4.b();
                m mVarE = eVar.e(strB2.trim());
                if (eVar3.a()) {
                    Vector vector = new Vector();
                    Vector vector2 = new Vector();
                    while (true) {
                        vector.addElement(mVarE);
                        vector2.addElement(o(strB3));
                        if (!eVar3.a()) {
                            dVar.b(m(vector), n(vector2));
                            break;
                        }
                        e eVar5 = new e(eVar3.b(), '=');
                        String strB4 = eVar5.b();
                        if (!eVar5.a()) {
                            throw new IllegalArgumentException("badly formatted directory string");
                        }
                        strB3 = eVar5.b();
                        mVarE = eVar.e(strB4.trim());
                    }
                } else {
                    dVar.d(mVarE, o(strB3));
                }
            } else {
                e eVar6 = new e(strB, '=');
                String strB5 = eVar6.b();
                if (!eVar6.a()) {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
                dVar.d(eVar.e(strB5.trim()), o(eVar6.b()));
            }
        }
        return dVar.f().k();
    }

    public static String l(String str) {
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

    private static m[] m(Vector vector) {
        int size = vector.size();
        m[] mVarArr = new m[size];
        for (int i11 = 0; i11 != size; i11++) {
            mVarArr[i11] = (m) vector.elementAt(i11);
        }
        return mVarArr;
    }

    private static String[] n(Vector vector) {
        int size = vector.size();
        String[] strArr = new String[size];
        for (int i11 = 0; i11 != size; i11++) {
            strArr[i11] = (String) vector.elementAt(i11);
        }
        return strArr;
    }

    private static String o(String str) {
        int i11;
        if (str.length() == 0 || (str.indexOf(92) < 0 && str.indexOf(34) < 0)) {
            return str.trim();
        }
        char[] charArray = str.toCharArray();
        StringBuffer stringBuffer = new StringBuffer(str.length());
        if (charArray[0] == '\\' && charArray[1] == '#') {
            stringBuffer.append("\\#");
            i11 = 2;
        } else {
            i11 = 0;
        }
        boolean z11 = false;
        int length = 0;
        boolean z12 = false;
        boolean z13 = false;
        char c11 = 0;
        while (i11 != charArray.length) {
            char c12 = charArray[i11];
            if (c12 != ' ') {
                z13 = true;
            }
            if (c12 == '\"') {
                if (!z11) {
                    z12 = !z12;
                }
                z11 = false;
                i11++;
            } else {
                if (c12 == '\\' && !z11 && !z12) {
                    length = stringBuffer.length();
                    z11 = true;
                } else if (c12 != ' ' || z11 || z13) {
                    if (z11 && i(c12)) {
                        if (c11 != 0) {
                            stringBuffer.append((char) ((f(c11) * 16) + f(c12)));
                            z11 = false;
                            c11 = 0;
                        } else {
                            c11 = c12;
                        }
                    }
                }
                i11++;
            }
            stringBuffer.append(c12);
            z11 = false;
            i11++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.charAt(stringBuffer.length() - 1) == ' ' && length != stringBuffer.length() - 1) {
                stringBuffer.setLength(stringBuffer.length() - 1);
            }
        }
        return stringBuffer.toString();
    }

    public static ASN1Encodable p(String str, int i11) throws IOException {
        int length = (str.length() - i11) / 2;
        byte[] bArr = new byte[length];
        for (int i12 = 0; i12 != length; i12++) {
            int i13 = (i12 * 2) + i11;
            char cCharAt = str.charAt(i13);
            char cCharAt2 = str.charAt(i13 + 1);
            bArr[i12] = (byte) (f(cCharAt2) | (f(cCharAt) << 4));
        }
        return ASN1Primitive.j(bArr);
    }

    public static String q(ASN1Encodable aSN1Encodable) {
        StringBuffer stringBuffer = new StringBuffer();
        if (!(aSN1Encodable instanceof v) || (aSN1Encodable instanceof h1)) {
            try {
                stringBuffer.append("#" + d(org.bouncycastle.util.encoders.d.b(aSN1Encodable.c().f("DER"))));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String string = ((v) aSN1Encodable).getString();
            if (string.length() > 0 && string.charAt(0) == '#') {
                string = SSLClient.ESCAPE + string;
            }
            stringBuffer.append(string);
        }
        int length = stringBuffer.length();
        int i11 = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 2 : 0;
        while (i11 != length) {
            if (stringBuffer.charAt(i11) == ',' || stringBuffer.charAt(i11) == '\"' || stringBuffer.charAt(i11) == '\\' || stringBuffer.charAt(i11) == '+' || stringBuffer.charAt(i11) == '=' || stringBuffer.charAt(i11) == '<' || stringBuffer.charAt(i11) == '>' || stringBuffer.charAt(i11) == ';') {
                stringBuffer.insert(i11, SSLClient.ESCAPE);
                i11++;
                length++;
            }
            i11++;
        }
        if (stringBuffer.length() > 0) {
            for (int i12 = 0; stringBuffer.length() > i12 && stringBuffer.charAt(i12) == ' '; i12 += 2) {
                stringBuffer.insert(i12, SSLClient.ESCAPE);
            }
        }
        for (int length2 = stringBuffer.length() - 1; length2 >= 0 && stringBuffer.charAt(length2) == ' '; length2--) {
            stringBuffer.insert(length2, '\\');
        }
        return stringBuffer.toString();
    }
}
