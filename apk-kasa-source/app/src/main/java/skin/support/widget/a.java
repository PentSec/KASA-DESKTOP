package skin.support.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.widget.CompoundButtonCompat;
import fl0.d;

/* JADX INFO: compiled from: SkinCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class a extends il0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f89323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f89324b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89325c = 0;

    public a(CompoundButton compoundButton) {
        this.f89323a = compoundButton;
    }

    public void b() {
        int iA = il0.b.a(this.f89324b);
        this.f89324b = iA;
        if (iA != 0) {
            CompoundButton compoundButton = this.f89323a;
            compoundButton.setButtonDrawable(d.d(compoundButton.getContext(), this.f89324b));
        }
        int iA2 = il0.b.a(this.f89325c);
        this.f89325c = iA2;
        if (iA2 != 0) {
            CompoundButton compoundButton2 = this.f89323a;
            CompoundButtonCompat.setButtonTintList(compoundButton2, d.b(compoundButton2.getContext(), this.f89325c));
        }
    }

    void c(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f89323a.getContext().obtainStyledAttributes(attributeSet, dl0.d.CompoundButton, i11, 0);
        try {
            int i12 = dl0.d.CompoundButton_android_button;
            if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                this.f89324b = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
            }
            int i13 = dl0.d.CompoundButton_buttonTint;
            if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                this.f89325c = typedArrayObtainStyledAttributes.getResourceId(i13, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
            b();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void d(int i11) {
        this.f89324b = i11;
        b();
    }
}
