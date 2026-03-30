package ho;

import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraStreamingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bR\u001a\u0010\u0015\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lho/a;", "", "Lcom/tplinkra/camera/network/MediaStreamResponse;", "mediaStreamResponse", "", "e", "d", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "g", "f", "Lcom/tplinkra/iot/devices/camera/impl/CameraDeviceState;", "cameraDeviceState", "Lcom/tplinkra/iot/devices/camera/impl/MediaDataFormat;", "a", "", "b", "", "I", "c", "()I", "ERROR_CVR_TIME_OUT", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f77480a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final int ERROR_CVR_TIME_OUT = FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL;

    private a() {
    }

    public final MediaDataFormat a(CameraDeviceState cameraDeviceState) {
        j.h(cameraDeviceState, "cameraDeviceState");
        Integer audioType = cameraDeviceState.getAudioType();
        return (audioType == null || audioType.intValue() != 2) ? (audioType == null || audioType.intValue() != 3) ? MediaDataFormat.AUDIO_AAC : MediaDataFormat.AUDIO_G711A : MediaDataFormat.AUDIO_G711U;
    }

    public final String b(CameraDeviceState cameraDeviceState) {
        j.h(cameraDeviceState, "cameraDeviceState");
        Integer audioType = cameraDeviceState.getAudioType();
        return (audioType == null || audioType.intValue() != 2) ? (audioType == null || audioType.intValue() != 3) ? "AAC" : "G711" : "G711";
    }

    public final int c() {
        return ERROR_CVR_TIME_OUT;
    }

    public final boolean d(MediaStreamResponse mediaStreamResponse) {
        Integer responseCode;
        return (mediaStreamResponse == null || mediaStreamResponse.getResponseCode() == null || (responseCode = mediaStreamResponse.getResponseCode()) == null || responseCode.intValue() != -40919) ? false : true;
    }

    public final boolean e(MediaStreamResponse mediaStreamResponse) {
        Integer responseCode;
        if (mediaStreamResponse == null || mediaStreamResponse.getResponseCode() == null) {
            return false;
        }
        Integer responseCode2 = mediaStreamResponse.getResponseCode();
        return (responseCode2 != null && responseCode2.intValue() == -20571) || ((responseCode = mediaStreamResponse.getResponseCode()) != null && responseCode.intValue() == -1000);
    }

    public final boolean f(MediaStreamResponse mediaStreamResponse) {
        if (mediaStreamResponse != null && mediaStreamResponse.getResponseCode() != null) {
            Integer responseCode = mediaStreamResponse.getResponseCode();
            int i11 = ERROR_CVR_TIME_OUT;
            if (responseCode != null && responseCode.intValue() == i11) {
                return true;
            }
        }
        return false;
    }

    public final boolean g(MediaData mediaData) {
        Integer timeLeft;
        return (mediaData == null || mediaData.getTimeLeft() == null || (timeLeft = mediaData.getTimeLeft()) == null || timeLeft.intValue() != 0) ? false : true;
    }
}
