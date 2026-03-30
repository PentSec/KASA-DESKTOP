package mb0;

import android.text.TextUtils;
import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.NotificationEventType;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlResponse;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.notification.UsrAudioInfo;
import com.tplink.libtpcommonstream.stream.control.request.DoFinishRequest;
import com.tplink.libtpcommonstream.stream.control.request.DoStopRequest;
import com.tplink.libtpcommonstream.stream.control.response.GetUsrAudioResponse;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: UsrAudioStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends k50.b {
    private final Object A = new Object();
    private Long B = null;
    private a H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private mb0.a f82691s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f82692v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Future<Boolean> f82693w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f82694x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private m50.a f82695y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f82696z;

    /* JADX INFO: compiled from: UsrAudioStreamConnection.java */
    public interface a {
        void a(int errorCode);

        void b(int processedLen);

        void c(String audioFileId, String audioFileIndex);
    }

    public b(String requestUsrAudio) {
        this.f82696z = requestUsrAudio;
        this.f80610r = null;
    }

    private void A(byte[] ts2) {
        if (this.f80609q == null || ts2 == null || ts2.length <= 0) {
            return;
        }
        try {
            if (n()) {
                v70.d.c("UsrAudioStreamConnection", "send encrypt data");
                byte[] bArrC = c(ts2);
                HashMap map = new HashMap();
                map.put("Content-Type", "audio/mp2t");
                map.put(SSLClient.X_IF_ENCRYPT, "1");
                map.put(SSLClient.X_SESSION_ID, this.f80610r);
                this.f80609q.G(map, bArrC);
            } else {
                v70.d.c("UsrAudioStreamConnection", "send plain data");
                HashMap map2 = new HashMap();
                map2.put("Content-Type", "audio/mp2t");
                map2.put(SSLClient.X_SESSION_ID, this.f80610r);
                this.f80609q.G(map2, ts2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            mb0.a aVar = this.f82691s;
            if (aVar != null) {
                aVar.e(this.f80598a, -1, e11);
            }
            v70.d.c("UsrAudioStreamConnection", "" + e11);
        }
        synchronized (this.A) {
            this.A.notifyAll();
        }
    }

    private void B() {
        boolean z11 = true;
        if (this.f80609q != null && !TextUtils.isEmpty(this.f80610r)) {
            try {
                int iC = this.f82695y.c();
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

    private void w() throws Exception {
        if (!TextUtils.isEmpty(this.f82696z)) {
            v70.d.c("UsrAudioStreamConnection", "requestUsrAudio " + this.f82696z);
            this.f80609q.u(this.f82696z, null);
        }
        UsrAudioInfo usrAudioInfoX = null;
        while (this.f82694x) {
            this.f80609q.h();
            Map<String, String> mapP = this.f80609q.p();
            if (mapP.size() != 0 && mapP.containsKey("Content-Type")) {
                String str = mapP.get("Content-Type");
                mapP.get(SSLClient.X_SESSION_ID);
                boolean z11 = mapP.containsKey(SSLClient.X_IF_ENCRYPT) && "1".equals(mapP.get(SSLClient.X_IF_ENCRYPT));
                if (HttpHeaders.Values.APPLICATION_JSON.equals(str)) {
                    byte[] bArrN = this.f80609q.n();
                    if (z11) {
                        bArrN = b(bArrN);
                    }
                    String str2 = new String(bArrN);
                    v70.d.c("UsrAudioStreamConnection", "payload: " + str2);
                    CommonPayload commonPayload = (CommonPayload) l50.b.b(str2, CommonPayload.class);
                    if ("error".equals(commonPayload.getType())) {
                        String message = commonPayload.getMessage();
                        int errorCode = commonPayload.getErrorCode();
                        v70.d.c("UsrAudioStreamConnection", "message:" + message);
                        v70.d.c("UsrAudioStreamConnection", "error_code:" + errorCode);
                        mb0.a aVar = this.f82691s;
                        if (aVar != null) {
                            aVar.e(this.f80598a, errorCode, new Exception("" + message));
                        }
                        d dVar = this.f82692v;
                        if (dVar != null) {
                            dVar.h(this.f80598a, e(), new Exception("" + message));
                        }
                    } else if (StreamControlType.NOTIFICATION.equals(commonPayload.getType())) {
                        StreamControlNotification<Object> streamControlNotificationC = l50.b.c(commonPayload);
                        if (streamControlNotificationC != null && this.f82695y != null) {
                            v70.d.c("UsrAudioStreamConnection", "event type " + streamControlNotificationC.getEventType());
                            this.f82695y.b(this.f80598a, streamControlNotificationC);
                        }
                        if (streamControlNotificationC != null) {
                            usrAudioInfoX = x(streamControlNotificationC);
                        }
                    } else if (StreamControlType.RESPONSE.equals(commonPayload.getType())) {
                        StreamControlResponse streamControlResponseE = l50.b.e(commonPayload, GetUsrAudioResponse.class);
                        if (this.B != null) {
                            int errorCode2 = ((GetUsrAudioResponse) streamControlResponseE.getResult()).getErrorCode();
                            if (errorCode2 == 0) {
                                mb0.a aVar2 = this.f82691s;
                                if (aVar2 != null) {
                                    aVar2.c(this.f80598a);
                                }
                            } else {
                                mb0.a aVar3 = this.f82691s;
                                if (aVar3 != null) {
                                    aVar3.e(this.f80598a, errorCode2, new Exception("send finish failed: " + errorCode2));
                                }
                            }
                            y();
                            return;
                        }
                        if (this.f80610r == null) {
                            GetUsrAudioResponse getUsrAudioResponse = (GetUsrAudioResponse) streamControlResponseE.getResult();
                            if (getUsrAudioResponse.getErrorCode() != 0 || getUsrAudioResponse.getSessionId() == null) {
                                a aVar4 = this.H;
                                if (aVar4 != null) {
                                    aVar4.a(getUsrAudioResponse.getErrorCode());
                                }
                            } else {
                                this.f80610r = getUsrAudioResponse.getSessionId();
                                String audioFileId = getUsrAudioResponse.getAudioFileId();
                                String audioFileIndex = getUsrAudioResponse.getAudioFileIndex();
                                a aVar5 = this.H;
                                if (aVar5 != null) {
                                    aVar5.c(audioFileId, audioFileIndex);
                                }
                                d dVar2 = this.f82692v;
                                if (dVar2 != null) {
                                    dVar2.g(this.f80598a, e());
                                }
                            }
                        }
                    }
                }
                if (this.f80610r != null && usrAudioInfoX != null && this.B == null) {
                    int iIntValue = usrAudioInfoX.getProcessedLen() != null ? usrAudioInfoX.getProcessedLen().intValue() : 0;
                    a aVar6 = this.H;
                    if (aVar6 != null) {
                        aVar6.b(iIntValue);
                    }
                    synchronized (this.A) {
                        this.A.notifyAll();
                        this.A.wait(2500L);
                    }
                    usrAudioInfoX = null;
                }
                if (this.B != null && System.currentTimeMillis() - this.B.longValue() >= 8000) {
                    mb0.a aVar7 = this.f82691s;
                    if (aVar7 != null) {
                        aVar7.e(this.f80598a, -2, new Exception("time out"));
                    }
                    y();
                    return;
                }
            }
        }
    }

    private UsrAudioInfo x(StreamControlNotification<Object> notification) {
        if (NotificationEventType.EVENT_TYPE_STREAM_SEQ.equals(notification.getEventType())) {
            return (UsrAudioInfo) notification.getResult();
        }
        return null;
    }

    private void z() {
        if (this.f80609q == null || TextUtils.isEmpty(this.f80610r)) {
            return;
        }
        try {
            int iC = this.f82695y.c();
            StreamControlRequest streamControlRequest = new StreamControlRequest(new DoFinishRequest());
            streamControlRequest.setSeq(iC);
            String strD = l50.b.d(streamControlRequest);
            v70.d.c("UsrAudioStreamConnection", "request: " + strD);
            HashMap map = new HashMap();
            map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
            map.put(SSLClient.X_SESSION_ID, this.f80610r);
            this.f80609q.u(strD, map);
            this.B = Long.valueOf(System.currentTimeMillis());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        synchronized (this.A) {
            this.A.notifyAll();
        }
    }

    public void C(byte[] audioData) {
        if (this.f82694x) {
            A(audioData);
        }
    }

    public void D() {
        z();
    }

    public void E(d onExceptionCallBack) {
        this.f82692v = onExceptionCallBack;
    }

    public void F(Future<Boolean> result) {
        this.f82693w = result;
    }

    public void G(m50.a controlCallback) {
        this.f82695y = controlCallback;
    }

    public void H(a usrAudioConnectListener) {
        this.H = usrAudioConnectListener;
    }

    public void I(mb0.a usrAudioStreamCallback) {
        this.f82691s = usrAudioStreamCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0230 A[PHI: r0
  0x0230: PHI (r0v4 cb0.a) = (r0v3 cb0.a), (r0v12 cb0.a) binds: [B:102:0x022e, B:90:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Boolean call() throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mb0.b.call():java.lang.Boolean");
    }

    public void y() {
        this.f82694x = false;
        synchronized (this.A) {
            this.A.notifyAll();
        }
        this.f82691s = null;
        this.f82692v = null;
        this.H = null;
        Future<Boolean> future = this.f82693w;
        if (future != null) {
            future.cancel(true);
        }
    }

    @Override // k50.b
    public void o(String command) {
    }
}
