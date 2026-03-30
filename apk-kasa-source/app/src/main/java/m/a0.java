package m;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82162a = JsonReader.a.a("nm", "p", "s", "r", "hd");

    static k.e a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strM = null;
        j.m<PointF, PointF> mVarB = null;
        j.f fVarI = null;
        j.b bVarE = null;
        boolean zI = false;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82162a);
            if (iQ == 0) {
                strM = jsonReader.m();
            } else if (iQ == 1) {
                mVarB = a.b(jsonReader, eVar);
            } else if (iQ == 2) {
                fVarI = d.i(jsonReader, eVar);
            } else if (iQ == 3) {
                bVarE = d.e(jsonReader, eVar);
            } else if (iQ != 4) {
                jsonReader.s();
            } else {
                zI = jsonReader.i();
            }
        }
        return new k.e(strM, mVarB, fVarI, bVarE, zI);
    }
}
