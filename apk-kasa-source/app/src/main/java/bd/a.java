package bd;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import u7.h;

/* JADX INFO: compiled from: AbstractLightPresetSelectionItemViewModelFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u000e\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u0002H\u0002J$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\"\u0010\u0011\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0015"}, d2 = {"Lbd/a;", "Lbd/c;", "", FirebaseAnalytics.Param.INDEX, "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "d", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "f", "", "Lcom/tplinkra/iot/devices/common/LightState;", "presetLightStates", "targetIndex", "e", "c", "presetState", "b", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a implements c {
    private final LightPresetSelectionItemViewModel d(int index) {
        LightState lightState = new LightState();
        lightState.setMode(LightMode.CIRCADIAN);
        lightState.setRelayState(1);
        lightState.setIndex(Integer.valueOf(index));
        return new LightPresetSelectionItemViewModel(0, String.valueOf(index), false, false, false, h.ic_auto_white_button, 0, false, lightState, false, 604, null);
    }

    private final LightState e(List<? extends LightState> presetLightStates, int targetIndex) {
        int i11 = 0;
        for (Object obj : presetLightStates) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            LightState lightState = (LightState) obj;
            Integer index = lightState.getIndex();
            if (index != null && index.intValue() == targetIndex) {
                return lightState;
            }
            i11 = i12;
        }
        return null;
    }

    private final boolean f(DeviceContext deviceContext) {
        return td0.b.s(deviceContext);
    }

    @Override // bd.c
    public LightPresetSelectionItemViewModel a(int index) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel = new LightPresetSelectionItemViewModel(null, String.valueOf(index), false, false, false, h.ic_preset_add, 0, false, null, false, 989, null);
        lightPresetSelectionItemViewModel.r(h.shape_preset_delete);
        lightPresetSelectionItemViewModel.q(true);
        return lightPresetSelectionItemViewModel;
    }

    @Override // bd.c
    public LightPresetSelectionItemViewModel b(DeviceContext deviceContext, int index, LightState presetState) {
        j.h(presetState, "presetState");
        int iA = LightPresetSelectionItemViewModel.INSTANCE.a(deviceContext, presetState);
        presetState.setRelayState(1);
        LightState lightState = new LightState();
        lightState.merge(presetState);
        lightState.setIndex(Integer.valueOf(index));
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel = new LightPresetSelectionItemViewModel(Integer.valueOf(iA), String.valueOf(index), false, false, false, 0, 0, false, lightState, false, 764, null);
        lightPresetSelectionItemViewModel.q(true);
        lightPresetSelectionItemViewModel.p(new LightState());
        LightState editLightState = lightPresetSelectionItemViewModel.getEditLightState();
        if (editLightState != null) {
            editLightState.merge(lightState);
        }
        LightState editLightState2 = lightPresetSelectionItemViewModel.getEditLightState();
        if (editLightState2 != null) {
            editLightState2.setIndex(lightState.getIndex());
        }
        lightPresetSelectionItemViewModel.o(Integer.valueOf(iA));
        lightPresetSelectionItemViewModel.r(td0.b.m(deviceContext, "traits.devices.PresetDelete") ? h.shape_preset_delete : h.ic_preset_edit_button);
        return lightPresetSelectionItemViewModel;
    }

    @Override // bd.c
    public List<LightPresetSelectionItemViewModel> c(DeviceContext deviceContext, List<? extends LightState> presetLightStates) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelA;
        j.h(deviceContext, "deviceContext");
        j.h(presetLightStates, "presetLightStates");
        boolean zM = td0.b.m(deviceContext, "traits.devices.PresetDelete");
        int iA = com.tplink.hellotp.features.device.detail.common.preset.e.INSTANCE.a(deviceContext);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < iA; i11++) {
            LightState lightStateE = e(presetLightStates, i11);
            if (lightStateE == null || (lightPresetSelectionItemViewModelA = b(deviceContext, i11, lightStateE)) == null) {
                lightPresetSelectionItemViewModelA = a(i11);
            }
            lightPresetSelectionItemViewModelA.r(zM ? h.shape_preset_delete : h.ic_preset_edit_button);
            arrayList.add(i11, lightPresetSelectionItemViewModelA);
        }
        if (f(deviceContext)) {
            arrayList.add(d(arrayList.size()));
        }
        return arrayList;
    }
}
