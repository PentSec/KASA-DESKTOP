package m;

import android.graphics.PointF;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.tplinkra.common.listing.OrFilter;
import java.io.IOException;

/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: classes.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82209a = JsonReader.a.a("nm", "sy", "pt", "p", "r", OrFilter.FILTER_TYPE, "os", "ir", "is", "hd");

    static PolystarShape a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strM = null;
        PolystarShape.Type typeForValue = null;
        j.b bVarF = null;
        j.m<PointF, PointF> mVarB = null;
        j.b bVarF2 = null;
        j.b bVarE = null;
        j.b bVarE2 = null;
        j.b bVarF3 = null;
        j.b bVarF4 = null;
        boolean zI = false;
        while (jsonReader.g()) {
            switch (jsonReader.q(f82209a)) {
                case 0:
                    strM = jsonReader.m();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.k());
                    break;
                case 2:
                    bVarF = d.f(jsonReader, eVar, false);
                    break;
                case 3:
                    mVarB = a.b(jsonReader, eVar);
                    break;
                case 4:
                    bVarF2 = d.f(jsonReader, eVar, false);
                    break;
                case 5:
                    bVarE2 = d.e(jsonReader, eVar);
                    break;
                case 6:
                    bVarF4 = d.f(jsonReader, eVar, false);
                    break;
                case 7:
                    bVarE = d.e(jsonReader, eVar);
                    break;
                case 8:
                    bVarF3 = d.f(jsonReader, eVar, false);
                    break;
                case 9:
                    zI = jsonReader.i();
                    break;
                default:
                    jsonReader.r();
                    jsonReader.s();
                    break;
            }
        }
        return new PolystarShape(strM, typeForValue, bVarF, mVarB, bVarF2, bVarE, bVarE2, bVarF3, bVarF4, zI);
    }
}
