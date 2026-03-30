package m;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82171a = JsonReader.a.a("nm", "p", "s", "hd", "d");

    static k.a a(JsonReader jsonReader, com.airbnb.lottie.e eVar, int i11) throws IOException {
        boolean z11 = i11 == 3;
        boolean zI = false;
        String strM = null;
        j.m<PointF, PointF> mVarB = null;
        j.f fVarI = null;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82171a);
            if (iQ == 0) {
                strM = jsonReader.m();
            } else if (iQ == 1) {
                mVarB = a.b(jsonReader, eVar);
            } else if (iQ == 2) {
                fVarI = d.i(jsonReader, eVar);
            } else if (iQ == 3) {
                zI = jsonReader.i();
            } else if (iQ != 4) {
                jsonReader.r();
                jsonReader.s();
            } else {
                z11 = jsonReader.k() == 3;
            }
        }
        return new k.a(strM, mVarB, fVarI, z11, zI);
    }
}
