package bl0;

import java.io.IOException;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ScalarResponseBodyConverters.java */
/* JADX INFO: loaded from: classes8.dex */
final class h implements retrofit2.f<ResponseBody, Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final h f1332a = new h();

    h() {
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long convert(ResponseBody responseBody) throws IOException {
        return Long.valueOf(responseBody.string());
    }
}
