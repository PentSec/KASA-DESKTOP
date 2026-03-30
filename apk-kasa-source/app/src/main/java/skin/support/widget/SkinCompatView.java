package skin.support.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatView extends View implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private il0.a f89321a;

    public SkinCompatView(Context context) {
        this(context, null);
    }

    public void a() {
        il0.a aVar = this.f89321a;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89321a;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    public SkinCompatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinCompatView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        il0.a aVar = new il0.a(this);
        this.f89321a = aVar;
        aVar.c(attributeSet, i11);
    }
}
