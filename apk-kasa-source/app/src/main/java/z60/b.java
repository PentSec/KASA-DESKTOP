package z60;

import android.text.TextUtils;
import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.NotificationEventType;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlRequest;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.request.DoStopRequest;
import com.tplink.libtpcommonstream.stream.control.response.GetDownloadResponse;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ImageStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends k50.b {
    private final Object A = new Object();
    private m50.a B;
    private final String H;
    private a I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private z60.a f93629s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f93630v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Future<Boolean> f93631w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f93632x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f93633y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f93634z;

    /* JADX INFO: compiled from: ImageStreamConnection.java */
    public interface a {
        void a(int errorCode);

        void b();
    }

    public b(String requestDownload) {
        this.f93632x = true;
        this.H = requestDownload;
        this.f93632x = true;
        this.f80610r = null;
    }

    private StreamStatus y(StreamControlNotification<Object> notification) {
        if (NotificationEventType.EVENT_TYPE_STREAM_STATUS.equals(notification.getEventType())) {
            return (StreamStatus) notification.getResult();
        }
        return null;
    }

    protected void A() {
        boolean z11 = true;
        if (this.f80609q != null && !TextUtils.isEmpty(this.f80610r)) {
            try {
                int iC = this.B.c();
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

    public void B(m50.a controlCallback) {
        this.B = controlCallback;
    }

    public void C(String fileId) {
        this.f93634z = fileId;
    }

    public void D(a imageConnectListener) {
        this.I = imageConnectListener;
    }

    public void E(z60.a imageStreamCallback) {
        this.f93629s = imageStreamCallback;
    }

    public void F(int mediaType) {
        this.f93633y = mediaType;
    }

    public void G(d onExceptionCallBack) {
        this.f93630v = onExceptionCallBack;
    }

    public void H(Future<Boolean> result) {
        this.f93631w = result;
    }

    public void I(String sessionId) {
        this.f80610r = sessionId;
    }

    @Override // k50.b
    public void o(String command) {
        if (this.f80609q == null || TextUtils.isEmpty(this.H)) {
            return;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.f80610r)) {
            map.put(SSLClient.X_SESSION_ID, this.f80610r);
        }
        this.f80609q.u(command, map);
        synchronized (this.A) {
            this.A.notifyAll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0243 A[PHI: r0
  0x0243: PHI (r0v4 cb0.a) = (r0v2 cb0.a), (r0v8 cb0.a) binds: [B:100:0x0241, B:88:0x0200] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Boolean call() throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z60.b.call():java.lang.Boolean");
    }

    protected void x() throws Exception {
        if (!TextUtils.isEmpty(this.H)) {
            v70.d.c("ImageStreamConnection", "image requestDownload " + this.H);
            HashMap map = new HashMap();
            map.put(SSLClient.X_DATA_WINDOW_SIZE, "50");
            this.f80609q.u(this.H, map);
        }
        HashMap map2 = new HashMap();
        while (true) {
            StreamStatus streamStatusY = null;
            while (this.f93632x) {
                this.f80609q.h();
                Map<String, String> mapP = this.f80609q.p();
                if (mapP.size() != 0 && mapP.containsKey("Content-Type")) {
                    boolean z11 = false;
                    if (this.f80604g) {
                        this.f80604g = false;
                        d dVar = this.f93630v;
                        if (dVar != null) {
                            dVar.j(this.f80598a, this.f80602e);
                        }
                    }
                    String str = mapP.get("Content-Type");
                    String str2 = mapP.get(SSLClient.X_SESSION_ID);
                    if (mapP.containsKey(SSLClient.X_IF_ENCRYPT) && "1".equals(mapP.get(SSLClient.X_IF_ENCRYPT))) {
                        z11 = true;
                    }
                    if ("image/jpeg".equals(str)) {
                        byte[] bArrN = this.f80609q.n();
                        if (z11) {
                            bArrN = b(bArrN);
                        }
                        String str3 = this.f80610r;
                        if (str3 != null && str3.equals(str2)) {
                            v70.d.c("ImageStreamConnection", "session " + str2 + " rawData " + bArrN.length);
                            ByteBuffer byteBufferAllocate = (ByteBuffer) map2.get(this.f80610r);
                            if (byteBufferAllocate == null) {
                                byteBufferAllocate = ByteBuffer.allocate(102400);
                                map2.put(this.f80610r, byteBufferAllocate);
                            }
                            byteBufferAllocate.put(bArrN);
                        }
                    } else if (HttpHeaders.Values.APPLICATION_JSON.equals(str)) {
                        byte[] bArrN2 = this.f80609q.n();
                        if (z11) {
                            bArrN2 = b(bArrN2);
                        }
                        String str4 = new String(bArrN2);
                        v70.d.c("ImageStreamConnection", "payload: " + str4);
                        CommonPayload commonPayload = (CommonPayload) l50.b.b(str4, CommonPayload.class);
                        if (StreamControlType.NOTIFICATION.equals(commonPayload.getType())) {
                            StreamControlNotification<Object> streamControlNotificationC = l50.b.c(commonPayload);
                            if (streamControlNotificationC != null && this.B != null) {
                                v70.d.c("ImageStreamConnection", "event type " + streamControlNotificationC.getEventType());
                                this.B.b(this.f80598a, streamControlNotificationC);
                            }
                            streamStatusY = y(streamControlNotificationC);
                        } else if (StreamControlType.RESPONSE.equals(commonPayload.getType())) {
                            if (this.f80610r == null) {
                                GetDownloadResponse getDownloadResponse = (GetDownloadResponse) l50.b.e(commonPayload, GetDownloadResponse.class).getResult();
                                if (getDownloadResponse.getErrorCode() != 0 || TextUtils.isEmpty(getDownloadResponse.getSessionId())) {
                                    a aVar = this.I;
                                    if (aVar != null) {
                                        aVar.a(getDownloadResponse.getErrorCode());
                                    }
                                } else {
                                    I(getDownloadResponse.getSessionId());
                                    a aVar2 = this.I;
                                    if (aVar2 != null) {
                                        aVar2.b();
                                    }
                                }
                            } else {
                                m50.a aVar3 = this.B;
                                if (aVar3 != null) {
                                    aVar3.a(commonPayload);
                                }
                            }
                        }
                    }
                    String str5 = this.f80610r;
                    if (str5 != null && str5.equals(str2) && streamStatusY != null && "finished".equals(streamStatusY.getStatus())) {
                        ByteBuffer byteBuffer = (ByteBuffer) map2.remove(this.f80610r);
                        if (byteBuffer != null) {
                            byteBuffer.flip();
                            byte[] bArr = new byte[byteBuffer.limit()];
                            byteBuffer.get(bArr);
                            z60.a aVar4 = this.f93629s;
                            if (aVar4 != null) {
                                aVar4.a(this.f80598a, this.f93634z, this.f93633y, bArr);
                            }
                            byteBuffer.clear();
                        } else {
                            z60.a aVar5 = this.f93629s;
                            if (aVar5 != null) {
                                aVar5.b(this.f80598a, this.f93634z, this.f93633y, new Exception("image data null"));
                            }
                        }
                        try {
                            synchronized (this.A) {
                                this.A.notifyAll();
                                this.A.wait();
                            }
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
            return;
        }
    }

    public void z() {
        v70.d.c("ImageStreamConnection", "设备：" + this.f80598a + "Image Download流被release()");
        this.f93632x = false;
        synchronized (this.A) {
            this.A.notifyAll();
        }
        this.f93629s = null;
        this.f93630v = null;
        this.I = null;
        Future<Boolean> future = this.f93631w;
        if (future != null) {
            future.cancel(true);
        }
    }

    protected void w() {
    }
}
