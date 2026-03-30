package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: classes.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82183a = JsonReader.a.a("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f82184b = JsonReader.a.a("shapes");

    static i.c a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.c();
        double dJ = 0.0d;
        String strM = null;
        String strM2 = null;
        char cCharAt = 0;
        double dJ2 = 0.0d;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82183a);
            if (iQ == 0) {
                cCharAt = jsonReader.m().charAt(0);
            } else if (iQ == 1) {
                dJ2 = jsonReader.j();
            } else if (iQ == 2) {
                dJ = jsonReader.j();
            } else if (iQ == 3) {
                strM = jsonReader.m();
            } else if (iQ == 4) {
                strM2 = jsonReader.m();
            } else if (iQ != 5) {
                jsonReader.r();
                jsonReader.s();
            } else {
                jsonReader.c();
                while (jsonReader.g()) {
                    if (jsonReader.q(f82184b) != 0) {
                        jsonReader.r();
                        jsonReader.s();
                    } else {
                        jsonReader.b();
                        while (jsonReader.g()) {
                            arrayList.add((k.i) g.a(jsonReader, eVar));
                        }
                        jsonReader.d();
                    }
                }
                jsonReader.e();
            }
        }
        jsonReader.e();
        return new i.c(arrayList, cCharAt, dJ2, dJ, strM, strM2);
    }
}
