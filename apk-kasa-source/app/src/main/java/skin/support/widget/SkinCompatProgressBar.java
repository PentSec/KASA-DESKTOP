package skin.support.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatProgressBar extends ProgressBar implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f89302a;

    public SkinCompatProgressBar(Context context) {
        this(context, null);
    }

    public SkinCompatProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.progressBarStyle);
    }

    public SkinCompatProgressBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b bVar = new b(this);
        this.f89302a = bVar;
        bVar.e(attributeSet, i11);
    }
}
