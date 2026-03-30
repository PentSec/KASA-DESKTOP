package ml;

import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.TWSWireColor;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator.TWSWireType;

/* JADX INFO: compiled from: TWSWiringValidatorListItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f82991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TWSWireColor f82992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TWSWireType f82993c;

    public c(int i11, TWSWireColor tWSWireColor, TWSWireType tWSWireType) {
        this.f82991a = i11;
        this.f82992b = tWSWireColor;
        this.f82993c = tWSWireType;
    }

    public TWSWireColor a() {
        return this.f82992b;
    }

    public int b() {
        return this.f82991a;
    }

    public TWSWireType c() {
        return this.f82993c;
    }

    public void d(int i11) {
        this.f82991a = i11;
    }
}
