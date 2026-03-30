package m;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: classes.dex */
class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82182a = JsonReader.a.a("s", "e", "o", "nm", "m", "hd");

    static ShapeTrimPath a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strM = null;
        ShapeTrimPath.Type typeForId = null;
        j.b bVarF = null;
        j.b bVarF2 = null;
        j.b bVarF3 = null;
        boolean zI = false;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82182a);
            if (iQ == 0) {
                bVarF = d.f(jsonReader, eVar, false);
            } else if (iQ == 1) {
                bVarF2 = d.f(jsonReader, eVar, false);
            } else if (iQ == 2) {
                bVarF3 = d.f(jsonReader, eVar, false);
            } else if (iQ == 3) {
                strM = jsonReader.m();
            } else if (iQ == 4) {
                typeForId = ShapeTrimPath.Type.forId(jsonReader.k());
            } else if (iQ != 5) {
                jsonReader.s();
            } else {
                zI = jsonReader.i();
            }
        }
        return new ShapeTrimPath(strM, typeForId, bVarF, bVarF2, bVarF3, zI);
    }
}
