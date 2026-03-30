package fb0;

import com.tplink.libtpstreampreconnect.bean.BaseConnection;

/* JADX INFO: compiled from: UpnpCreationImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends b {
    public e(BaseConnection connection, eb0.a callback) {
        super(connection, callback);
    }

    @Override // fb0.a
    public String a() {
        return gb0.c.f(this.f75977a.getDeviceIdMD5());
    }

    @Override // fb0.a
    public int getPort() {
        this.f75977a.setPortId(-1);
        return gb0.c.g(this.f75977a.getDeviceIdMD5());
    }
}
