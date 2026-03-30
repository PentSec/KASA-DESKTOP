package com.tplink.hellotp.features.devicesettings.camera.cvrsettings;

import androidx.core.app.NotificationCompat;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.features.devicesettings.camera.cvrsettings.c;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraCVRSettingContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/b;", "Lcom/tplink/hellotp/ui/mvp/c;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/c$a;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "Gg", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "sdCardStatus", "B4", "", NotificationCompat.CATEGORY_MESSAGE, "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.c {
    void B4(SDCardStatus sDCardStatus);

    void Gg(c.CVRSettingViewState cVRSettingViewState);

    void a(String str);
}
