package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82163a = JsonReader.a.a("a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static JsonReader.a f82164b = JsonReader.a.a("fc", "sc", "sw", "t");

    public static j.k a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.c();
        j.k kVarB = null;
        while (jsonReader.g()) {
            if (jsonReader.q(f82163a) != 0) {
                jsonReader.r();
                jsonReader.s();
            } else {
                kVarB = b(jsonReader, eVar);
            }
        }
        jsonReader.e();
        return kVarB == null ? new j.k(null, null, null, null) : kVarB;
    }

    private static j.k b(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.c();
        j.a aVarC = null;
        j.a aVarC2 = null;
        j.b bVarE = null;
        j.b bVarE2 = null;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82164b);
            if (iQ == 0) {
                aVarC = d.c(jsonReader, eVar);
            } else if (iQ == 1) {
                aVarC2 = d.c(jsonReader, eVar);
            } else if (iQ == 2) {
                bVarE = d.e(jsonReader, eVar);
            } else if (iQ != 3) {
                jsonReader.r();
                jsonReader.s();
            } else {
                bVarE2 = d.e(jsonReader, eVar);
            }
        }
        jsonReader.e();
        return new j.k(aVarC, aVarC2, bVarE, bVarE2);
    }
}
