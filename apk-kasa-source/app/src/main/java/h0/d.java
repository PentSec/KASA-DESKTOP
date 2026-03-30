package h0;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: compiled from: NonOwnedDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends b<Drawable> {
    private d(Drawable drawable) {
        super(drawable);
    }

    @Nullable
    static s<Drawable> d(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new d(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.s
    public int a() {
        return Math.max(1, this.f76812a.getIntrinsicWidth() * this.f76812a.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<Drawable> b() {
        return this.f76812a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    public void recycle() {
    }
}
