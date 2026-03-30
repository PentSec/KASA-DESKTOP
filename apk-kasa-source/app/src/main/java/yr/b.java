package yr;

import android.view.View;
import androidx.annotation.StringRes;
import gh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaViewUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u001a\u0014\u0010\t\u001a\u00020\u0005*\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u001a\u0014\u0010\n\u001a\u00020\u0005*\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u001a\u0014\u0010\u000b\u001a\u00020\u0005*\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\f"}, d2 = {"Landroid/view/View;", "Lgh/a;", "a", "", "textId", "Lpf0/j;", "b", "", "text", "c", "e", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final gh.a a(View view) {
        j.h(view, "<this>");
        return new gh.a(view);
    }

    public static final void b(gh.a aVar, @StringRes int i11) {
        j.h(aVar, "<this>");
        aVar.h(aVar.d().getContext().getString(i11));
    }

    public static final void c(gh.a aVar, String str) {
        j.h(aVar, "<this>");
        aVar.h(str);
    }

    public static final void d(gh.a aVar, String str) {
        j.h(aVar, "<this>");
        aVar.q(new b.C0502b().t(str).n());
    }

    public static final void e(gh.a aVar, String str) {
        j.h(aVar, "<this>");
        aVar.x(str);
    }
}
