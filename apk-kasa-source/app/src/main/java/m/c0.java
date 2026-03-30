package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 implements j0<o.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f82168a = new c0();

    private c0() {
    }

    @Override // m.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o.d a(JsonReader jsonReader, float f11) throws IOException {
        boolean z11 = jsonReader.o() == JsonReader.Token.BEGIN_ARRAY;
        if (z11) {
            jsonReader.b();
        }
        float fJ = (float) jsonReader.j();
        float fJ2 = (float) jsonReader.j();
        while (jsonReader.g()) {
            jsonReader.s();
        }
        if (z11) {
            jsonReader.d();
        }
        return new o.d((fJ / 100.0f) * f11, (fJ2 / 100.0f) * f11);
    }
}
