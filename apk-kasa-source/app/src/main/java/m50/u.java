package m50;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.PatrolAction;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlResponse;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelLensMaskInfo;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelMotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.DeviceLockedInfo;
import com.tplink.libtpcommonstream.stream.control.notification.DevicePatrolAction;
import com.tplink.libtpcommonstream.stream.control.notification.DevicePatrolPoint;
import com.tplink.libtpcommonstream.stream.control.notification.MotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplink.libtpcommonstream.stream.control.notification.StreamMainBitrate;
import com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback;
import com.tplink.libtpcommonstream.stream.control.notification.StreamResolution;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.notification.WhiteLampInfo;
import com.tplink.libtpcommonstream.stream.control.request.DoChangeResolutionsRequest;
import com.tplink.libtpcommonstream.stream.control.request.DoPlayParams;
import com.tplink.libtpcommonstream.stream.control.request.DoPlayRequest;
import com.tplink.libtpcommonstream.stream.control.request.GetDownloadRequest;
import com.tplink.libtpcommonstream.stream.control.request.GetPlaybackRequest;
import com.tplink.libtpcommonstream.stream.control.request.param.GetDownloadParams;
import com.tplink.libtpcommonstream.stream.control.request.param.GetPreviewParams;
import com.tplink.libtpcommonstream.stream.control.request.param.GetVodParams;
import com.tplink.libtpcommonstream.stream.control.response.DoPlayResponse;
import com.tplink.libtpcommonstream.stream.control.response.GetDownloadResponse;
import com.tplink.libtpcommonstream.stream.control.response.GetPlaybackResponse;
import com.tplink.libtpcommonstream.stream.control.response.GetPreviewResponse;
import com.tplink.libtpcommonstream.stream.control.response.Response;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: StreamControlClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class u implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f82545c = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, ze0.r<CommonPayload>> f82546a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StreamNotificationCallback f82547b;

    public u() {
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(final String deviceIdMD5, final DevicePatrolPoint point, Integer integer) throws Exception {
        this.f82547b.updatePatrolPoint(deviceIdMD5, point.getPatrolPointIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(final String deviceIdMD5, final StreamResolution resolution, Integer integer) throws Exception {
        this.f82547b.onStreamResolutionChange(deviceIdMD5, resolution.getResolution());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(final String deviceIdMD5, final StreamMainBitrate bitrate, Integer integer) throws Exception {
        this.f82547b.onStreamBitrateChange(deviceIdMD5, bitrate.getValue(), bitrate.getReason());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(final String deviceIdMD5, final boolean lenMaskStatus, Integer integer) throws Exception {
        this.f82547b.onReceiveLensMaskInfo(deviceIdMD5, lenMaskStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(final String deviceIdMD5, String s11) throws Exception {
        MotorStatus motorStatus = MotorStatus.MOVING;
        if (motorStatus.getValue().equals(s11)) {
            this.f82547b.onReceiveMotorStatus(deviceIdMD5, motorStatus);
        } else {
            this.f82547b.onReceiveMotorStatus(deviceIdMD5, MotorStatus.IDLE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(final String deviceIdMD5, final StreamFinish streamFinish, Integer integer) throws Exception {
        this.f82547b.onReceiveStreamFinish(deviceIdMD5, streamFinish.getReason());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(final String deviceIdMD5, final StreamControlNotification notification, Integer integer) throws Exception {
        this.f82547b.onReceiveStreamStatus(deviceIdMD5, (StreamStatus) notification.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(final String deviceIdMD5, final DeviceLockedInfo deviceLockedInfo, Integer integer) throws Exception {
        this.f82547b.onReceiveDeviceLockedInfo(deviceIdMD5, deviceLockedInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(final String seq, ze0.r emitter) throws Exception {
        v70.d.c("StreamControlClient", "sssssssseq:: " + seq);
        this.f82546a.put(seq, emitter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t J(final Class clazz, CommonPayload commonPayload) throws Exception {
        return ze0.q.h0(l50.b.e(commonPayload, clazz));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t K(final Class clazz, CommonPayload commonPayload) throws Exception {
        return ze0.q.h0(l50.b.e(commonPayload, clazz));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String L(final k50.b connection, StreamControlRequest request1) throws Exception {
        request1.setSeq(w());
        String strD = l50.b.d(request1);
        v70.d.c("StreamControlClient", "" + strD);
        if (connection == null) {
            throw new Exception("connection nil");
        }
        connection.o(strD);
        v70.d.c("StreamControlClient", "seq:: " + request1.getSeq() + "");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("connection ");
        sb2.append(connection.e());
        v70.d.c("StreamControlClient", sb2.toString());
        return request1.getSeq() + "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t M(final String seq) throws Exception {
        return ze0.q.o(new ze0.s() { // from class: m50.k
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f82517a.I(seq, rVar);
            }
        });
    }

    private <T, R> ze0.q<StreamControlResponse<R>> N(StreamControlRequest<T> streamControlRequest, final Class<R> cls, k50.b bVar) {
        return P(streamControlRequest, bVar, 15L).P(new df0.l() { // from class: m50.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return u.K(cls, (CommonPayload) obj);
            }
        }).R0(jf0.a.c());
    }

    private <T, R> ze0.q<StreamControlResponse<R>> O(StreamControlRequest<T> streamControlRequest, final Class<R> cls, k50.b bVar, int i11) {
        return P(streamControlRequest, bVar, i11).P(new df0.l() { // from class: m50.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return u.J(cls, (CommonPayload) obj);
            }
        }).R0(jf0.a.c());
    }

    private ze0.q<CommonPayload> P(StreamControlRequest request, final k50.b connection, long timeout) {
        return ze0.q.h0(request).i0(new df0.l() { // from class: m50.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f82514a.L(connection, (StreamControlRequest) obj);
            }
        }).P(new df0.l() { // from class: m50.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f82516a.M((String) obj);
            }
        }).d1(timeout, TimeUnit.SECONDS, ze0.q.h0(v()));
    }

    private CommonPayload v() {
        CommonPayload commonPayload = new CommonPayload();
        commonPayload.setType(StreamControlType.RESPONSE);
        Response response = new Response();
        response.setErrorCode(-2);
        commonPayload.setParams(l50.b.f().A(response));
        return commonPayload;
    }

    private int w() {
        int i11 = f82545c;
        f82545c = i11 + 1;
        return i11;
    }

    private void x(final String deviceIdMD5, final StreamControlNotification<Object> notification) {
        String eventType = notification.getEventType();
        if (this.f82547b == null) {
        }
        eventType.hashCode();
        switch (eventType) {
            case "patrol_point":
                final DevicePatrolPoint devicePatrolPoint = (DevicePatrolPoint) notification.getResult();
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.r
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82536a.A(deviceIdMD5, devicePatrolPoint, (Integer) obj);
                    }
                });
                break;
            case "device_locked":
                final DeviceLockedInfo deviceLockedInfo = (DeviceLockedInfo) notification.getResult();
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.o
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82527a.H(deviceIdMD5, deviceLockedInfo, (Integer) obj);
                    }
                });
                break;
            case "change_main_bitrate":
                final StreamMainBitrate streamMainBitrate = (StreamMainBitrate) notification.getResult();
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.t
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82542a.C(deviceIdMD5, streamMainBitrate, (Integer) obj);
                    }
                });
                break;
            case "patrol_action":
                final DevicePatrolAction devicePatrolAction = (DevicePatrolAction) notification.getResult();
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.q
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82533a.z(deviceIdMD5, devicePatrolAction, (Integer) obj);
                    }
                });
                break;
            case "channel_motor_status":
                List<String> status = ((ChannelMotorStatus) notification.getResult()).getStatus();
                if (status != null && !status.isEmpty()) {
                    ze0.q.h0(status.get(0)).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.l
                        @Override // df0.g
                        public final void accept(Object obj) throws Exception {
                            this.f82519a.E(deviceIdMD5, (String) obj);
                        }
                    });
                    break;
                }
                break;
            case "stream_finish":
                final StreamFinish streamFinish = (StreamFinish) notification.getResult();
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.m
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82521a.F(deviceIdMD5, streamFinish, (Integer) obj);
                    }
                });
                break;
            case "stream_resolution":
                final StreamResolution streamResolution = (StreamResolution) notification.getResult();
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.s
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82539a.B(deviceIdMD5, streamResolution, (Integer) obj);
                    }
                });
                break;
            case "stream_status":
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.n
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82524a.G(deviceIdMD5, notification, (Integer) obj);
                    }
                });
                break;
            case "channel_lens_mask_info":
                final boolean zEquals = "on".equals(((ChannelLensMaskInfo) notification.getResult()).getEnabled());
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.b
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82509a.D(deviceIdMD5, zEquals, (Integer) obj);
                    }
                });
                break;
            case "lamp_status":
                final WhiteLampInfo whiteLampInfo = (WhiteLampInfo) notification.getResult();
                ze0.q.h0(1).o0(bf0.a.a()).M0(new df0.g() { // from class: m50.p
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f82530a.y(deviceIdMD5, whiteLampInfo, (Integer) obj);
                    }
                });
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(final String deviceIdMD5, final WhiteLampInfo whiteLampInfo, Integer integer) throws Exception {
        this.f82547b.onReceiveWhiteLampInfo(deviceIdMD5, whiteLampInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(final String deviceIdMD5, final DevicePatrolAction action, Integer integer) throws Exception {
        this.f82547b.updatePatrolAction(deviceIdMD5, PatrolAction.PATROLLING.equals(action.getPatrolAction()));
    }

    public void Q() {
        f82545c = 1;
        v70.d.c("StreamControlClient", "resetSequence ");
        v70.d.c("StreamControlClient", "mObservableMap size " + this.f82546a.size());
        this.f82546a.clear();
    }

    public ze0.q<GetDownloadResponse> R(k50.b connection, int clientId, int mediaType, String startTime) {
        GetDownloadParams getDownloadParams = new GetDownloadParams();
        getDownloadParams.setChannels(Collections.singletonList(0));
        getDownloadParams.setClientId(clientId);
        getDownloadParams.setMediaType(Integer.valueOf(mediaType));
        getDownloadParams.setStartTime(startTime);
        GetDownloadRequest getDownloadRequest = new GetDownloadRequest();
        getDownloadRequest.setDownload(getDownloadParams);
        return N(new StreamControlRequest(getDownloadRequest), GetDownloadResponse.class, connection).i0(new d());
    }

    public ze0.q<GetDownloadResponse> S(k50.b connection, int clientId, int mediaType, long startTime, long endTime, int[] eventType) {
        GetDownloadParams getDownloadParams = new GetDownloadParams();
        getDownloadParams.setChannels(Collections.singletonList(0));
        getDownloadParams.setClientId(clientId);
        getDownloadParams.setMediaType(Integer.valueOf(mediaType));
        getDownloadParams.setStartTime(startTime + "");
        getDownloadParams.setEndTime(endTime + "");
        getDownloadParams.setEventType(eventType);
        GetDownloadRequest getDownloadRequest = new GetDownloadRequest();
        getDownloadRequest.setDownload(getDownloadParams);
        return N(new StreamControlRequest(getDownloadRequest), GetDownloadResponse.class, connection).i0(new d());
    }

    public void T(StreamNotificationCallback notificationCallback) {
        this.f82547b = notificationCallback;
    }

    @Override // m50.a
    public void a(CommonPayload commonPayload) {
        String str = commonPayload.getSeq() + "";
        v70.d.c("StreamControlClient", "onReceiveResponse seq " + str);
        ze0.r<CommonPayload> rVar = this.f82546a.get(str);
        if (rVar != null) {
            this.f82546a.remove(str);
            rVar.onNext(commonPayload);
            rVar.onComplete();
        }
        v70.d.c("StreamControlClient", "onReceiveResponse mObservableMap " + this.f82546a.size());
    }

    @Override // m50.a
    public void b(String deviceIdMD5, StreamControlNotification<Object> notification) {
        x(deviceIdMD5, notification);
    }

    @Override // m50.a
    public int c() {
        return w();
    }

    public ze0.q<DoPlayResponse> s(k50.b connection, String scale, long startTime, long endTime) {
        DoPlayParams doPlayParams = new DoPlayParams();
        doPlayParams.setScale(scale);
        if (startTime <= 0) {
            return ze0.q.L(new Exception("playback start time must invalid"));
        }
        doPlayParams.setStartTime(String.valueOf(startTime));
        if (endTime > 0) {
            doPlayParams.setEndTime(String.valueOf(endTime));
        }
        DoPlayRequest doPlayRequest = new DoPlayRequest();
        doPlayRequest.setPlay(doPlayParams);
        return N(new StreamControlRequest(doPlayRequest), DoPlayResponse.class, connection).i0(new df0.l() { // from class: m50.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return (DoPlayResponse) ((StreamControlResponse) obj).getResult();
            }
        });
    }

    public ze0.q<Response> t(k50.b connection, String deviceIdMD5, BitStreamType bitStreamType, String audio) {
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
        DoChangeResolutionsRequest doChangeResolutionsRequest = new DoChangeResolutionsRequest();
        doChangeResolutionsRequest.setChangeResolutions(getPreviewParams);
        return O(new StreamControlRequest(doChangeResolutionsRequest), GetPreviewResponse.class, connection, 30).i0(new df0.l() { // from class: m50.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return (Response) ((StreamControlResponse) obj).getResult();
            }
        });
    }

    public ze0.q<GetPlaybackResponse> u(k50.b connection, String deviceIdMD5, int userId, String scale, long startTime, long endTime, @NonNull int[] eventType) {
        GetVodParams getVodParams = new GetVodParams();
        getVodParams.setClientId(userId);
        getVodParams.setScale(scale);
        if (startTime <= 0) {
            return ze0.q.L(new Exception("playback start time must invalid"));
        }
        getVodParams.setStartTime(String.valueOf(startTime));
        if (endTime > 0) {
            getVodParams.setEndTime(String.valueOf(endTime));
        }
        if (eventType.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 : eventType) {
                arrayList.add(Integer.valueOf(i11));
            }
            getVodParams.setEventType(arrayList);
            getVodParams.setFilter(Boolean.valueOf(!arrayList.isEmpty()));
        }
        GetPlaybackRequest getPlaybackRequest = new GetPlaybackRequest();
        getPlaybackRequest.setPlayback(getVodParams);
        return N(new StreamControlRequest(getPlaybackRequest), GetPlaybackResponse.class, connection).i0(new df0.l() { // from class: m50.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return (GetPlaybackResponse) ((StreamControlResponse) obj).getResult();
            }
        });
    }
}
