package bd;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightPresetSelectionItemViewModelFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\"\u0010\f\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¨\u0006\u000e"}, d2 = {"Lbd/c;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Lcom/tplinkra/iot/devices/common/LightState;", "presetLightStates", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "c", "", FirebaseAnalytics.Param.INDEX, "presetState", "b", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c {
    LightPresetSelectionItemViewModel a(int index);

    LightPresetSelectionItemViewModel b(DeviceContext deviceContext, int index, LightState presetState);

    List<LightPresetSelectionItemViewModel> c(DeviceContext deviceContext, List<? extends LightState> presetLightStates);
}
