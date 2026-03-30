package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: CallAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public interface c<R, T> {

    /* JADX INFO: compiled from: CallAdapter.java */
    public static abstract class a {
        protected static Type b(int i11, ParameterizedType parameterizedType) {
            return a0.g(i11, parameterizedType);
        }

        protected static Class<?> c(Type type) {
            return a0.h(type);
        }

        public abstract c<?, ?> a(Type type, Annotation[] annotationArr, w wVar);
    }

    Type a();

    T b(b<R> bVar);
}
