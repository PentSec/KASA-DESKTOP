package m;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: GradientFillParser.java */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82187a = JsonReader.a.a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f82188b = JsonReader.a.a("p", "k");

    static k.d a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        Path.FillType fillType = Path.FillType.WINDING;
        String strM = null;
        GradientType gradientType = null;
        j.c cVarG = null;
        j.d dVarH = null;
        j.f fVarI = null;
        j.f fVarI2 = null;
        boolean zI = false;
        while (jsonReader.g()) {
            switch (jsonReader.q(f82187a)) {
                case 0:
                    strM = jsonReader.m();
                    break;
                case 1:
                    jsonReader.c();
                    int iK = -1;
                    while (jsonReader.g()) {
                        int iQ = jsonReader.q(f82188b);
                        if (iQ == 0) {
                            iK = jsonReader.k();
                        } else if (iQ != 1) {
                            jsonReader.r();
                            jsonReader.s();
                        } else {
                            cVarG = d.g(jsonReader, eVar, iK);
                        }
                    }
                    jsonReader.e();
                    break;
                case 2:
                    dVarH = d.h(jsonReader, eVar);
                    break;
                case 3:
                    gradientType = jsonReader.k() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    fVarI = d.i(jsonReader, eVar);
                    break;
                case 5:
                    fVarI2 = d.i(jsonReader, eVar);
                    break;
                case 6:
                    fillType = jsonReader.k() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zI = jsonReader.i();
                    break;
                default:
                    jsonReader.r();
                    jsonReader.s();
                    break;
            }
        }
        return new k.d(strM, gradientType, fillType, cVarG, dVarH, fVarI, fVarI2, null, null, zI);
    }
}
