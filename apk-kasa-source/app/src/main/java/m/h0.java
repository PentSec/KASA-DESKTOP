package m;

import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: classes.dex */
class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82179a = JsonReader.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f82180b = JsonReader.a.a("n", "v");

    static ShapeStroke a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        j.b bVarE;
        ArrayList arrayList = new ArrayList();
        float fJ = 0.0f;
        boolean zI = false;
        String strM = null;
        j.b bVar = null;
        j.a aVarC = null;
        j.d dVarH = null;
        j.b bVarE2 = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        while (jsonReader.g()) {
            switch (jsonReader.q(f82179a)) {
                case 0:
                    strM = jsonReader.m();
                    break;
                case 1:
                    aVarC = d.c(jsonReader, eVar);
                    break;
                case 2:
                    bVarE2 = d.e(jsonReader, eVar);
                    break;
                case 3:
                    dVarH = d.h(jsonReader, eVar);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.k() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.k() - 1];
                    break;
                case 6:
                    fJ = (float) jsonReader.j();
                    break;
                case 7:
                    zI = jsonReader.i();
                    break;
                case 8:
                    jsonReader.b();
                    while (jsonReader.g()) {
                        jsonReader.c();
                        String strM2 = null;
                        bVarE = null;
                        while (jsonReader.g()) {
                            int iQ = jsonReader.q(f82180b);
                            if (iQ == 0) {
                                strM2 = jsonReader.m();
                            } else if (iQ != 1) {
                                jsonReader.r();
                                jsonReader.s();
                            } else {
                                bVarE = d.e(jsonReader, eVar);
                            }
                        }
                        jsonReader.e();
                        strM2.hashCode();
                        switch (strM2) {
                            case "d":
                            case "g":
                                eVar.t(true);
                                arrayList.add(bVarE);
                                break;
                            case "o":
                                bVar = bVarE;
                                break;
                        }
                    }
                    jsonReader.d();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    break;
                default:
                    jsonReader.s();
                    break;
            }
        }
        return new ShapeStroke(strM, bVar, arrayList, aVarC, dVarH, bVarE2, lineCapType, lineJoinType, fJ, zI);
    }
}
