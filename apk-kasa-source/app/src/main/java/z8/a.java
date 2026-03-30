package z8;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartActionsDeleteDeviceInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0007"}, d2 = {"Lz8/a;", "Lv8/b;", "", "deviceId", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends v8.b {
    p000do.b<IOTResponse<?>> V(String deviceId);
}
