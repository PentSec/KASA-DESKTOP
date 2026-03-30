package bl0;

import java.io.IOException;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ScalarResponseBodyConverters.java */
/* JADX INFO: loaded from: classes8.dex */
final class e implements retrofit2.f<ResponseBody, Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e f1329a = new e();

    e() {
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double convert(ResponseBody responseBody) throws IOException {
        return Double.valueOf(responseBody.string());
    }
}
