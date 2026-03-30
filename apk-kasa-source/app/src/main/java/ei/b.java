package ei;

import com.tplink.hellotp.model.WanConnectionType;
import u7.p;

/* JADX INFO: compiled from: WanTypeStringConverter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: compiled from: WanTypeStringConverter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75211a;

        static {
            int[] iArr = new int[WanConnectionType.values().length];
            f75211a = iArr;
            try {
                iArr[WanConnectionType.DHCP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75211a[WanConnectionType.STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75211a[WanConnectionType.PPPOE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f75211a[WanConnectionType.L2TP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f75211a[WanConnectionType.PPTP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f75211a[WanConnectionType.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f75211a[WanConnectionType.UNPLUGGED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static int a(WanConnectionType wanConnectionType) {
        int i11 = a.f75211a[wanConnectionType.ordinal()];
        if (i11 == 1) {
            return p.ip_type_dynamic;
        }
        if (i11 != 2) {
            return 0;
        }
        return p.ip_type_static;
    }

    public static int b(WanConnectionType wanConnectionType) {
        int i11 = a.f75211a[wanConnectionType.ordinal()];
        if (i11 == 1) {
            return p.wan_type_dhcp;
        }
        if (i11 == 2) {
            return p.wan_type_static_ip;
        }
        if (i11 == 3) {
            return p.wan_type_pppoe;
        }
        if (i11 == 4) {
            return p.wan_type_l2tp;
        }
        if (i11 != 5) {
            return 0;
        }
        return p.wan_type_pptp;
    }
}
