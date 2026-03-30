package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: classes.dex */
class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82174a = JsonReader.a.a("nm", "hd", "it");

    static k.i a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strM = null;
        boolean zI = false;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82174a);
            if (iQ == 0) {
                strM = jsonReader.m();
            } else if (iQ == 1) {
                zI = jsonReader.i();
            } else if (iQ != 2) {
                jsonReader.s();
            } else {
                jsonReader.b();
                while (jsonReader.g()) {
                    k.b bVarA = g.a(jsonReader, eVar);
                    if (bVarA != null) {
                        arrayList.add(bVarA);
                    }
                }
                jsonReader.d();
            }
        }
        return new k.i(strM, arrayList, zI);
    }
}
