package skin.support.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatSpinner;
import il0.d;

/* JADX INFO: loaded from: classes8.dex */
public class SkinCompatSpinner extends AppCompatSpinner implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89311c = "SkinCompatSpinner";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f89312d = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private il0.a f89313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f89314b;

    public SkinCompatSpinner(Context context) {
        this(context, null);
    }

    private void a() {
        int iA = il0.b.a(this.f89314b);
        this.f89314b = iA;
        if (iA != 0) {
            setPopupBackgroundDrawable(fl0.d.d(getContext(), this.f89314b));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSpinner, android.widget.Spinner
    public void setPopupBackgroundResource(@DrawableRes int i11) {
        super.setPopupBackgroundResource(i11);
        this.f89314b = i11;
        a();
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, dl0.a.spinnerStyle);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, -1);
    }

    public SkinCompatSpinner(Context context, AttributeSet attributeSet, int i11, int i12) {
        this(context, attributeSet, i11, i12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SkinCompatSpinner(android.content.Context r5, android.util.AttributeSet r6, int r7, int r8, android.content.res.Resources.Theme r9) {
        /*
            r4 = this;
            r4.<init>(r5, r6, r7, r8, r9)
            r9 = 0
            r4.f89314b = r9
            int[] r0 = dl0.d.Spinner
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r6, r0, r7, r9)
            android.content.Context r1 = r4.getPopupContext()
            if (r1 == 0) goto L55
            r1 = -1
            if (r8 != r1) goto L3d
            r1 = 0
            int[] r2 = skin.support.widget.SkinCompatSpinner.f89312d     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r2, r7, r9)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            boolean r5 = r1.hasValue(r9)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            if (r5 == 0) goto L26
            int r8 = r1.getInt(r9, r9)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
        L26:
            r1.recycle()
            goto L3d
        L2a:
            r5 = move-exception
            goto L37
        L2c:
            r5 = move-exception
            java.lang.String r2 = skin.support.widget.SkinCompatSpinner.f89311c     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "Could not read android:spinnerMode"
            android.util.Log.i(r2, r3, r5)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L3d
            goto L26
        L37:
            if (r1 == 0) goto L3c
            r1.recycle()
        L3c:
            throw r5
        L3d:
            r5 = 1
            if (r8 != r5) goto L55
            android.content.Context r5 = r4.getPopupContext()
            int[] r8 = dl0.d.Spinner
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r8, r7, r9)
            int r8 = dl0.d.Spinner_android_popupBackground
            int r8 = r5.getResourceId(r8, r9)
            r4.f89314b = r8
            r5.recycle()
        L55:
            r0.recycle()
            il0.a r5 = new il0.a
            r5.<init>(r4)
            r4.f89313a = r5
            r5.c(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.widget.SkinCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
