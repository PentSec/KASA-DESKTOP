package m;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ShapeDataParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 implements j0<k.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f82169a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f82170b = JsonReader.a.a("c", "v", "i", "o");

    private d0() {
    }

    @Override // m.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k.g a(JsonReader jsonReader, float f11) throws IOException {
        if (jsonReader.o() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.b();
        }
        jsonReader.c();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zI = false;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82170b);
            if (iQ == 0) {
                zI = jsonReader.i();
            } else if (iQ == 1) {
                listF = p.f(jsonReader, f11);
            } else if (iQ == 2) {
                listF2 = p.f(jsonReader, f11);
            } else if (iQ != 3) {
                jsonReader.r();
                jsonReader.s();
            } else {
                listF3 = p.f(jsonReader, f11);
            }
        }
        jsonReader.e();
        if (jsonReader.o() == JsonReader.Token.END_ARRAY) {
            jsonReader.d();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new k.g(new PointF(), false, Collections.emptyList());
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 1; i11 < size; i11++) {
            PointF pointF2 = listF.get(i11);
            int i12 = i11 - 1;
            arrayList.add(new i.a(n.i.a(listF.get(i12), listF3.get(i12)), n.i.a(pointF2, listF2.get(i11)), pointF2));
        }
        if (zI) {
            PointF pointF3 = listF.get(0);
            int i13 = size - 1;
            arrayList.add(new i.a(n.i.a(listF.get(i13), listF3.get(i13)), n.i.a(pointF3, listF2.get(0)), pointF3));
        }
        return new k.g(pointF, zI, arrayList);
    }
}
