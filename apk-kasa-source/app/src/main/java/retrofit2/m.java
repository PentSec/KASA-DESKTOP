package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.f;

/* JADX INFO: compiled from: OptionalConverterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
@IgnoreJRERequirement
final class m extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final f.a f88128a = new m();

    /* JADX INFO: compiled from: OptionalConverterFactory.java */
    @IgnoreJRERequirement
    static final class a<T> implements f<ResponseBody, Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<ResponseBody, T> f88129a;

        a(f<ResponseBody, T> fVar) {
            this.f88129a = fVar;
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Optional<T> convert(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.f88129a.convert(responseBody));
        }
    }

    m() {
    }

    @Override // retrofit2.f.a
    public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, w wVar) {
        if (f.a.b(type) != Optional.class) {
            return null;
        }
        return new a(wVar.h(f.a.a(0, (ParameterizedType) type), annotationArr));
    }
}
