package m;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82199a = JsonReader.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f82200b = JsonReader.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final JsonReader.a f82201c = JsonReader.a.a("nm");

    public static Layer a(com.airbnb.lottie.e eVar) {
        Rect rectB = eVar.b();
        return new Layer(Collections.emptyList(), eVar, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, Collections.emptyList(), new j.l(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, Collections.emptyList(), Layer.MatteType.NONE, null, false);
    }

    public static Layer b(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        float f11;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        jsonReader.c();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Layer.MatteType matteType2 = matteType;
        String strM = null;
        j.l lVarG = null;
        j.j jVarD = null;
        j.k kVarA = null;
        j.b bVarF = null;
        long jK = 0;
        int iK = 0;
        int iK2 = 0;
        int color = 0;
        int iK3 = 0;
        int iK4 = 0;
        boolean zI = false;
        float fJ = 1.0f;
        long jK2 = -1;
        float fJ2 = 0.0f;
        float fJ3 = 0.0f;
        String strM2 = "UNSET";
        String strM3 = null;
        Layer.LayerType layerType = null;
        float fJ4 = 0.0f;
        while (jsonReader.g()) {
            switch (jsonReader.q(f82199a)) {
                case 0:
                    strM2 = jsonReader.m();
                    break;
                case 1:
                    jK = jsonReader.k();
                    break;
                case 2:
                    strM = jsonReader.m();
                    break;
                case 3:
                    int iK5 = jsonReader.k();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iK5 < layerType.ordinal()) {
                        layerType = Layer.LayerType.values()[iK5];
                    }
                    break;
                case 4:
                    jK2 = jsonReader.k();
                    break;
                case 5:
                    iK = (int) (jsonReader.k() * n.j.e());
                    break;
                case 6:
                    iK2 = (int) (jsonReader.k() * n.j.e());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.m());
                    break;
                case 8:
                    lVarG = c.g(jsonReader, eVar);
                    break;
                case 9:
                    matteType2 = Layer.MatteType.values()[jsonReader.k()];
                    eVar.q(1);
                    break;
                case 10:
                    jsonReader.b();
                    while (jsonReader.g()) {
                        arrayList3.add(u.a(jsonReader, eVar));
                    }
                    eVar.q(arrayList3.size());
                    jsonReader.d();
                    break;
                case 11:
                    jsonReader.b();
                    while (jsonReader.g()) {
                        k.b bVarA = g.a(jsonReader, eVar);
                        if (bVarA != null) {
                            arrayList4.add(bVarA);
                        }
                    }
                    jsonReader.d();
                    break;
                case 12:
                    jsonReader.c();
                    while (jsonReader.g()) {
                        int iQ = jsonReader.q(f82200b);
                        if (iQ == 0) {
                            jVarD = d.d(jsonReader, eVar);
                        } else if (iQ != 1) {
                            jsonReader.r();
                            jsonReader.s();
                        } else {
                            jsonReader.b();
                            if (jsonReader.g()) {
                                kVarA = b.a(jsonReader, eVar);
                            }
                            while (jsonReader.g()) {
                                jsonReader.s();
                            }
                            jsonReader.d();
                        }
                    }
                    jsonReader.e();
                    break;
                case 13:
                    jsonReader.b();
                    ArrayList arrayList5 = new ArrayList();
                    while (jsonReader.g()) {
                        jsonReader.c();
                        while (jsonReader.g()) {
                            if (jsonReader.q(f82201c) != 0) {
                                jsonReader.r();
                                jsonReader.s();
                            } else {
                                arrayList5.add(jsonReader.m());
                            }
                        }
                        jsonReader.e();
                    }
                    jsonReader.d();
                    eVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    break;
                case 14:
                    fJ = (float) jsonReader.j();
                    break;
                case 15:
                    fJ3 = (float) jsonReader.j();
                    break;
                case 16:
                    iK3 = (int) (jsonReader.k() * n.j.e());
                    break;
                case 17:
                    iK4 = (int) (jsonReader.k() * n.j.e());
                    break;
                case 18:
                    fJ2 = (float) jsonReader.j();
                    break;
                case 19:
                    fJ4 = (float) jsonReader.j();
                    break;
                case 20:
                    bVarF = d.f(jsonReader, eVar, false);
                    break;
                case 21:
                    strM3 = jsonReader.m();
                    break;
                case 22:
                    zI = jsonReader.i();
                    break;
                default:
                    jsonReader.r();
                    jsonReader.s();
                    break;
            }
        }
        jsonReader.e();
        float f12 = fJ2 / fJ;
        float f13 = fJ4 / fJ;
        ArrayList arrayList6 = new ArrayList();
        if (f12 > 0.0f) {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new o.a(eVar, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(f12)));
            f11 = 0.0f;
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            f11 = 0.0f;
        }
        if (f13 <= f11) {
            f13 = eVar.f();
        }
        arrayList2.add(new o.a(eVar, fValueOf, fValueOf, null, f12, Float.valueOf(f13)));
        arrayList2.add(new o.a(eVar, fValueOf2, fValueOf2, null, f13, Float.valueOf(Float.MAX_VALUE)));
        if (strM2.endsWith(".ai") || "ai".equals(strM3)) {
            eVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList4, eVar, strM2, jK, layerType, jK2, strM, arrayList, lVarG, iK, iK2, color, fJ, fJ3, iK3, iK4, jVarD, kVarA, arrayList2, matteType2, bVarF, zI);
    }
}
