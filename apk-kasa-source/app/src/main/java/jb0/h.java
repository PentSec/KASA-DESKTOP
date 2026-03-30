package jb0;

import android.text.TextUtils;
import com.tplink.libtpcommonstream.stream.control.response.GetPreviewResponse;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import jb0.d;

/* JADX INFO: compiled from: UserDoubleTalkStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class h extends d {
    private String L;
    private String M;
    private String P;
    private io.reactivex.disposables.b Q;
    protected final Object W;

    public h(String requestTalk) {
        super(requestTalk);
        this.L = "UserLiveStreamConnection";
        this.W = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() throws Exception {
        synchronized (this.W) {
            this.W.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(v70.a aes) throws Exception {
        i(aes);
        this.A = true;
    }

    @Override // jb0.d, k50.b
    public void o(String command) {
        super.o(command);
    }

    @Override // jb0.d, java.util.concurrent.Callable
    /* JADX INFO: renamed from: w */
    public Boolean call() {
        e eVar;
        GetPreviewResponse getPreviewResponse;
        boolean z11 = true;
        this.f79933x = true;
        this.M = m40.c.j(this.f80598a);
        this.P = m40.c.i(this.f80598a);
        if (m()) {
            if (TextUtils.isEmpty(this.M)) {
                this.M = "admin";
            }
            if (TextUtils.isEmpty(this.P)) {
                b bVar = this.f79930s;
                if (bVar != null) {
                    bVar.onDoubleTalkCreateFailure(this.f80598a, 2);
                }
                return Boolean.FALSE;
            }
        }
        v70.d.c(this.L, "设备建立语音流");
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
            String strF = m() ? this.f80609q.f(this.M, this.P) : "";
            v70.d.c(this.L, "auth " + strF + " contype " + e());
            if (TextUtils.isEmpty(strF) && m()) {
                b bVar2 = this.f79930s;
                if (bVar2 != null) {
                    bVar2.onDoubleTalkCreateFailure(this.f80598a, 2);
                }
                return Boolean.FALSE;
            }
            if (e() != 0) {
                z11 = false;
            }
            int iQ = this.f80609q.q(strF, z11);
            if (iQ == 200) {
                if (16 == this.f80602e && l() && (getPreviewResponse = (GetPreviewResponse) l50.b.b(new String(this.f80609q.n()), GetPreviewResponse.class)) != null && getPreviewResponse.getSessionId() != null) {
                    I(getPreviewResponse.getSessionId());
                }
                this.Q = m40.c.c(this.f80598a).c1(10L, TimeUnit.SECONDS).A(new df0.a() { // from class: jb0.f
                    @Override // df0.a
                    public final void run() throws Exception {
                        this.f79936a.P();
                    }
                }).M0(new df0.g() { // from class: jb0.g
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f79937a.Q((v70.a) obj);
                    }
                });
                if (j()) {
                    try {
                        synchronized (this.W) {
                            this.W.notifyAll();
                            this.W.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                        }
                    } catch (InterruptedException e11) {
                        v70.d.c(this.L, e11.toString());
                    }
                }
                if (j()) {
                    v70.d.c(this.L, "设备：" + this.f80598a + " aesParam == null");
                    d.a aVar2 = this.I;
                    if (aVar2 != null) {
                        aVar2.a(-1);
                    }
                    return Boolean.FALSE;
                }
                if (16 == this.f80602e && l()) {
                    if (this.f80610r != null) {
                        d.a aVar3 = this.I;
                        if (aVar3 != null) {
                            aVar3.b();
                        }
                    } else {
                        d.a aVar4 = this.I;
                        if (aVar4 != null) {
                            aVar4.a(-1);
                        }
                    }
                }
            }
            if (iQ == 200 || iQ == 204) {
                v70.d.c(this.L, "设备：" + this.f80598a + "ConnectType " + e() + " 双向语音连接成功");
                if (!TextUtils.isEmpty(this.f79935z)) {
                    v70.d.c(this.L, "requestTalk " + this.f79935z);
                    this.f80609q.u(this.f79935z, null);
                }
                y();
                e eVar2 = this.f79931v;
                if (eVar2 != null) {
                    eVar2.y(this.f80598a, e());
                }
                return Boolean.TRUE;
            }
            v70.d.c(this.L, "设备：" + this.f80598a + "LiveStream连接失败，errorCode：" + iQ);
            if (iQ == 401) {
                b bVar3 = this.f79930s;
                if (bVar3 != null) {
                    bVar3.onDoubleTalkCreateFailure(this.f80598a, 2);
                }
            } else {
                if (iQ != 503 || z11 || !l()) {
                    throw new IOException();
                }
                GetPreviewResponse getPreviewResponse2 = (GetPreviewResponse) l50.b.b(new String(this.f80609q.n()), GetPreviewResponse.class);
                int errorCode = getPreviewResponse2 != null ? getPreviewResponse2.getErrorCode() : -1;
                d.a aVar5 = this.I;
                if (aVar5 != null) {
                    aVar5.a(errorCode);
                }
            }
            cb0.a aVar6 = this.f80609q;
            if (aVar6 != null) {
                aVar6.g();
            }
            return Boolean.FALSE;
        } catch (Exception e12) {
            e12.printStackTrace();
            b bVar4 = this.f79930s;
            if (bVar4 != null) {
                bVar4.onDoubleTalkCreateFailure(this.f80598a, 2);
            }
            if ((e12 instanceof SocketTimeoutException) && (eVar = this.f79931v) != null) {
                eVar.i(this.f80598a, e(), e12);
            }
            return Boolean.FALSE;
        }
    }

    @Override // jb0.d
    public void z() {
        super.z();
        io.reactivex.disposables.b bVar = this.Q;
        if (bVar != null) {
            bVar.dispose();
        }
    }
}
