package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    private static final i<Throwable> A = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f2244z = "LottieAnimationView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<com.airbnb.lottie.e> f2245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i<Throwable> f2246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private i<Throwable> f2247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @DrawableRes
    private int f2248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f2249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2251g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @RawRes
    private int f2252i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2253k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f2256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RenderMode f2258s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Set<k> f2259v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2260w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private n<com.airbnb.lottie.e> f2261x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private com.airbnb.lottie.e f2262y;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f2263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f2265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f2267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2268f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f2269g;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.f2263a);
            parcel.writeFloat(this.f2265c);
            parcel.writeInt(this.f2266d ? 1 : 0);
            parcel.writeString(this.f2267e);
            parcel.writeInt(this.f2268f);
            parcel.writeInt(this.f2269g);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f2263a = parcel.readString();
            this.f2265c = parcel.readFloat();
            this.f2266d = parcel.readInt() == 1;
            this.f2267e = parcel.readString();
            this.f2268f = parcel.readInt();
            this.f2269g = parcel.readInt();
        }
    }

    class a implements i<Throwable> {
        a() {
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            if (!n.j.k(th2)) {
                throw new IllegalStateException("Unable to parse composition", th2);
            }
            n.f.d("Unable to load composition.", th2);
        }
    }

    class b implements i<com.airbnb.lottie.e> {
        b() {
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(com.airbnb.lottie.e eVar) {
            LottieAnimationView.this.setComposition(eVar);
        }
    }

    class c implements i<Throwable> {
        c() {
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            if (LottieAnimationView.this.f2248d != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f2248d);
            }
            (LottieAnimationView.this.f2247c == null ? LottieAnimationView.A : LottieAnimationView.this.f2247c).onResult(th2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> extends o.c<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o.e f2272d;

        d(o.e eVar) {
            this.f2272d = eVar;
        }

        @Override // o.c
        public T a(o.b<T> bVar) {
            return (T) this.f2272d.a(bVar);
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2274a;

        static {
            int[] iArr = new int[RenderMode.values().length];
            f2274a = iArr;
            try {
                iArr[RenderMode.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2274a[RenderMode.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2274a[RenderMode.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f2245a = new b();
        this.f2246b = new c();
        this.f2248d = 0;
        this.f2249e = new g();
        this.f2253k = false;
        this.f2254o = false;
        this.f2255p = false;
        this.f2256q = false;
        this.f2257r = true;
        this.f2258s = RenderMode.AUTOMATIC;
        this.f2259v = new HashSet();
        this.f2260w = 0;
        m(null, q.lottieAnimationViewStyle);
    }

    private void i() {
        n<com.airbnb.lottie.e> nVar = this.f2261x;
        if (nVar != null) {
            nVar.k(this.f2245a);
            this.f2261x.j(this.f2246b);
        }
    }

    private void j() {
        this.f2262y = null;
        this.f2249e.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void l() {
        /*
            r5 = this;
            int[] r0 = com.airbnb.lottie.LottieAnimationView.e.f2274a
            com.airbnb.lottie.RenderMode r1 = r5.f2258s
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L36
            if (r0 == r1) goto L13
            r3 = 3
            if (r0 == r3) goto L15
        L13:
            r1 = r2
            goto L36
        L15:
            com.airbnb.lottie.e r0 = r5.f2262y
            r3 = 0
            if (r0 == 0) goto L27
            boolean r0 = r0.p()
            if (r0 == 0) goto L27
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r0 >= r4) goto L27
            goto L34
        L27:
            com.airbnb.lottie.e r0 = r5.f2262y
            if (r0 == 0) goto L33
            int r0 = r0.l()
            r4 = 4
            if (r0 <= r4) goto L33
            goto L34
        L33:
            r3 = r2
        L34:
            if (r3 == 0) goto L13
        L36:
            int r0 = r5.getLayerType()
            if (r1 == r0) goto L40
            r0 = 0
            r5.setLayerType(r1, r0)
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.l():void");
    }

    private void m(@Nullable AttributeSet attributeSet, @AttrRes int i11) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.LottieAnimationView, i11, 0);
        if (!isInEditMode()) {
            this.f2257r = typedArrayObtainStyledAttributes.getBoolean(r.LottieAnimationView_lottie_cacheComposition, true);
            int i12 = r.LottieAnimationView_lottie_rawRes;
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i12);
            int i13 = r.LottieAnimationView_lottie_fileName;
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i13);
            int i14 = r.LottieAnimationView_lottie_url;
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i14);
            if (zHasValue && zHasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            if (zHasValue) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(i13);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(i14)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(r.LottieAnimationView_lottie_fallbackRes, 0));
        }
        if (typedArrayObtainStyledAttributes.getBoolean(r.LottieAnimationView_lottie_autoPlay, false)) {
            this.f2255p = true;
            this.f2256q = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(r.LottieAnimationView_lottie_loop, false)) {
            this.f2249e.f0(-1);
        }
        int i15 = r.LottieAnimationView_lottie_repeatMode;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(i15, 1));
        }
        int i16 = r.LottieAnimationView_lottie_repeatCount;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(i16, -1));
        }
        int i17 = r.LottieAnimationView_lottie_speed;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(i17, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(r.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(typedArrayObtainStyledAttributes.getFloat(r.LottieAnimationView_lottie_progress, 0.0f));
        k(typedArrayObtainStyledAttributes.getBoolean(r.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        int i18 = r.LottieAnimationView_lottie_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            f(new i.d("**"), l.C, new o.c(new s(typedArrayObtainStyledAttributes.getColor(i18, 0))));
        }
        int i19 = r.LottieAnimationView_lottie_scale;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            this.f2249e.i0(typedArrayObtainStyledAttributes.getFloat(i19, 1.0f));
        }
        int i21 = r.LottieAnimationView_lottie_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i21)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i21, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (getScaleType() != null) {
            this.f2249e.j0(getScaleType());
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f2249e.l0(Boolean.valueOf(n.j.f(getContext()) != 0.0f));
        l();
        this.f2250f = true;
    }

    private void setCompositionTask(n<com.airbnb.lottie.e> nVar) {
        j();
        i();
        this.f2261x = nVar.f(this.f2245a).e(this.f2246b);
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z11) {
        com.airbnb.lottie.d.a("buildDrawingCache");
        this.f2260w++;
        super.buildDrawingCache(z11);
        if (this.f2260w == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z11) == null) {
            setRenderMode(RenderMode.HARDWARE);
        }
        this.f2260w--;
        com.airbnb.lottie.d.b("buildDrawingCache");
    }

    public void d(Animator.AnimatorListener animatorListener) {
        this.f2249e.c(animatorListener);
    }

    public boolean e(@NonNull k kVar) {
        com.airbnb.lottie.e eVar = this.f2262y;
        if (eVar != null) {
            kVar.a(eVar);
        }
        return this.f2259v.add(kVar);
    }

    public <T> void f(i.d dVar, T t11, o.c<T> cVar) {
        this.f2249e.d(dVar, t11, cVar);
    }

    public <T> void g(i.d dVar, T t11, o.e<T> eVar) {
        this.f2249e.d(dVar, t11, new d(eVar));
    }

    @Nullable
    public com.airbnb.lottie.e getComposition() {
        return this.f2262y;
    }

    public long getDuration() {
        com.airbnb.lottie.e eVar = this.f2262y;
        if (eVar != null) {
            return (long) eVar.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f2249e.q();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f2249e.t();
    }

    public float getMaxFrame() {
        return this.f2249e.u();
    }

    public float getMinFrame() {
        return this.f2249e.w();
    }

    @Nullable
    public p getPerformanceTracker() {
        return this.f2249e.x();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.f2249e.y();
    }

    public int getRepeatCount() {
        return this.f2249e.z();
    }

    public int getRepeatMode() {
        return this.f2249e.A();
    }

    public float getScale() {
        return this.f2249e.B();
    }

    public float getSpeed() {
        return this.f2249e.C();
    }

    @MainThread
    public void h() {
        this.f2255p = false;
        this.f2254o = false;
        this.f2253k = false;
        this.f2249e.f();
        l();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        g gVar = this.f2249e;
        if (drawable2 == gVar) {
            super.invalidateDrawable(gVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void k(boolean z11) {
        this.f2249e.k(z11);
    }

    public boolean n() {
        return this.f2249e.F();
    }

    @Deprecated
    public void o(boolean z11) {
        this.f2249e.f0(z11 ? -1 : 0);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2256q || this.f2255p) {
            q();
            this.f2256q = false;
            this.f2255p = false;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (n()) {
            h();
            this.f2255p = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.f2263a;
        this.f2251g = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.f2251g);
        }
        int i11 = savedState.f2264b;
        this.f2252i = i11;
        if (i11 != 0) {
            setAnimation(i11);
        }
        setProgress(savedState.f2265c);
        if (savedState.f2266d) {
            q();
        }
        this.f2249e.S(savedState.f2267e);
        setRepeatMode(savedState.f2268f);
        setRepeatCount(savedState.f2269g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2263a = this.f2251g;
        savedState.f2264b = this.f2252i;
        savedState.f2265c = this.f2249e.y();
        savedState.f2266d = this.f2249e.F() || (!ViewCompat.isAttachedToWindow(this) && this.f2255p);
        savedState.f2267e = this.f2249e.t();
        savedState.f2268f = this.f2249e.A();
        savedState.f2269g = this.f2249e.z();
        return savedState;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i11) {
        if (this.f2250f) {
            if (!isShown()) {
                if (n()) {
                    p();
                    this.f2254o = true;
                    return;
                }
                return;
            }
            if (this.f2254o) {
                u();
            } else if (this.f2253k) {
                q();
            }
            this.f2254o = false;
            this.f2253k = false;
        }
    }

    @MainThread
    public void p() {
        this.f2256q = false;
        this.f2255p = false;
        this.f2254o = false;
        this.f2253k = false;
        this.f2249e.H();
        l();
    }

    @MainThread
    public void q() {
        if (!isShown()) {
            this.f2253k = true;
        } else {
            this.f2249e.I();
            l();
        }
    }

    public void r() {
        this.f2249e.J();
    }

    public void s(Animator.AnimatorListener animatorListener) {
        this.f2249e.K(animatorListener);
    }

    public void setAnimation(@RawRes int i11) {
        this.f2252i = i11;
        this.f2251g = null;
        setCompositionTask(this.f2257r ? f.m(getContext(), i11) : f.n(getContext(), i11, null));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f2257r ? f.q(getContext(), str) : f.r(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z11) {
        this.f2249e.N(z11);
    }

    public void setCacheComposition(boolean z11) {
        this.f2257r = z11;
    }

    public void setComposition(@NonNull com.airbnb.lottie.e eVar) {
        if (com.airbnb.lottie.d.f2275a) {
            Log.v(f2244z, "Set Composition \n" + eVar);
        }
        this.f2249e.setCallback(this);
        this.f2262y = eVar;
        boolean zO = this.f2249e.O(eVar);
        l();
        if (getDrawable() != this.f2249e || zO) {
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<k> it = this.f2259v.iterator();
            while (it.hasNext()) {
                it.next().a(eVar);
            }
        }
    }

    public void setFailureListener(@Nullable i<Throwable> iVar) {
        this.f2247c = iVar;
    }

    public void setFallbackResource(@DrawableRes int i11) {
        this.f2248d = i11;
    }

    public void setFontAssetDelegate(com.airbnb.lottie.b bVar) {
        this.f2249e.P(bVar);
    }

    public void setFrame(int i11) {
        this.f2249e.Q(i11);
    }

    public void setImageAssetDelegate(com.airbnb.lottie.c cVar) {
        this.f2249e.R(cVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f2249e.S(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        i();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        i();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        i();
        super.setImageResource(i11);
    }

    public void setMaxFrame(int i11) {
        this.f2249e.T(i11);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.f2249e.V(f11);
    }

    public void setMinAndMaxFrame(String str) {
        this.f2249e.X(str);
    }

    public void setMinAndMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12) {
        this.f2249e.Z(f11, f12);
    }

    public void setMinFrame(int i11) {
        this.f2249e.a0(i11);
    }

    public void setMinProgress(float f11) {
        this.f2249e.c0(f11);
    }

    public void setPerformanceTrackingEnabled(boolean z11) {
        this.f2249e.d0(z11);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.f2249e.e0(f11);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f2258s = renderMode;
        l();
    }

    public void setRepeatCount(int i11) {
        this.f2249e.f0(i11);
    }

    public void setRepeatMode(int i11) {
        this.f2249e.g0(i11);
    }

    public void setSafeMode(boolean z11) {
        this.f2249e.h0(z11);
    }

    public void setScale(float f11) {
        this.f2249e.i0(f11);
        if (getDrawable() == this.f2249e) {
            setImageDrawable(null);
            setImageDrawable(this.f2249e);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        g gVar = this.f2249e;
        if (gVar != null) {
            gVar.j0(scaleType);
        }
    }

    public void setSpeed(float f11) {
        this.f2249e.k0(f11);
    }

    public void setTextDelegate(t tVar) {
        this.f2249e.m0(tVar);
    }

    public List<i.d> t(i.d dVar) {
        return this.f2249e.L(dVar);
    }

    @MainThread
    public void u() {
        if (isShown()) {
            this.f2249e.M();
            l();
        } else {
            this.f2253k = false;
            this.f2254o = true;
        }
    }

    public void setAnimationFromJson(String str, @Nullable String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.f2249e.U(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z11) {
        this.f2249e.Y(str, str2, z11);
    }

    public void setMinFrame(String str) {
        this.f2249e.b0(str);
    }

    public void setMinAndMaxFrame(int i11, int i12) {
        this.f2249e.W(i11, i12);
    }

    public void setAnimationFromUrl(String str, @Nullable String str2) {
        setCompositionTask(f.r(getContext(), str, str2));
    }

    public void setAnimation(String str) {
        this.f2251g = str;
        this.f2252i = 0;
        setCompositionTask(this.f2257r ? f.d(getContext(), str) : f.e(getContext(), str, null));
    }

    public void setAnimation(InputStream inputStream, @Nullable String str) {
        setCompositionTask(f.h(inputStream, str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2245a = new b();
        this.f2246b = new c();
        this.f2248d = 0;
        this.f2249e = new g();
        this.f2253k = false;
        this.f2254o = false;
        this.f2255p = false;
        this.f2256q = false;
        this.f2257r = true;
        this.f2258s = RenderMode.AUTOMATIC;
        this.f2259v = new HashSet();
        this.f2260w = 0;
        m(attributeSet, q.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2245a = new b();
        this.f2246b = new c();
        this.f2248d = 0;
        this.f2249e = new g();
        this.f2253k = false;
        this.f2254o = false;
        this.f2255p = false;
        this.f2256q = false;
        this.f2257r = true;
        this.f2258s = RenderMode.AUTOMATIC;
        this.f2259v = new HashSet();
        this.f2260w = 0;
        m(attributeSet, i11);
    }
}
