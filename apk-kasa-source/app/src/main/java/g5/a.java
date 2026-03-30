package g5;

import com.google.gson.Gson;
import com.jayway.jsonpath.JsonPathException;
import java.util.concurrent.Callable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: GsonMappingProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f76363b = LoggerFactory.getLogger((Class<?>) a.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Callable<Gson> f76364a;

    /* JADX INFO: renamed from: g5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GsonMappingProvider.java */
    class CallableC0495a implements Callable<Gson> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Gson f76365a;

        CallableC0495a(Gson gson) {
            this.f76365a = gson;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Gson call() {
            return this.f76365a;
        }
    }

    /* JADX INFO: compiled from: GsonMappingProvider.java */
    class b implements Callable<Gson> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Gson call() {
            return new Gson();
        }
    }

    public a(Gson gson) {
        this(new CallableC0495a(gson));
    }

    public a(Callable<Gson> callable) {
        this.f76364a = callable;
    }

    public a() {
        try {
            int i11 = Gson.f8067w;
            this.f76364a = new b();
        } catch (ClassNotFoundException e11) {
            f76363b.error("Gson not found on class path. No converters configured.");
            throw new JsonPathException("Gson not found on path", e11);
        }
    }
}
