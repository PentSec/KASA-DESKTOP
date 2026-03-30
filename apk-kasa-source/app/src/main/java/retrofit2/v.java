package retrofit2;

import java.util.Objects;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes8.dex */
public final class v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Response f88230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f88231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ResponseBody f88232c;

    private v(Response response, T t11, ResponseBody responseBody) {
        this.f88230a = response;
        this.f88231b = t11;
        this.f88232c = responseBody;
    }

    public static <T> v<T> c(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new v<>(response, null, responseBody);
    }

    public static <T> v<T> h(T t11, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new v<>(response, t11, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public T a() {
        return this.f88231b;
    }

    public int b() {
        return this.f88230a.code();
    }

    public ResponseBody d() {
        return this.f88232c;
    }

    public Headers e() {
        return this.f88230a.headers();
    }

    public boolean f() {
        return this.f88230a.isSuccessful();
    }

    public String g() {
        return this.f88230a.message();
    }

    public String toString() {
        return this.f88230a.toString();
    }
}
