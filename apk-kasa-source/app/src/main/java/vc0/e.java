package vc0;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.NotificationEventType;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.request.DoStopRequest;
import com.tplink.libtpcommonstream.stream.control.response.GetPlaybackResponse;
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
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: VodStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends k50.b {
    protected final String B;
    protected long L;
    protected long M;
    protected boolean P;

    @Nullable
    protected int[] Q;
    protected long W;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Future<Boolean> f91362v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected d f91363w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected g f91364x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected m50.a f91365y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected String f91366z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f91361s = "VodStreamConnection";
    protected volatile boolean H = false;
    protected final Object I = new Object();
    protected volatile boolean A = true;

    public e(String requestPlayback) {
        this.B = requestPlayback;
        this.f80610r = null;
    }

    private void B() {
        d dVar = this.f91363w;
        if (dVar != null) {
            dVar.i(this.f80598a);
        }
    }

    private long x(String longValue) {
        try {
            return Long.parseLong(longValue);
        } catch (Exception unused) {
            return 0L;
        }
    }

    protected void A() {
        if (256 != this.f80602e) {
            this.M = System.currentTimeMillis();
            int iRound = Math.round((r0 - this.L) / 1000.0f);
            StatisticsManager statisticsManager = StatisticsManager.getInstance();
            String str = this.f80598a;
            StatisticsStreamType statisticsStreamType = StatisticsStreamType.SD_VOD;
            OnceConnectionVO andRemoveOnceConnectionVO = StatisticsManager.getInstance().getAndRemoveOnceConnectionVO(statisticsManager.getOnceConnectionCacheKey(str, statisticsStreamType, this.f80602e));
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
            int i11 = this.f80602e;
            if (i11 == 16) {
                connectionInfoVO.getP2pConnectionVO().addData(andRemoveOnceConnectionVO);
            } else if (i11 == 0) {
                connectionInfoVO.getRelayConnectionVO().addData(andRemoveOnceConnectionVO);
            } else if (i11 == 17) {
                connectionInfoVO.getUpnpConnectionVO().addData(andRemoveOnceConnectionVO);
            }
        }
    }

    protected void C() throws Exception {
        d dVar;
        BasicConnInfo basicConnInfo;
        v70.d.c(this.f91361s, "requestPlayback " + this.B);
        HashMap map = new HashMap();
        map.put(SSLClient.X_DATA_WINDOW_SIZE, "50");
        this.f80609q.u(this.B, map);
        while (this.A) {
            if (this.H) {
                try {
                    synchronized (this.I) {
                        this.I.notifyAll();
                        this.I.wait();
                    }
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    v70.d.b(this.f91361s, e11);
                }
            }
            if (!this.A) {
                return;
            }
            this.f80609q.h();
            Map<String, String> mapP = this.f80609q.p();
            if (mapP.size() != 0) {
                if (this.f80604g && this.f80606k) {
                    this.f80604g = false;
                    g gVar = this.f91364x;
                    if (gVar != null) {
                        gVar.k(this.f80598a, this.f80602e);
                    }
                    d dVar2 = this.f91363w;
                    if (dVar2 != null) {
                        dVar2.a(this.f80598a, e());
                    }
                    e();
                }
                this.f80605i = true;
                if (mapP.containsKey("Content-Type")) {
                    if (mapP.containsKey(SSLClient.X_DATA_SEQUENCE)) {
                        String str = mapP.get(SSLClient.X_DATA_SEQUENCE);
                        long jX = x(str);
                        this.W = jX;
                        if (jX % 25 == 0) {
                            if (jX % 250 == 0) {
                                v70.d.c(this.f91361s, "send Sequence " + str);
                            }
                            HashMap map2 = new HashMap();
                            map2.put(SSLClient.X_DATA_RECEIVED, "" + this.W);
                            map2.put(SSLClient.X_SESSION_ID, this.f80610r);
                            map2.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                            this.f80609q.E(map2, "{\"type\":\"notification\",\"params\":{\"event_type\":\"stream_sequence\"}}");
                        }
                    }
                    String str2 = mapP.get("Content-Type");
                    String str3 = mapP.get(SSLClient.X_SESSION_ID);
                    boolean z11 = mapP.containsKey(SSLClient.X_IF_ENCRYPT) && "1".equals(mapP.get(SSLClient.X_IF_ENCRYPT));
                    if ("video/mp2t".equals(str2)) {
                        this.f80606k = true;
                        if (this.f80604g && (basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f80598a, StatStreamType.PLAYBACK)) != null && (basicConnInfo.getSucType() == null || basicConnInfo.getSucType().intValue() <= StatInstance.getSucType(e()))) {
                            basicConnInfo.setGetDataTime(Long.valueOf(System.currentTimeMillis()));
                        }
                        byte[] bArrN = this.f80609q.n();
                        if (z11) {
                            bArrN = b(bArrN);
                        }
                        String str4 = this.f80610r;
                        if (str4 != null && str4.equals(str3) && (dVar = this.f91363w) != null) {
                            dVar.e(this.f80598a, bArrN);
                        }
                    } else if (HttpHeaders.Values.APPLICATION_JSON.equals(str2)) {
                        byte[] bArrN2 = this.f80609q.n();
                        if (z11) {
                            bArrN2 = b(bArrN2);
                        }
                        String str5 = new String(bArrN2);
                        v70.d.c(this.f91361s, "payload: " + str5 + " connectionType " + this.f80602e);
                        CommonPayload commonPayload = (CommonPayload) l50.b.b(str5, CommonPayload.class);
                        if (StreamControlType.NOTIFICATION.equals(commonPayload.getType())) {
                            StreamControlNotification<Object> streamControlNotificationC = l50.b.c(commonPayload);
                            if (streamControlNotificationC != null && this.f91365y != null) {
                                v70.d.c(this.f91361s, "event type " + streamControlNotificationC.getEventType());
                                this.f91365y.b(this.f80598a, streamControlNotificationC);
                            }
                            if (streamControlNotificationC != null) {
                                if (NotificationEventType.EVENT_TYPE_STREAM_FINISH.equals(streamControlNotificationC.getEventType())) {
                                    if (StreamFinish.StreamFinishReason.FINISH.equals(((StreamFinish) streamControlNotificationC.getResult()).getReason())) {
                                        B();
                                        this.H = true;
                                    }
                                } else if (NotificationEventType.EVENT_TYPE_STREAM_STATUS.equals(streamControlNotificationC.getEventType())) {
                                    StreamStatus streamStatus = (StreamStatus) streamControlNotificationC.getResult();
                                    if ("finished".equals(streamStatus.getStatus())) {
                                        B();
                                        this.H = true;
                                    } else if (StreamStatus.GRABBED.equals(streamStatus.getStatus())) {
                                        J();
                                        g gVar2 = this.f91364x;
                                        if (gVar2 != null) {
                                            gVar2.v(this.f80598a, this.f80602e, false, new Exception("relay stream is grabbed"));
                                        }
                                        D();
                                    }
                                }
                            }
                        } else if (StreamControlType.RESPONSE.equals(commonPayload.getType())) {
                            if (this.f80610r == null) {
                                GetPlaybackResponse getPlaybackResponse = (GetPlaybackResponse) l50.b.e(commonPayload, GetPlaybackResponse.class).getResult();
                                if (getPlaybackResponse.getErrorCode() == 0 && !TextUtils.isEmpty(getPlaybackResponse.getSessionId())) {
                                    Q(getPlaybackResponse.getSessionId());
                                } else if (getPlaybackResponse.getErrorCode() == -52409) {
                                    d dVar3 = this.f91363w;
                                    if (dVar3 != null) {
                                        dVar3.b(this.f80598a, new MediaException(-52409, "sd card is unplugged"));
                                    }
                                } else if (getPlaybackResponse.getErrorCode() == -52407) {
                                    d dVar4 = this.f91363w;
                                    if (dVar4 != null) {
                                        dVar4.b(this.f80598a, new MediaException(-52407, "too many viewer"));
                                    }
                                } else if (getPlaybackResponse.getErrorCode() == -52419) {
                                    g gVar3 = this.f91364x;
                                    if (gVar3 != null) {
                                        gVar3.v(this.f80598a, this.f80602e, false, new Exception());
                                    }
                                } else if (getPlaybackResponse.getErrorCode() == -52402) {
                                    d dVar5 = this.f91363w;
                                    if (dVar5 != null) {
                                        dVar5.b(this.f80598a, new MediaException(-52402, "invaliad request"));
                                    }
                                } else if (getPlaybackResponse.getErrorCode() == -52405) {
                                    g gVar4 = this.f91364x;
                                    if (gVar4 != null) {
                                        gVar4.v(this.f80598a, this.f80602e, false, new MediaException(-52405, "too many request"));
                                    }
                                } else if (getPlaybackResponse.getErrorCode() == -52435) {
                                    g gVar5 = this.f91364x;
                                    if (gVar5 != null) {
                                        gVar5.v(this.f80598a, this.f80602e, true, new MediaException(MediaException.VOD_SESSION_FULL, "vod session full"));
                                    }
                                } else if (getPlaybackResponse.getErrorCode() == -52417) {
                                    g gVar6 = this.f91364x;
                                    if (gVar6 != null) {
                                        gVar6.v(this.f80598a, this.f80602e, true, new MediaException(MediaException.VOD_SESSION_OCCUPIED, "vod session occupied"));
                                    }
                                } else {
                                    d dVar6 = this.f91363w;
                                    if (dVar6 != null) {
                                        dVar6.b(this.f80598a, new Exception("vod stream connected session callback error"));
                                    }
                                }
                            } else {
                                m50.a aVar = this.f91365y;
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

    public void D() {
        v70.d.c(this.f91361s, "设备：" + this.f80598a + "VOD流被release()");
        this.A = false;
        this.H = false;
        synchronized (this.I) {
            this.I.notifyAll();
        }
        this.f91363w = null;
        this.f91364x = null;
        Future<Boolean> future = this.f91362v;
        if (future != null) {
            future.cancel(true);
        }
    }

    protected void E() {
        cb0.a aVar = this.f80609q;
        if (aVar != null) {
            aVar.g();
        }
    }

    public void F() {
        this.H = false;
        synchronized (this.I) {
            this.I.notifyAll();
        }
    }

    public void G() {
        v70.d.c(this.f91361s, "sendPauseCommand");
        if (this.H) {
            return;
        }
        this.H = true;
    }

    public void H() {
        if (this.H) {
            this.H = false;
            synchronized (this.I) {
                this.I.notifyAll();
            }
        }
    }

    public void I() {
        v70.d.c(this.f91361s, "sendSeekCommand");
        this.H = false;
        synchronized (this.I) {
            this.I.notifyAll();
        }
    }

    protected void J() {
        boolean z11 = true;
        if (this.f80609q != null && !TextUtils.isEmpty(this.f80610r)) {
            try {
                int iC = this.f91365y.c();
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

    public void K() {
        if (this.f80609q == null || this.W % 25 != 0 || TextUtils.isEmpty(this.f80610r)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(SSLClient.X_DATA_RECEIVED, "" + this.W);
        map.put(SSLClient.X_SESSION_ID, this.f80610r);
        map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        this.f80609q.u("{\"type\":\"notification\",\"params\":{\"event_type\":\"stream_sequence\"}}", map);
    }

    public void L(d callBack) {
        this.f91363w = callBack;
    }

    public void M(@Nullable int[] eventType) {
        this.Q = eventType;
    }

    public void N(g exceptionCallBack) {
        this.f91364x = exceptionCallBack;
    }

    public void O(m50.a controlCallback) {
        this.f91365y = controlCallback;
    }

    public void P(Future<Boolean> result) {
        this.f91362v = result;
    }

    public void Q(String sessionId) {
        this.f80610r = sessionId;
        v70.d.c(this.f91361s, "sessionId " + sessionId);
        BasicConnInfo basicConnInfo = StatInstance.getInstance().getBasicConnInfo(this.f80598a, StatStreamType.PLAYBACK);
        if (basicConnInfo != null) {
            if (basicConnInfo.getSucType() == null || basicConnInfo.getSucType().intValue() <= StatInstance.getSucType(e())) {
                basicConnInfo.setSucType(Integer.valueOf(StatInstance.getSucType(e())));
                basicConnInfo.setSucTime(Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    public void R(String url) {
        this.f91366z = url;
    }

    @Override // k50.b
    public void o(String command) {
        v70.d.c(this.f91361s, "" + command);
        if (this.f80609q == null || TextUtils.isEmpty(this.B)) {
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
    public Boolean call() throws Exception {
        String str;
        StringBuilder sb2;
        String strF;
        Boolean bool;
        String str2;
        StringBuilder sb3;
        GetPreviewResponse getPreviewResponse;
        v70.d.c(this.f91361s, "设备：" + this.f80598a + "尝试连接VodStream连接， URL" + this.f91366z);
        z();
        String strF2 = k40.a.f();
        if (TextUtils.isEmpty(strF2)) {
            strF2 = GenKey.a();
        }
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
                v70.d.c(this.f91361s, "auth " + strF + " contype " + e());
            } catch (MalformedURLException e11) {
                v70.d.c(this.f91361s, "设备：" + this.f80598a + "VodStream连接异常,发生严重错误 " + e11 + " connectionType " + this.f80602e);
                d dVar = this.f91363w;
                if (dVar != null) {
                    dVar.b(this.f80598a, e11);
                }
                g gVar = this.f91364x;
                if (gVar != null) {
                    gVar.v(this.f80598a, this.f80602e, false, e11);
                }
                str = this.f91361s;
                sb2 = new StringBuilder();
            } catch (Exception e12) {
                v70.d.c(this.f91361s, "设备：" + this.f80598a + "VodStream连接异常 " + e12 + " connectionType " + this.f80602e);
                if (e12.getMessage() == null || !e12.getMessage().contains("connection abort")) {
                    g gVar2 = this.f91364x;
                    if (gVar2 != null) {
                        gVar2.v(this.f80598a, this.f80602e, true, e12);
                    }
                } else {
                    d dVar2 = this.f91363w;
                    if (dVar2 != null) {
                        dVar2.b(this.f80598a, e12);
                    }
                }
                str = this.f91361s;
                sb2 = new StringBuilder();
            }
            if (TextUtils.isEmpty(strF) && m()) {
                g gVar3 = this.f91364x;
                if (gVar3 != null) {
                    gVar3.v(this.f80598a, this.f80602e, true, new Exception());
                }
                bool = Boolean.FALSE;
                str2 = this.f91361s;
                sb3 = new StringBuilder();
            } else {
                boolean z11 = e() == 0;
                int iQ = this.f80609q.q(strF, z11);
                if (iQ == 200) {
                    Map<String, String> mapP = this.f80609q.p();
                    if (mapP.containsKey(SSLClient.KEY_EXCHANGE)) {
                        String str3 = mapP.get(SSLClient.KEY_EXCHANGE);
                        v70.d.c(this.f91361s, "" + str3);
                        h(str3, strF2);
                        this.P = true;
                    }
                    if (!z11 && l() && (getPreviewResponse = (GetPreviewResponse) l50.b.b(new String(this.f80609q.n()), GetPreviewResponse.class)) != null) {
                        Q(getPreviewResponse.getSessionId());
                    }
                }
                if (iQ == 200 || iQ == 204) {
                    v70.d.c(this.f91361s, "设备：" + this.f80598a + "VodStream连接成功，开始获取直播流数据");
                    C();
                    str = this.f91361s;
                    sb2 = new StringBuilder();
                    sb2.append("设备：");
                    sb2.append(this.f80598a);
                    sb2.append("VodStream连接终止！");
                    v70.d.c(str, sb2.toString());
                    this.A = false;
                    J();
                    E();
                    A();
                    return Boolean.TRUE;
                }
                v70.d.c(this.f91361s, "设备：" + this.f80598a + "VodStream连接失败，errorCode：" + iQ);
                if (iQ == 401) {
                    if (256 == e()) {
                        d dVar3 = this.f91363w;
                        if (dVar3 != null) {
                            dVar3.b(this.f80598a, new Exception(String.valueOf(iQ)));
                        }
                    } else {
                        d dVar4 = this.f91363w;
                        if (dVar4 != null) {
                            dVar4.b(this.f80598a, new EncryptException("psw is error"));
                        }
                    }
                    g gVar4 = this.f91364x;
                    if (gVar4 != null) {
                        gVar4.v(this.f80598a, this.f80602e, false, new Exception());
                    }
                } else {
                    if (iQ != 503 || z11 || !l()) {
                        throw new IOException();
                    }
                    y(new String(this.f80609q.n()));
                }
                cb0.a aVar2 = this.f80609q;
                if (aVar2 != null) {
                    aVar2.g();
                }
                bool = Boolean.FALSE;
                str2 = this.f91361s;
                sb3 = new StringBuilder();
            }
            sb3.append("设备：");
            sb3.append(this.f80598a);
            sb3.append("VodStream连接终止！");
            v70.d.c(str2, sb3.toString());
            this.A = false;
            J();
            E();
            A();
            return bool;
        } catch (Throwable th2) {
            v70.d.c(this.f91361s, "设备：" + this.f80598a + "VodStream连接终止！");
            this.A = false;
            J();
            E();
            A();
            throw th2;
        }
    }

    public boolean w() {
        return !TextUtils.isEmpty(this.f80610r);
    }

    protected void y(String payload) {
        GetPreviewResponse getPreviewResponse = (GetPreviewResponse) l50.b.b(payload, GetPreviewResponse.class);
        int errorCode = getPreviewResponse != null ? getPreviewResponse.getErrorCode() : -1;
        v70.d.c(this.f91361s, "http 503, error code:" + errorCode);
        if (errorCode == -52407) {
            g gVar = this.f91364x;
            if (gVar != null) {
                gVar.v(this.f80598a, this.f80602e, false, new MediaException(-52407, "too many client"));
                return;
            }
            return;
        }
        if (errorCode == -52405) {
            g gVar2 = this.f91364x;
            if (gVar2 != null) {
                gVar2.v(this.f80598a, this.f80602e, false, new MediaException(-52405, "too many request"));
                return;
            }
            return;
        }
        if (errorCode == -52435) {
            g gVar3 = this.f91364x;
            if (gVar3 != null) {
                gVar3.v(this.f80598a, this.f80602e, true, new MediaException(MediaException.VOD_SESSION_FULL, "vod session full"));
                return;
            }
            return;
        }
        if (errorCode == -52417) {
            g gVar4 = this.f91364x;
            if (gVar4 != null) {
                gVar4.v(this.f80598a, this.f80602e, true, new MediaException(MediaException.VOD_SESSION_OCCUPIED, "vod session occupied"));
                return;
            }
            return;
        }
        d dVar = this.f91363w;
        if (dVar != null) {
            dVar.b(this.f80598a, new MediaException(errorCode, "errorCode:" + errorCode));
        }
    }

    protected void z() {
        this.L = System.currentTimeMillis();
        this.A = true;
        this.P = false;
    }
}
