package com.tplink.hellotp.features.device.detail.common.preset;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PresetUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/common/preset/e;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.common.preset.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PresetUtils.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/common/preset/e$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "a", "DEFAULT_MAX_CUSTOMIZABLE_PRESETS_SUPPORTED", "I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final int a(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            String model = deviceContext.getModel();
            if (model != null) {
                switch (model.hashCode()) {
                    case 68616412:
                        if (model.equals(DeviceRegistry.Light.KL400L5)) {
                            return 5;
                        }
                        break;
                    case 68675994:
                        if (model.equals(DeviceRegistry.Light.KL420L5)) {
                            return 5;
                        }
                        break;
                    case 71579792:
                        if (model.equals(DeviceRegistry.Light.KL430)) {
                            return 5;
                        }
                        break;
                    case 2127108696:
                        if (model.equals(DeviceRegistry.Light.KL400L10)) {
                            return 5;
                        }
                        break;
                }
            }
            return 4;
        }

        private Companion() {
        }
    }
}
