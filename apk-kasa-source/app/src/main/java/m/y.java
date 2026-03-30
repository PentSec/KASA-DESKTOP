package m;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: classes.dex */
public class y implements j0<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f82208a = new y();

    private y() {
    }

    @Override // m.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(JsonReader jsonReader, float f11) throws IOException {
        JsonReader.Token tokenO = jsonReader.o();
        if (tokenO == JsonReader.Token.BEGIN_ARRAY) {
            return p.e(jsonReader, f11);
        }
        if (tokenO == JsonReader.Token.BEGIN_OBJECT) {
            return p.e(jsonReader, f11);
        }
        if (tokenO == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.j()) * f11, ((float) jsonReader.j()) * f11);
            while (jsonReader.g()) {
                jsonReader.s();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenO);
    }
}
