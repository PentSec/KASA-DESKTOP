package m;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.a f82193a = JsonReader.a.a("x", "y");

    /* JADX INFO: compiled from: JsonUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82194a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f82194a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82194a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f82194a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(JsonReader jsonReader, float f11) throws IOException {
        jsonReader.b();
        float fJ = (float) jsonReader.j();
        float fJ2 = (float) jsonReader.j();
        while (jsonReader.o() != JsonReader.Token.END_ARRAY) {
            jsonReader.s();
        }
        jsonReader.d();
        return new PointF(fJ * f11, fJ2 * f11);
    }

    private static PointF b(JsonReader jsonReader, float f11) throws IOException {
        float fJ = (float) jsonReader.j();
        float fJ2 = (float) jsonReader.j();
        while (jsonReader.g()) {
            jsonReader.s();
        }
        return new PointF(fJ * f11, fJ2 * f11);
    }

    private static PointF c(JsonReader jsonReader, float f11) throws IOException {
        jsonReader.c();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (jsonReader.g()) {
            int iQ = jsonReader.q(f82193a);
            if (iQ == 0) {
                fG = g(jsonReader);
            } else if (iQ != 1) {
                jsonReader.r();
                jsonReader.s();
            } else {
                fG2 = g(jsonReader);
            }
        }
        jsonReader.e();
        return new PointF(fG * f11, fG2 * f11);
    }

    @ColorInt
    static int d(JsonReader jsonReader) throws IOException {
        jsonReader.b();
        int iJ = (int) (jsonReader.j() * 255.0d);
        int iJ2 = (int) (jsonReader.j() * 255.0d);
        int iJ3 = (int) (jsonReader.j() * 255.0d);
        while (jsonReader.g()) {
            jsonReader.s();
        }
        jsonReader.d();
        return Color.argb(255, iJ, iJ2, iJ3);
    }

    static PointF e(JsonReader jsonReader, float f11) throws IOException {
        int i11 = a.f82194a[jsonReader.o().ordinal()];
        if (i11 == 1) {
            return b(jsonReader, f11);
        }
        if (i11 == 2) {
            return a(jsonReader, f11);
        }
        if (i11 == 3) {
            return c(jsonReader, f11);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.o());
    }

    static List<PointF> f(JsonReader jsonReader, float f11) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.b();
        while (jsonReader.o() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.b();
            arrayList.add(e(jsonReader, f11));
            jsonReader.d();
        }
        jsonReader.d();
        return arrayList;
    }

    static float g(JsonReader jsonReader) throws IOException {
        JsonReader.Token tokenO = jsonReader.o();
        int i11 = a.f82194a[tokenO.ordinal()];
        if (i11 == 1) {
            return (float) jsonReader.j();
        }
        if (i11 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + tokenO);
        }
        jsonReader.b();
        float fJ = (float) jsonReader.j();
        while (jsonReader.g()) {
            jsonReader.s();
        }
        jsonReader.d();
        return fJ;
    }
}
