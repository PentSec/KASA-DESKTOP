package m;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82175a = JsonReader.a.a("ty", "d");

    @Nullable
    static k.b a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        k.b bVarA;
        String strM;
        jsonReader.c();
        int iK = 2;
        while (true) {
            bVarA = null;
            if (!jsonReader.g()) {
                strM = null;
                break;
            }
            int iQ = jsonReader.q(f82175a);
            if (iQ == 0) {
                strM = jsonReader.m();
                break;
            }
            if (iQ != 1) {
                jsonReader.r();
                jsonReader.s();
            } else {
                iK = jsonReader.k();
            }
        }
        if (strM == null) {
            return null;
        }
        switch (strM) {
            case "el":
                bVarA = e.a(jsonReader, eVar, iK);
                break;
            case "fl":
                bVarA = e0.a(jsonReader, eVar);
                break;
            case "gf":
                bVarA = m.a(jsonReader, eVar);
                break;
            case "gr":
                bVarA = f0.a(jsonReader, eVar);
                break;
            case "gs":
                bVarA = n.a(jsonReader, eVar);
                break;
            case "mm":
                bVarA = v.a(jsonReader);
                eVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case "rc":
                bVarA = a0.a(jsonReader, eVar);
                break;
            case "rp":
                bVarA = b0.a(jsonReader, eVar);
                break;
            case "sh":
                bVarA = g0.a(jsonReader, eVar);
                break;
            case "sr":
                bVarA = z.a(jsonReader, eVar);
                break;
            case "st":
                bVarA = h0.a(jsonReader, eVar);
                break;
            case "tm":
                bVarA = i0.a(jsonReader, eVar);
                break;
            case "tr":
                bVarA = c.g(jsonReader, eVar);
                break;
            default:
                n.f.c("Unknown shape type " + strM);
                break;
        }
        while (jsonReader.g()) {
            jsonReader.s();
        }
        jsonReader.e();
        return bVarA;
    }
}
