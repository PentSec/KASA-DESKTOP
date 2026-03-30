package com.tplink.hellotp.domain.device.psecertification;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.c;
import v8.b;

/* JADX INFO: compiled from: ProcessPSECertificationResponseInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ-\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\tJ(\u0010\f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u00040\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/domain/device/psecertification/a;", "Lv8/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lko/b;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "R", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "r0", "Ldo/b;", "U", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends b {
    Object R(DeviceContext deviceContext, c<? super ko.b<Boolean, Exception>> cVar);

    p000do.b<ko.b<Boolean, Exception>> U(DeviceContext deviceContext);

    Object r0(DeviceContext deviceContext, c<? super ko.b<Boolean, Exception>> cVar);
}
