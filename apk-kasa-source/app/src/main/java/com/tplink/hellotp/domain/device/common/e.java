package com.tplink.hellotp.domain.device.common;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ResetDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \t2\u00020\u00012\u00020\u0002:\u0001\nB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/domain/device/common/e;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/common/d;", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "n", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends a implements d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f11319o = d.class.getSimpleName();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(zd0.a appConfig) {
        super(null, 1, null);
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }
}
