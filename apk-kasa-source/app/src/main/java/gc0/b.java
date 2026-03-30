package gc0;

import android.text.TextUtils;
import cb0.a;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.NotificationEventType;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.request.DoStopRequest;
import com.tplink.libtpcommonstream.stream.control.response.GetDownloadResponse;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: VideoStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends k50.b implements a.InterfaceC0048a {
    private String A;
    private long H;
    private m50.a M;
    private final String P;
    private a Q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private gc0.a f76543s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f76544v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Future<Boolean> f76545w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f76547y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f76548z;
    long B = -1;
    private final Object I = new Object();
    private boolean L = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f76546x = true;

    /* JADX INFO: compiled from: VideoStreamConnection.java */
    public interface a {
        void a(int errorCode);

        void b();
    }

    public b(String requestDownload) {
        this.P = requestDownload;
        this.f80610r = null;
    }

    private StreamStatus A(StreamControlNotification<Object> notification) {
        if (NotificationEventType.EVENT_TYPE_STREAM_STATUS.equals(notification.getEventType())) {
            return (StreamStatus) notification.getResult();
        }
        return null;
    }

    private void C(long sequence) throws IOException {
        if (this.f80609q == null || TextUtils.isEmpty(this.f80610r)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(SSLClient.X_DATA_RECEIVED, "" + sequence);
        map.put(SSLClient.X_SESSION_ID, this.f80610r);
        map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        this.f80609q.E(map, "{\"type\":\"notification\",\"params\":{\"event_type\":\"stream_sequence\"}}");
    }

    private long y(String value) {
        if (TextUtils.isEmpty(value)) {
            return -1L;
        }
        try {
            return Long.parseLong(value);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1L;
        }
    }

    public void B() {
        v70.d.c("VideoStreamConnection", "设备：" + this.f80598a + "Video Download流被release()");
        this.f76546x = false;
        this.L = false;
        synchronized (this.I) {
            this.I.notifyAll();
        }
        this.f76543s = null;
        this.f76544v = null;
        this.Q = null;
        Future<Boolean> future = this.f76545w;
        if (future != null) {
            future.cancel(true);
        }
    }

    protected void D() {
        boolean z11 = true;
        if (this.f80609q != null && !TextUtils.isEmpty(this.f80610r)) {
            try {
                int iC = this.M.c();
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

    public void E() {
        if (this.f80609q == null || this.H % 25 != 0 || TextUtils.isEmpty(this.f80610r)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(SSLClient.X_DATA_RECEIVED, "" + this.H);
        map.put(SSLClient.X_SESSION_ID, this.f80610r);
        map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        this.f80609q.u("{\"type\":\"notification\",\"params\":{\"event_type\":\"stream_sequence\"}}", map);
    }

    public void F(m50.a controlCallback) {
        this.M = controlCallback;
    }

    public void G(String downloadTag) {
        this.A = downloadTag;
    }

    public void H(long endTime) {
        this.f76548z = endTime;
    }

    public void I(d onExceptionCallBack) {
        this.f76544v = onExceptionCallBack;
    }

    public void J(Future<Boolean> result) {
        this.f76545w = result;
    }

    public void K(String sessionId) {
        this.f80610r = sessionId;
    }

    public void L(long startTime) {
        this.f76547y = startTime;
    }

    public void M(a connectListener) {
        this.Q = connectListener;
    }

    public void N(gc0.a streamCallback) {
        this.f76543s = streamCallback;
    }

    @Override // cb0.a.InterfaceC0048a
    public void a(String content, int remain) {
        v70.d.e("VideoStreamConnection", "onSendContent:" + content + "    remain:" + remain);
        if (remain == 0 && content.contains(StreamControlType.NOTIFICATION) && content.contains(NotificationEventType.EVENT_TYPE_STREAM_STATUS) && content.contains("stopped")) {
            v70.d.e("VideoStreamConnection", "pause");
            this.L = true;
        }
    }

    @Override // k50.b
    public void o(String command) {
        if (this.f80609q == null || TextUtils.isEmpty(this.P)) {
            return;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.f80610r)) {
            map.put(SSLClient.X_SESSION_ID, this.f80610r);
        }
        if (command != null && command.contains(UriStreamType.SD_DOWNLOAD)) {
            map.put(SSLClient.X_DATA_WINDOW_SIZE, "50");
        }
        this.f80609q.u(command, map);
        this.L = false;
        synchronized (this.I) {
            this.I.notifyAll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01ed A[PHI: r0
  0x01ed: PHI (r0v4 cb0.a) = (r0v2 cb0.a), (r0v8 cb0.a) binds: [B:86:0x01eb, B:77:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Boolean call() throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gc0.b.call():java.lang.Boolean");
    }

    public void w(String tag) {
        if (tag == null || !tag.equals(this.A) || this.f80609q == null || TextUtils.isEmpty(this.f80610r)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(SSLClient.X_SESSION_ID, this.f80610r);
        map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        this.f80609q.L(true);
        this.f80609q.u("{\"type\":\"notification\",\"params\":{\"event_type\":\"stream_status\",\"status\":\"stopped\"}}", map);
    }

    protected void z() throws Exception {
        StreamStatus streamStatus;
        String str;
        if (!TextUtils.isEmpty(this.P)) {
            v70.d.c("VideoStreamConnection", "video requestDownload " + this.P);
            HashMap map = new HashMap();
            map.put(SSLClient.X_DATA_WINDOW_SIZE, "50");
            this.f80609q.u(this.P, map);
        }
        while (true) {
            StreamStatus streamStatusA = null;
            while (this.f76546x) {
                this.f80609q.h();
                if (this.L) {
                    try {
                        synchronized (this.I) {
                            this.I.notifyAll();
                            this.I.wait();
                        }
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                if (!this.f76546x) {
                    return;
                }
                Map<String, String> mapP = this.f80609q.p();
                if (mapP.size() != 0 && mapP.containsKey("Content-Type")) {
                    boolean z11 = false;
                    if (this.f80604g) {
                        this.f80604g = false;
                        d dVar = this.f76544v;
                        if (dVar != null) {
                            dVar.c(this.f80598a, this.f80602e);
                        }
                    }
                    String str2 = mapP.get("Content-Type");
                    String str3 = mapP.get(SSLClient.X_SESSION_ID);
                    String str4 = mapP.get("X-Data-PTS");
                    String str5 = mapP.get("X-If-IFrame");
                    String str6 = mapP.get(SSLClient.X_DATA_SEQUENCE);
                    if (str6 != null) {
                        long jY = y(str6);
                        this.H = jY;
                        if (jY % 25 == 0) {
                            C(jY);
                        }
                    }
                    if (mapP.containsKey(SSLClient.X_IF_ENCRYPT) && "1".equals(mapP.get(SSLClient.X_IF_ENCRYPT))) {
                        z11 = true;
                    }
                    if ("video/mp2t".equals(str2)) {
                        if (this.B < 0) {
                            v70.d.e("VideoStreamConnection", "start download xPts " + str4);
                        }
                        long jY2 = y(str4);
                        this.B = jY2;
                        if (jY2 < 0) {
                            v70.d.e("VideoStreamConnection", "error: pts " + this.B + " xPts " + str4);
                        } else {
                            boolean zEquals = "1".equals(str5);
                            byte[] bArrN = this.f80609q.n();
                            if (z11) {
                                bArrN = b(bArrN);
                            }
                            byte[] bArr = bArrN;
                            gc0.a aVar = this.f76543s;
                            if (aVar != null) {
                                streamStatus = streamStatusA;
                                aVar.c(this.f80598a, this.A, this.f76547y, this.f76548z, this.B, zEquals, bArr);
                            } else {
                                streamStatus = streamStatusA;
                            }
                        }
                    } else {
                        streamStatus = streamStatusA;
                        if (HttpHeaders.Values.APPLICATION_JSON.equals(str2)) {
                            byte[] bArrN2 = this.f80609q.n();
                            if (z11) {
                                bArrN2 = b(bArrN2);
                            }
                            String str7 = new String(bArrN2);
                            v70.d.c("VideoStreamConnection", "payload: " + str7);
                            CommonPayload commonPayload = (CommonPayload) l50.b.b(str7, CommonPayload.class);
                            if (StreamControlType.NOTIFICATION.equals(commonPayload.getType())) {
                                StreamControlNotification<Object> streamControlNotificationC = l50.b.c(commonPayload);
                                if (streamControlNotificationC != null) {
                                    if (this.M != null) {
                                        v70.d.c("VideoStreamConnection", "event type " + streamControlNotificationC.getEventType());
                                        this.M.b(this.f80598a, streamControlNotificationC);
                                    }
                                    streamStatusA = A(streamControlNotificationC);
                                }
                                str = this.f80610r;
                                if (str != null && str.equals(str3) && streamStatusA != null && "finished".equals(streamStatusA.getStatus())) {
                                    if (this.B > 0) {
                                        v70.d.e("VideoStreamConnection", "status finish time: " + this.B);
                                        this.B = -1L;
                                        gc0.a aVar2 = this.f76543s;
                                        if (aVar2 != null) {
                                            aVar2.a(this.f80598a, this.A, this.f76547y, this.f76548z);
                                        }
                                    } else {
                                        gc0.a aVar3 = this.f76543s;
                                        if (aVar3 != null) {
                                            aVar3.b(this.f80598a, this.A, this.f76547y, this.f76548z, new MediaException(MediaException.INVALID_DATA, "video data invalid"));
                                        }
                                    }
                                    try {
                                        synchronized (this.I) {
                                            this.I.notifyAll();
                                            this.I.wait();
                                        }
                                    } catch (InterruptedException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                            } else if (StreamControlType.RESPONSE.equals(commonPayload.getType())) {
                                if (this.f80610r == null) {
                                    GetDownloadResponse getDownloadResponse = (GetDownloadResponse) l50.b.e(commonPayload, GetDownloadResponse.class).getResult();
                                    if (getDownloadResponse.getErrorCode() != 0 || TextUtils.isEmpty(getDownloadResponse.getSessionId())) {
                                        a aVar4 = this.Q;
                                        if (aVar4 != null) {
                                            aVar4.a(getDownloadResponse.getErrorCode());
                                        }
                                    } else {
                                        K(getDownloadResponse.getSessionId());
                                        a aVar5 = this.Q;
                                        if (aVar5 != null) {
                                            aVar5.b();
                                        }
                                    }
                                } else {
                                    m50.a aVar6 = this.M;
                                    if (aVar6 != null) {
                                        aVar6.a(commonPayload);
                                    }
                                }
                            }
                        }
                    }
                    streamStatusA = streamStatus;
                    str = this.f80610r;
                    if (str != null) {
                        continue;
                    }
                }
            }
            return;
        }
    }

    protected void x() {
    }
}
