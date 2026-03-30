package af;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReviewActivityZoneContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Laf/a;", "Lcom/tplink/hellotp/ui/mvp/b;", "Laf/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "presetIndex", "Lpf0/j;", "d", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)V", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "detectAreaList", "u6", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/util/List;Ljava/lang/Integer;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void d(DeviceContext deviceContext, Integer presetIndex);

    void u6(DeviceContext deviceContext, List<DetectArea> detectAreaList, Integer presetIndex);
}
