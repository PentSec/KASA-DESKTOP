package bl0;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.f;
import retrofit2.w;

/* JADX INFO: compiled from: ScalarsConverterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public final class k extends f.a {
    private k() {
    }

    public static k f() {
        return new k();
    }

    @Override // retrofit2.f.a
    public retrofit2.f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, w wVar) {
        if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
            return a.f1324a;
        }
        return null;
    }

    @Override // retrofit2.f.a
    public retrofit2.f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, w wVar) {
        if (type == String.class) {
            return j.f1334a;
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return b.f1326a;
        }
        if (type == Byte.class || type == Byte.TYPE) {
            return c.f1327a;
        }
        if (type == Character.class || type == Character.TYPE) {
            return d.f1328a;
        }
        if (type == Double.class || type == Double.TYPE) {
            return e.f1329a;
        }
        if (type == Float.class || type == Float.TYPE) {
            return f.f1330a;
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return g.f1331a;
        }
        if (type == Long.class || type == Long.TYPE) {
            return h.f1332a;
        }
        if (type == Short.class || type == Short.TYPE) {
            return i.f1333a;
        }
        return null;
    }
}
