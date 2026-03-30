package ee0;

import com.tplink.tdp.bean.BaseTDPDevice;

/* JADX INFO: compiled from: TLVPayloadParser.java */
/* JADX INFO: loaded from: classes6.dex */
public class c<T extends BaseTDPDevice> implements b<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final fe0.a f75163b = new fe0.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<T> f75164a;

    public c(Class<T> cls) {
        this.f75164a = cls;
    }

    @Override // ee0.b
    public T a(byte[] bArr) {
        return (T) f75163b.a(bArr, this.f75164a);
    }
}
