package u70;

import android.text.TextUtils;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.NotificationEventType;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelLensMaskInfo;
import com.tplink.libtpcommonstream.stream.control.notification.ChannelMotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.MotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.PanoramicViewInfo;
import com.tplink.libtpcommonstream.stream.control.request.DoStopRequest;
import com.tplink.libtpcommonstream.stream.control.response.GetPreviewResponse;
import com.tplink.libtpmediakitutility.GenKey;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpmediastatistics.StatisticsManager;
import com.tplink.libtpmediastatistics.StatisticsStreamType;
import com.tplink.libtpmediastatistics.StopReason;
import com.tplink.libtpmediastatistics.stat.BasicConnInfo;
import com.tplink.libtpmediastatistics.stat.StatInstance;
import com.tplink.libtpmediastatistics.stat.StatStreamType;
import com.tplink.libtpmediastatistics.vo.ConnectionInfoVO;
import com.tplink.libtpmediastatistics.vo.OnceConnectionVO;
import com.tplink.libtpstreamconnectionsocket.http.EncryptException;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: LiveStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends k50.b {
    protected final String A;
    protected final String B;
    protected BitStreamType H;
    protected boolean I;
    protected long L;
    protected long M;
    protected long P;
    protected boolean Q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected List<a> f90676v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected d f90677w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected m50.a f90678x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected Future<Boolean> f90679y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f90675s = "LiveStreamConnection";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected volatile boolean f90680z = true;

    public b(String requestPreview, String vgaPreview, BitStreamType bitStreamType) {
        this.A = requestPreview;
        this.B = vgaPreview;
        this.f80610r = null;
        this.H = bitStreamType;
        if (BitStreamType.MINOR_VGA == bitStreamType) {
            this.I = false;
        } else {
            this.I = true;
        }
        this.L = 0L;
    }

    protected void A(String deviceIdMD5, boolean isRunning) {
        List<a> list = this.f90676v;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().d(deviceIdMD5, isRunning);
            }
        }
    }

    protected void B(String deviceIdMD5, BitStreamType bitStreamType) {
        List<a> list = this.f90676v;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().h(deviceIdMD5, bitStreamType);
            }
        }
    }

    protected void C(String deviceIdMD5, int connectType) {
        List<a> list = this.f90676v;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(deviceIdMD5, connectType);
            }
        }
    }

    protected void D(String deviceIdMD5, byte[] rawData, int connectionType) {
        List<a> list = this.f90676v;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().f(deviceIdMD5, rawData, connectionType);
            }
        }
    }

    protected void E(String deviceIdMD5, BitStreamType bitStreamType) {
        List<a> list = this.f90676v;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().c(deviceIdMD5, bitStreamType);
            }
        }
    }

    protected void F(String deviceIdMD5, Exception e11) {
        List<a> list = this.f90676v;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().b(deviceIdMD5, e11);
            }
        }
    }

    protected void G() throws Exception {
        BasicConnInfo basicConnInfo;
        if (!TextUtils.isEmpty(this.A)) {
            if (BitStreamType.MAIN_HD == this.H) {
                v70.d.c(this.f90675s, "requestPreview " + this.A + " contentType " + e());
                this.f80609q.u(this.A, null);
            } else {
                v70.d.c(this.f90675s, "vgaPreview " + this.B + " contentType " + e());
                this.f80609q.u(this.B, null);
            }
        }
        while (this.f90680z) {
            this.f80609q.h();
            if (this.L > 0 && System.currentTimeMillis() - this.L >= AbstractTrafficShapingHandler.DEFAULT_MAX_TIME) {
                v70.d.c(this.f90675s, "retry vga timeout in " + e());
                d dVar = this.f90677w;
                if (dVar != null) {
                    dVar.o(this.f80598a, this.f80602e, false, new MediaException(-2, "retry vga timeout"));
                }
            }
            Map<String, String> mapP = this.f80609q.p();
            if (mapP.size() != 0) {
                if (this.f80604g && this.f80606k) {
                    this.f80605i = true;
                    this.f80604g = false;
                    if (this.f90677w != null) {
                        v70.d.c(this.f90675s, "liveStreamConnectionSuccess  contype " + e());
                        this.f90677w.a(this.f80598a, g(), e());
                    }
                    C(this.f80598a, e());
                    B(this.f80598a, this.H);
                }
                if (mapP.containsKey("Content-Type")) {
                    String str = mapP.get("Content-Type");
                    mapP.get(SSLClient.X_SESSION_ID);
                    boolean z11 = mapP.containsKey(SSLClient.X_IF_ENCRYPT) && "1".equals(mapP.get(SSLClient.X_IF_ENCRYPT));
                    if ("video/mp2t".equals(str)) {
                        if (this.L > 0) {
                            this.L = 0L;
                        }
                        this.f80606k = true;
                        if (this.f80604g && (basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f80598a, StatStreamType.PREVIEW)) != null && (basicConnInfo.getSucType() == null || basicConnInfo.getSucType().intValue() <= StatInstance.getSucType(e()))) {
                            basicConnInfo.setGetDataTime(Long.valueOf(System.currentTimeMillis()));
                        }
                        byte[] bArrN = this.f80609q.n();
                        if (z11) {
                            bArrN = b(bArrN);
                        }
                        if (this.f80610r != null) {
                            D(this.f80598a, bArrN, this.f80602e);
                        }
                    } else if (HttpHeaders.Values.APPLICATION_JSON.equals(str)) {
                        byte[] bArrN2 = this.f80609q.n();
                        if (z11) {
                            bArrN2 = b(bArrN2);
                        }
                        String str2 = new String(bArrN2);
                        v70.d.c(this.f90675s, "payload: " + str2);
                        CommonPayload commonPayload = (CommonPayload) l50.b.b(str2, CommonPayload.class);
                        if (StreamControlType.NOTIFICATION.equals(commonPayload.getType())) {
                            StreamControlNotification<Object> streamControlNotificationC = l50.b.c(commonPayload);
                            if (streamControlNotificationC != null && this.f90678x != null) {
                                v70.d.c(this.f90675s, "event type " + streamControlNotificationC.getEventType());
                                this.f90678x.b(this.f80598a, streamControlNotificationC);
                            }
                            if (streamControlNotificationC != null && NotificationEventType.EVENT_TYPE_MOTOR_STATUS.equals(streamControlNotificationC.getEventType())) {
                                List<String> status = ((ChannelMotorStatus) streamControlNotificationC.getResult()).getStatus();
                                if (status != null && !status.isEmpty()) {
                                    A(this.f80598a, MotorStatus.MOVING.getValue().equals(status.get(0)));
                                }
                            } else if (streamControlNotificationC != null && NotificationEventType.EVENT_TYPE_PANORAMIC_VIEW.equals(streamControlNotificationC.getEventType())) {
                                PanoramicViewInfo panoramicViewInfo = (PanoramicViewInfo) streamControlNotificationC.getResult();
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(376);
                                byteBufferAllocate.put((byte) 71);
                                byteBufferAllocate.put((byte) 31);
                                byteBufferAllocate.put((byte) -1);
                                byteBufferAllocate.put((byte) 16);
                                byteBufferAllocate.put((byte) 17);
                                byteBufferAllocate.put((byte) panoramicViewInfo.getIndexValue());
                                byteBufferAllocate.position(BR.sortMode);
                                byteBufferAllocate.put((byte) 71);
                                byteBufferAllocate.put((byte) 31);
                                byteBufferAllocate.put((byte) -1);
                                byteBufferAllocate.put((byte) 16);
                                D(this.f80598a, byteBufferAllocate.array(), this.f80602e);
                            } else if (streamControlNotificationC != null && NotificationEventType.EVENT_TYPE_CHANNEL_LENS_MASK.equals(streamControlNotificationC.getEventType())) {
                                z(this.f80598a, "on".equals(((ChannelLensMaskInfo) streamControlNotificationC.getResult()).getEnabled()));
                            }
                        } else if (StreamControlType.RESPONSE.equals(commonPayload.getType())) {
                            if (this.f80610r == null) {
                                GetPreviewResponse getPreviewResponse = (GetPreviewResponse) l50.b.e(commonPayload, GetPreviewResponse.class).getResult();
                                if (getPreviewResponse.getErrorCode() == 0 && !TextUtils.isEmpty(getPreviewResponse.getSessionId())) {
                                    O(getPreviewResponse.getSessionId());
                                } else if (getPreviewResponse.getErrorCode() == -52405) {
                                    if (!this.I || TextUtils.isEmpty(this.B)) {
                                        d dVar2 = this.f90677w;
                                        if (dVar2 != null) {
                                            dVar2.o(this.f80598a, this.f80602e, false, new MediaException(-52405, "need too try use vga"));
                                        }
                                    } else {
                                        this.I = false;
                                        this.L = System.currentTimeMillis();
                                        BitStreamType bitStreamType = BitStreamType.MINOR_VGA;
                                        this.H = bitStreamType;
                                        HashMap map = new HashMap();
                                        map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                                        this.f80609q.E(map, this.B);
                                        v70.d.c(this.f90675s, "vgaPreview " + this.B + " contentType " + e());
                                        E(this.f80598a, bitStreamType);
                                    }
                                } else if (getPreviewResponse.getErrorCode() == -52419) {
                                    d dVar3 = this.f90677w;
                                    if (dVar3 != null) {
                                        dVar3.o(this.f80598a, this.f80602e, false, new Exception());
                                    }
                                } else {
                                    F(this.f80598a, new Exception("Live Stream Connected session callback error"));
                                }
                            } else {
                                m50.a aVar = this.f90678x;
                                if (aVar != null) {
                                    aVar.a(commonPayload);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void H() {
        v70.d.c(this.f90675s, "设备：" + this.f80598a + "直播流被release()");
        this.f90680z = false;
        this.f90676v = null;
        this.f90677w = null;
        Future<Boolean> future = this.f90679y;
        if (future != null) {
            future.cancel(true);
            this.f90679y = null;
        }
    }

    protected void I() {
        cb0.a aVar = this.f80609q;
        if (aVar != null) {
            aVar.g();
        }
    }

    protected void J() {
        boolean z11 = true;
        if (this.f80609q != null && !TextUtils.isEmpty(this.f80610r)) {
            try {
                int iC = this.f90678x.c();
                StreamControlRequest streamControlRequest = new StreamControlRequest(new DoStopRequest());
                streamControlRequest.setSeq(iC);
                String strD = l50.b.d(streamControlRequest);
                HashMap map = new HashMap();
                map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                map.put(SSLClient.X_SESSION_ID, this.f80610r);
                this.f80609q.K(true);
                this.f80609q.E(map, strD);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (this.f80609q != null) {
            if (l() && !m40.c.G(this.f80598a)) {
                z11 = false;
            }
            try {
                if (this.f80602e == 16 && z11) {
                    this.f80609q.F();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public void K(List<a> callbackList) {
        this.f90676v = callbackList;
    }

    public void L(d exceptionCallBack) {
        this.f90677w = exceptionCallBack;
    }

    public void M(m50.a controlCallback) {
        this.f90678x = controlCallback;
    }

    public void N(Future<Boolean> result) {
        this.f90679y = result;
    }

    public void O(String sessionId) {
        this.f80610r = sessionId;
        v70.d.c(this.f90675s, "sessionId " + sessionId);
        BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f80598a, StatStreamType.PREVIEW);
        if (basicConnInfo != null) {
            if (basicConnInfo.getSucType() == null || basicConnInfo.getSucType().intValue() <= StatInstance.getSucType(e())) {
                basicConnInfo.setSucType(Integer.valueOf(StatInstance.getSucType(e())));
                basicConnInfo.setSucTime(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    @Override // k50.b
    public void o(String command) {
        if (this.f80609q == null || TextUtils.isEmpty(this.A)) {
            return;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.f80610r)) {
            map.put(SSLClient.X_SESSION_ID, this.f80610r);
        }
        this.f80609q.u(command, map);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Boolean call() {
        String str;
        StringBuilder sb2;
        String strF;
        Boolean bool;
        String str2;
        StringBuilder sb3;
        GetPreviewResponse getPreviewResponse;
        v70.d.c(this.f90675s, "设备：" + this.f80598a + "尝试连接LiveStream连接， URL" + this.f80599b + " contype " + e());
        x();
        String strF2 = k40.a.f();
        if (TextUtils.isEmpty(strF2)) {
            strF2 = GenKey.a();
        }
        v70.d.c(this.f90675s, "设备建立直播流：账号：admin 密码：" + strF2 + " contype " + e());
        try {
            try {
                cb0.a aVar = new cb0.a(this.f80599b, this.f80600c);
                this.f80609q = aVar;
                aVar.H(30000);
                this.f80609q.J(15000);
                this.f80609q.I(SSLClient.HTTP_POST);
                this.f80609q.M(d());
                if (17 == e()) {
                    this.f80609q.e(this.f80598a);
                } else {
                    this.f80609q.d();
                }
                strF = m() ? this.f80609q.f("admin", strF2) : "";
                v70.d.c(this.f90675s, "auth " + strF + " contype " + e());
            } catch (MalformedURLException e11) {
                v70.d.c(this.f90675s, "设备：" + this.f80598a + "LiveStream连接异常,发生严重错误，终止播放 " + e11 + " contype " + e());
                F(this.f80598a, e11);
                d dVar = this.f90677w;
                if (dVar != null) {
                    dVar.o(this.f80598a, this.f80602e, false, e11);
                }
                str = this.f90675s;
                sb2 = new StringBuilder();
            } catch (Exception e12) {
                v70.d.e(this.f90675s, "设备：" + this.f80598a + "LiveStream连接异常 Exception " + e12 + " contype " + e());
                if (e12.getMessage() == null || !e12.getMessage().contains("connection abort")) {
                    d dVar2 = this.f90677w;
                    if (dVar2 != null) {
                        dVar2.o(this.f80598a, this.f80602e, true, e12);
                    }
                } else {
                    F(this.f80598a, e12);
                }
                str = this.f90675s;
                sb2 = new StringBuilder();
            }
            if (TextUtils.isEmpty(strF) && m()) {
                d dVar3 = this.f90677w;
                if (dVar3 != null) {
                    dVar3.o(this.f80598a, this.f80602e, true, new Exception());
                }
                bool = Boolean.FALSE;
                str2 = this.f90675s;
                sb3 = new StringBuilder();
            } else {
                boolean z11 = e() == 0;
                v70.d.c(this.f90675s, "skipRespond " + z11 + " contype " + e());
                int iQ = this.f80609q.q(strF, z11);
                v70.d.c(this.f90675s, "code " + iQ + " contype " + e());
                if (iQ == 200) {
                    Map<String, String> mapP = this.f80609q.p();
                    if (mapP.containsKey(SSLClient.KEY_EXCHANGE)) {
                        String str3 = mapP.get(SSLClient.KEY_EXCHANGE);
                        v70.d.c(this.f90675s, "" + str3);
                        h(str3, strF2);
                        this.Q = true;
                    }
                    if (!z11 && l() && (getPreviewResponse = (GetPreviewResponse) l50.b.b(new String(this.f80609q.n()), GetPreviewResponse.class)) != null) {
                        O(getPreviewResponse.getSessionId());
                    }
                }
                if (iQ == 200 || iQ == 204) {
                    v70.d.c(this.f90675s, "设备：" + this.f80598a + " LiveStream连接成功，开始获取直播流数据 contype " + e());
                    G();
                    str = this.f90675s;
                    sb2 = new StringBuilder();
                    sb2.append("设备：");
                    sb2.append(this.f80598a);
                    sb2.append("LiveStream连接终止！ contype ");
                    sb2.append(e());
                    v70.d.c(str, sb2.toString());
                    this.f90680z = false;
                    J();
                    I();
                    y();
                    return Boolean.TRUE;
                }
                v70.d.c(this.f90675s, "设备：" + this.f80598a + "LiveStream连接失败，httpCode：" + iQ + " contype " + e());
                if (iQ == 401) {
                    if (256 == e()) {
                        F(this.f80598a, new Exception(String.valueOf(iQ)));
                    } else {
                        F(this.f80598a, new EncryptException("psw is error"));
                    }
                    d dVar4 = this.f90677w;
                    if (dVar4 != null) {
                        dVar4.o(this.f80598a, this.f80602e, false, new Exception());
                    }
                } else {
                    if (iQ != 503 || z11 || !l()) {
                        throw new IOException();
                    }
                    w(new String(this.f80609q.n()));
                }
                cb0.a aVar2 = this.f80609q;
                if (aVar2 != null) {
                    aVar2.g();
                }
                bool = Boolean.FALSE;
                str2 = this.f90675s;
                sb3 = new StringBuilder();
            }
            sb3.append("设备：");
            sb3.append(this.f80598a);
            sb3.append("LiveStream连接终止！ contype ");
            sb3.append(e());
            v70.d.c(str2, sb3.toString());
            this.f90680z = false;
            J();
            I();
            y();
            return bool;
        } catch (Throwable th2) {
            v70.d.c(this.f90675s, "设备：" + this.f80598a + "LiveStream连接终止！ contype " + e());
            this.f90680z = false;
            J();
            I();
            y();
            throw th2;
        }
    }

    protected void w(String payload) {
        GetPreviewResponse getPreviewResponse = (GetPreviewResponse) l50.b.b(payload, GetPreviewResponse.class);
        int errorCode = getPreviewResponse != null ? getPreviewResponse.getErrorCode() : -1;
        v70.d.c(this.f90675s, "http 503, error code:" + errorCode);
        if (errorCode == -52405) {
            d dVar = this.f90677w;
            if (dVar != null) {
                dVar.o(this.f80598a, this.f80602e, false, new MediaException(-52405, "too many request"));
            }
        } else {
            F(this.f80598a, new MediaException(errorCode, "errorCode:" + errorCode));
        }
        v70.d.c(this.f90675s, "设备：" + this.f80598a + "LiveStream连接失败，errorCode：" + errorCode + " contype " + e());
    }

    protected void x() {
        this.Q = false;
        this.M = System.currentTimeMillis();
    }

    protected void y() {
        if (256 != this.f80602e) {
            this.P = System.currentTimeMillis();
            int i11 = this.f80601d;
            StatisticsStreamType statisticsStreamType = i11 == 1 ? StatisticsStreamType.MIXED : i11 == 3 ? StatisticsStreamType.VIDEO : StatisticsStreamType.AUDIO;
            int iRound = Math.round((r0 - this.M) / 1000.0f);
            OnceConnectionVO andRemoveOnceConnectionVO = StatisticsManager.getInstance().getAndRemoveOnceConnectionVO(StatisticsManager.getInstance().getOnceConnectionCacheKey(this.f80598a, statisticsStreamType, this.f80602e));
            andRemoveOnceConnectionVO.setFlowUsed(this.f80609q.k());
            andRemoveOnceConnectionVO.setWatchTime(iRound);
            if (iRound > 7140) {
                andRemoveOnceConnectionVO.setStopReason(StopReason.RELAY_TIME_LIMIT.value());
            }
            String connectionInfoCacheKey = StatisticsManager.getInstance().getConnectionInfoCacheKey(this.f80598a, statisticsStreamType);
            ConnectionInfoVO connectionInfoVO = StatisticsManager.getInstance().getConnectionInfoVO(connectionInfoCacheKey);
            if (connectionInfoVO == null) {
                connectionInfoVO = new ConnectionInfoVO();
                StatisticsManager.getInstance().insertConnectionInfoVO(connectionInfoCacheKey, connectionInfoVO);
            }
            int i12 = this.f80602e;
            if (i12 == 16) {
                connectionInfoVO.getP2pConnectionVO().addData(andRemoveOnceConnectionVO);
            } else if (i12 == 0) {
                connectionInfoVO.getRelayConnectionVO().addData(andRemoveOnceConnectionVO);
            } else if (i12 == 17) {
                connectionInfoVO.getUpnpConnectionVO().addData(andRemoveOnceConnectionVO);
            }
        }
    }

    protected void z(String deviceIdMD5, boolean isOn) {
        List<a> list = this.f90676v;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().i(deviceIdMD5, isOn);
            }
        }
    }
}
