package com.tplink.libtpnetwork.IoTNetwork.bean.common;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;

/* JADX INFO: loaded from: classes6.dex */
public class BulbPresetDefine {
    public static final Integer[] DEFAULT_BRIGHTNESS_PRESETS = {100, 75, 50, 25, 5};
    public static final LightStateBean[] DEFAULT_LIGHT_STATE_PRESETS = {new LightStateBean(0, 0, 2700, 100), new LightStateBean(240, 100, 0, 100), new LightStateBean(0, 100, 0, 100), new LightStateBean(120, 100, 0, 100), new LightStateBean(277, 86, 0, 100), new LightStateBean(60, 100, 0, 100), new LightStateBean(300, 100, 0, 100)};
    public static final LightStateBean[] LIGHT_EFFECT_L1_PRESETS = {new LightStateBean(0, 0, 2700, 100), new LightStateBean(321, 99, 0, 100), new LightStateBean(BR.stopTrackingListener, 99, 0, 100), new LightStateBean(6, 97, 0, 100), new LightStateBean(BR.playbackViewModel, 100, 0, 100), new LightStateBean(274, 95, 0, 100), new LightStateBean(48, 100, 0, 100), new LightStateBean(242, 99, 0, 100)};
    public static final LightStateBean[] LIGHT_EFFECT_L2_PRESETS = {new LightStateBean(54, 6, 0, 100), new LightStateBean(19, 39, 0, 100), new LightStateBean(BR.ssid, 52, 0, 100), new LightStateBean(324, 24, 0, 100), new LightStateBean(BR.recordDuration, 34, 0, 100), new LightStateBean(276, 27, 0, 100), new LightStateBean(56, 46, 0, 100), new LightStateBean(BR.viewModel, 36, 0, 100)};
}
