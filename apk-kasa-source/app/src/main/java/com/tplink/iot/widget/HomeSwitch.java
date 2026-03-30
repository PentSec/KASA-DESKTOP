package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes6.dex */
public class HomeSwitch extends SwitchCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f62609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f62610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t50.b f62611c;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            HomeSwitch.a(HomeSwitch.this);
            HomeSwitch.this.f62610b = true;
            HomeSwitch.this.f62609a = false;
        }
    }

    public interface b {
    }

    public HomeSwitch(Context context) {
        super(context);
        this.f62609a = false;
        this.f62610b = false;
    }

    static /* synthetic */ b a(HomeSwitch homeSwitch) {
        homeSwitch.getClass();
        return null;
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
            r4.f62610b = r1
            t50.b r0 = r4.f62611c
            if (r0 == 0) goto L26
            r0.a(r2)
            goto L26
        L1b:
            r4.f62609a = r2
            r4.f62610b = r1
            t50.b r0 = r4.f62611c
            if (r0 == 0) goto L26
            r0.a(r1)
        L26:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.HomeSwitch.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        super.setChecked(z11);
        if (this.f62610b) {
            return;
        }
        this.f62609a = false;
    }

    public void setOnSwitchCheckedChangeListener(b bVar) {
        setOnCheckedChangeListener(new a());
    }

    public void setOnTouchCancelListener(t50.b bVar) {
        this.f62611c = bVar;
    }

    public HomeSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62609a = false;
        this.f62610b = false;
    }

    public HomeSwitch(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62609a = false;
        this.f62610b = false;
    }
}
