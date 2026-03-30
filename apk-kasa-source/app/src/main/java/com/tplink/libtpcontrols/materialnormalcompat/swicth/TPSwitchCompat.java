package com.tplink.libtpcontrols.materialnormalcompat.swicth;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import t50.b;

/* JADX INFO: loaded from: classes6.dex */
public class TPSwitchCompat extends SwitchCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f69092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f69093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f69095d;

    public interface a {
        void A(CompoundButton compoundButton, boolean z11, boolean z12);
    }

    public TPSwitchCompat(Context context) {
        super(context);
        this.f69093b = false;
        this.f69094c = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(CompoundButton compoundButton, boolean z11) {
        a aVar = this.f69092a;
        if (aVar != null) {
            aVar.A(compoundButton, z11, this.f69093b);
        }
        this.f69094c = true;
        this.f69093b = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001b  */
    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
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
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L11
            r3 = 2
            if (r0 == r3) goto L1b
            r3 = 3
            if (r0 == r3) goto L11
            goto L26
        L11:
            r4.f69094c = r1
            t50.b r0 = r4.f69095d
            if (r0 == 0) goto L26
            r0.a(r2)
            goto L26
        L1b:
            r4.f69093b = r2
            r4.f69094c = r1
            t50.b r0 = r4.f69095d
            if (r0 == 0) goto L26
            r0.a(r1)
        L26:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        super.setChecked(z11);
        if (this.f69094c) {
            return;
        }
        this.f69093b = false;
    }

    public void setOnSwitchCheckedChangeListener(a aVar) {
        this.f69092a = aVar;
        setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: c60.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f1703a.b(compoundButton, z11);
            }
        });
    }

    public void setOnTouchCancelListener(b bVar) {
        this.f69095d = bVar;
    }

    public TPSwitchCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69093b = false;
        this.f69094c = false;
    }

    public TPSwitchCompat(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69093b = false;
        this.f69094c = false;
    }
}
