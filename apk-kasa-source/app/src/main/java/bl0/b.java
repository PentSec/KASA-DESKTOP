package bl0;

import java.io.IOException;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ScalarResponseBodyConverters.java */
/* JADX INFO: loaded from: classes8.dex */
final class b implements retrofit2.f<ResponseBody, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b f1326a = new b();

    b() {
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean convert(ResponseBody responseBody) throws IOException {
        return Boolean.valueOf(responseBody.string());
    }
}
