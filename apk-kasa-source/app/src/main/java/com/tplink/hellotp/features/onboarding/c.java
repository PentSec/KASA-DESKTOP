package com.tplink.hellotp.features.onboarding;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplinkra.iot.devices.common.APInfo;

/* JADX INFO: compiled from: OnboardingContextImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class c<DATA> implements com.tplink.hellotp.features.onboarding.b<DATA> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AddDeviceViewType f18628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DATA f18631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OnboardingStep f18632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private APInfo f18633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScanNetwork f18634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f18635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f18636i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f18637j;

    /* JADX INFO: compiled from: OnboardingContextImpl.java */
    public static final class b<DATA> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AddDeviceViewType f18638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f18639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f18640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DATA f18641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private OnboardingStep f18642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private APInfo f18643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ScanNetwork f18644g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Boolean f18645h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f18646i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f18647j;

        public b(com.tplink.hellotp.features.onboarding.b bVar) {
            this.f18641d = (DATA) bVar.getData();
            this.f18639b = bVar.getType();
            this.f18640c = bVar.getModel();
            this.f18638a = bVar.e0();
            this.f18642e = bVar.k0();
            this.f18644g = bVar.j0();
            this.f18645h = bVar.h0();
            this.f18646i = bVar.f0();
            this.f18647j = bVar.g0();
        }

        public c<DATA> k() {
            return new c<>(this);
        }

        public b<DATA> l(APInfo aPInfo) {
            this.f18643f = aPInfo;
            return this;
        }

        public b<DATA> m(String str) {
            this.f18646i = str;
            return this;
        }

        public b<DATA> n(String str) {
            this.f18647j = str;
            return this;
        }

        public b<DATA> o(OnboardingStep onboardingStep) {
            this.f18642e = onboardingStep;
            return this;
        }

        public b<DATA> p(DATA data) {
            this.f18641d = data;
            return this;
        }

        public b<DATA> q(Boolean bool) {
            this.f18645h = bool;
            return this;
        }

        public b<DATA> r(ScanNetwork scanNetwork) {
            this.f18644g = scanNetwork;
            return this;
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @NonNull
    public AddDeviceViewType e0() {
        return this.f18628a;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @Nullable
    public String f0() {
        return this.f18636i;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @Nullable
    public String g0() {
        return this.f18637j;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @Nullable
    public DATA getData() {
        return this.f18631d;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @Nullable
    public String getModel() {
        return this.f18630c;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @NonNull
    public String getType() {
        return this.f18629b;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    public Boolean h0() {
        return this.f18635h;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @Nullable
    public APInfo i0() {
        return this.f18633f;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @Nullable
    public ScanNetwork j0() {
        return this.f18634g;
    }

    @Override // com.tplink.hellotp.features.onboarding.b
    @NonNull
    public OnboardingStep k0() {
        return this.f18632e;
    }

    public c(AddDeviceViewType addDeviceViewType, String str, String str2, OnboardingStep onboardingStep) {
        this.f18628a = addDeviceViewType;
        this.f18629b = str;
        this.f18630c = str2;
        this.f18632e = onboardingStep;
    }

    private c(b<DATA> bVar) {
        this.f18631d = (DATA) ((b) bVar).f18641d;
        this.f18629b = ((b) bVar).f18639b;
        this.f18630c = ((b) bVar).f18640c;
        this.f18628a = ((b) bVar).f18638a;
        this.f18632e = ((b) bVar).f18642e;
        this.f18633f = ((b) bVar).f18643f;
        this.f18634g = ((b) bVar).f18644g;
        this.f18635h = ((b) bVar).f18645h;
        this.f18636i = ((b) bVar).f18646i;
        this.f18637j = ((b) bVar).f18647j;
    }
}
