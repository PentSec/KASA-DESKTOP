package m;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements j0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f82173a = new f();

    private f() {
    }

    @Override // m.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(JsonReader jsonReader, float f11) throws IOException {
        boolean z11 = jsonReader.o() == JsonReader.Token.BEGIN_ARRAY;
        if (z11) {
            jsonReader.b();
        }
        double dJ = jsonReader.j();
        double dJ2 = jsonReader.j();
        double dJ3 = jsonReader.j();
        double dJ4 = jsonReader.j();
        if (z11) {
            jsonReader.d();
        }
        if (dJ <= 1.0d && dJ2 <= 1.0d && dJ3 <= 1.0d) {
            dJ *= 255.0d;
            dJ2 *= 255.0d;
            dJ3 *= 255.0d;
            if (dJ4 <= 1.0d) {
                dJ4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dJ4, (int) dJ, (int) dJ2, (int) dJ3));
    }
}
