package org.bouncycastle.asn1;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.text.ParseException;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class h extends ASN1Primitive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected byte[] f84913a;

    public h(String str) {
        this.f84913a = org.bouncycastle.util.i.e(str);
        try {
            p();
        } catch (ParseException e11) {
            throw new IllegalArgumentException("invalid date string: " + e11.getMessage());
        }
    }

    private String n() {
        String str;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (rawOffset < 0) {
            rawOffset = -rawOffset;
            str = "-";
        } else {
            str = "+";
        }
        int i11 = rawOffset / 3600000;
        int i12 = (rawOffset - (((i11 * 60) * 60) * 1000)) / 60000;
        try {
            if (timeZone.useDaylightTime() && timeZone.inDaylightTime(p())) {
                i11 += str.equals("+") ? 1 : -1;
            }
        } catch (ParseException unused) {
        }
        return "GMT" + str + o(i11) + SSLClient.COLON + o(i12);
    }

    private String o(int i11) {
        if (i11 >= 10) {
            return Integer.toString(i11);
        }
        return "0" + i11;
    }

    public static h q(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (h) ASN1Primitive.j((byte[]) obj);
        } catch (Exception e11) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e11.toString());
        }
    }

    private boolean v(int i11) {
        byte b11;
        byte[] bArr = this.f84913a;
        return bArr.length > i11 && (b11 = bArr[i11]) >= 48 && b11 <= 57;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof h) {
            return org.bouncycastle.util.a.c(this.f84913a, ((h) aSN1Primitive).f84913a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.g(24, this.f84913a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.w(this.f84913a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        int length = this.f84913a.length;
        return z1.a(length) + 1 + length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive l() {
        return new q0(this.f84913a);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Date p() throws java.text.ParseException {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.h.p():java.util.Date");
    }

    public String r() {
        String strB = org.bouncycastle.util.i.b(this.f84913a);
        if (strB.charAt(strB.length() - 1) == 'Z') {
            return strB.substring(0, strB.length() - 1) + "GMT+00:00";
        }
        int length = strB.length() - 5;
        char cCharAt = strB.charAt(length);
        if (cCharAt == '-' || cCharAt == '+') {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strB.substring(0, length));
            sb2.append("GMT");
            int i11 = length + 3;
            sb2.append(strB.substring(length, i11));
            sb2.append(SSLClient.COLON);
            sb2.append(strB.substring(i11));
            return sb2.toString();
        }
        int length2 = strB.length() - 3;
        char cCharAt2 = strB.charAt(length2);
        if (cCharAt2 != '-' && cCharAt2 != '+') {
            return strB + n();
        }
        return strB.substring(0, length2) + "GMT" + strB.substring(length2) + ":00";
    }

    protected boolean s() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f84913a;
            if (i11 == bArr.length) {
                return false;
            }
            if (bArr[i11] == 46 && i11 == 14) {
                return true;
            }
            i11++;
        }
    }

    protected boolean t() {
        return v(10) && v(11);
    }

    protected boolean u() {
        return v(12) && v(13);
    }

    h(byte[] bArr) {
        this.f84913a = bArr;
    }
}
