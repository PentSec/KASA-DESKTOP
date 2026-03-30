package m;

import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: classes.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82189a = JsonReader.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f82190b = JsonReader.a.a("p", "k");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final JsonReader.a f82191c = JsonReader.a.a("n", "v");

    static com.airbnb.lottie.model.content.a a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String str;
        j.c cVar;
        ArrayList arrayList = new ArrayList();
        float fJ = 0.0f;
        String strM = null;
        GradientType gradientType = null;
        j.c cVarG = null;
        j.d dVarH = null;
        j.f fVarI = null;
        j.f fVarI2 = null;
        j.b bVarE = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        j.b bVar = null;
        boolean zI = false;
        while (jsonReader.g()) {
            switch (jsonReader.q(f82189a)) {
                case 0:
                    strM = jsonReader.m();
                    continue;
                case 1:
                    str = strM;
                    jsonReader.c();
                    int iK = -1;
                    while (jsonReader.g()) {
                        int iQ = jsonReader.q(f82190b);
                        if (iQ != 0) {
                            cVar = cVarG;
                            if (iQ != 1) {
                                jsonReader.r();
                                jsonReader.s();
                            } else {
                                cVarG = d.g(jsonReader, eVar, iK);
                            }
                        } else {
                            cVar = cVarG;
                            iK = jsonReader.k();
                        }
                        cVarG = cVar;
                    }
                    jsonReader.e();
                    break;
                case 2:
                    dVarH = d.h(jsonReader, eVar);
                    continue;
                case 3:
                    str = strM;
                    gradientType = jsonReader.k() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    fVarI = d.i(jsonReader, eVar);
                    continue;
                case 5:
                    fVarI2 = d.i(jsonReader, eVar);
                    continue;
                case 6:
                    bVarE = d.e(jsonReader, eVar);
                    continue;
                case 7:
                    str = strM;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.k() - 1];
                    break;
                case 8:
                    str = strM;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.k() - 1];
                    break;
                case 9:
                    str = strM;
                    fJ = (float) jsonReader.j();
                    break;
                case 10:
                    zI = jsonReader.i();
                    continue;
                case 11:
                    jsonReader.b();
                    while (jsonReader.g()) {
                        jsonReader.c();
                        String strM2 = null;
                        j.b bVarE2 = null;
                        while (jsonReader.g()) {
                            int iQ2 = jsonReader.q(f82191c);
                            if (iQ2 != 0) {
                                j.b bVar2 = bVar;
                                if (iQ2 != 1) {
                                    jsonReader.r();
                                    jsonReader.s();
                                } else {
                                    bVarE2 = d.e(jsonReader, eVar);
                                }
                                bVar = bVar2;
                            } else {
                                strM2 = jsonReader.m();
                            }
                        }
                        j.b bVar3 = bVar;
                        jsonReader.e();
                        if (strM2.equals("o")) {
                            bVar = bVarE2;
                        } else {
                            if (strM2.equals("d") || strM2.equals("g")) {
                                eVar.t(true);
                                arrayList.add(bVarE2);
                            }
                            bVar = bVar3;
                        }
                    }
                    j.b bVar4 = bVar;
                    jsonReader.d();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    bVar = bVar4;
                    continue;
                default:
                    jsonReader.r();
                    jsonReader.s();
                    continue;
            }
            strM = str;
        }
        return new com.airbnb.lottie.model.content.a(strM, gradientType, cVarG, dVarH, fVarI, fVarI2, bVarE, lineCapType, lineJoinType, fJ, arrayList, bVar, zI);
    }
}
