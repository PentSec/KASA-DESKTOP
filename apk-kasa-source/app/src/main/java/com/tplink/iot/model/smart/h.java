package com.tplink.iot.model.smart;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.Comparator;

/* JADX INFO: compiled from: SmartDeviceListBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Comparator<h> f46671e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private BaseALIoTDevice f46672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private String f46673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private GroupInfo f46674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f46675d;

    /* JADX INFO: compiled from: SmartDeviceListBean.java */
    class a implements Comparator<h> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(h hVar, h hVar2) {
            if (hVar == null) {
                return hVar2 == null ? 0 : 1;
            }
            if (hVar2 == null) {
                return -1;
            }
            if (hVar.d() == 1) {
                return hVar2.d() == 1 ? 0 : -1;
            }
            if (hVar.d() == 0) {
                if (hVar2.d() == 0) {
                    return (hVar.a() != null ? hVar.a().getDeviceName() : "").compareToIgnoreCase(hVar2.a() != null ? hVar2.a().getDeviceName() : "");
                }
                return hVar2.d() == 1 ? 1 : -1;
            }
            if (hVar.d() != 2) {
                return 0;
            }
            if (hVar2.d() == 2) {
                return (hVar.b() != null ? hVar.b().getName() : "").compareToIgnoreCase(hVar2.b() != null ? hVar2.b().getName() : "");
            }
            return 1;
        }
    }

    public h(@NonNull BaseALIoTDevice baseALIoTDevice, int i11) {
        this.f46672a = baseALIoTDevice;
        this.f46675d = i11;
    }

    @Nullable
    public BaseALIoTDevice a() {
        return this.f46672a;
    }

    @Nullable
    public GroupInfo b() {
        return this.f46674c;
    }

    @Nullable
    public String c() {
        return this.f46673b;
    }

    public int d() {
        return this.f46675d;
    }

    public boolean e() {
        return this.f46675d == 1;
    }

    public h(@NonNull String str, int i11) {
        this.f46673b = str;
        this.f46675d = i11;
    }

    public h(@NonNull GroupInfo groupInfo, int i11) {
        this.f46674c = groupInfo;
        this.f46675d = i11;
    }
}
