package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82185a = JsonReader.a.a("fFamily", "fName", "fStyle", "ascent");

    static i.b a(JsonReader jsonReader) throws IOException {
        jsonReader.c();
        String strM = null;
        String strM2 = null;
        float fJ = 0.0f;
        String strM3 = null;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82185a);
            if (iQ == 0) {
                strM = jsonReader.m();
            } else if (iQ == 1) {
                strM3 = jsonReader.m();
            } else if (iQ == 2) {
                strM2 = jsonReader.m();
            } else if (iQ != 3) {
                jsonReader.r();
                jsonReader.s();
            } else {
                fJ = (float) jsonReader.j();
            }
        }
        jsonReader.e();
        return new i.b(strM, strM3, strM2, fJ);
    }
}
