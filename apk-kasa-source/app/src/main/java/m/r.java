package m;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: KeyframesParser.java */
/* JADX INFO: loaded from: classes.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static JsonReader.a f82198a = JsonReader.a.a("k");

    static <T> List<o.a<T>> a(JsonReader jsonReader, com.airbnb.lottie.e eVar, float f11, j0<T> j0Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.o() == JsonReader.Token.STRING) {
            eVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.c();
        while (jsonReader.g()) {
            if (jsonReader.q(f82198a) != 0) {
                jsonReader.s();
            } else if (jsonReader.o() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.b();
                if (jsonReader.o() == JsonReader.Token.NUMBER) {
                    arrayList.add(q.b(jsonReader, eVar, f11, j0Var, false));
                } else {
                    while (jsonReader.g()) {
                        arrayList.add(q.b(jsonReader, eVar, f11, j0Var, true));
                    }
                }
                jsonReader.d();
            } else {
                arrayList.add(q.b(jsonReader, eVar, f11, j0Var, false));
            }
        }
        jsonReader.e();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends o.a<T>> list) {
        int i11;
        T t11;
        int size = list.size();
        int i12 = 0;
        while (true) {
            i11 = size - 1;
            if (i12 >= i11) {
                break;
            }
            o.a<T> aVar = list.get(i12);
            i12++;
            o.a<T> aVar2 = list.get(i12);
            aVar.f83719f = Float.valueOf(aVar2.f83718e);
            if (aVar.f83716c == null && (t11 = aVar2.f83715b) != null) {
                aVar.f83716c = t11;
                if (aVar instanceof g.h) {
                    ((g.h) aVar).i();
                }
            }
        }
        o.a<T> aVar3 = list.get(i11);
        if ((aVar3.f83715b == null || aVar3.f83716c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
