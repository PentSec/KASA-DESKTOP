package vc0;

import android.text.TextUtils;
import com.tplink.libtpcommonstream.stream.control.response.GetPreviewResponse;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpstreamconnectionsocket.http.UserEncryptException;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: UserVodStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends e {
    private String X;
    private String Y;
    private String Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected final Object f91359b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private io.reactivex.disposables.b f91360p0;

    public c(String requestPlayback) {
        super(requestPlayback);
        this.X = "UserVodStreamConnection";
        this.f91359b1 = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() throws Exception {
        synchronized (this.f91359b1) {
            this.f91359b1.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(v70.a aes) throws Exception {
        i(aes);
        this.P = true;
    }

    @Override // vc0.e
    public void D() {
        super.D();
        io.reactivex.disposables.b bVar = this.f91360p0;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // vc0.e, k50.b
    public void o(String command) {
        super.o(command);
    }

    @Override // vc0.e, java.util.concurrent.Callable
    /* JADX INFO: renamed from: v */
    public Boolean call() {
        String str;
        StringBuilder sb2;
        String strF;
        Boolean bool;
        String str2;
        StringBuilder sb3;
        GetPreviewResponse getPreviewResponse;
        z();
        this.Y = m40.c.j(this.f80598a);
        this.Z = m40.c.i(this.f80598a);
        if (m()) {
            if (TextUtils.isEmpty(this.Y)) {
                this.Y = "admin";
            }
            if (TextUtils.isEmpty(this.Z)) {
                d dVar = this.f91363w;
                if (dVar != null) {
                    dVar.b(this.f80598a, new Exception());
                }
                g gVar = this.f91364x;
                if (gVar != null) {
                    gVar.v(this.f80598a, this.f80602e, false, new Exception());
                }
                return Boolean.FALSE;
            }
        }
        v70.d.c(this.X, "设备：" + this.f80598a + "尝试连接VodStream连接， URL" + this.f91366z);
        try {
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
                    strF = m() ? this.f80609q.f(this.Y, this.Z) : "";
                    v70.d.c(this.X, "auth " + strF + " contype " + e());
                } catch (Exception e11) {
                    v70.d.c(this.X, "设备：" + this.f80598a + "LiveStream连接异常 " + e11.toString());
                    if (e11.getMessage() == null || !e11.getMessage().contains("connection abort")) {
                        g gVar2 = this.f91364x;
                        if (gVar2 != null) {
                            gVar2.v(this.f80598a, this.f80602e, true, e11);
                        }
                    } else {
                        d dVar2 = this.f91363w;
                        if (dVar2 != null) {
                            dVar2.b(this.f80598a, e11);
                        }
                    }
                    str = this.X;
                    sb2 = new StringBuilder();
                }
            } catch (MalformedURLException e12) {
                v70.d.c(this.X, "设备：" + this.f80598a + "VodStream连接异常,发生严重错误 " + e12.toString());
                d dVar3 = this.f91363w;
                if (dVar3 != null) {
                    dVar3.b(this.f80598a, e12);
                }
                g gVar3 = this.f91364x;
                if (gVar3 != null) {
                    gVar3.v(this.f80598a, this.f80602e, false, e12);
                }
                str = this.X;
                sb2 = new StringBuilder();
            }
            if (TextUtils.isEmpty(strF) && m()) {
                g gVar4 = this.f91364x;
                if (gVar4 != null) {
                    gVar4.v(this.f80598a, this.f80602e, true, new Exception());
                }
                bool = Boolean.FALSE;
                str2 = this.X;
                sb3 = new StringBuilder();
            } else {
                int iQ = this.f80609q.q(strF, e() == 0);
                if (iQ == 200) {
                    if (16 == this.f80602e && l() && (getPreviewResponse = (GetPreviewResponse) l50.b.b(new String(this.f80609q.n()), GetPreviewResponse.class)) != null) {
                        Q(getPreviewResponse.getSessionId());
                    }
                    this.f91360p0 = m40.c.c(this.f80598a).c1(10L, TimeUnit.SECONDS).A(new df0.a() { // from class: vc0.a
                        @Override // df0.a
                        public final void run() throws Exception {
                            this.f91357a.U();
                        }
                    }).M0(new df0.g() { // from class: vc0.b
                        @Override // df0.g
                        public final void accept(Object obj) throws Exception {
                            this.f91358a.V((v70.a) obj);
                        }
                    });
                    if (j()) {
                        try {
                            synchronized (this.f91359b1) {
                                this.f91359b1.notifyAll();
                                this.f91359b1.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                            }
                        } catch (InterruptedException e13) {
                            v70.d.c(this.X, e13.toString());
                        }
                    }
                    if (j()) {
                        v70.d.c(this.X, "设备：" + this.f80598a + " aesParam == null");
                        d dVar4 = this.f91363w;
                        if (dVar4 != null) {
                            dVar4.b(this.f80598a, new Exception("repository == null"));
                        }
                        g gVar5 = this.f91364x;
                        if (gVar5 != null) {
                            gVar5.v(this.f80598a, this.f80602e, false, new Exception());
                        }
                        bool = Boolean.FALSE;
                        str2 = this.X;
                        sb3 = new StringBuilder();
                    }
                }
                if (iQ == 200 || iQ == 204) {
                    v70.d.c(this.X, "设备：" + this.f80598a + "VodStream连接成功，开始获取直播流数据");
                    C();
                    str = this.X;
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
                v70.d.c(this.X, "设备：" + this.f80598a + "VodStream连接失败，httpCode：" + iQ);
                if (iQ == 401) {
                    d dVar5 = this.f91363w;
                    if (dVar5 != null) {
                        dVar5.b(this.f80598a, new UserEncryptException("psw is error"));
                    }
                    g gVar6 = this.f91364x;
                    if (gVar6 != null) {
                        gVar6.v(this.f80598a, this.f80602e, false, new Exception());
                    }
                } else {
                    if (iQ != 503 || 16 != this.f80602e || !l()) {
                        throw new IOException();
                    }
                    y(new String(this.f80609q.n()));
                }
                cb0.a aVar2 = this.f80609q;
                if (aVar2 != null) {
                    aVar2.g();
                }
                bool = Boolean.FALSE;
                str2 = this.X;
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
            v70.d.c(this.X, "设备：" + this.f80598a + "VodStream连接终止！");
            this.A = false;
            J();
            E();
            A();
            throw th2;
        }
    }
}
