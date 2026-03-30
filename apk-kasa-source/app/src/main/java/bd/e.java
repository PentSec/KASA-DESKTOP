package bd;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import kotlin.Metadata;
import u7.h;

/* JADX INFO: compiled from: ScheduleLightPresetSelectionItemViewModelFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lbd/e;", "Lbd/b;", "", FirebaseAnalytics.Param.INDEX, "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends b {
    @Override // bd.a, bd.c
    public LightPresetSelectionItemViewModel a(int index) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel = new LightPresetSelectionItemViewModel(null, String.valueOf(index), false, false, false, h.shape_preset_circle, 0, false, null, false, 989, null);
        lightPresetSelectionItemViewModel.q(false);
        return lightPresetSelectionItemViewModel;
    }
}
