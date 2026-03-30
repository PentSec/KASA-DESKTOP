package vo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import df0.l;
import ze0.q;

/* JADX INFO: compiled from: GlideFileUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static q<Bitmap> c(final Context context, final String str) {
        return q.h0(str).R0(jf0.a.c()).i0(new l() { // from class: vo.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return d.e(context, str, (String) obj);
            }
        });
    }

    public static q<Drawable> d(final Context context, final String str) {
        return q.h0(str).R0(jf0.a.c()).i0(new l() { // from class: vo.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return d.f(context, str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bitmap e(Context context, String str, String str2) throws Exception {
        return com.bumptech.glide.c.u(context).f().R0(str).W0().get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Drawable f(Context context, String str, String str2) throws Exception {
        return com.bumptech.glide.c.u(context).v(str).W0().get();
    }
}
