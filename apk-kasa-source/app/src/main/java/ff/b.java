package ff;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H&J\u001a\u0010\u0007\u001a\u00020\u00052\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&¨\u0006\u000e"}, d2 = {"Lff/b;", "Lcom/tplink/hellotp/ui/mvp/c;", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "detectAreaList", "Lpf0/j;", "r", "f7", "e3", "Ga", "", PreviewAudio.AUDIO_ENABLE, "N0", "z0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.c {
    void Ga();

    void N0(boolean z11);

    void e3();

    void f7(List<? extends DetectArea> list);

    void r(List<? extends DetectArea> list);

    void z0(boolean z11);
}
