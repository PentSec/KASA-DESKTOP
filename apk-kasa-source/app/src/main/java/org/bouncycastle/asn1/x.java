package org.bouncycastle.asn1;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class x extends ASN1Primitive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f84974a;

    public x(String str) {
        this.f84974a = org.bouncycastle.util.i.e(str);
        try {
            p();
        } catch (ParseException e11) {
            throw new IllegalArgumentException("invalid date string: " + e11.getMessage());
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof x) {
            return org.bouncycastle.util.a.c(this.f84974a, ((x) aSN1Primitive).f84974a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.c(23);
        int length = this.f84974a.length;
        pVar.i(length);
        for (int i11 = 0; i11 != length; i11++) {
            pVar.c(this.f84974a[i11]);
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.w(this.f84974a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        int length = this.f84974a.length;
        return z1.a(length) + 1 + length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public Date n() throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return r1.a(simpleDateFormat.parse(o()));
    }

    public String o() {
        StringBuilder sb2;
        String str;
        String strQ = q();
        if (strQ.charAt(0) < '5') {
            sb2 = new StringBuilder();
            str = "20";
        } else {
            sb2 = new StringBuilder();
            str = "19";
        }
        sb2.append(str);
        sb2.append(strQ);
        return sb2.toString();
    }

    public Date p() throws ParseException {
        return r1.a(new SimpleDateFormat("yyMMddHHmmssz").parse(q()));
    }

    public String q() {
        StringBuilder sb2;
        String strSubstring;
        String strB = org.bouncycastle.util.i.b(this.f84974a);
        if (strB.indexOf(45) >= 0 || strB.indexOf(43) >= 0) {
            int iIndexOf = strB.indexOf(45);
            if (iIndexOf < 0) {
                iIndexOf = strB.indexOf(43);
            }
            if (iIndexOf == strB.length() - 3) {
                strB = strB + "00";
            }
            if (iIndexOf == 10) {
                sb2 = new StringBuilder();
                sb2.append(strB.substring(0, 10));
                sb2.append("00GMT");
                sb2.append(strB.substring(10, 13));
                sb2.append(SSLClient.COLON);
                strSubstring = strB.substring(13, 15);
            } else {
                sb2 = new StringBuilder();
                sb2.append(strB.substring(0, 12));
                sb2.append("GMT");
                sb2.append(strB.substring(12, 15));
                sb2.append(SSLClient.COLON);
                strSubstring = strB.substring(15, 17);
            }
        } else if (strB.length() == 11) {
            sb2 = new StringBuilder();
            sb2.append(strB.substring(0, 10));
            strSubstring = "00GMT+00:00";
        } else {
            sb2 = new StringBuilder();
            sb2.append(strB.substring(0, 12));
            strSubstring = "GMT+00:00";
        }
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public String toString() {
        return org.bouncycastle.util.i.b(this.f84974a);
    }

    x(byte[] bArr) {
        this.f84974a = bArr;
    }
}
