package vo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Priority;
import com.bumptech.glide.i;
import com.bumptech.glide.j;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import java.io.File;

/* JADX INFO: compiled from: GlideRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public class f<TranscodeType> extends com.bumptech.glide.h<TranscodeType> {
    f(@NonNull com.bumptech.glide.c cVar, @NonNull i iVar, @NonNull Class<TranscodeType> cls, @NonNull Context context) {
        super(cVar, iVar, cls, context);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> p0(boolean z11) {
        return (f) super.p0(z11);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> s0(@NonNull y.h<Bitmap> hVar) {
        return (f) super.s0(hVar);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: C1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> u0(@NonNull y.h<Bitmap>... hVarArr) {
        return (f) super.u0(hVarArr);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: D1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> Y0(@NonNull j<?, ? super TranscodeType> jVar) {
        return (f) super.Y0(jVar);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: E1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> v0(boolean z11) {
        return (f) super.v0(z11);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> w0(@Nullable com.bumptech.glide.request.f<TranscodeType> fVar) {
        return (f) super.w0(fVar);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> d(@NonNull com.bumptech.glide.request.a<?> aVar) {
        return (f) super.d(aVar);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> f() {
        return (f) super.f();
    }

    @Override // com.bumptech.glide.h, com.bumptech.glide.request.a
    @CheckResult
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public f<TranscodeType> g() {
        return (f) super.g();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> h(@NonNull Class<?> cls) {
        return (f) super.h(cls);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> j(@NonNull com.bumptech.glide.load.engine.h hVar) {
        return (f) super.j(hVar);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> m(@NonNull DownsampleStrategy downsampleStrategy) {
        return (f) super.m(downsampleStrategy);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> n(@DrawableRes int i11) {
        return (f) super.n(i11);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> K0(@Nullable com.bumptech.glide.request.f<TranscodeType> fVar) {
        return (f) super.K0(fVar);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> L0(@Nullable Bitmap bitmap) {
        return (f) super.L0(bitmap);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> M0(@Nullable Drawable drawable) {
        return (f) super.M0(drawable);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> N0(@Nullable Uri uri) {
        return (f) super.N0(uri);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> O0(@Nullable File file) {
        return (f) super.O0(file);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> P0(@Nullable @DrawableRes @RawRes Integer num) {
        return (f) super.P0(num);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> Q0(@Nullable Object obj) {
        return (f) super.Q0(obj);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> R0(@Nullable String str) {
        return (f) super.R0(str);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> Y() {
        return (f) super.Y();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> Z() {
        return (f) super.Z();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> b0() {
        return (f) super.b0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> c0() {
        return (f) super.c0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> f0(int i11, int i12) {
        return (f) super.f0(i11, i12);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> g0(@DrawableRes int i11) {
        return (f) super.g0(i11);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> h0(@Nullable Drawable drawable) {
        return (f) super.h0(drawable);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> i0(@NonNull Priority priority) {
        return (f) super.i0(priority);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public <Y> f<TranscodeType> m0(@NonNull y.d<Y> dVar, @NonNull Y y11) {
        return (f) super.m0(dVar, y11);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> n0(@NonNull y.b bVar) {
        return (f) super.n0(bVar);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> o0(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        return (f) super.o0(f11);
    }
}
