package com.tplink.libtpcontrols.materialnormalcompat.checkbox;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;

/* JADX INFO: loaded from: classes6.dex */
public class TPCheckboxCompat extends AppCompatCheckBox {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f68870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f68871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f68872c;

    public interface a {
        void A(CompoundButton compoundButton, boolean z11, boolean z12);
    }

    public TPCheckboxCompat(Context context) {
        super(context);
        this.f68871b = false;
        this.f68872c = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(CompoundButton compoundButton, boolean z11) {
        a aVar = this.f68870a;
        if (aVar != null) {
            aVar.A(compoundButton, z11, this.f68871b);
        }
        this.f68872c = true;
        this.f68871b = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = androidx.core.view.MotionEventCompat.getActionMasked(r5)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L14
            if (r0 == r2) goto L11
            r3 = 2
            if (r0 == r3) goto L14
            r2 = 3
            if (r0 == r2) goto L11
            goto L18
        L11:
            r4.f68872c = r1
            goto L18
        L14:
            r4.f68871b = r2
            r4.f68872c = r1
        L18:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        super.setChecked(z11);
        if (this.f68872c) {
            return;
        }
        this.f68871b = false;
    }

    public void setOnCheckedChangeListener(a aVar) {
        this.f68870a = aVar;
        setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v50.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f91226a.b(compoundButton, z11);
            }
        });
    }

    public TPCheckboxCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68871b = false;
        this.f68872c = false;
    }

    public TPCheckboxCompat(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68871b = false;
        this.f68872c = false;
    }
}
