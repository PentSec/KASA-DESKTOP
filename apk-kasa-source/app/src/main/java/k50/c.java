package k50;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpcommonstream.stream.control.request.param.StreamUriParams;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: compiled from: StreamUriParamsUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    @NonNull
    @SuppressLint({"DefaultLocale"})
    public static String a(@Nullable StreamUriParams params) {
        String type;
        String strEncode;
        if (params == null || (type = params.getType()) == null) {
            return "";
        }
        switch (type) {
            case "sdvod":
                if (params.getEventType() == null || params.getEventType().length <= 0) {
                    break;
                } else {
                    com.google.gson.e eVar = new com.google.gson.e();
                    for (int i11 : params.getEventType()) {
                        eVar.p(Integer.valueOf(i11));
                    }
                    try {
                        strEncode = URLEncoder.encode(eVar.toString(), "UTF-8");
                        break;
                    } catch (UnsupportedEncodingException e11) {
                        e11.printStackTrace();
                        strEncode = "[2]";
                    }
                    break;
                }
                break;
            case "usr_def_audio":
                String customName = params.getCustomName();
                try {
                    customName = URLEncoder.encode(customName, "UTF-8");
                    break;
                } catch (UnsupportedEncodingException e12) {
                    e12.printStackTrace();
                }
                if (TextUtils.isEmpty(params.getAudioID())) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return "";
    }

    public static StreamUriParams b(String deviceId, String playerId, String mode) {
        StreamUriParams streamUriParams = new StreamUriParams();
        streamUriParams.setDeviceId(deviceId);
        streamUriParams.setType(UriStreamType.TALK);
        streamUriParams.setPlayerId(playerId);
        streamUriParams.setMode(mode);
        return streamUriParams;
    }

    public static StreamUriParams c(String deviceId, String playerId) {
        StreamUriParams streamUriParams = new StreamUriParams();
        streamUriParams.setDeviceId(deviceId);
        streamUriParams.setType(UriStreamType.SD_DOWNLOAD);
        streamUriParams.setPlayerId(playerId);
        streamUriParams.setMediaType(2);
        return streamUriParams;
    }

    public static StreamUriParams d(String deviceId, @Nullable BitStreamType bitStreamType) {
        if (bitStreamType == null) {
            bitStreamType = n40.a.b(v70.c.c(deviceId));
        }
        StreamUriParams streamUriParams = new StreamUriParams();
        streamUriParams.setDeviceId(deviceId);
        streamUriParams.setType(UriStreamType.PREVIEW);
        streamUriParams.setResolution(bitStreamType.getValue());
        return streamUriParams;
    }

    public static StreamUriParams e(String deviceId, String playerId, String audioType, String name, String audioID) {
        StreamUriParams streamUriParams = new StreamUriParams();
        streamUriParams.setDeviceId(deviceId);
        streamUriParams.setType(UriStreamType.USR_DEF_AUDIO);
        streamUriParams.setPlayerId(playerId);
        streamUriParams.setAudioType(audioType);
        streamUriParams.setCustomName(name);
        streamUriParams.setAudioID(audioID);
        return streamUriParams;
    }

    public static StreamUriParams f(String deviceId, String playerId, long startTime, long endTime) {
        StreamUriParams streamUriParams = new StreamUriParams();
        streamUriParams.setDeviceId(deviceId);
        streamUriParams.setType(UriStreamType.SD_DOWNLOAD);
        streamUriParams.setPlayerId(playerId);
        streamUriParams.setStartTime(startTime);
        streamUriParams.setEndTime(endTime);
        streamUriParams.setMediaType(0);
        return streamUriParams;
    }

    public static StreamUriParams g(String deviceId, String playerId, long startTime, int[] eventType) {
        StreamUriParams streamUriParams = new StreamUriParams();
        streamUriParams.setDeviceId(deviceId);
        streamUriParams.setType(UriStreamType.SD_VOD);
        streamUriParams.setPlayerId(playerId);
        streamUriParams.setStartTime(startTime);
        streamUriParams.setEventType(eventType);
        return streamUriParams;
    }
}
