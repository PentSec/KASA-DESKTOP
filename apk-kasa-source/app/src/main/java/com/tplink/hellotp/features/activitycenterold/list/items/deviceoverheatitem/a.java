package com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: DeviceOverheatItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements fa.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Integer f11916h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Integer f11917i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f11919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f11921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f11922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11924g;

    /* JADX INFO: compiled from: DeviceOverheatItemViewModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f11925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceContext f11926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f11927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f11928d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f11929e;

        public a f() {
            return new a(this);
        }

        public b g(Integer num) {
            this.f11928d = num;
            return this;
        }

        public b h(DeviceContext deviceContext) {
            this.f11926b = deviceContext;
            return this;
        }

        public b i(String str) {
            this.f11927c = str;
            return this;
        }

        public b j(String str) {
            this.f11925a = str;
            return this;
        }

        public b k(long j11) {
            this.f11929e = j11;
            return this;
        }
    }

    public DeviceContext a() {
        return this.f11919b;
    }

    @Override // fa.b
    public void b(boolean z11) {
        this.f11923f = z11;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: c */
    public boolean getIsSelected() {
        return this.f11923f;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: d */
    public boolean getIsSelectable() {
        return this.f11924g;
    }

    @Override // fa.b
    public void e(boolean z11) {
        this.f11924g = z11;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: f */
    public String getEventId() {
        return this.f11920c;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: g */
    public String getId() {
        return this.f11918a;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: getTimestamp */
    public long getViewModelTimeStamp() {
        return this.f11922e;
    }

    public boolean h() {
        return Utils.J(this.f11921d, 0) == f11916h.intValue();
    }

    private a(b bVar) {
        this.f11918a = bVar.f11925a;
        this.f11919b = bVar.f11926b;
        this.f11920c = bVar.f11927c;
        this.f11921d = bVar.f11928d;
        this.f11922e = bVar.f11929e;
    }
}
