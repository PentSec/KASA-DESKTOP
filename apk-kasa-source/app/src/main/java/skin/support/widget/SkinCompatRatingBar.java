package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRatingBar;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatRatingBar extends AppCompatRatingBar implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f89307a;

    public SkinCompatRatingBar(Context context) {
        this(context, null);
    }

    public SkinCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, dl0.a.ratingBarStyle);
    }

    public SkinCompatRatingBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b bVar = new b(this);
        this.f89307a = bVar;
        bVar.e(attributeSet, i11);
    }
}
