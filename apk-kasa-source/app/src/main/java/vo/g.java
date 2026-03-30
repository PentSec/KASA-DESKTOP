package vo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.i;
import java.io.File;

/* JADX INFO: compiled from: GlideRequests.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends i {
    public g(@NonNull com.bumptech.glide.c cVar, @NonNull l0.e eVar, @NonNull l0.i iVar, @NonNull Context context) {
        super(cVar, eVar, iVar, context);
    }

    @Override // com.bumptech.glide.i
    protected void A(@NonNull com.bumptech.glide.request.g gVar) {
        if (gVar instanceof e) {
            super.A(gVar);
        } else {
            super.A(new e().d(gVar));
        }
    }

    @Override // com.bumptech.glide.i
    @NonNull
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public synchronized g a(@NonNull com.bumptech.glide.request.g gVar) {
        return (g) super.a(gVar);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public <ResourceType> f<ResourceType> c(@NonNull Class<ResourceType> cls) {
        return new f<>(this.f2722a, this, cls, this.f2723b);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public f<Bitmap> f() {
        return (f) super.f();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public f<Drawable> j() {
        return (f) super.j();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public f<Drawable> q(@Nullable Bitmap bitmap) {
        return (f) super.q(bitmap);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public f<Drawable> r(@Nullable Drawable drawable) {
        return (f) super.r(drawable);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public f<Drawable> s(@Nullable File file) {
        return (f) super.s(file);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public f<Drawable> t(@Nullable @DrawableRes @RawRes Integer num) {
        return (f) super.t(num);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public f<Drawable> u(@Nullable Object obj) {
        return (f) super.u(obj);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public f<Drawable> v(@Nullable String str) {
        return (f) super.v(str);
    }
}
