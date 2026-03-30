package nf;

import com.tplinkra.iot.devices.camera.DayNightMode;
import com.tplinkra.iot.devices.camera.NightVisionMode;

/* JADX INFO: compiled from: KCNightVisionContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void F6(DayNightMode dayNightMode);

    void T7();

    void getMode();

    void j2(NightVisionMode nightVisionMode);
}
