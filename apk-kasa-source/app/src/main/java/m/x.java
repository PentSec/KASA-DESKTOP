package m;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: PathParser.java */
/* JADX INFO: loaded from: classes.dex */
public class x implements j0<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f82207a = new x();

    private x() {
    }

    @Override // m.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(JsonReader jsonReader, float f11) throws IOException {
        return p.e(jsonReader, f11);
    }
}
