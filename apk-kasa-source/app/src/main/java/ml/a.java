package ml;

import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.TWSWireType;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.TWSWiringValidationState;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TWSWiringValidator.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: ml.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TWSWiringValidator.java */
    static /* synthetic */ class C0610a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82990a;

        static {
            int[] iArr = new int[TWSWireType.values().length];
            f82990a = iArr;
            try {
                iArr[TWSWireType.VALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82990a[TWSWireType.INCOMPATIBLE_VOLTAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f82990a[TWSWireType.UNEXPECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public int a(List<c> list) {
        int iB = 0;
        for (c cVar : list) {
            if (cVar.c() == TWSWireType.GROUND) {
                iB += cVar.b();
            }
        }
        return iB;
    }

    public int b(List<c> list) {
        Iterator<c> it = list.iterator();
        int iB = 0;
        while (it.hasNext()) {
            iB += it.next().b();
        }
        return iB;
    }

    public TWSWiringValidationState c(List<c> list) {
        int iB = 0;
        int iB2 = 0;
        int iB3 = 0;
        for (c cVar : list) {
            int i11 = C0610a.f82990a[cVar.c().ordinal()];
            if (i11 == 1) {
                iB3 += cVar.b();
            } else if (i11 == 2) {
                iB += cVar.b();
            } else if (i11 == 3) {
                iB2 += cVar.b();
            }
        }
        return iB > 0 ? TWSWiringValidationState.INCOMPATIBLE_VOLTAGE : iB2 > 0 ? TWSWiringValidationState.UNUSUAL_WIRING : iB3 > 0 ? iB3 <= 2 ? TWSWiringValidationState.NOT_A_THREE_WAY : iB3 >= 4 ? TWSWiringValidationState.TOO_MANY_WIRES : TWSWiringValidationState.VALID : TWSWiringValidationState.UNUSUAL_WIRING;
    }
}
