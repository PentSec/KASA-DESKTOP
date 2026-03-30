package ae0;

import com.jcraft.jsch.JSch;
import com.tplink.ssh2.EnumSSH2Status;
import javax.net.SocketFactory;

/* JADX INFO: compiled from: SSH2Client.java */
/* JADX INFO: loaded from: classes6.dex */
public class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSch f373a = new JSch();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d0 f374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e0 f382j;

    public f(String str, String str2, String str3, int i11, int i12, a aVar, SocketFactory socketFactory) {
        this.f379g = str;
        this.f380h = str2;
        this.f377e = str3;
        this.f378f = i11;
        this.f381i = i12;
        this.f376d = aVar;
        if (socketFactory != null) {
            this.f382j = new e0(socketFactory);
        }
    }

    private ze0.t<i> h(Integer num) {
        q qVar = new q("127.0.0.1", num.intValue(), this);
        this.f375c = qVar;
        return ze0.q.h0(qVar).P(new df0.l() { // from class: ae0.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((q) obj).k();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t i(d0 d0Var) throws Exception {
        return d0Var.z(this.f373a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t j(i iVar) throws Exception {
        return iVar.a() == 0 ? h(Integer.valueOf(this.f374b.o())) : ze0.q.h0(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t k(byte[] bArr) throws Exception {
        q qVar = this.f375c;
        return qVar == null ? ze0.q.h0(new i(6, "SSH2 nio Socket is null")) : qVar.t(bArr);
    }

    @Override // ae0.a
    public void c(byte[] bArr) {
        a aVar = this.f376d;
        if (aVar != null) {
            aVar.c(bArr);
        }
    }

    @Override // ae0.a
    public void d(i iVar, EnumSSH2Status enumSSH2Status) {
        if (enumSSH2Status == EnumSSH2Status.SSH2_STATUS_DISCONNECTED) {
            f();
        }
        a aVar = this.f376d;
        if (aVar != null) {
            aVar.d(iVar, enumSSH2Status);
        }
    }

    public void f() {
        q qVar = this.f375c;
        if (qVar != null) {
            qVar.j().L0();
            this.f375c = null;
        }
        d0 d0Var = this.f374b;
        if (d0Var != null) {
            d0Var.n().L0();
            this.f374b = null;
        }
    }

    public ze0.q<i> g() {
        d0 d0Var = new d0(this.f377e, this.f378f, this.f379g, this.f380h, this.f381i, this.f382j);
        this.f374b = d0Var;
        return ze0.q.h0(d0Var).P(new df0.l() { // from class: ae0.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f358a.i((d0) obj);
            }
        }).P(new df0.l() { // from class: ae0.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f360a.j((i) obj);
            }
        });
    }

    public ze0.q<i> l(byte[] bArr) {
        return ze0.q.h0(bArr).P(new df0.l() { // from class: ae0.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f371a.k((byte[]) obj);
            }
        });
    }
}
