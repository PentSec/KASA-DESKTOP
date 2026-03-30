package wg0;

import java.io.IOException;
import net.minidev.json.parser.ParseException;

/* JADX INFO: compiled from: JsonReaderI.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class f<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f92110b = "Invalid or non Implemented status";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f92111a;

    public f(e eVar) {
        this.f92111a = eVar;
    }

    public void a(Object obj, Object obj2) throws ParseException, IOException {
        throw new RuntimeException(f92110b + " addValue(Object current, Object value) in " + getClass());
    }

    public Object c() {
        throw new RuntimeException(f92110b + " createArray() in " + getClass());
    }

    public Object d() {
        throw new RuntimeException(f92110b + " createObject() in " + getClass());
    }

    public void e(Object obj, String str, Object obj2) throws ParseException, IOException {
        throw new RuntimeException(f92110b + " setValue in " + getClass() + " key=" + str);
    }

    public f<?> f(String str) throws ParseException, IOException {
        throw new RuntimeException(f92110b + " startArray in " + getClass() + " key=" + str);
    }

    public f<?> g(String str) throws ParseException, IOException {
        throw new RuntimeException(f92110b + " startObject(String key) in " + getClass() + " key=" + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T b(Object obj) {
        return obj;
    }
}
