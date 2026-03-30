package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: classes.dex */
class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static JsonReader.a f82176a = JsonReader.a.a("nm", "ind", "ks", "hd");

    static k.j a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strM = null;
        int iK = 0;
        boolean zI = false;
        j.h hVarK = null;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82176a);
            if (iQ == 0) {
                strM = jsonReader.m();
            } else if (iQ == 1) {
                iK = jsonReader.k();
            } else if (iQ == 2) {
                hVarK = d.k(jsonReader, eVar);
            } else if (iQ != 3) {
                jsonReader.s();
            } else {
                zI = jsonReader.i();
            }
        }
        return new k.j(strM, iK, hVarK, zI);
    }
}
