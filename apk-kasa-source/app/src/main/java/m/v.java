package m;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82206a = JsonReader.a.a("nm", "mm", "hd");

    static MergePaths a(JsonReader jsonReader) throws IOException {
        String strM = null;
        boolean zI = false;
        MergePaths.MergePathsMode mergePathsModeForId = null;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82206a);
            if (iQ == 0) {
                strM = jsonReader.m();
            } else if (iQ == 1) {
                mergePathsModeForId = MergePaths.MergePathsMode.forId(jsonReader.k());
            } else if (iQ != 2) {
                jsonReader.r();
                jsonReader.s();
            } else {
                zI = jsonReader.i();
            }
        }
        return new MergePaths(strM, mergePathsModeForId, zI);
    }
}
