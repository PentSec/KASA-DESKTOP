package ff;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lff/a;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lff/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "presetIndex", "Lpf0/j;", "d", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)V", "O", ExifInterface.LATITUDE_SOUTH, "t", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void O(DeviceContext deviceContext, Integer presetIndex);

    void S(DeviceContext deviceContext);

    void d(DeviceContext deviceContext, Integer presetIndex);

    void t(DeviceContext deviceContext);
}
