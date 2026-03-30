package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import o0.k;
import o0.l;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class h<TranscodeType> extends com.bumptech.glide.request.a<h<TranscodeType>> {

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    protected static final com.bumptech.glide.request.g f2709b2 = new com.bumptech.glide.request.g().j(com.bumptech.glide.load.engine.h.f2866c).i0(Priority.LOW).p0(true);
    private boolean M1;
    private final Context Q;
    private boolean V1;
    private final i W;
    private final Class<TranscodeType> X;
    private final c Y;
    private final e Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Nullable
    private Object f2710b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @Nullable
    private List<com.bumptech.glide.request.f<TranscodeType>> f2711i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private j<?, ? super TranscodeType> f2712p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Nullable
    private h<TranscodeType> f2713p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private h<TranscodeType> f2714v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @Nullable
    private Float f2715x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f2716y1 = true;

    /* JADX INFO: compiled from: RequestBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2718b;

        static {
            int[] iArr = new int[Priority.values().length];
            f2718b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2718b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2718b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2718b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f2717a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2717a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2717a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2717a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2717a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2717a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2717a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2717a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected h(@NonNull c cVar, i iVar, Class<TranscodeType> cls, Context context) {
        this.Y = cVar;
        this.W = iVar;
        this.X = cls;
        this.Q = context;
        this.f2712p0 = iVar.p(cls);
        this.Z = cVar.i();
        D0(iVar.n());
        d(iVar.o());
    }

    private com.bumptech.glide.request.d A0(Object obj, k<TranscodeType> kVar, com.bumptech.glide.request.f<TranscodeType> fVar, @Nullable RequestCoordinator requestCoordinator, j<?, ? super TranscodeType> jVar, Priority priority, int i11, int i12, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        h<TranscodeType> hVar = this.f2713p1;
        if (hVar == null) {
            if (this.f2715x1 == null) {
                return T0(obj, kVar, fVar, aVar, requestCoordinator, jVar, priority, i11, i12, executor);
            }
            com.bumptech.glide.request.i iVar = new com.bumptech.glide.request.i(obj, requestCoordinator);
            iVar.m(T0(obj, kVar, fVar, aVar, iVar, jVar, priority, i11, i12, executor), T0(obj, kVar, fVar, aVar.g().o0(this.f2715x1.floatValue()), iVar, jVar, C0(priority), i11, i12, executor));
            return iVar;
        }
        if (this.V1) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        j<?, ? super TranscodeType> jVar2 = hVar.f2716y1 ? jVar : hVar.f2712p0;
        Priority priorityC = hVar.N() ? this.f2713p1.C() : C0(priority);
        int iZ = this.f2713p1.z();
        int iY = this.f2713p1.y();
        if (r0.j.u(i11, i12) && !this.f2713p1.V()) {
            iZ = aVar.z();
            iY = aVar.y();
        }
        com.bumptech.glide.request.i iVar2 = new com.bumptech.glide.request.i(obj, requestCoordinator);
        com.bumptech.glide.request.d dVarT0 = T0(obj, kVar, fVar, aVar, iVar2, jVar, priority, i11, i12, executor);
        this.V1 = true;
        h<TranscodeType> hVar2 = this.f2713p1;
        com.bumptech.glide.request.d dVarZ0 = hVar2.z0(obj, kVar, fVar, iVar2, jVar2, priorityC, iZ, iY, hVar2, executor);
        this.V1 = false;
        iVar2.m(dVarT0, dVarZ0);
        return iVar2;
    }

    @NonNull
    private Priority C0(@NonNull Priority priority) {
        int i11 = a.f2718b[priority.ordinal()];
        if (i11 == 1) {
            return Priority.NORMAL;
        }
        if (i11 == 2) {
            return Priority.HIGH;
        }
        if (i11 == 3 || i11 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + C());
    }

    @SuppressLint({"CheckResult"})
    private void D0(List<com.bumptech.glide.request.f<Object>> list) {
        Iterator<com.bumptech.glide.request.f<Object>> it = list.iterator();
        while (it.hasNext()) {
            w0((com.bumptech.glide.request.f) it.next());
        }
    }

    private <Y extends k<TranscodeType>> Y G0(@NonNull Y y11, @Nullable com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        r0.i.d(y11);
        if (!this.M1) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.d dVarY0 = y0(y11, fVar, aVar, executor);
        com.bumptech.glide.request.d request = y11.getRequest();
        if (dVarY0.f(request) && !J0(aVar, request)) {
            if (!((com.bumptech.glide.request.d) r0.i.d(request)).isRunning()) {
                request.h();
            }
            return y11;
        }
        this.W.m(y11);
        y11.i(dVarY0);
        this.W.B(y11, dVarY0);
        return y11;
    }

    private boolean J0(com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.d dVar) {
        return !aVar.M() && dVar.isComplete();
    }

    @NonNull
    private h<TranscodeType> S0(@Nullable Object obj) {
        if (L()) {
            return clone().S0(obj);
        }
        this.f2710b1 = obj;
        this.M1 = true;
        return l0();
    }

    private com.bumptech.glide.request.d T0(Object obj, k<TranscodeType> kVar, com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, RequestCoordinator requestCoordinator, j<?, ? super TranscodeType> jVar, Priority priority, int i11, int i12, Executor executor) {
        Context context = this.Q;
        e eVar = this.Z;
        return SingleRequest.w(context, eVar, obj, this.f2710b1, this.X, aVar, i11, i12, priority, kVar, fVar, this.f2711i1, requestCoordinator, eVar.f(), jVar.e(), executor);
    }

    private com.bumptech.glide.request.d y0(k<TranscodeType> kVar, @Nullable com.bumptech.glide.request.f<TranscodeType> fVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return z0(new Object(), kVar, fVar, null, this.f2712p0, aVar.C(), aVar.z(), aVar.y(), aVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.bumptech.glide.request.d z0(Object obj, k<TranscodeType> kVar, @Nullable com.bumptech.glide.request.f<TranscodeType> fVar, @Nullable RequestCoordinator requestCoordinator, j<?, ? super TranscodeType> jVar, Priority priority, int i11, int i12, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        RequestCoordinator requestCoordinator2;
        RequestCoordinator bVar;
        if (this.f2714v1 != null) {
            bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
            requestCoordinator2 = bVar;
        } else {
            requestCoordinator2 = null;
            bVar = requestCoordinator;
        }
        com.bumptech.glide.request.d dVarA0 = A0(obj, kVar, fVar, bVar, jVar, priority, i11, i12, aVar, executor);
        if (requestCoordinator2 == null) {
            return dVarA0;
        }
        int iZ = this.f2714v1.z();
        int iY = this.f2714v1.y();
        if (r0.j.u(i11, i12) && !this.f2714v1.V()) {
            iZ = aVar.z();
            iY = aVar.y();
        }
        h<TranscodeType> hVar = this.f2714v1;
        com.bumptech.glide.request.b bVar2 = requestCoordinator2;
        bVar2.n(dVarA0, hVar.z0(obj, kVar, fVar, bVar2, hVar.f2712p0, hVar.C(), iZ, iY, this.f2714v1, executor));
        return bVar2;
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public h<TranscodeType> g() {
        h<TranscodeType> hVar = (h) super.g();
        hVar.f2712p0 = hVar.f2712p0.clone();
        if (hVar.f2711i1 != null) {
            hVar.f2711i1 = new ArrayList(hVar.f2711i1);
        }
        h<TranscodeType> hVar2 = hVar.f2713p1;
        if (hVar2 != null) {
            hVar.f2713p1 = hVar2.clone();
        }
        h<TranscodeType> hVar3 = hVar.f2714v1;
        if (hVar3 != null) {
            hVar.f2714v1 = hVar3.clone();
        }
        return hVar;
    }

    @Deprecated
    public com.bumptech.glide.request.c<TranscodeType> E0(int i11, int i12) {
        return X0(i11, i12);
    }

    @NonNull
    public <Y extends k<TranscodeType>> Y F0(@NonNull Y y11) {
        return (Y) H0(y11, null, r0.d.b());
    }

    @NonNull
    <Y extends k<TranscodeType>> Y H0(@NonNull Y y11, @Nullable com.bumptech.glide.request.f<TranscodeType> fVar, Executor executor) {
        return (Y) G0(y11, fVar, this, executor);
    }

    @NonNull
    public l<ImageView, TranscodeType> I0(@NonNull ImageView imageView) {
        com.bumptech.glide.request.a aVarY;
        r0.j.b();
        r0.i.d(imageView);
        if (!U() && S() && imageView.getScaleType() != null) {
            switch (a.f2717a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarY = g().Y();
                    break;
                case 2:
                    aVarY = g().Z();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarY = g().c0();
                    break;
                case 6:
                    aVarY = g().Z();
                    break;
                default:
                    aVarY = this;
                    break;
            }
        } else {
            aVarY = this;
        }
        return (l) G0(this.Z.a(imageView, this.X), null, aVarY, r0.d.b());
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> K0(@Nullable com.bumptech.glide.request.f<TranscodeType> fVar) {
        if (L()) {
            return clone().K0(fVar);
        }
        this.f2711i1 = null;
        return w0(fVar);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> L0(@Nullable Bitmap bitmap) {
        return S0(bitmap).d(com.bumptech.glide.request.g.y0(com.bumptech.glide.load.engine.h.f2865b));
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> M0(@Nullable Drawable drawable) {
        return S0(drawable).d(com.bumptech.glide.request.g.y0(com.bumptech.glide.load.engine.h.f2865b));
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> N0(@Nullable Uri uri) {
        return S0(uri);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> O0(@Nullable File file) {
        return S0(file);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> P0(@Nullable @DrawableRes @RawRes Integer num) {
        return S0(num).d(com.bumptech.glide.request.g.z0(q0.a.c(this.Q)));
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> Q0(@Nullable Object obj) {
        return S0(obj);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> R0(@Nullable String str) {
        return S0(str);
    }

    @NonNull
    public k<TranscodeType> U0() {
        return V0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public k<TranscodeType> V0(int i11, int i12) {
        return F0(o0.h.c(this.W, i11, i12));
    }

    @NonNull
    public com.bumptech.glide.request.c<TranscodeType> W0() {
        return X0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public com.bumptech.glide.request.c<TranscodeType> X0(int i11, int i12) {
        com.bumptech.glide.request.e eVar = new com.bumptech.glide.request.e(i11, i12);
        return (com.bumptech.glide.request.c) H0(eVar, eVar, r0.d.a());
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> Y0(@NonNull j<?, ? super TranscodeType> jVar) {
        if (L()) {
            return clone().Y0(jVar);
        }
        this.f2712p0 = (j) r0.i.d(jVar);
        this.f2716y1 = false;
        return l0();
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> w0(@Nullable com.bumptech.glide.request.f<TranscodeType> fVar) {
        if (L()) {
            return clone().w0(fVar);
        }
        if (fVar != null) {
            if (this.f2711i1 == null) {
                this.f2711i1 = new ArrayList();
            }
            this.f2711i1.add(fVar);
        }
        return l0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public h<TranscodeType> d(@NonNull com.bumptech.glide.request.a<?> aVar) {
        r0.i.d(aVar);
        return (h) super.d(aVar);
    }
}
