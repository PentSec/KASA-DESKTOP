package p90;

import v70.d;

/* JADX INFO: compiled from: LocalServerHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends i90.c {
    @Override // i90.c
    public void a(Throwable cause) {
        d.c("LOCAL_PROXY_SERVER", cause.getMessage());
        cause.printStackTrace();
    }

    @Override // i90.c
    public void b() {
        d.c("LOCAL_PROXY_SERVER", "Connection closed!");
    }

    @Override // i90.c
    public void c() {
        d.c("LOCAL_PROXY_SERVER", "Connection between app and local server has established!");
    }

    @Override // i90.c
    public void e(byte[] data) {
        this.f77944c.b(data);
    }

    public void h(byte[] data) {
        f(data);
    }
}
