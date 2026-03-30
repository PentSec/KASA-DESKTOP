package fb0;

import com.tplink.libtpstreampreconnect.bean.BaseConnection;

/* JADX INFO: compiled from: LocalCreationImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends b {
    public c(BaseConnection connection, eb0.a callback) {
        super(connection, callback);
    }

    @Override // fb0.a
    public String a() {
        return m40.c.d(this.f75977a.getDeviceIdMD5());
    }

    @Override // fb0.a
    public int getPort() {
        this.f75977a.setPortId(-1);
        this.f75977a.getMediaType();
        return 8800;
    }
}
