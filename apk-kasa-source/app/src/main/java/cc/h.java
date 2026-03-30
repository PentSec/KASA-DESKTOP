package cc;

import com.tplinkra.iot.devices.camera.SpotlightTime;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: WhiteLightViewContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u0006H&J\b\u0010\u000e\u001a\u00020\u0006H&¨\u0006\u000f"}, d2 = {"Lcc/h;", "Lcom/tplink/hellotp/ui/mvp/c;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "forceTimeLeft", "Lpf0/j;", "p7", "Lcom/tplinkra/iot/devices/camera/SpotlightTime;", "time", "Tf", "setForceLampStateSucceed", "setForceLampStateFailed", "getLampStateFailed", "Yd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface h extends com.tplink.hellotp.ui.mvp.c {
    void Tf(SpotlightTime spotlightTime);

    void Yd();

    void getLampStateFailed();

    void p7(boolean z11, int i11);

    void setForceLampStateFailed();

    void setForceLampStateSucceed(boolean z11);
}
