package bl0;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: ScalarRequestBodyConverter.java */
/* JADX INFO: loaded from: classes8.dex */
final class a<T> implements retrofit2.f<T, RequestBody> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a<Object> f1324a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MediaType f1325b = MediaType.get("text/plain; charset=UTF-8");

    private a() {
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody convert(T t11) throws IOException {
        return RequestBody.create(f1325b, String.valueOf(t11));
    }
}
