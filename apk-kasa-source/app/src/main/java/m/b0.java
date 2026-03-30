package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: classes.dex */
class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82165a = JsonReader.a.a("nm", "c", "o", "tr", "hd");

    static k.f a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strM = null;
        j.b bVarF = null;
        j.b bVarF2 = null;
        j.l lVarG = null;
        boolean zI = false;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82165a);
            if (iQ == 0) {
                strM = jsonReader.m();
            } else if (iQ == 1) {
                bVarF = d.f(jsonReader, eVar, false);
            } else if (iQ == 2) {
                bVarF2 = d.f(jsonReader, eVar, false);
            } else if (iQ == 3) {
                lVarG = c.g(jsonReader, eVar);
            } else if (iQ != 4) {
                jsonReader.s();
            } else {
                zI = jsonReader.i();
            }
        }
        return new k.f(strM, bVarF, bVarF2, lVarG, zI);
    }
}
