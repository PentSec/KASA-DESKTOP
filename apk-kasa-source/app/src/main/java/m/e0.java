package m;

import android.graphics.Path;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: classes.dex */
class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82172a = JsonReader.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    static k.h a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strM = null;
        j.a aVarC = null;
        j.d dVarH = null;
        boolean zI = false;
        boolean zI2 = false;
        int iK = 1;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82172a);
            if (iQ == 0) {
                strM = jsonReader.m();
            } else if (iQ == 1) {
                aVarC = d.c(jsonReader, eVar);
            } else if (iQ == 2) {
                dVarH = d.h(jsonReader, eVar);
            } else if (iQ == 3) {
                zI = jsonReader.i();
            } else if (iQ == 4) {
                iK = jsonReader.k();
            } else if (iQ != 5) {
                jsonReader.r();
                jsonReader.s();
            } else {
                zI2 = jsonReader.i();
            }
        }
        return new k.h(strM, zI, iK == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVarH, zI2);
    }
}
