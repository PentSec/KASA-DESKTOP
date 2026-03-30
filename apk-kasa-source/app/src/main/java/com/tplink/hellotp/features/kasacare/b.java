package com.tplink.hellotp.features.kasacare;

import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.kasacare.v2.model.KasaCareStatus;
import com.tplinkra.kasacare.v3.model.KCCountryStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: KasaCareAvailabilityChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/b;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "a", "b", "Lcom/tplink/hellotp/features/kasacare/h;", "Lcom/tplink/hellotp/features/kasacare/h;", "kasaCareV2Repository", "Lcom/tplink/hellotp/data/kasacare/d;", "Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareV3Repository", "Lcom/tplink/hellotp/features/kasacare/c;", "c", "Lcom/tplink/hellotp/features/kasacare/c;", "kasaCareInfoPersistence", "d", "Z", "isKasaCareV3", "<init>", "(Lcom/tplink/hellotp/features/kasacare/h;Lcom/tplink/hellotp/data/kasacare/d;Lcom/tplink/hellotp/features/kasacare/c;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h kasaCareV2Repository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.d kasaCareV3Repository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c kasaCareInfoPersistence;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isKasaCareV3;

    public b(h kasaCareV2Repository, com.tplink.hellotp.data.kasacare.d kasaCareV3Repository, c kasaCareInfoPersistence) {
        j.h(kasaCareV2Repository, "kasaCareV2Repository");
        j.h(kasaCareV3Repository, "kasaCareV3Repository");
        j.h(kasaCareInfoPersistence, "kasaCareInfoPersistence");
        this.kasaCareV2Repository = kasaCareV2Repository;
        this.kasaCareV3Repository = kasaCareV3Repository;
        this.kasaCareInfoPersistence = kasaCareInfoPersistence;
        this.isKasaCareV3 = !t.r("v2", kasaCareInfoPersistence.i(), true);
    }

    public final boolean a(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        if (this.isKasaCareV3) {
            return KCCountryStatus.available == this.kasaCareV3Repository.a0();
        }
        DeviceKasaCareInfo deviceKasaCareInfoF = this.kasaCareV2Repository.f(deviceContext);
        return t.r(KasaCareStatus.available.name(), deviceKasaCareInfoF != null ? deviceKasaCareInfoF.getKasaCareAvailabilityToUserRegion() : null, true);
    }

    public final boolean b(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        if (this.isKasaCareV3) {
            return KCCountryStatus.comingSoon == this.kasaCareV3Repository.a0();
        }
        DeviceKasaCareInfo deviceKasaCareInfoF = this.kasaCareV2Repository.f(deviceContext);
        return t.r(KasaCareStatus.comingSoon.name(), deviceKasaCareInfoF != null ? deviceKasaCareInfoF.getKasaCareAvailabilityToUserRegion() : null, true);
    }
}
