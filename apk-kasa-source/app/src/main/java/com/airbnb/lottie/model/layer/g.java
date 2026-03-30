package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.l;
import com.airbnb.lottie.model.DocumentData;
import com.tplink.libtpmediastatistics.SSLClient;
import g.n;
import g.p;
import j.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k.i;
import n.j;

/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends com.airbnb.lottie.model.layer.a {
    private final Paint A;
    private final Paint B;
    private final Map<i.c, List<f.d>> C;
    private final LongSparseArray<String> D;
    private final n E;
    private final com.airbnb.lottie.g F;
    private final com.airbnb.lottie.e G;

    @Nullable
    private g.a<Integer, Integer> H;

    @Nullable
    private g.a<Integer, Integer> I;

    @Nullable
    private g.a<Integer, Integer> J;

    @Nullable
    private g.a<Integer, Integer> K;

    @Nullable
    private g.a<Float, Float> L;

    @Nullable
    private g.a<Float, Float> M;

    @Nullable
    private g.a<Float, Float> N;

    @Nullable
    private g.a<Float, Float> O;

    @Nullable
    private g.a<Float, Float> P;

    @Nullable
    private g.a<Float, Float> Q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final StringBuilder f2519x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f2520y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Matrix f2521z;

    /* JADX INFO: compiled from: TextLayer.java */
    class a extends Paint {
        a(int i11) {
            super(i11);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    class b extends Paint {
        b(int i11) {
            super(i11);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2524a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            f2524a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2524a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2524a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    g(com.airbnb.lottie.g gVar, Layer layer) {
        j.b bVar;
        j.b bVar2;
        j.a aVar;
        j.a aVar2;
        super(gVar, layer);
        this.f2519x = new StringBuilder(2);
        this.f2520y = new RectF();
        this.f2521z = new Matrix();
        this.A = new a(1);
        this.B = new b(1);
        this.C = new HashMap();
        this.D = new LongSparseArray<>();
        this.F = gVar;
        this.G = layer.a();
        n nVarA = layer.q().a();
        this.E = nVarA;
        nVarA.a(this);
        i(nVarA);
        k kVarR = layer.r();
        if (kVarR != null && (aVar2 = kVarR.f79677a) != null) {
            g.a<Integer, Integer> aVarA = aVar2.a();
            this.H = aVarA;
            aVarA.a(this);
            i(this.H);
        }
        if (kVarR != null && (aVar = kVarR.f79678b) != null) {
            g.a<Integer, Integer> aVarA2 = aVar.a();
            this.J = aVarA2;
            aVarA2.a(this);
            i(this.J);
        }
        if (kVarR != null && (bVar2 = kVarR.f79679c) != null) {
            g.a<Float, Float> aVarA3 = bVar2.a();
            this.L = aVarA3;
            aVarA3.a(this);
            i(this.L);
        }
        if (kVarR == null || (bVar = kVarR.f79680d) == null) {
            return;
        }
        g.a<Float, Float> aVarA4 = bVar.a();
        this.N = aVarA4;
        aVarA4.a(this);
        i(this.N);
    }

    private void J(DocumentData.Justification justification, Canvas canvas, float f11) {
        int i11 = c.f2524a[justification.ordinal()];
        if (i11 == 2) {
            canvas.translate(-f11, 0.0f);
        } else {
            if (i11 != 3) {
                return;
            }
            canvas.translate((-f11) / 2.0f, 0.0f);
        }
    }

    private String K(String str, int i11) {
        int iCodePointAt = str.codePointAt(i11);
        int iCharCount = Character.charCount(iCodePointAt) + i11;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!W(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j11 = iCodePointAt;
        if (this.D.containsKey(j11)) {
            return this.D.get(j11);
        }
        this.f2519x.setLength(0);
        while (i11 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i11);
            this.f2519x.appendCodePoint(iCodePointAt3);
            i11 += Character.charCount(iCodePointAt3);
        }
        String string = this.f2519x.toString();
        this.D.put(j11, string);
        return string;
    }

    private void L(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void M(i.c cVar, Matrix matrix, float f11, DocumentData documentData, Canvas canvas) {
        List<f.d> listT = T(cVar);
        for (int i11 = 0; i11 < listT.size(); i11++) {
            Path path = listT.get(i11).getPath();
            path.computeBounds(this.f2520y, false);
            this.f2521z.set(matrix);
            this.f2521z.preTranslate(0.0f, (-documentData.f2407g) * j.e());
            this.f2521z.preScale(f11, f11);
            path.transform(this.f2521z);
            if (documentData.f2411k) {
                P(path, this.A, canvas);
                P(path, this.B, canvas);
            } else {
                P(path, this.B, canvas);
                P(path, this.A, canvas);
            }
        }
    }

    private void N(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.f2411k) {
            L(str, this.A, canvas);
            L(str, this.B, canvas);
        } else {
            L(str, this.B, canvas);
            L(str, this.A, canvas);
        }
    }

    private void O(String str, DocumentData documentData, Canvas canvas, float f11) {
        float fFloatValue;
        int length = 0;
        while (length < str.length()) {
            String strK = K(str, length);
            length += strK.length();
            N(strK, documentData, canvas);
            float fMeasureText = this.A.measureText(strK, 0, 1);
            float f12 = documentData.f2405e / 10.0f;
            g.a<Float, Float> aVar = this.O;
            if (aVar != null) {
                fFloatValue = aVar.h().floatValue();
            } else {
                g.a<Float, Float> aVar2 = this.N;
                if (aVar2 != null) {
                    fFloatValue = aVar2.h().floatValue();
                } else {
                    canvas.translate(fMeasureText + (f12 * f11), 0.0f);
                }
            }
            f12 += fFloatValue;
            canvas.translate(fMeasureText + (f12 * f11), 0.0f);
        }
    }

    private void P(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void Q(String str, DocumentData documentData, Matrix matrix, i.b bVar, Canvas canvas, float f11, float f12) {
        float fFloatValue;
        for (int i11 = 0; i11 < str.length(); i11++) {
            i.c cVar = this.G.c().get(i.c.c(str.charAt(i11), bVar.a(), bVar.c()));
            if (cVar != null) {
                M(cVar, matrix, f12, documentData, canvas);
                float fB = ((float) cVar.b()) * f12 * j.e() * f11;
                float f13 = documentData.f2405e / 10.0f;
                g.a<Float, Float> aVar = this.O;
                if (aVar != null) {
                    fFloatValue = aVar.h().floatValue();
                } else {
                    g.a<Float, Float> aVar2 = this.N;
                    if (aVar2 != null) {
                        fFloatValue = aVar2.h().floatValue();
                    }
                    canvas.translate(fB + (f13 * f11), 0.0f);
                }
                f13 += fFloatValue;
                canvas.translate(fB + (f13 * f11), 0.0f);
            }
        }
    }

    private void R(DocumentData documentData, Matrix matrix, i.b bVar, Canvas canvas) {
        float fFloatValue;
        g.a<Float, Float> aVar = this.Q;
        if (aVar != null) {
            fFloatValue = aVar.h().floatValue();
        } else {
            g.a<Float, Float> aVar2 = this.P;
            fFloatValue = aVar2 != null ? aVar2.h().floatValue() : documentData.f2403c;
        }
        float f11 = fFloatValue / 100.0f;
        float fG = j.g(matrix);
        String str = documentData.f2401a;
        float fE = documentData.f2406f * j.e();
        List<String> listV = V(str);
        int size = listV.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str2 = listV.get(i11);
            float fU = U(str2, bVar, f11, fG);
            canvas.save();
            J(documentData.f2404d, canvas, fU);
            canvas.translate(0.0f, (i11 * fE) - (((size - 1) * fE) / 2.0f));
            Q(str2, documentData, matrix, bVar, canvas, fG, f11);
            canvas.restore();
        }
    }

    private void S(DocumentData documentData, i.b bVar, Matrix matrix, Canvas canvas) {
        float fFloatValue;
        float fG = j.g(matrix);
        Typeface typefaceE = this.F.E(bVar.a(), bVar.c());
        if (typefaceE == null) {
            return;
        }
        String str = documentData.f2401a;
        this.F.D();
        this.A.setTypeface(typefaceE);
        g.a<Float, Float> aVar = this.Q;
        if (aVar != null) {
            fFloatValue = aVar.h().floatValue();
        } else {
            g.a<Float, Float> aVar2 = this.P;
            fFloatValue = aVar2 != null ? aVar2.h().floatValue() : documentData.f2403c;
        }
        this.A.setTextSize(fFloatValue * j.e());
        this.B.setTypeface(this.A.getTypeface());
        this.B.setTextSize(this.A.getTextSize());
        float fE = documentData.f2406f * j.e();
        List<String> listV = V(str);
        int size = listV.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str2 = listV.get(i11);
            J(documentData.f2404d, canvas, this.B.measureText(str2));
            canvas.translate(0.0f, (i11 * fE) - (((size - 1) * fE) / 2.0f));
            O(str2, documentData, canvas, fG);
            canvas.setMatrix(matrix);
        }
    }

    private List<f.d> T(i.c cVar) {
        if (this.C.containsKey(cVar)) {
            return this.C.get(cVar);
        }
        List<i> listA = cVar.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new f.d(this.F, this, listA.get(i11)));
        }
        this.C.put(cVar, arrayList);
        return arrayList;
    }

    private float U(String str, i.b bVar, float f11, float f12) {
        float fB = 0.0f;
        for (int i11 = 0; i11 < str.length(); i11++) {
            i.c cVar = this.G.c().get(i.c.c(str.charAt(i11), bVar.a(), bVar.c()));
            if (cVar != null) {
                fB = (float) (((double) fB) + (cVar.b() * ((double) f11) * ((double) j.e()) * ((double) f12)));
            }
        }
        return fB;
    }

    private List<String> V(String str) {
        return Arrays.asList(str.replaceAll(SSLClient.NEW_LINE, "\r").replaceAll("\n", "\r").split("\r"));
    }

    private boolean W(int i11) {
        return Character.getType(i11) == 16 || Character.getType(i11) == 27 || Character.getType(i11) == 6 || Character.getType(i11) == 28 || Character.getType(i11) == 19;
    }

    @Override // com.airbnb.lottie.model.layer.a, i.e
    public <T> void a(T t11, @Nullable o.c<T> cVar) {
        super.a(t11, cVar);
        if (t11 == l.f2373a) {
            g.a<Integer, Integer> aVar = this.I;
            if (aVar != null) {
                C(aVar);
            }
            if (cVar == null) {
                this.I = null;
                return;
            }
            p pVar = new p(cVar);
            this.I = pVar;
            pVar.a(this);
            i(this.I);
            return;
        }
        if (t11 == l.f2374b) {
            g.a<Integer, Integer> aVar2 = this.K;
            if (aVar2 != null) {
                C(aVar2);
            }
            if (cVar == null) {
                this.K = null;
                return;
            }
            p pVar2 = new p(cVar);
            this.K = pVar2;
            pVar2.a(this);
            i(this.K);
            return;
        }
        if (t11 == l.f2387o) {
            g.a<Float, Float> aVar3 = this.M;
            if (aVar3 != null) {
                C(aVar3);
            }
            if (cVar == null) {
                this.M = null;
                return;
            }
            p pVar3 = new p(cVar);
            this.M = pVar3;
            pVar3.a(this);
            i(this.M);
            return;
        }
        if (t11 == l.f2388p) {
            g.a<Float, Float> aVar4 = this.O;
            if (aVar4 != null) {
                C(aVar4);
            }
            if (cVar == null) {
                this.O = null;
                return;
            }
            p pVar4 = new p(cVar);
            this.O = pVar4;
            pVar4.a(this);
            i(this.O);
            return;
        }
        if (t11 == l.B) {
            g.a<Float, Float> aVar5 = this.Q;
            if (aVar5 != null) {
                C(aVar5);
            }
            if (cVar == null) {
                this.Q = null;
                return;
            }
            p pVar5 = new p(cVar);
            this.Q = pVar5;
            pVar5.a(this);
            i(this.Q);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, f.e
    public void b(RectF rectF, Matrix matrix, boolean z11) {
        super.b(rectF, matrix, z11);
        rectF.set(0.0f, 0.0f, this.G.b().width(), this.G.b().height());
    }

    @Override // com.airbnb.lottie.model.layer.a
    void t(Canvas canvas, Matrix matrix, int i11) {
        canvas.save();
        if (!this.F.o0()) {
            canvas.setMatrix(matrix);
        }
        DocumentData documentDataH = this.E.h();
        i.b bVar = this.G.g().get(documentDataH.f2402b);
        if (bVar == null) {
            canvas.restore();
            return;
        }
        g.a<Integer, Integer> aVar = this.I;
        if (aVar != null) {
            this.A.setColor(aVar.h().intValue());
        } else {
            g.a<Integer, Integer> aVar2 = this.H;
            if (aVar2 != null) {
                this.A.setColor(aVar2.h().intValue());
            } else {
                this.A.setColor(documentDataH.f2408h);
            }
        }
        g.a<Integer, Integer> aVar3 = this.K;
        if (aVar3 != null) {
            this.B.setColor(aVar3.h().intValue());
        } else {
            g.a<Integer, Integer> aVar4 = this.J;
            if (aVar4 != null) {
                this.B.setColor(aVar4.h().intValue());
            } else {
                this.B.setColor(documentDataH.f2409i);
            }
        }
        int iIntValue = ((this.f2503v.h() == null ? 100 : this.f2503v.h().h().intValue()) * 255) / 100;
        this.A.setAlpha(iIntValue);
        this.B.setAlpha(iIntValue);
        g.a<Float, Float> aVar5 = this.M;
        if (aVar5 != null) {
            this.B.setStrokeWidth(aVar5.h().floatValue());
        } else {
            g.a<Float, Float> aVar6 = this.L;
            if (aVar6 != null) {
                this.B.setStrokeWidth(aVar6.h().floatValue());
            } else {
                this.B.setStrokeWidth(documentDataH.f2410j * j.e() * j.g(matrix));
            }
        }
        if (this.F.o0()) {
            R(documentDataH, matrix, bVar, canvas);
        } else {
            S(documentDataH, bVar, matrix, canvas);
        }
        canvas.restore();
    }
}
