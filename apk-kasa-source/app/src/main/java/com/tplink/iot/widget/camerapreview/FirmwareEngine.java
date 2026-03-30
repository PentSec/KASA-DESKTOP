package com.tplink.iot.widget.camerapreview;

import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.firmware.FirmwareUpdateLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: FirmwareEngine.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/widget/camerapreview/FirmwareEngine;", "", "", "deviceIdMD5", "Lze0/q;", "Lcom/tplink/iot/widget/camerapreview/n;", "b", "Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "a", "Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "firmwareManager", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FirmwareEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FirmwareManager firmwareManager;

    public FirmwareEngine() {
        s7.a aVarA = s7.b.a(u10.a.g(), FirmwareManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(\n        TPAppClo…Manager::class.java\n    )");
        this.firmwareManager = (FirmwareManager) aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayViewState c(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (DisplayViewState) tmp0.invoke(obj);
    }

    public final ze0.q<DisplayViewState> b(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ze0.q<g20.m> qVarZ = this.firmwareManager.z(deviceIdMD5);
        g20.m mVarY = this.firmwareManager.y(deviceIdMD5);
        if (mVarY == null) {
            mVarY = new g20.m();
        }
        ze0.q<g20.m> qVarK0 = qVarZ.K0(mVarY);
        final FirmwareEngine$getFirmState$1 firmwareEngine$getFirmState$1 = new yf0.l<g20.m, DisplayViewState>() { // from class: com.tplink.iot.widget.camerapreview.FirmwareEngine$getFirmState$1
            @Override // yf0.l
            public final DisplayViewState invoke(g20.m it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it.f() ? FirmwareUpdateLevel.LEVEL4 == it.b() ? DisplayViewState.INSTANCE.c().B("Force update") : DisplayViewState.INSTANCE.g().B("No update") : DisplayViewState.INSTANCE.n().B("Updating");
            }
        };
        ze0.q qVarI0 = qVarK0.i0(new df0.l() { // from class: com.tplink.iot.widget.camerapreview.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return FirmwareEngine.c(firmwareEngine$getFirmState$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "firmwareManager\n        …          }\n            }");
        return qVarI0;
    }
}
