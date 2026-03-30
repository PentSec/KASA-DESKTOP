package com.tplink.hellotp.features.lightingeffects.overview.predefined;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import java.util.List;
import kotlin.Metadata;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: PredefinedEffectsSectionContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J4\u0010\r\u001a\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH&J$\u0010\u0011\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\bH&¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/a;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b;", "", "Lyh/a;", "existingViewModels", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "pickerMode", "Lw8/e;", "filter", "Lpf0/j;", "e4", "Lcom/tplinkra/lightingeffects/model/PredefinedEffect;", "predefinedEffect", "needResponse", "l3", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.predefined.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PredefinedEffectsSectionContract.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C0312a {
        public static /* synthetic */ void a(a aVar, DeviceContext deviceContext, PredefinedEffect predefinedEffect, boolean z11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyPredefinedEffects");
            }
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            aVar.l3(deviceContext, predefinedEffect, z11);
        }
    }

    void e4(List<LightingEffectItemViewModel> list, DeviceContext deviceContext, boolean z11, w8.e eVar);

    void l3(DeviceContext deviceContext, PredefinedEffect predefinedEffect, boolean z11);
}
