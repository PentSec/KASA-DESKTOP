package u70;

import android.text.TextUtils;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpcommonstream.stream.control.response.GetPreviewResponse;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpstreamconnectionsocket.http.UserEncryptException;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: UserLiveStreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class g extends b {
    private String W;
    private String X;
    private String Y;
    private io.reactivex.disposables.b Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected final Object f90688p0;

    public g(String requestPreview, String vgaPreview, BitStreamType bitStreamType) {
        super(requestPreview, vgaPreview, bitStreamType);
        this.W = "UserLiveStreamConnection";
        this.f90688p0 = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        synchronized (this.f90688p0) {
            this.f90688p0.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(v70.a aes) throws Exception {
        i(aes);
        this.Q = true;
    }

    @Override // u70.b
    public void H() {
        super.H();
        io.reactivex.disposables.b bVar = this.Z;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // u70.b, k50.b
    public void o(String command) {
        super.o(command);
    }

    @Override // u70.b, java.util.concurrent.Callable
    /* JADX INFO: renamed from: v */
    public Boolean call() {
        String str;
        StringBuilder sb2;
        String strF;
        Boolean bool;
        String str2;
        StringBuilder sb3;
        GetPreviewResponse getPreviewResponse;
        x();
        this.X = m40.c.j(this.f80598a);
        this.Y = m40.c.i(this.f80598a);
        if (m()) {
            if (TextUtils.isEmpty(this.X)) {
                this.X = "admin";
            }
            if (TextUtils.isEmpty(this.Y)) {
                F(this.f80598a, new Exception());
                d dVar = this.f90677w;
                if (dVar != null) {
                    dVar.o(this.f80598a, this.f80602e, false, new Exception());
                }
                return Boolean.FALSE;
            }
        }
        v70.d.c(this.W, "设备建立直播流：账号：" + this.X + " 密码：" + this.Y + " contype " + e());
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
                strF = m() ? this.f80609q.f(this.X, this.Y) : "";
                v70.d.c(this.W, "auth " + strF + " contype " + e());
            } catch (MalformedURLException e11) {
                v70.d.c(this.W, "设备：" + this.f80598a + "LiveStream连接异常,发生严重错误，终止播放 " + e11.toString() + " contype " + e());
                F(this.f80598a, e11);
                d dVar2 = this.f90677w;
                if (dVar2 != null) {
                    dVar2.o(this.f80598a, this.f80602e, false, e11);
                }
                str = this.W;
                sb2 = new StringBuilder();
            } catch (Exception e12) {
                v70.d.c(this.W, "设备：" + this.f80598a + "LiveStream连接异常 Exception " + e12.toString() + " contype " + e());
                if (e12.getMessage() == null || !e12.getMessage().contains("connection abort")) {
                    d dVar3 = this.f90677w;
                    if (dVar3 != null) {
                        dVar3.o(this.f80598a, this.f80602e, true, e12);
                    }
                } else {
                    F(this.f80598a, e12);
                }
                str = this.W;
                sb2 = new StringBuilder();
            }
            if (TextUtils.isEmpty(strF) && m()) {
                d dVar4 = this.f90677w;
                if (dVar4 != null) {
                    dVar4.o(this.f80598a, this.f80602e, true, new Exception());
                }
                bool = Boolean.FALSE;
                str2 = this.W;
                sb3 = new StringBuilder();
            } else {
                int iQ = this.f80609q.q(strF, e() == 0);
                if (iQ == 200) {
                    if (16 == this.f80602e && l() && (getPreviewResponse = (GetPreviewResponse) l50.b.b(new String(this.f80609q.n()), GetPreviewResponse.class)) != null) {
                        O(getPreviewResponse.getSessionId());
                    }
                    this.Z = m40.c.c(this.f80598a).c1(10L, TimeUnit.SECONDS).A(new df0.a() { // from class: u70.e
                        @Override // df0.a
                        public final void run() throws Exception {
                            this.f90686a.R();
                        }
                    }).M0(new df0.g() { // from class: u70.f
                        @Override // df0.g
                        public final void accept(Object obj) throws Exception {
                            this.f90687a.S((v70.a) obj);
                        }
                    });
                    if (j()) {
                        try {
                            synchronized (this.f90688p0) {
                                this.f90688p0.notifyAll();
                                this.f90688p0.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                            }
                        } catch (InterruptedException e13) {
                            v70.d.c(this.W, e13.toString());
                        }
                    }
                    if (j()) {
                        v70.d.c(this.W, "设备：" + this.f80598a + " aesParam == null");
                        F(this.f80598a, new Exception("repository == null"));
                        d dVar5 = this.f90677w;
                        if (dVar5 != null) {
                            dVar5.o(this.f80598a, this.f80602e, false, new Exception());
                        }
                        bool = Boolean.FALSE;
                        str2 = this.W;
                        sb3 = new StringBuilder();
                    }
                }
                if (iQ == 200 || iQ == 204) {
                    v70.d.c(this.W, "设备：" + this.f80598a + " LiveStream连接成功，开始获取直播流数据 contype " + e());
                    G();
                    str = this.W;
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
                v70.d.c(this.W, "设备：" + this.f80598a + "LiveStream连接失败，httpCode：" + iQ + " contype " + e());
                if (iQ == 401) {
                    F(this.f80598a, new UserEncryptException("psw is error"));
                    d dVar6 = this.f90677w;
                    if (dVar6 != null) {
                        dVar6.o(this.f80598a, this.f80602e, false, new Exception());
                    }
                } else {
                    if (iQ != 503 || 16 != this.f80602e || !l()) {
                        throw new IOException();
                    }
                    w(new String(this.f80609q.n()));
                }
                cb0.a aVar2 = this.f80609q;
                if (aVar2 != null) {
                    aVar2.g();
                }
                bool = Boolean.FALSE;
                str2 = this.W;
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
            v70.d.c(this.W, "设备：" + this.f80598a + "LiveStream连接终止！ contype " + e());
            this.f90680z = false;
            J();
            I();
            y();
            throw th2;
        }
    }
}
