package l50;

import com.google.gson.Gson;
import com.google.gson.c;
import com.google.gson.h;
import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.NotificationEventType;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlResponse;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelLensMaskInfo;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelMotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelPassengerFlowInfo;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelPreviewParams;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelSmartCodecInfo;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelStreamStatus;
import com.tplink.libtpcommonstream.stream.control.notification.DeviceLockedInfo;
import com.tplink.libtpcommonstream.stream.control.notification.DevicePatrolAction;
import com.tplink.libtpcommonstream.stream.control.notification.DevicePatrolPoint;
import com.tplink.libtpcommonstream.stream.control.notification.InternalError;
import com.tplink.libtpcommonstream.stream.control.notification.PanoramicViewInfo;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplink.libtpcommonstream.stream.control.notification.StreamMainBitrate;
import com.tplink.libtpcommonstream.stream.control.notification.StreamResolution;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.notification.UnsupportAudio;
import com.tplink.libtpcommonstream.stream.control.notification.UsrAudioInfo;
import com.tplink.libtpcommonstream.stream.control.notification.WhiteLampInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: StreamPayloadUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Class> f81729a;

    static {
        HashMap map = new HashMap();
        f81729a = map;
        map.put(NotificationEventType.EVENT_TYPE_STREAM_STATUS, StreamStatus.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_STREAM_SEQ, UsrAudioInfo.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_STREAM_FINISH, StreamFinish.class);
        f81729a.put("internal_error", InternalError.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_CHANNEL_PREVIEW, ChannelPreviewParams.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_CHANNEL_STATUS, ChannelStreamStatus.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_CHANNEL_LENS_MASK, ChannelLensMaskInfo.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_CHANNEL_SMART_CODEC, ChannelSmartCodecInfo.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_CHANNEL_PASSENGER, ChannelPassengerFlowInfo.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_MOTOR_STATUS, ChannelMotorStatus.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_UNSUPPORT_AUDIO, UnsupportAudio.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_DEVICE_LOCKED, DeviceLockedInfo.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_WHITE_LAMP_STATUS, WhiteLampInfo.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_PATROL_ACTION, DevicePatrolAction.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_PATROL_POINT, DevicePatrolPoint.class);
        f81729a.put(NotificationEventType.EVENT_TYPE_PANORAMIC_VIEW, PanoramicViewInfo.class);
        f81729a.put(NotificationEventType.EVENT_STREAM_RESOLUTION, StreamResolution.class);
        f81729a.put(NotificationEventType.EVENT_MAIN_BITRATE, StreamMainBitrate.class);
    }

    public static <T> T a(h hVar, Class<T> cls) {
        return (T) f().g(hVar, cls);
    }

    public static <T> T b(String str, Class<T> cls) {
        return (T) f().l(str, cls);
    }

    public static StreamControlNotification<Object> c(CommonPayload commonPayload) {
        if (commonPayload == null || commonPayload.getParams() == null || !StreamControlType.NOTIFICATION.equals(commonPayload.getType())) {
            return null;
        }
        StreamControlNotification<Object> streamControlNotification = (StreamControlNotification) a(commonPayload.getParams(), StreamControlNotification.class);
        if (streamControlNotification.getEventType() == null || !f81729a.containsKey(streamControlNotification.getEventType())) {
            return streamControlNotification;
        }
        return new StreamControlNotification<>(streamControlNotification.getEventType(), a(commonPayload.getParams(), f81729a.get(streamControlNotification.getEventType())));
    }

    public static <T> String d(StreamControlRequest<T> request) {
        return f().v(request, StreamControlRequest.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> StreamControlResponse<T> e(CommonPayload commonPayload, Class<T> cls) {
        StreamControlResponse<T> streamControlResponse = (StreamControlResponse<T>) new StreamControlResponse();
        streamControlResponse.setSeq(commonPayload.getSeq());
        streamControlResponse.setType(commonPayload.getType());
        streamControlResponse.setResult(f().g(commonPayload.getParams(), cls));
        return streamControlResponse;
    }

    public static Gson f() {
        return new c().c().b();
    }
}
