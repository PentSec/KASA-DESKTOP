package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Converter.java */
/* JADX INFO: loaded from: classes8.dex */
public interface f<F, T> {

    /* JADX INFO: compiled from: Converter.java */
    public static abstract class a {
        protected static Type a(int i11, ParameterizedType parameterizedType) {
            return a0.g(i11, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return a0.h(type);
        }

        public f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, w wVar) {
            return null;
        }

        public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, w wVar) {
            return null;
        }

        public f<?, String> e(Type type, Annotation[] annotationArr, w wVar) {
            return null;
        }
    }

    T convert(F f11) throws IOException;
}
