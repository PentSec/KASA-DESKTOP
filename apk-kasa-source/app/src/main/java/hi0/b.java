package hi0;

import ai0.g;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import ii0.e0;
import io.netty.util.internal.StringUtil;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.y0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends a {
    public static final m A;
    public static final m B;
    public static final m C;
    public static final m D;
    public static final m E;
    public static final m F;
    public static final m G;
    public static final m H;
    public static final m I;
    public static final m J;
    public static final m K;
    public static final m L;
    private static final Hashtable M;
    private static final Hashtable N;
    public static final gi0.e O;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f77293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f77294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f77295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f77296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f77297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f77298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m f77299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m f77300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m f77301k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final m f77302l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final m f77303m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final m f77304n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final m f77305o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final m f77306p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final m f77307q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final m f77308r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final m f77309s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final m f77310t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m f77311u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final m f77312v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final m f77313w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final m f77314x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final m f77315y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final m f77316z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Hashtable f77318b = a.h(M);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Hashtable f77317a = a.h(N);

    static {
        m mVarU = new m("2.5.4.6").u();
        f77293c = mVarU;
        m mVarU2 = new m("2.5.4.10").u();
        f77294d = mVarU2;
        m mVarU3 = new m("2.5.4.11").u();
        f77295e = mVarU3;
        m mVarU4 = new m("2.5.4.12").u();
        f77296f = mVarU4;
        m mVarU5 = new m("2.5.4.3").u();
        f77297g = mVarU5;
        m mVarU6 = new m("2.5.4.5").u();
        f77298h = mVarU6;
        m mVarU7 = new m("2.5.4.9").u();
        f77299i = mVarU7;
        f77300j = mVarU6;
        m mVarU8 = new m("2.5.4.7").u();
        f77301k = mVarU8;
        m mVarU9 = new m("2.5.4.8").u();
        f77302l = mVarU9;
        m mVarU10 = new m("2.5.4.4").u();
        f77303m = mVarU10;
        m mVarU11 = new m("2.5.4.42").u();
        f77304n = mVarU11;
        m mVarU12 = new m("2.5.4.43").u();
        f77305o = mVarU12;
        m mVarU13 = new m("2.5.4.44").u();
        f77306p = mVarU13;
        m mVarU14 = new m("2.5.4.45").u();
        f77307q = mVarU14;
        m mVarU15 = new m("2.5.4.15").u();
        f77308r = mVarU15;
        m mVarU16 = new m("2.5.4.17").u();
        f77309s = mVarU16;
        m mVarU17 = new m("2.5.4.46").u();
        f77310t = mVarU17;
        m mVarU18 = new m("2.5.4.65").u();
        f77311u = mVarU18;
        m mVarU19 = new m("1.3.6.1.5.5.7.9.1").u();
        f77312v = mVarU19;
        m mVarU20 = new m("1.3.6.1.5.5.7.9.2").u();
        f77313w = mVarU20;
        m mVarU21 = new m("1.3.6.1.5.5.7.9.3").u();
        f77314x = mVarU21;
        m mVarU22 = new m("1.3.6.1.5.5.7.9.4").u();
        f77315y = mVarU22;
        m mVarU23 = new m("1.3.6.1.5.5.7.9.5").u();
        f77316z = mVarU23;
        m mVarU24 = new m("1.3.36.8.3.14").u();
        A = mVarU24;
        m mVarU25 = new m("2.5.4.16").u();
        B = mVarU25;
        C = new m("2.5.4.54").u();
        m mVar = e0.f78455g;
        D = mVar;
        m mVar2 = e0.f78456h;
        E = mVar2;
        m mVar3 = e0.f78457i;
        F = mVar3;
        m mVar4 = g.D0;
        G = mVar4;
        m mVar5 = g.E0;
        H = mVar5;
        m mVar6 = g.K0;
        I = mVar6;
        J = mVar4;
        m mVar7 = new m("0.9.2342.19200300.100.1.25");
        K = mVar7;
        m mVar8 = new m("0.9.2342.19200300.100.1.1");
        L = mVar8;
        Hashtable hashtable = new Hashtable();
        M = hashtable;
        Hashtable hashtable2 = new Hashtable();
        N = hashtable2;
        hashtable.put(mVarU, "C");
        hashtable.put(mVarU2, "O");
        hashtable.put(mVarU4, ExifInterface.GPS_DIRECTION_TRUE);
        hashtable.put(mVarU3, "OU");
        hashtable.put(mVarU5, "CN");
        hashtable.put(mVarU8, "L");
        hashtable.put(mVarU9, "ST");
        hashtable.put(mVarU6, "SERIALNUMBER");
        hashtable.put(mVar4, ExifInterface.LONGITUDE_EAST);
        hashtable.put(mVar7, "DC");
        hashtable.put(mVar8, "UID");
        hashtable.put(mVarU7, "STREET");
        hashtable.put(mVarU10, "SURNAME");
        hashtable.put(mVarU11, "GIVENNAME");
        hashtable.put(mVarU12, "INITIALS");
        hashtable.put(mVarU13, "GENERATION");
        hashtable.put(mVar6, "unstructuredAddress");
        hashtable.put(mVar5, "unstructuredName");
        hashtable.put(mVarU14, "UniqueIdentifier");
        hashtable.put(mVarU17, "DN");
        hashtable.put(mVarU18, "Pseudonym");
        hashtable.put(mVarU25, "PostalAddress");
        hashtable.put(mVarU24, "NameAtBirth");
        hashtable.put(mVarU22, "CountryOfCitizenship");
        hashtable.put(mVarU23, "CountryOfResidence");
        hashtable.put(mVarU21, "Gender");
        hashtable.put(mVarU20, "PlaceOfBirth");
        hashtable.put(mVarU19, "DateOfBirth");
        hashtable.put(mVarU16, "PostalCode");
        hashtable.put(mVarU15, "BusinessCategory");
        hashtable.put(mVar, "TelephoneNumber");
        hashtable.put(mVar2, "Name");
        hashtable.put(mVar3, "organizationIdentifier");
        hashtable2.put("c", mVarU);
        hashtable2.put("o", mVarU2);
        hashtable2.put("t", mVarU4);
        hashtable2.put("ou", mVarU3);
        hashtable2.put("cn", mVarU5);
        hashtable2.put("l", mVarU8);
        hashtable2.put("st", mVarU9);
        hashtable2.put("sn", mVarU6);
        hashtable2.put("serialnumber", mVarU6);
        hashtable2.put("street", mVarU7);
        hashtable2.put("emailaddress", mVar4);
        hashtable2.put("dc", mVar7);
        hashtable2.put("e", mVar4);
        hashtable2.put(AuthenticationConstants.FACET_UID, mVar8);
        hashtable2.put("surname", mVarU10);
        hashtable2.put("givenname", mVarU11);
        hashtable2.put("initials", mVarU12);
        hashtable2.put("generation", mVarU13);
        hashtable2.put("unstructuredaddress", mVar6);
        hashtable2.put("unstructuredname", mVar5);
        hashtable2.put("uniqueidentifier", mVarU14);
        hashtable2.put("dn", mVarU17);
        hashtable2.put("pseudonym", mVarU18);
        hashtable2.put("postaladdress", mVarU25);
        hashtable2.put("nameofbirth", mVarU24);
        hashtable2.put("countryofcitizenship", mVarU22);
        hashtable2.put("countryofresidence", mVarU23);
        hashtable2.put("gender", mVarU21);
        hashtable2.put("placeofbirth", mVarU20);
        hashtable2.put("dateofbirth", mVarU19);
        hashtable2.put("postalcode", mVarU16);
        hashtable2.put("businesscategory", mVarU15);
        hashtable2.put("telephonenumber", mVar);
        hashtable2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, mVar2);
        hashtable2.put("organizationidentifier", mVar3);
        O = new b();
    }

    protected b() {
    }

    @Override // gi0.e
    public gi0.b[] a(String str) {
        return c.k(str, this);
    }

    @Override // gi0.e
    public String c(gi0.c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        for (gi0.b bVar : cVar.k()) {
            if (z11) {
                z11 = false;
            } else {
                stringBuffer.append(StringUtil.COMMA);
            }
            c.a(stringBuffer, bVar, this.f77318b);
        }
        return stringBuffer.toString();
    }

    @Override // gi0.e
    public m e(String str) {
        return c.g(str, this.f77317a);
    }

    @Override // hi0.a
    protected ASN1Encodable i(m mVar, String str) {
        return (mVar.equals(G) || mVar.equals(K)) ? new s0(str) : mVar.equals(f77312v) ? new h(str) : (mVar.equals(f77293c) || mVar.equals(f77298h) || mVar.equals(f77310t) || mVar.equals(D)) ? new y0(str) : super.i(mVar, str);
    }
}
