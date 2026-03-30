package m;

import android.graphics.Color;
import androidx.annotation.IntRange;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GradientColorParser.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements j0<k.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f82186a;

    public l(int i11) {
        this.f82186a = i11;
    }

    private void b(k.c cVar, List<Float> list) {
        int i11 = this.f82186a * 4;
        if (list.size() <= i11) {
            return;
        }
        int size = (list.size() - i11) / 2;
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int i12 = 0;
        while (i11 < list.size()) {
            if (i11 % 2 == 0) {
                dArr[i12] = list.get(i11).floatValue();
            } else {
                dArr2[i12] = list.get(i11).floatValue();
                i12++;
            }
            i11++;
        }
        for (int i13 = 0; i13 < cVar.c(); i13++) {
            int i14 = cVar.a()[i13];
            cVar.a()[i13] = Color.argb(c(cVar.b()[i13], dArr, dArr2), Color.red(i14), Color.green(i14), Color.blue(i14));
        }
    }

    @IntRange(from = 0, to = 255)
    private int c(double d11, double[] dArr, double[] dArr2) {
        double dI;
        int i11 = 1;
        while (true) {
            if (i11 >= dArr.length) {
                dI = dArr2[dArr2.length - 1];
                break;
            }
            int i12 = i11 - 1;
            double d12 = dArr[i12];
            double d13 = dArr[i11];
            if (d13 >= d11) {
                dI = n.i.i(dArr2[i12], dArr2[i11], (d11 - d12) / (d13 - d12));
                break;
            }
            i11++;
        }
        return (int) (dI * 255.0d);
    }

    @Override // m.j0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public k.c a(JsonReader jsonReader, float f11) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z11 = jsonReader.o() == JsonReader.Token.BEGIN_ARRAY;
        if (z11) {
            jsonReader.b();
        }
        while (jsonReader.g()) {
            arrayList.add(Float.valueOf((float) jsonReader.j()));
        }
        if (z11) {
            jsonReader.d();
        }
        if (this.f82186a == -1) {
            this.f82186a = arrayList.size() / 4;
        }
        int i11 = this.f82186a;
        float[] fArr = new float[i11];
        int[] iArr = new int[i11];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < this.f82186a * 4; i14++) {
            int i15 = i14 / 4;
            double dFloatValue = arrayList.get(i14).floatValue();
            int i16 = i14 % 4;
            if (i16 == 0) {
                fArr[i15] = (float) dFloatValue;
            } else if (i16 == 1) {
                i12 = (int) (dFloatValue * 255.0d);
            } else if (i16 == 2) {
                i13 = (int) (dFloatValue * 255.0d);
            } else if (i16 == 3) {
                iArr[i15] = Color.argb(255, i12, i13, (int) (dFloatValue * 255.0d));
            }
        }
        k.c cVar = new k.c(fArr, iArr);
        b(cVar, arrayList);
        return cVar;
    }
}
