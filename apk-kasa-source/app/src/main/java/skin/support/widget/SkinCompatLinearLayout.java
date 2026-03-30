package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatLinearLayout extends LinearLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private il0.a f89297a;

    public SkinCompatLinearLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89297a;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    public SkinCompatLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatLinearLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        il0.a aVar = new il0.a(this);
        this.f89297a = aVar;
        aVar.c(attributeSet, i11);
    }
}
