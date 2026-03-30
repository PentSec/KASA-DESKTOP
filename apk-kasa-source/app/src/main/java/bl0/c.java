package bl0;

import java.io.IOException;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ScalarResponseBodyConverters.java */
/* JADX INFO: loaded from: classes8.dex */
final class c implements retrofit2.f<ResponseBody, Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c f1327a = new c();

    c() {
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Byte convert(ResponseBody responseBody) throws IOException {
        return Byte.valueOf(responseBody.string());
    }
}
