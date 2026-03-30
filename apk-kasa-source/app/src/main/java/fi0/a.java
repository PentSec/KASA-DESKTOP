package fi0;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.c;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.d1;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.g1;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j1;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.y0;
import org.bouncycastle.asn1.z0;
import org.bouncycastle.util.encoders.d;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    static void a(String str, boolean z11, ASN1Primitive aSN1Primitive, StringBuffer stringBuffer) {
        StringBuilder sb2;
        BigInteger bigIntegerP;
        String str2;
        String strF;
        String strR;
        StringBuilder sb3;
        int length;
        String strD = i.d();
        if (!(aSN1Primitive instanceof q)) {
            if (aSN1Primitive instanceof w) {
                String str3 = str + "    ";
                stringBuffer.append(str);
                stringBuffer.append(aSN1Primitive instanceof h0 ? "BER Tagged [" : "Tagged [");
                w wVar = (w) aSN1Primitive;
                stringBuffer.append(Integer.toString(wVar.q()));
                stringBuffer.append(']');
                if (!wVar.r()) {
                    stringBuffer.append(" IMPLICIT ");
                }
                stringBuffer.append(strD);
                if (!wVar.isEmpty()) {
                    a(str3, z11, wVar.p(), stringBuffer);
                    return;
                } else {
                    stringBuffer.append(str3);
                    stringBuffer.append("EMPTY");
                }
            } else if (aSN1Primitive instanceof s) {
                Enumeration enumerationS = ((s) aSN1Primitive).s();
                String str4 = str + "    ";
                stringBuffer.append(str);
                stringBuffer.append(aSN1Primitive instanceof f0 ? "BER Set" : aSN1Primitive instanceof b1 ? "DER Set" : "Set");
                while (true) {
                    stringBuffer.append(strD);
                    while (enumerationS.hasMoreElements()) {
                        Object objNextElement = enumerationS.nextElement();
                        if (objNextElement == null) {
                            break;
                        } else {
                            a(str4, z11, objNextElement instanceof ASN1Primitive ? (ASN1Primitive) objNextElement : ((ASN1Encodable) objNextElement).c(), stringBuffer);
                        }
                    }
                    return;
                    stringBuffer.append(str4);
                    stringBuffer.append("NULL");
                }
            } else {
                if (!(aSN1Primitive instanceof n)) {
                    if (aSN1Primitive instanceof m) {
                        sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append("ObjectIdentifier(");
                        sb2.append(((m) aSN1Primitive).r());
                    } else if (aSN1Primitive instanceof c) {
                        sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append("Boolean(");
                        sb2.append(((c) aSN1Primitive).r());
                    } else {
                        if (!(aSN1Primitive instanceof j)) {
                            if (aSN1Primitive instanceof l0) {
                                l0 l0Var = (l0) aSN1Primitive;
                                stringBuffer.append(str + "DER Bit String[" + l0Var.p().length + ", " + l0Var.r() + "] ");
                                if (z11) {
                                    strF = e(str, l0Var.p());
                                }
                            } else {
                                if (aSN1Primitive instanceof s0) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("IA5String(");
                                    strR = ((s0) aSN1Primitive).getString();
                                } else if (aSN1Primitive instanceof g1) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("UTF8String(");
                                    strR = ((g1) aSN1Primitive).getString();
                                } else if (aSN1Primitive instanceof y0) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("PrintableString(");
                                    strR = ((y0) aSN1Primitive).getString();
                                } else if (aSN1Primitive instanceof j1) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("VisibleString(");
                                    strR = ((j1) aSN1Primitive).getString();
                                } else if (aSN1Primitive instanceof k0) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("BMPString(");
                                    strR = ((k0) aSN1Primitive).getString();
                                } else if (aSN1Primitive instanceof d1) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("T61String(");
                                    strR = ((d1) aSN1Primitive).getString();
                                } else if (aSN1Primitive instanceof r0) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("GraphicString(");
                                    strR = ((r0) aSN1Primitive).getString();
                                } else if (aSN1Primitive instanceof i1) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("VideotexString(");
                                    strR = ((i1) aSN1Primitive).getString();
                                } else if (aSN1Primitive instanceof x) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("UTCTime(");
                                    strR = ((x) aSN1Primitive).q();
                                } else if (aSN1Primitive instanceof h) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str);
                                    sb2.append("GeneralizedTime(");
                                    strR = ((h) aSN1Primitive).r();
                                } else {
                                    if (aSN1Primitive instanceof y) {
                                        str2 = "BER";
                                    } else if (aSN1Primitive instanceof k1) {
                                        str2 = "";
                                    } else if (aSN1Primitive instanceof f) {
                                        sb2 = new StringBuilder();
                                        sb2.append(str);
                                        sb2.append("DER Enumerated(");
                                        bigIntegerP = ((f) aSN1Primitive).p();
                                    } else {
                                        if (aSN1Primitive instanceof g) {
                                            g gVar = (g) aSN1Primitive;
                                            stringBuffer.append(str + "External " + strD);
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(str);
                                            sb4.append("    ");
                                            String string = sb4.toString();
                                            if (gVar.o() != null) {
                                                stringBuffer.append(string + "Direct Reference: " + gVar.o().r() + strD);
                                            }
                                            if (gVar.r() != null) {
                                                stringBuffer.append(string + "Indirect Reference: " + gVar.r().toString() + strD);
                                            }
                                            if (gVar.n() != null) {
                                                a(string, z11, gVar.n(), stringBuffer);
                                            }
                                            stringBuffer.append(string + "Encoding: " + gVar.p() + strD);
                                            a(string, z11, gVar.q(), stringBuffer);
                                            return;
                                        }
                                        sb2 = new StringBuilder();
                                        sb2.append(str);
                                        sb2.append(aSN1Primitive.toString());
                                        sb2.append(strD);
                                        strF = sb2.toString();
                                    }
                                    strF = f(str2, str, z11, aSN1Primitive, strD);
                                }
                                sb2.append(strR);
                                sb2.append(") ");
                                sb2.append(strD);
                                strF = sb2.toString();
                            }
                            stringBuffer.append(strF);
                            return;
                        }
                        sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append("Integer(");
                        bigIntegerP = ((j) aSN1Primitive).q();
                        sb2.append(bigIntegerP);
                    }
                    sb2.append(")");
                    sb2.append(strD);
                    strF = sb2.toString();
                    stringBuffer.append(strF);
                    return;
                }
                n nVar = (n) aSN1Primitive;
                if (aSN1Primitive instanceof b0) {
                    sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append("BER Constructed Octet String[");
                    length = nVar.p().length;
                } else {
                    sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append("DER Octet String[");
                    length = nVar.p().length;
                }
                sb3.append(length);
                sb3.append("] ");
                stringBuffer.append(sb3.toString());
                if (z11) {
                    strF = e(str, nVar.p());
                    stringBuffer.append(strF);
                    return;
                }
            }
            stringBuffer.append(strD);
            return;
        }
        Enumeration enumerationR = ((q) aSN1Primitive).r();
        String str5 = str + "    ";
        stringBuffer.append(str);
        stringBuffer.append(aSN1Primitive instanceof d0 ? "BER Sequence" : aSN1Primitive instanceof z0 ? "DER Sequence" : "Sequence");
        while (true) {
            stringBuffer.append(strD);
            while (enumerationR.hasMoreElements()) {
                Object objNextElement2 = enumerationR.nextElement();
                if (objNextElement2 == null || objNextElement2.equals(t0.f84956a)) {
                    break;
                } else {
                    a(str5, z11, objNextElement2 instanceof ASN1Primitive ? (ASN1Primitive) objNextElement2 : ((ASN1Encodable) objNextElement2).c(), stringBuffer);
                }
            }
            return;
            stringBuffer.append(str5);
            stringBuffer.append("NULL");
        }
    }

    private static String b(byte[] bArr, int i11, int i12) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i13 = i11; i13 != i11 + i12; i13++) {
            byte b11 = bArr[i13];
            if (b11 >= 32 && b11 <= 126) {
                stringBuffer.append((char) b11);
            }
        }
        return stringBuffer.toString();
    }

    public static String c(Object obj) {
        return d(obj, false);
    }

    public static String d(Object obj, boolean z11) {
        ASN1Primitive aSN1PrimitiveC;
        StringBuffer stringBuffer = new StringBuffer();
        if (obj instanceof ASN1Primitive) {
            aSN1PrimitiveC = (ASN1Primitive) obj;
        } else {
            if (!(obj instanceof ASN1Encodable)) {
                return "unknown object type " + obj.toString();
            }
            aSN1PrimitiveC = ((ASN1Encodable) obj).c();
        }
        a("", z11, aSN1PrimitiveC, stringBuffer);
        return stringBuffer.toString();
    }

    private static String e(String str, byte[] bArr) {
        String strB;
        String strD = i.d();
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = str + "    ";
        stringBuffer.append(strD);
        for (int i11 = 0; i11 < bArr.length; i11 += 32) {
            int length = bArr.length - i11;
            stringBuffer.append(str2);
            if (length > 32) {
                stringBuffer.append(i.b(d.c(bArr, i11, 32)));
                stringBuffer.append("    ");
                strB = b(bArr, i11, 32);
            } else {
                stringBuffer.append(i.b(d.c(bArr, i11, bArr.length - i11)));
                for (int length2 = bArr.length - i11; length2 != 32; length2++) {
                    stringBuffer.append("  ");
                }
                stringBuffer.append("    ");
                strB = b(bArr, i11, bArr.length - i11);
            }
            stringBuffer.append(strB);
            stringBuffer.append(strD);
        }
        return stringBuffer.toString();
    }

    private static String f(String str, String str2, boolean z11, ASN1Primitive aSN1Primitive, String str3) {
        org.bouncycastle.asn1.a aVarP = org.bouncycastle.asn1.a.p(aSN1Primitive);
        StringBuffer stringBuffer = new StringBuffer();
        if (!aVarP.k()) {
            return str2 + str + " ApplicationSpecific[" + aVarP.n() + "] (" + i.b(d.b(aVarP.o())) + ")" + str3;
        }
        try {
            q qVarN = q.n(aVarP.q(16));
            stringBuffer.append(str2 + str + " ApplicationSpecific[" + aVarP.n() + "]" + str3);
            Enumeration enumerationR = qVarN.r();
            while (enumerationR.hasMoreElements()) {
                a(str2 + "    ", z11, (ASN1Primitive) enumerationR.nextElement(), stringBuffer);
            }
        } catch (IOException e11) {
            stringBuffer.append(e11);
        }
        return stringBuffer.toString();
    }
}
