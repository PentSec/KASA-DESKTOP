package m;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: AnimatableTransformParser.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82166a = JsonReader.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static JsonReader.a f82167b = JsonReader.a.a("k");

    private static boolean a(j.e eVar) {
        return eVar == null || (eVar.c() && eVar.b().get(0).f83715b.equals(0.0f, 0.0f));
    }

    private static boolean b(j.m<PointF, PointF> mVar) {
        return mVar == null || (!(mVar instanceof j.i) && mVar.c() && mVar.b().get(0).f83715b.equals(0.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean c(j.b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((o.a) bVar.b().get(0)).f83715b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean d(j.g gVar) {
        return gVar == null || (gVar.c() && ((o.d) ((o.a) gVar.b().get(0)).f83715b).a(1.0f, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean e(j.b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((o.a) bVar.b().get(0)).f83715b).floatValue() == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean f(j.b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((o.a) bVar.b().get(0)).f83715b).floatValue() == 0.0f);
    }

    public static j.l g(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        boolean z11;
        boolean z12 = false;
        boolean z13 = jsonReader.o() == JsonReader.Token.BEGIN_OBJECT;
        if (z13) {
            jsonReader.c();
        }
        j.b bVar = null;
        j.e eVarA = null;
        j.m<PointF, PointF> mVarB = null;
        j.g gVarJ = null;
        j.b bVarF = null;
        j.b bVarF2 = null;
        j.d dVarH = null;
        j.b bVarF3 = null;
        j.b bVarF4 = null;
        while (jsonReader.g()) {
            switch (jsonReader.q(f82166a)) {
                case 0:
                    boolean z14 = z12;
                    jsonReader.c();
                    while (jsonReader.g()) {
                        if (jsonReader.q(f82167b) != 0) {
                            jsonReader.r();
                            jsonReader.s();
                        } else {
                            eVarA = a.a(jsonReader, eVar);
                        }
                    }
                    jsonReader.e();
                    z12 = z14;
                    continue;
                case 1:
                    mVarB = a.b(jsonReader, eVar);
                    continue;
                case 2:
                    gVarJ = d.j(jsonReader, eVar);
                    continue;
                case 3:
                    eVar.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    dVarH = d.h(jsonReader, eVar);
                    continue;
                case 6:
                    bVarF3 = d.f(jsonReader, eVar, z12);
                    continue;
                case 7:
                    bVarF4 = d.f(jsonReader, eVar, z12);
                    continue;
                case 8:
                    bVarF = d.f(jsonReader, eVar, z12);
                    continue;
                case 9:
                    bVarF2 = d.f(jsonReader, eVar, z12);
                    continue;
                default:
                    jsonReader.r();
                    jsonReader.s();
                    continue;
            }
            j.b bVarF5 = d.f(jsonReader, eVar, z12);
            if (bVarF5.b().isEmpty()) {
                bVarF5.b().add(new o.a(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f())));
            } else {
                if (((o.a) bVarF5.b().get(0)).f83715b == 0) {
                    z11 = false;
                    bVarF5.b().set(0, new o.a(eVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(eVar.f())));
                }
                z12 = z11;
                bVar = bVarF5;
            }
            z11 = false;
            z12 = z11;
            bVar = bVarF5;
        }
        if (z13) {
            jsonReader.e();
        }
        j.e eVar2 = a(eVarA) ? null : eVarA;
        j.m<PointF, PointF> mVar = b(mVarB) ? null : mVarB;
        j.b bVar2 = c(bVar) ? null : bVar;
        if (d(gVarJ)) {
            gVarJ = null;
        }
        return new j.l(eVar2, mVar, gVarJ, bVar2, dVarH, bVarF3, bVarF4, f(bVarF) ? null : bVarF, e(bVarF2) ? null : bVarF2);
    }
}
