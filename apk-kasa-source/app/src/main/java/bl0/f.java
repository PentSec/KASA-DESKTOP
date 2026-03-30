package bl0;

import java.io.IOException;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ScalarResponseBodyConverters.java */
/* JADX INFO: loaded from: classes8.dex */
final class f implements retrofit2.f<ResponseBody, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final f f1330a = new f();

    f() {
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float convert(ResponseBody responseBody) throws IOException {
        return Float.valueOf(responseBody.string());
    }
}
