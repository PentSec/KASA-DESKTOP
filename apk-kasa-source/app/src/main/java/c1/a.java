package c1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AdapterUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"Landroid/view/ViewGroup;", "", "layoutResId", "Landroid/view/View;", "a", "com.github.CymChad.brvah"}, k = 2, mv = {1, 5, 1})
public final class a {
    public static final View a(ViewGroup viewGroup, @LayoutRes int i11) {
        j.h(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
        j.g(viewInflate, "from(this.context).infla…layoutResId, this, false)");
        return viewInflate;
    }
}
