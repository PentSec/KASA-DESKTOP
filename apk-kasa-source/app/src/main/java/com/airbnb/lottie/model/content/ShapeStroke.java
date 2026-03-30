package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.airbnb.lottie.g;
import f.c;
import f.r;
import j.d;
import java.util.List;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public class ShapeStroke implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final j.b f2430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<j.b> f2431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.a f2432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f2433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j.b f2434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final LineCapType f2435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final LineJoinType f2436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f2437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f2438j;

    public enum LineCapType {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i11 = a.f2439a[ordinal()];
            return i11 != 1 ? i11 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum LineJoinType {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i11 = a.f2440b[ordinal()];
            if (i11 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i11 == 2) {
                return Paint.Join.MITER;
            }
            if (i11 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2440b;

        static {
            int[] iArr = new int[LineJoinType.values().length];
            f2440b = iArr;
            try {
                iArr[LineJoinType.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2440b[LineJoinType.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2440b[LineJoinType.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LineCapType.values().length];
            f2439a = iArr2;
            try {
                iArr2[LineCapType.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2439a[LineCapType.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2439a[LineCapType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ShapeStroke(String str, @Nullable j.b bVar, List<j.b> list, j.a aVar, d dVar, j.b bVar2, LineCapType lineCapType, LineJoinType lineJoinType, float f11, boolean z11) {
        this.f2429a = str;
        this.f2430b = bVar;
        this.f2431c = list;
        this.f2432d = aVar;
        this.f2433e = dVar;
        this.f2434f = bVar2;
        this.f2435g = lineCapType;
        this.f2436h = lineJoinType;
        this.f2437i = f11;
        this.f2438j = z11;
    }

    @Override // k.b
    public c a(g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new r(gVar, aVar, this);
    }

    public LineCapType b() {
        return this.f2435g;
    }

    public j.a c() {
        return this.f2432d;
    }

    public j.b d() {
        return this.f2430b;
    }

    public LineJoinType e() {
        return this.f2436h;
    }

    public List<j.b> f() {
        return this.f2431c;
    }

    public float g() {
        return this.f2437i;
    }

    public String h() {
        return this.f2429a;
    }

    public d i() {
        return this.f2433e;
    }

    public j.b j() {
        return this.f2434f;
    }

    public boolean k() {
        return this.f2438j;
    }
}
