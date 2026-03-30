package ph;

import androidx.annotation.NonNull;
import com.tplink.hellotp.features.kasaweb.KasaWebType;
import ph.f;

/* JADX INFO: compiled from: KasaWebURLRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86546a = qd0.a.a().i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f86547b = qd0.a.a().g();

    /* JADX INFO: compiled from: KasaWebURLRegistry.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86548a;

        static {
            int[] iArr = new int[KasaWebType.values().length];
            f86548a = iArr;
            try {
                iArr[KasaWebType.KASA_CARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86548a[KasaWebType.KASA_OFFERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86548a[KasaWebType.KAIA_CARE_SUBSCRIPTION_MANAGEMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86548a[KasaWebType.KASA_CARE_PLAN_VIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @NonNull
    public static d a(KasaWebType kasaWebType) {
        if (kasaWebType == null) {
            return new f.b().d(f86546a).f("/kasacare").g("_kasacare").e();
        }
        int i11 = a.f86548a[kasaWebType.ordinal()];
        if (i11 == 1) {
            return new f.b().d(f86546a).f("/kasacare").g("_kasacare").e();
        }
        if (i11 == 2) {
            return new f.b().d(f86547b).f("/offers").g("_kasacare").e();
        }
        if (i11 == 3) {
            return new f.b().d(f86546a).f("/kasacare/manage-subscription").g("_kasacare").e();
        }
        if (i11 != 4) {
            return null;
        }
        return new f.b().d(f86546a).f("/kasacare/kasacare-details").g("_kasacare").e();
    }
}
