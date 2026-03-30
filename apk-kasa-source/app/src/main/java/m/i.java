package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: FloatParser.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements j0<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f82181a = new i();

    private i() {
    }

    @Override // m.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float a(JsonReader jsonReader, float f11) throws IOException {
        return Float.valueOf(p.g(jsonReader) * f11);
    }
}
