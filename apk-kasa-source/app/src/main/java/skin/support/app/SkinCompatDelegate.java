package skin.support.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.core.view.LayoutInflaterFactory;
import el0.a;
import il0.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatDelegate implements LayoutInflaterFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f89274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f89275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<WeakReference<d>> f89276c = new ArrayList();

    private SkinCompatDelegate(Context context) {
        this.f89274a = context;
    }

    public static SkinCompatDelegate a(Context context) {
        return new SkinCompatDelegate(context);
    }

    public View b(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        if (this.f89275b == null) {
            this.f89275b = new a();
        }
        return this.f89275b.c(view, str, context, attributeSet, false, false, true, VectorEnabledTintResources.shouldBeUsed());
    }

    @Override // androidx.core.view.LayoutInflaterFactory
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewB;
        try {
            viewB = b(view, str, context, attributeSet);
        } catch (Exception unused) {
            viewB = null;
        }
        if (viewB == null) {
            return null;
        }
        if (viewB instanceof d) {
            this.f89276c.add(new WeakReference<>((d) viewB));
        }
        return viewB;
    }
}
