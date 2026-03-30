package jb0;

import android.text.TextUtils;
import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.request.DoStopRequest;
import com.tplink.libtpcommonstream.stream.control.response.GetPreviewResponse;
import com.tplink.libtpcommonstream.stream.control.response.GetTalkResponse;
import com.tplink.libtpmediakitutility.GenKey;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpmediastatistics.StatisticsManager;
import com.tplink.libtpmediastatistics.StatisticsStreamType;
import com.tplink.libtpmediastatistics.StopReason;
import com.tplink.libtpmediastatistics.vo.ConnectionInfoVO;
import com.tplink.libtpmediastatistics.vo.OnceConnectionVO;
import com.tplink.libtpstreampreconnect.bean.TalkMode;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: DoubleTalkStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends k50.b {
    protected boolean A;
    protected String B;
    protected long H;
    protected a I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected b f79930s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected e f79931v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected Future<Boolean> f79932w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected volatile boolean f79933x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected m50.a f79934y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected final String f79935z;

    /* JADX INFO: compiled from: DoubleTalkStreamConnection.java */
    public interface a {
        void a(int errorCode);

        void b();
    }

    public d(String requestTalk) {
        this.f79935z = requestTalk;
        this.f80610r = null;
    }

    private void A() {
        if (256 != this.f80602e) {
            StatisticsManager statisticsManager = StatisticsManager.getInstance();
            String str = this.f80598a;
            StatisticsStreamType statisticsStreamType = StatisticsStreamType.DOUBLE_TALK;
            String onceConnectionCacheKey = statisticsManager.getOnceConnectionCacheKey(str, statisticsStreamType, this.f80602e);
            OnceConnectionVO andRemoveOnceConnectionVO = StatisticsManager.getInstance().getAndRemoveOnceConnectionVO(onceConnectionCacheKey);
            if (andRemoveOnceConnectionVO != null) {
                andRemoveOnceConnectionVO.setStopReason(StopReason.USER_CLOSE.value());
                StatisticsManager.getInstance().insertOnceConnectionVO(onceConnectionCacheKey, andRemoveOnceConnectionVO);
            } else {
                andRemoveOnceConnectionVO = new OnceConnectionVO();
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

    private void B(byte[] ts2) {
        if (this.f80609q == null || ts2 == null || ts2.length <= 0) {
            return;
        }
        try {
            if (n()) {
                v70.d.c("DoubleTalkStreamConnection", "send encrypt data");
                byte[] bArrC = c(ts2);
                this.f80609q.K(true);
                HashMap map = new HashMap();
                map.put("Content-Type", "audio/mp2t");
                map.put(SSLClient.X_IF_ENCRYPT, "1");
                map.put(SSLClient.X_SESSION_ID, this.f80610r);
                this.f80609q.G(map, bArrC);
            } else {
                v70.d.c("DoubleTalkStreamConnection", "send plain data");
                this.f80609q.K(true);
                HashMap map2 = new HashMap();
                map2.put("Content-Type", "audio/mp2t");
                map2.put(SSLClient.X_SESSION_ID, this.f80610r);
                this.f80609q.G(map2, ts2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            b bVar = this.f79930s;
            if (bVar != null) {
                bVar.onDoubleTalkSendDataFailure(this.f80598a, -1, e11);
            }
            v70.d.c("DoubleTalkStreamConnection", "" + e11.toString());
        }
    }

    private void C() {
        boolean z11 = true;
        if (this.f80609q != null && !TextUtils.isEmpty(this.f80610r)) {
            try {
                int iC = this.f79934y.c();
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        v70.d.c("DoubleTalkStreamConnection", "设备：" + this.f80598a + "语音流被release()");
        C();
        cb0.a aVar = this.f80609q;
        if (aVar != null) {
            aVar.g();
        }
    }

    public void D(byte[] audioData) {
        if (this.f79933x) {
            B(audioData);
        }
    }

    public void E(a doubleTalkConnectListener) {
        this.I = doubleTalkConnectListener;
    }

    public void F(b doubleTalkStreamCallback) {
        this.f79930s = doubleTalkStreamCallback;
    }

    public void G(e doubleTalkStreamExceptionCallback) {
        this.f79931v = doubleTalkStreamExceptionCallback;
    }

    public void H(Future<Boolean> result) {
        this.f79932w = result;
    }

    public void I(String sessionId) {
        this.f80610r = sessionId;
    }

    public void J(m50.a controlCallback) {
        this.f79934y = controlCallback;
    }

    public void K(String talkMode) {
        this.B = talkMode;
    }

    public void L() {
        this.H = System.currentTimeMillis();
    }

    public void M() {
        int iRound = Math.round((System.currentTimeMillis() - this.H) / 1000.0f);
        String onceConnectionCacheKey = StatisticsManager.getInstance().getOnceConnectionCacheKey(this.f80598a, StatisticsStreamType.DOUBLE_TALK, this.f80602e);
        OnceConnectionVO onceConnectionVO = StatisticsManager.getInstance().getOnceConnectionVO(onceConnectionCacheKey);
        if (onceConnectionVO != null) {
            onceConnectionVO.addUsageTime(iRound);
            StatisticsManager.getInstance().insertOnceConnectionVO(onceConnectionCacheKey, onceConnectionVO);
        }
    }

    @Override // k50.b
    public void o(String command) {
        if (this.f80609q == null || TextUtils.isEmpty(this.f79935z)) {
            return;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.f80610r)) {
            map.put(SSLClient.X_SESSION_ID, this.f80610r);
        }
        this.f80609q.u(command, map);
        if (this.f80609q.t()) {
            this.f80609q.K(false);
        }
        try {
            y();
        } catch (Exception e11) {
            this.f79930s.onDoubleTalkSendDataFailure(this.f80598a, -1, e11);
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        e eVar;
        boolean z11 = true;
        this.f79933x = true;
        String strF = k40.a.f();
        if (TextUtils.isEmpty(strF)) {
            strF = GenKey.a();
        }
        v70.d.c("DoubleTalkStreamConnection", "设备建立语音流：账号：admin 密码：" + strF);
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
            String strF2 = m() ? this.f80609q.f("admin", strF) : "";
            v70.d.c("DoubleTalkStreamConnection", "auth " + strF2 + " contype " + e());
            if (TextUtils.isEmpty(strF2) && m()) {
                b bVar = this.f79930s;
                if (bVar != null) {
                    bVar.onDoubleTalkCreateFailure(this.f80598a, 2);
                }
                return Boolean.FALSE;
            }
            if (e() != 0) {
                z11 = false;
            }
            int iQ = this.f80609q.q(strF2, z11);
            if (iQ == 200) {
                Map<String, String> mapP = this.f80609q.p();
                if (mapP.containsKey(SSLClient.KEY_EXCHANGE)) {
                    String str = mapP.get(SSLClient.KEY_EXCHANGE);
                    v70.d.c("DoubleTalkStreamConnection", "" + str);
                    h(str, strF);
                }
                if (!z11 && l()) {
                    GetPreviewResponse getPreviewResponse = (GetPreviewResponse) l50.b.b(new String(this.f80609q.n()), GetPreviewResponse.class);
                    if (getPreviewResponse == null || getPreviewResponse.getSessionId() == null) {
                        a aVar2 = this.I;
                        if (aVar2 != null) {
                            aVar2.a(-1);
                        }
                    } else {
                        I(getPreviewResponse.getSessionId());
                        a aVar3 = this.I;
                        if (aVar3 != null) {
                            aVar3.b();
                        }
                    }
                }
            }
            if (iQ == 200 || iQ == 204) {
                v70.d.c("DoubleTalkStreamConnection", "设备：" + this.f80598a + "ConnectType " + e() + " 双向语音连接成功");
                if (!TextUtils.isEmpty(this.f79935z)) {
                    v70.d.c("DoubleTalkStreamConnection", "requestTalk " + this.f79935z);
                    this.f80609q.u(this.f79935z, null);
                }
                y();
                e eVar2 = this.f79931v;
                if (eVar2 != null) {
                    eVar2.y(this.f80598a, e());
                }
                return Boolean.TRUE;
            }
            v70.d.c("DoubleTalkStreamConnection", "设备：" + this.f80598a + "LiveStream连接失败，errorCode：" + iQ);
            if (iQ == 401) {
                b bVar2 = this.f79930s;
                if (bVar2 != null) {
                    bVar2.onDoubleTalkCreateFailure(this.f80598a, 2);
                }
            } else {
                if (iQ != 503 || z11 || !l()) {
                    throw new IOException();
                }
                GetPreviewResponse getPreviewResponse2 = (GetPreviewResponse) l50.b.b(new String(this.f80609q.n()), GetPreviewResponse.class);
                int errorCode = getPreviewResponse2 != null ? getPreviewResponse2.getErrorCode() : -1;
                a aVar4 = this.I;
                if (aVar4 != null) {
                    aVar4.a(errorCode);
                }
            }
            cb0.a aVar5 = this.f80609q;
            if (aVar5 != null) {
                aVar5.g();
            }
            return Boolean.FALSE;
        } catch (Exception e11) {
            e11.printStackTrace();
            b bVar3 = this.f79930s;
            if (bVar3 != null) {
                bVar3.onDoubleTalkCreateFailure(this.f80598a, 2);
            }
            if ((e11 instanceof SocketTimeoutException) && (eVar = this.f79931v) != null) {
                eVar.i(this.f80598a, e(), e11);
            }
            return Boolean.FALSE;
        }
    }

    protected void y() throws Exception {
        boolean z11 = true;
        while (z11) {
            this.f80609q.h();
            Map<String, String> mapP = this.f80609q.p();
            if (mapP.size() != 0 && mapP.containsKey("Content-Type")) {
                String str = mapP.get("Content-Type");
                boolean z12 = mapP.containsKey(SSLClient.X_IF_ENCRYPT) && "1".equals(mapP.get(SSLClient.X_IF_ENCRYPT));
                if (!"video/mp2t".equals(str) && HttpHeaders.Values.APPLICATION_JSON.equals(str)) {
                    byte[] bArrN = this.f80609q.n();
                    if (z12) {
                        bArrN = b(bArrN);
                    }
                    String str2 = new String(bArrN);
                    v70.d.c("DoubleTalkStreamConnection", "payload: " + str2);
                    CommonPayload commonPayload = (CommonPayload) l50.b.b(str2, CommonPayload.class);
                    if (StreamControlType.NOTIFICATION.equals(commonPayload.getType())) {
                        StreamControlNotification<Object> streamControlNotificationC = l50.b.c(commonPayload);
                        if (streamControlNotificationC != null && this.f79934y != null) {
                            v70.d.c("DoubleTalkStreamConnection", "event type " + streamControlNotificationC.getEventType());
                            this.f79934y.b(this.f80598a, streamControlNotificationC);
                        }
                    } else if (StreamControlType.RESPONSE.equals(commonPayload.getType())) {
                        if (this.f80610r == null) {
                            GetTalkResponse getTalkResponse = (GetTalkResponse) l50.b.e(commonPayload, GetTalkResponse.class).getResult();
                            if (getTalkResponse.getErrorCode() != 0 || getTalkResponse.getSessionId() == null) {
                                a aVar = this.I;
                                if (aVar != null) {
                                    aVar.a(getTalkResponse.getErrorCode());
                                }
                            } else {
                                I(getTalkResponse.getSessionId());
                                a aVar2 = this.I;
                                if (aVar2 != null) {
                                    aVar2.b();
                                }
                            }
                        } else {
                            m50.a aVar3 = this.f79934y;
                            if (aVar3 != null) {
                                aVar3.a(commonPayload);
                            }
                        }
                        z11 = false;
                    }
                }
            }
        }
    }

    public void z() {
        this.f79933x = false;
        this.f79930s = null;
        this.f79931v = null;
        this.I = null;
        new Thread(new Runnable() { // from class: jb0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f79929a.x();
            }
        }).start();
        A();
        if (TalkMode.AEC.equalsIgnoreCase(this.B)) {
            M();
        }
    }
}
