package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewItemViewModel;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0016\u0010\u000b\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0016\u0010\f\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H&J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/d;", "Lcom/tplink/hellotp/ui/mvp/c;", "", PreviewAudio.AUDIO_ENABLE, "Lpf0/j;", "N0", "z0", "", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "overviewViewModels", "g4", "ye", "rg", "shouldLoad", "g", "", "presetIndex", "V0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface d extends com.tplink.hellotp.ui.mvp.c {
    void N0(boolean z11);

    void V0(int i11);

    void g(boolean z11);

    void g4(List<ActivityZoneOverviewItemViewModel> list);

    void rg(List<ActivityZoneOverviewItemViewModel> list);

    void ye(List<ActivityZoneOverviewItemViewModel> list);

    void z0(boolean z11);
}
