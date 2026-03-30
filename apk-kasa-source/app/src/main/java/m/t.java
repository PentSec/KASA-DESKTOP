package m;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82202a = JsonReader.a.a("w", "h", "ip", "op", "fr", "v", RtspHeaders.Values.LAYERS, "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static JsonReader.a f82203b = JsonReader.a.a("id", RtspHeaders.Values.LAYERS, "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final JsonReader.a f82204c = JsonReader.a.a("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final JsonReader.a f82205d = JsonReader.a.a("cm", "tm", "dr");

    public static com.airbnb.lottie.e a(JsonReader jsonReader) throws IOException {
        HashMap map;
        ArrayList arrayList;
        JsonReader jsonReader2 = jsonReader;
        float fE = n.j.e();
        LongSparseArray<Layer> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList2 = new ArrayList();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        SparseArrayCompat<i.c> sparseArrayCompat = new SparseArrayCompat<>();
        com.airbnb.lottie.e eVar = new com.airbnb.lottie.e();
        jsonReader.c();
        float fJ = 0.0f;
        float fJ2 = 0.0f;
        float fJ3 = 0.0f;
        int iK = 0;
        int iK2 = 0;
        while (jsonReader.g()) {
            switch (jsonReader2.q(f82202a)) {
                case 0:
                    iK = jsonReader.k();
                    break;
                case 1:
                    iK2 = jsonReader.k();
                    break;
                case 2:
                    fJ = (float) jsonReader.j();
                    break;
                case 3:
                    map = map4;
                    arrayList = arrayList3;
                    fJ2 = ((float) jsonReader.j()) - 0.01f;
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
                case 4:
                    map = map4;
                    arrayList = arrayList3;
                    fJ3 = (float) jsonReader.j();
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
                case 5:
                    String[] strArrSplit = jsonReader.m().split("\\.");
                    if (!n.j.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        eVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    map = map4;
                    arrayList = arrayList3;
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
                case 6:
                    e(jsonReader2, eVar, arrayList2, longSparseArray);
                    map = map4;
                    arrayList = arrayList3;
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
                case 7:
                    b(jsonReader2, eVar, map2, map3);
                    map = map4;
                    arrayList = arrayList3;
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
                case 8:
                    d(jsonReader2, map4);
                    map = map4;
                    arrayList = arrayList3;
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
                case 9:
                    c(jsonReader2, eVar, sparseArrayCompat);
                    map = map4;
                    arrayList = arrayList3;
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
                case 10:
                    f(jsonReader2, eVar, arrayList3);
                    map = map4;
                    arrayList = arrayList3;
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
                default:
                    map = map4;
                    arrayList = arrayList3;
                    jsonReader.r();
                    jsonReader.s();
                    map4 = map;
                    arrayList3 = arrayList;
                    break;
            }
            jsonReader2 = jsonReader;
        }
        eVar.r(new Rect(0, 0, (int) (iK * fE), (int) (iK2 * fE)), fJ, fJ2, fJ3, arrayList2, longSparseArray, map2, map3, sparseArrayCompat, map4, arrayList3);
        return eVar;
    }

    private static void b(JsonReader jsonReader, com.airbnb.lottie.e eVar, Map<String, List<Layer>> map, Map<String, com.airbnb.lottie.h> map2) throws IOException {
        jsonReader.b();
        while (jsonReader.g()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.c();
            int iK = 0;
            int iK2 = 0;
            String strM = null;
            String strM2 = null;
            String strM3 = null;
            while (jsonReader.g()) {
                int iQ = jsonReader.q(f82203b);
                if (iQ == 0) {
                    strM = jsonReader.m();
                } else if (iQ == 1) {
                    jsonReader.b();
                    while (jsonReader.g()) {
                        Layer layerB = s.b(jsonReader, eVar);
                        longSparseArray.put(layerB.b(), layerB);
                        arrayList.add(layerB);
                    }
                    jsonReader.d();
                } else if (iQ == 2) {
                    iK = jsonReader.k();
                } else if (iQ == 3) {
                    iK2 = jsonReader.k();
                } else if (iQ == 4) {
                    strM2 = jsonReader.m();
                } else if (iQ != 5) {
                    jsonReader.r();
                    jsonReader.s();
                } else {
                    strM3 = jsonReader.m();
                }
            }
            jsonReader.e();
            if (strM2 != null) {
                com.airbnb.lottie.h hVar = new com.airbnb.lottie.h(iK, iK2, strM, strM2, strM3);
                map2.put(hVar.d(), hVar);
            } else {
                map.put(strM, arrayList);
            }
        }
        jsonReader.d();
    }

    private static void c(JsonReader jsonReader, com.airbnb.lottie.e eVar, SparseArrayCompat<i.c> sparseArrayCompat) throws IOException {
        jsonReader.b();
        while (jsonReader.g()) {
            i.c cVarA = j.a(jsonReader, eVar);
            sparseArrayCompat.put(cVarA.hashCode(), cVarA);
        }
        jsonReader.d();
    }

    private static void d(JsonReader jsonReader, Map<String, i.b> map) throws IOException {
        jsonReader.c();
        while (jsonReader.g()) {
            if (jsonReader.q(f82204c) != 0) {
                jsonReader.r();
                jsonReader.s();
            } else {
                jsonReader.b();
                while (jsonReader.g()) {
                    i.b bVarA = k.a(jsonReader);
                    map.put(bVarA.b(), bVarA);
                }
                jsonReader.d();
            }
        }
        jsonReader.e();
    }

    private static void e(JsonReader jsonReader, com.airbnb.lottie.e eVar, List<Layer> list, LongSparseArray<Layer> longSparseArray) throws IOException {
        jsonReader.b();
        int i11 = 0;
        while (jsonReader.g()) {
            Layer layerB = s.b(jsonReader, eVar);
            if (layerB.d() == Layer.LayerType.IMAGE) {
                i11++;
            }
            list.add(layerB);
            longSparseArray.put(layerB.b(), layerB);
            if (i11 > 4) {
                n.f.c("You have " + i11 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.d();
    }

    private static void f(JsonReader jsonReader, com.airbnb.lottie.e eVar, List<i.g> list) throws IOException {
        jsonReader.b();
        while (jsonReader.g()) {
            jsonReader.c();
            float fJ = 0.0f;
            String strM = null;
            float fJ2 = 0.0f;
            while (jsonReader.g()) {
                int iQ = jsonReader.q(f82205d);
                if (iQ == 0) {
                    strM = jsonReader.m();
                } else if (iQ == 1) {
                    fJ = (float) jsonReader.j();
                } else if (iQ != 2) {
                    jsonReader.r();
                    jsonReader.s();
                } else {
                    fJ2 = (float) jsonReader.j();
                }
            }
            jsonReader.e();
            list.add(new i.g(strM, fJ, fJ2));
        }
        jsonReader.d();
    }
}
