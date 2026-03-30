package ii0;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.f1;
import org.bouncycastle.asn1.q0;

/* JADX INFO: loaded from: classes8.dex */
public class z extends org.bouncycastle.asn1.l implements org.bouncycastle.asn1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ASN1Primitive f78570a;

    public z(Date date) {
        SimpleTimeZone simpleTimeZone = new SimpleTimeZone(0, "Z");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        simpleDateFormat.setTimeZone(simpleTimeZone);
        String str = simpleDateFormat.format(date) + "Z";
        int i11 = Integer.parseInt(str.substring(0, 4));
        this.f78570a = (i11 < 1950 || i11 > 2049) ? new q0(str) : new f1(str.substring(2));
    }

    public static z h(Object obj) {
        if (obj == null || (obj instanceof z)) {
            return (z) obj;
        }
        if (obj instanceof org.bouncycastle.asn1.x) {
            return new z((org.bouncycastle.asn1.x) obj);
        }
        if (obj instanceof org.bouncycastle.asn1.h) {
            return new z((org.bouncycastle.asn1.h) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f78570a;
    }

    public Date g() {
        try {
            ASN1Primitive aSN1Primitive = this.f78570a;
            return aSN1Primitive instanceof org.bouncycastle.asn1.x ? ((org.bouncycastle.asn1.x) aSN1Primitive).n() : ((org.bouncycastle.asn1.h) aSN1Primitive).p();
        } catch (ParseException e11) {
            throw new IllegalStateException("invalid date string: " + e11.getMessage());
        }
    }

    public String i() {
        ASN1Primitive aSN1Primitive = this.f78570a;
        return aSN1Primitive instanceof org.bouncycastle.asn1.x ? ((org.bouncycastle.asn1.x) aSN1Primitive).o() : ((org.bouncycastle.asn1.h) aSN1Primitive).r();
    }

    public String toString() {
        return i();
    }

    public z(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof org.bouncycastle.asn1.x) && !(aSN1Primitive instanceof org.bouncycastle.asn1.h)) {
            throw new IllegalArgumentException("unknown object passed to Time");
        }
        this.f78570a = aSN1Primitive;
    }
}
