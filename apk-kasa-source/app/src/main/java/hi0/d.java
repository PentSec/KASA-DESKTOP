package hi0;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import io.netty.util.internal.StringUtil;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.y0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends a {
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
    public static final m M;
    public static final m N;
    public static final m O;
    public static final m P;
    public static final m Q;
    public static final m R;
    public static final m S;
    private static final Hashtable T;
    private static final Hashtable U;
    public static final gi0.e V;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f77319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f77320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f77321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f77322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f77323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f77324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m f77325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m f77326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m f77327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final m f77328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final m f77329m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final m f77330n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final m f77331o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final m f77332p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final m f77333q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final m f77334r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final m f77335s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final m f77336t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m f77337u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final m f77338v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final m f77339w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final m f77340x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final m f77341y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final m f77342z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Hashtable f77344b = a.h(T);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Hashtable f77343a = a.h(U);

    static {
        m mVarU = new m("2.5.4.15").u();
        f77319c = mVarU;
        m mVarU2 = new m("2.5.4.6").u();
        f77320d = mVarU2;
        m mVarU3 = new m("2.5.4.3").u();
        f77321e = mVarU3;
        m mVarU4 = new m("0.9.2342.19200300.100.1.25").u();
        f77322f = mVarU4;
        m mVarU5 = new m("2.5.4.13").u();
        f77323g = mVarU5;
        m mVarU6 = new m("2.5.4.27").u();
        f77324h = mVarU6;
        m mVarU7 = new m("2.5.4.49").u();
        f77325i = mVarU7;
        m mVarU8 = new m("2.5.4.46").u();
        f77326j = mVarU8;
        m mVarU9 = new m("2.5.4.47").u();
        f77327k = mVarU9;
        m mVarU10 = new m("2.5.4.23").u();
        f77328l = mVarU10;
        m mVarU11 = new m("2.5.4.44").u();
        f77329m = mVarU11;
        m mVarU12 = new m("2.5.4.42").u();
        f77330n = mVarU12;
        m mVarU13 = new m("2.5.4.51").u();
        f77331o = mVarU13;
        m mVarU14 = new m("2.5.4.43").u();
        f77332p = mVarU14;
        m mVarU15 = new m("2.5.4.25").u();
        f77333q = mVarU15;
        m mVarU16 = new m("2.5.4.7").u();
        f77334r = mVarU16;
        m mVarU17 = new m("2.5.4.31").u();
        f77335s = mVarU17;
        m mVarU18 = new m("2.5.4.41").u();
        f77336t = mVarU18;
        m mVarU19 = new m("2.5.4.10").u();
        f77337u = mVarU19;
        m mVarU20 = new m("2.5.4.11").u();
        f77338v = mVarU20;
        m mVarU21 = new m("2.5.4.32").u();
        f77339w = mVarU21;
        m mVarU22 = new m("2.5.4.19").u();
        f77340x = mVarU22;
        m mVarU23 = new m("2.5.4.16").u();
        f77341y = mVarU23;
        m mVarU24 = new m("2.5.4.17").u();
        f77342z = mVarU24;
        m mVarU25 = new m("2.5.4.18").u();
        A = mVarU25;
        m mVarU26 = new m("2.5.4.28").u();
        B = mVarU26;
        m mVarU27 = new m("2.5.4.26").u();
        C = mVarU27;
        m mVarU28 = new m("2.5.4.33").u();
        D = mVarU28;
        m mVarU29 = new m("2.5.4.14").u();
        E = mVarU29;
        m mVarU30 = new m("2.5.4.34").u();
        F = mVarU30;
        m mVarU31 = new m("2.5.4.5").u();
        G = mVarU31;
        m mVarU32 = new m("2.5.4.4").u();
        H = mVarU32;
        m mVarU33 = new m("2.5.4.8").u();
        I = mVarU33;
        m mVarU34 = new m("2.5.4.9").u();
        J = mVarU34;
        m mVarU35 = new m("2.5.4.20").u();
        K = mVarU35;
        m mVarU36 = new m("2.5.4.22").u();
        L = mVarU36;
        m mVarU37 = new m("2.5.4.21").u();
        M = mVarU37;
        m mVarU38 = new m("2.5.4.12").u();
        N = mVarU38;
        m mVarU39 = new m("0.9.2342.19200300.100.1.1").u();
        O = mVarU39;
        m mVarU40 = new m("2.5.4.50").u();
        P = mVarU40;
        m mVarU41 = new m("2.5.4.35").u();
        Q = mVarU41;
        m mVarU42 = new m("2.5.4.24").u();
        R = mVarU42;
        m mVarU43 = new m("2.5.4.45").u();
        S = mVarU43;
        Hashtable hashtable = new Hashtable();
        T = hashtable;
        Hashtable hashtable2 = new Hashtable();
        U = hashtable2;
        hashtable.put(mVarU, "businessCategory");
        hashtable.put(mVarU2, "c");
        hashtable.put(mVarU3, "cn");
        hashtable.put(mVarU4, "dc");
        hashtable.put(mVarU5, "description");
        hashtable.put(mVarU6, "destinationIndicator");
        hashtable.put(mVarU7, "distinguishedName");
        hashtable.put(mVarU8, "dnQualifier");
        hashtable.put(mVarU9, "enhancedSearchGuide");
        hashtable.put(mVarU10, "facsimileTelephoneNumber");
        hashtable.put(mVarU11, "generationQualifier");
        hashtable.put(mVarU12, "givenName");
        hashtable.put(mVarU13, "houseIdentifier");
        hashtable.put(mVarU14, "initials");
        hashtable.put(mVarU15, "internationalISDNNumber");
        hashtable.put(mVarU16, "l");
        hashtable.put(mVarU17, "member");
        hashtable.put(mVarU18, AppMeasurementSdk.ConditionalUserProperty.NAME);
        hashtable.put(mVarU19, "o");
        hashtable.put(mVarU20, "ou");
        hashtable.put(mVarU21, "owner");
        hashtable.put(mVarU22, "physicalDeliveryOfficeName");
        hashtable.put(mVarU23, "postalAddress");
        hashtable.put(mVarU24, "postalCode");
        hashtable.put(mVarU25, "postOfficeBox");
        hashtable.put(mVarU26, "preferredDeliveryMethod");
        hashtable.put(mVarU27, "registeredAddress");
        hashtable.put(mVarU28, "roleOccupant");
        hashtable.put(mVarU29, "searchGuide");
        hashtable.put(mVarU30, "seeAlso");
        hashtable.put(mVarU31, "serialNumber");
        hashtable.put(mVarU32, "sn");
        hashtable.put(mVarU33, "st");
        hashtable.put(mVarU34, "street");
        hashtable.put(mVarU35, "telephoneNumber");
        hashtable.put(mVarU36, "teletexTerminalIdentifier");
        hashtable.put(mVarU37, "telexNumber");
        hashtable.put(mVarU38, FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE);
        hashtable.put(mVarU39, AuthenticationConstants.FACET_UID);
        hashtable.put(mVarU40, "uniqueMember");
        hashtable.put(mVarU41, "userPassword");
        hashtable.put(mVarU42, "x121Address");
        hashtable.put(mVarU43, "x500UniqueIdentifier");
        hashtable2.put("businesscategory", mVarU);
        hashtable2.put("c", mVarU2);
        hashtable2.put("cn", mVarU3);
        hashtable2.put("dc", mVarU4);
        hashtable2.put("description", mVarU5);
        hashtable2.put("destinationindicator", mVarU6);
        hashtable2.put("distinguishedname", mVarU7);
        hashtable2.put("dnqualifier", mVarU8);
        hashtable2.put("enhancedsearchguide", mVarU9);
        hashtable2.put("facsimiletelephonenumber", mVarU10);
        hashtable2.put("generationqualifier", mVarU11);
        hashtable2.put("givenname", mVarU12);
        hashtable2.put("houseidentifier", mVarU13);
        hashtable2.put("initials", mVarU14);
        hashtable2.put("internationalisdnnumber", mVarU15);
        hashtable2.put("l", mVarU16);
        hashtable2.put("member", mVarU17);
        hashtable2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, mVarU18);
        hashtable2.put("o", mVarU19);
        hashtable2.put("ou", mVarU20);
        hashtable2.put("owner", mVarU21);
        hashtable2.put("physicaldeliveryofficename", mVarU22);
        hashtable2.put("postaladdress", mVarU23);
        hashtable2.put("postalcode", mVarU24);
        hashtable2.put("postofficebox", mVarU25);
        hashtable2.put("preferreddeliverymethod", mVarU26);
        hashtable2.put("registeredaddress", mVarU27);
        hashtable2.put("roleoccupant", mVarU28);
        hashtable2.put("searchguide", mVarU29);
        hashtable2.put("seealso", mVarU30);
        hashtable2.put("serialnumber", mVarU31);
        hashtable2.put("sn", mVarU32);
        hashtable2.put("st", mVarU33);
        hashtable2.put("street", mVarU34);
        hashtable2.put("telephonenumber", mVarU35);
        hashtable2.put("teletexterminalidentifier", mVarU36);
        hashtable2.put("telexnumber", mVarU37);
        hashtable2.put(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, mVarU38);
        hashtable2.put(AuthenticationConstants.FACET_UID, mVarU39);
        hashtable2.put("uniquemember", mVarU40);
        hashtable2.put("userpassword", mVarU41);
        hashtable2.put("x121address", mVarU42);
        hashtable2.put("x500uniqueidentifier", mVarU43);
        V = new d();
    }

    protected d() {
    }

    @Override // gi0.e
    public gi0.b[] a(String str) {
        gi0.b[] bVarArrK = c.k(str, this);
        gi0.b[] bVarArr = new gi0.b[bVarArrK.length];
        for (int i11 = 0; i11 != bVarArrK.length; i11++) {
            bVarArr[(r0 - i11) - 1] = bVarArrK[i11];
        }
        return bVarArr;
    }

    @Override // gi0.e
    public String c(gi0.c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        gi0.b[] bVarArrK = cVar.k();
        boolean z11 = true;
        for (int length = bVarArrK.length - 1; length >= 0; length--) {
            if (z11) {
                z11 = false;
            } else {
                stringBuffer.append(StringUtil.COMMA);
            }
            c.a(stringBuffer, bVarArrK[length], this.f77344b);
        }
        return stringBuffer.toString();
    }

    @Override // gi0.e
    public m e(String str) {
        return c.g(str, this.f77343a);
    }

    @Override // hi0.a
    protected ASN1Encodable i(m mVar, String str) {
        return mVar.equals(f77322f) ? new s0(str) : (mVar.equals(f77320d) || mVar.equals(G) || mVar.equals(f77326j) || mVar.equals(K)) ? new y0(str) : super.i(mVar, str);
    }
}
