package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatImageView extends AppCompatImageView implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private il0.a f89295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private il0.c f89296b;

    public SkinCompatImageView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89295a;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(@DrawableRes int i11) {
        il0.c cVar = this.f89296b;
        if (cVar != null) {
            cVar.d(i11);
        }
    }

    public SkinCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        il0.a aVar = new il0.a(this);
        this.f89295a = aVar;
        aVar.c(attributeSet, i11);
        il0.c cVar = new il0.c(this);
        this.f89296b = cVar;
        cVar.c(attributeSet, i11);
    }
}
