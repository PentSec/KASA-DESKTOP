package m;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JsonReader.a f82161a = JsonReader.a.a("k", "x", "y");

    public static j.e a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.o() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.b();
            while (jsonReader.g()) {
                arrayList.add(w.a(jsonReader, eVar));
            }
            jsonReader.d();
            r.b(arrayList);
        } else {
            arrayList.add(new o.a(p.e(jsonReader, n.j.e())));
        }
        return new j.e(arrayList);
    }

    static j.m<PointF, PointF> b(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        jsonReader.c();
        j.e eVarA = null;
        j.b bVarE = null;
        boolean z11 = false;
        j.b bVarE2 = null;
        while (jsonReader.o() != JsonReader.Token.END_OBJECT) {
            int iQ = jsonReader.q(f82161a);
            if (iQ == 0) {
                eVarA = a(jsonReader, eVar);
            } else if (iQ != 1) {
                if (iQ != 2) {
                    jsonReader.r();
                    jsonReader.s();
                } else if (jsonReader.o() == JsonReader.Token.STRING) {
                    jsonReader.s();
                    z11 = true;
                } else {
                    bVarE = d.e(jsonReader, eVar);
                }
            } else if (jsonReader.o() == JsonReader.Token.STRING) {
                jsonReader.s();
                z11 = true;
            } else {
                bVarE2 = d.e(jsonReader, eVar);
            }
        }
        jsonReader.e();
        if (z11) {
            eVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new j.i(bVarE2, bVarE);
    }
}
