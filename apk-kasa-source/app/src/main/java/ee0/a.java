package ee0;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tplink.tdp.bean.BaseTDPDevice;
import com.tplink.tdp.common.TDPResult;

/* JADX INFO: compiled from: JsonPayloadParser.java */
/* JADX INFO: loaded from: classes6.dex */
public class a<T extends BaseTDPDevice> implements b<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Gson f75161b = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<T> f75162a;

    public a(Class<T> cls) {
        this.f75162a = cls;
    }

    @Override // ee0.b
    public T a(byte[] bArr) {
        try {
            TDPResult tDPResult = (TDPResult) f75161b.m(new String(bArr), new de0.a(TDPResult.class, new Class[]{this.f75162a}, null));
            if (tDPResult.getErrorCode() == 0) {
                return (T) tDPResult.getResult();
            }
        } catch (JsonSyntaxException unused) {
        }
        return null;
    }
}
