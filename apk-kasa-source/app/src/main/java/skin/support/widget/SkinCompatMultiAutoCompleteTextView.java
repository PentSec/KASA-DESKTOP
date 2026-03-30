package skin.support.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import il0.d;
import il0.e;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatMultiAutoCompleteTextView extends AppCompatMultiAutoCompleteTextView implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f89298d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f89300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private il0.a f89301c;

    public SkinCompatMultiAutoCompleteTextView(Context context) {
        this(context, null);
    }

    private void a() {
        Drawable drawableD;
        int iA = il0.b.a(this.f89299a);
        this.f89299a = iA;
        if (iA == 0 || (drawableD = fl0.d.d(getContext(), this.f89299a)) == null) {
            return;
        }
        setDropDownBackgroundDrawable(drawableD);
    }

    @Override // androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView, android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        il0.a aVar = this.f89301c;
        if (aVar != null) {
            aVar.d(i11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, i12, i13, i14);
        e eVar = this.f89300b;
        if (eVar != null) {
            eVar.j(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14) {
        super.setCompoundDrawablesWithIntrinsicBounds(i11, i12, i13, i14);
        e eVar = this.f89300b;
        if (eVar != null) {
            eVar.k(i11, i12, i13, i14);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView, android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(@DrawableRes int i11) {
        super.setDropDownBackgroundResource(i11);
        this.f89299a = i11;
        a();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i11) {
        setTextAppearance(getContext(), i11);
    }

    public SkinCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, dl0.a.editTextStyle);
    }

    @Override // androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        e eVar = this.f89300b;
        if (eVar != null) {
            eVar.l(context, i11);
        }
    }

    public SkinCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f89299a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f89298d, i11, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f89299a = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        a();
        il0.a aVar = new il0.a(this);
        this.f89301c = aVar;
        aVar.c(attributeSet, i11);
        e eVarG = e.g(this);
        this.f89300b = eVarG;
        eVarG.i(attributeSet, i11);
    }
}
