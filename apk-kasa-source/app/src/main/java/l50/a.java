package l50;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.request.GetDownloadRequest;
import com.tplink.libtpcommonstream.stream.control.request.GetPlaybackRequest;
import com.tplink.libtpcommonstream.stream.control.request.GetPreviewRequest;
import com.tplink.libtpcommonstream.stream.control.request.GetTalkRequest;
import com.tplink.libtpcommonstream.stream.control.request.GetUsrAudioRequest;
import com.tplink.libtpcommonstream.stream.control.request.param.GetDownloadParams;
import com.tplink.libtpcommonstream.stream.control.request.param.GetPreviewParams;
import com.tplink.libtpcommonstream.stream.control.request.param.GetTalkParams;
import com.tplink.libtpcommonstream.stream.control.request.param.GetUsrAudioParams;
import com.tplink.libtpcommonstream.stream.control.request.param.GetVodParams;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: RequestParamsUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(int clientId, int mediaType, String startTime, int seq) {
        GetDownloadParams getDownloadParams = new GetDownloadParams();
        getDownloadParams.setChannels(Collections.singletonList(0));
        getDownloadParams.setClientId(clientId);
        getDownloadParams.setMediaType(Integer.valueOf(mediaType));
        getDownloadParams.setStartTime(startTime);
        GetDownloadRequest getDownloadRequest = new GetDownloadRequest();
        getDownloadRequest.setDownload(getDownloadParams);
        StreamControlRequest streamControlRequest = new StreamControlRequest(getDownloadRequest);
        streamControlRequest.setSeq(seq);
        return b.d(streamControlRequest);
    }

    public static String b(int clientId, String scale, @NonNull int[] eventType, long startTime, long endTime, int seq) {
        GetVodParams getVodParams = new GetVodParams();
        getVodParams.setChannels(Collections.singletonList(0));
        getVodParams.setClientId(clientId);
        getVodParams.setScale(scale);
        ArrayList arrayList = new ArrayList();
        for (int i11 : eventType) {
            arrayList.add(Integer.valueOf(i11));
        }
        getVodParams.setEventType(arrayList);
        getVodParams.setFilter(Boolean.valueOf(!arrayList.isEmpty()));
        if (startTime <= 0) {
            return null;
        }
        getVodParams.setStartTime(String.valueOf(startTime));
        if (endTime > 0) {
            getVodParams.setEndTime(String.valueOf(endTime));
        }
        GetPlaybackRequest getPlaybackRequest = new GetPlaybackRequest();
        getPlaybackRequest.setPlayback(getVodParams);
        StreamControlRequest streamControlRequest = new StreamControlRequest(getPlaybackRequest);
        streamControlRequest.setSeq(seq);
        return b.d(streamControlRequest);
    }

    public static String c(String deviceIdMD5, BitStreamType bitStreamType, String audio, int seq) {
        return d(deviceIdMD5, bitStreamType, audio, null, seq);
    }

    public static String d(String deviceIdMD5, BitStreamType bitStreamType, String audio, @Nullable String deviceId, int seq) {
        GetPreviewParams getPreviewParams = new GetPreviewParams();
        getPreviewParams.setChannels(Collections.singletonList(0));
        if (bitStreamType == null) {
            bitStreamType = n40.a.b(deviceIdMD5);
        }
        if (audio == null) {
            audio = "default";
        }
        getPreviewParams.setResolutions(Collections.singletonList(bitStreamType.getValue()));
        getPreviewParams.setAudio(Collections.singletonList(audio));
        getPreviewParams.setDeviceId(deviceId);
        GetPreviewRequest getPreviewRequest = new GetPreviewRequest();
        getPreviewRequest.setPreview(getPreviewParams);
        StreamControlRequest streamControlRequest = new StreamControlRequest(getPreviewRequest);
        streamControlRequest.setSeq(seq);
        return b.d(streamControlRequest);
    }

    public static String e(String deviceIdMD5, String mode, @Nullable String deviceId, @Nullable String playerId, int seq) {
        GetTalkParams getTalkParams = new GetTalkParams();
        getTalkParams.setMode(mode);
        getTalkParams.setDeviceId(deviceId);
        getTalkParams.setPlayerId(playerId);
        GetTalkRequest getTalkRequest = new GetTalkRequest();
        getTalkRequest.setTalk(getTalkParams);
        StreamControlRequest streamControlRequest = new StreamControlRequest(getTalkRequest);
        streamControlRequest.setSeq(seq);
        return b.d(streamControlRequest);
    }

    public static String f(int clientId, int mediaType, long startTime, long endTime, int[] eventType, int seq) {
        GetDownloadParams getDownloadParams = new GetDownloadParams();
        getDownloadParams.setChannels(Collections.singletonList(0));
        getDownloadParams.setClientId(clientId);
        getDownloadParams.setMediaType(Integer.valueOf(mediaType));
        getDownloadParams.setStartTime(startTime + "");
        getDownloadParams.setEndTime(endTime + "");
        getDownloadParams.setEventType(eventType);
        GetDownloadRequest getDownloadRequest = new GetDownloadRequest();
        getDownloadRequest.setDownload(getDownloadParams);
        StreamControlRequest streamControlRequest = new StreamControlRequest(getDownloadRequest);
        streamControlRequest.setSeq(seq);
        return b.d(streamControlRequest);
    }

    public static String g(String name, String type, String audioID, int seq) {
        GetUsrAudioParams getUsrAudioParams = new GetUsrAudioParams(name, type);
        getUsrAudioParams.setAudioID(audioID);
        GetUsrAudioRequest getUsrAudioRequest = new GetUsrAudioRequest();
        getUsrAudioRequest.setUsrDefAudio(getUsrAudioParams);
        StreamControlRequest streamControlRequest = new StreamControlRequest(getUsrAudioRequest);
        streamControlRequest.setSeq(seq);
        return b.d(streamControlRequest);
    }
}
