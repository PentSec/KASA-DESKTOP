package m;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: AnimatableValueParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    @Nullable
    private static <T> List<o.a<T>> a(JsonReader jsonReader, float f11, com.airbnb.lottie.e eVar, j0<T> j0Var) throws IOException {
        return r.a(jsonReader, eVar, f11, j0Var);
    }

    @Nullable
    private static <T> List<o.a<T>> b(JsonReader jsonReader, com.airbnb.lottie.e eVar, j0<T> j0Var) throws IOException {
        return r.a(jsonReader, eVar, 1.0f, j0Var);
    }

    static j.a c(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new j.a(b(jsonReader, eVar, f.f82173a));
    }

    static j.j d(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new j.j(b(jsonReader, eVar, h.f82177a));
    }

    public static j.b e(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return f(jsonReader, eVar, true);
    }

    public static j.b f(JsonReader jsonReader, com.airbnb.lottie.e eVar, boolean z11) throws IOException {
        return new j.b(a(jsonReader, z11 ? n.j.e() : 1.0f, eVar, i.f82181a));
    }

    static j.c g(JsonReader jsonReader, com.airbnb.lottie.e eVar, int i11) throws IOException {
        return new j.c(b(jsonReader, eVar, new l(i11)));
    }

    static j.d h(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new j.d(b(jsonReader, eVar, o.f82192a));
    }

    static j.f i(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new j.f(a(jsonReader, n.j.e(), eVar, y.f82208a));
    }

    static j.g j(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new j.g(b(jsonReader, eVar, c0.f82168a));
    }

    static j.h k(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        return new j.h(a(jsonReader, n.j.e(), eVar, d0.f82169a));
    }
}
