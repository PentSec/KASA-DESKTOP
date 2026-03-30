package skin.support.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import il0.d;
import il0.e;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatCheckedTextView extends AppCompatCheckedTextView implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f89286d = {R.attr.checkMark};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f89288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private il0.a f89289c;

    public SkinCompatCheckedTextView(Context context) {
        this(context, null);
    }

    private void a() {
        int iA = il0.b.a(this.f89287a);
        this.f89287a = iA;
        if (iA != 0) {
            setCheckMarkDrawable(fl0.d.d(getContext(), this.f89287a));
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89289c;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckedTextView, android.widget.CheckedTextView
    public void setCheckMarkDrawable(@DrawableRes int i11) {
        this.f89287a = i11;
        a();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, i12, i13, i14);
        e eVar = this.f89288b;
        if (eVar != null) {
            eVar.j(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        super.setCompoundDrawablesWithIntrinsicBounds(i11, i12, i13, i14);
        e eVar = this.f89288b;
        if (eVar != null) {
            eVar.k(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i11) {
        setTextAppearance(getContext(), i11);
    }

    public SkinCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, dl0.a.checkedTextViewStyle);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckedTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        e eVar = this.f89288b;
        if (eVar != null) {
            eVar.l(context, i11);
        }
    }

    public SkinCompatCheckedTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f89287a = 0;
        il0.a aVar = new il0.a(this);
        this.f89289c = aVar;
        aVar.c(attributeSet, i11);
        e eVarG = e.g(this);
        this.f89288b = eVarG;
        eVarG.i(attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f89286d, i11, 0);
        this.f89287a = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }
}
