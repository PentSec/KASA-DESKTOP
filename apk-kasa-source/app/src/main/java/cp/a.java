package cp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ThirdPartLinkUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcp/a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "appType", "Landroid/graphics/drawable/Drawable;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f74026a = new a();

    /* JADX INFO: renamed from: cp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ThirdPartLinkUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0433a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74027a;

        static {
            int[] iArr = new int[ThirdPartLinkAppType.values().length];
            try {
                iArr[ThirdPartLinkAppType.KASA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThirdPartLinkAppType.TAPO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f74027a = iArr;
        }
    }

    private a() {
    }

    public final Drawable a(Context context, ThirdPartLinkAppType appType) {
        int i11;
        j.h(context, "context");
        j.h(appType, "appType");
        Resources resources = context.getResources();
        int i12 = C0433a.f74027a[appType.ordinal()];
        if (i12 == 1) {
            i11 = R.mipmap.ic_kasa;
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = R.mipmap.app_flip_logo;
        }
        Drawable drawable = resources.getDrawable(i11);
        j.g(drawable, "context.resources.getDra….app_flip_logo\n        })");
        return drawable;
    }
}
