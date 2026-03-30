package com.tplink.hellotp.ui;

import android.view.View;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: GRadioGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f22566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f22567c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<RadioButton> f22565a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View.OnClickListener f22568d = new a();

    /* JADX INFO: compiled from: GRadioGroup.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (g.this.f22567c != null) {
                g.this.f22567c.onClick(view);
            }
            g.this.e(view);
        }
    }

    public g(RadioButton... radioButtonArr) {
        for (RadioButton radioButton : radioButtonArr) {
            this.f22565a.add(radioButton);
            radioButton.setOnClickListener(this.f22568d);
        }
    }

    public RadioButton b() {
        for (RadioButton radioButton : this.f22565a) {
            if (radioButton.isChecked()) {
                return radioButton;
            }
        }
        return null;
    }

    public int c() {
        for (RadioButton radioButton : this.f22565a) {
            if (radioButton.isChecked()) {
                return radioButton.getId();
            }
        }
        return -1;
    }

    public void d(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f22566b = onCheckedChangeListener;
    }

    public void e(View view) {
        boolean z11;
        Iterator<RadioButton> it = this.f22565a.iterator();
        while (true) {
            z11 = false;
            if (!it.hasNext()) {
                break;
            }
            RadioButton next = it.next();
            ViewParent parent = next.getParent();
            if (parent.getClass().equals(RadioGroup.class)) {
                ((RadioGroup) parent).clearCheck();
            } else {
                next.setChecked(false);
            }
        }
        if (view instanceof RadioButton) {
            ((RadioButton) view).setChecked(true);
        }
        RadioButton radioButtonB = b();
        if (radioButtonB != null && radioButtonB.isChecked()) {
            z11 = true;
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f22566b;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(radioButtonB, z11);
        }
    }

    public void f(View view, int i11) {
        e((RadioButton) view.findViewById(i11));
    }

    public g(View view, int... iArr) {
        for (int i11 : iArr) {
            RadioButton radioButton = (RadioButton) view.findViewById(i11);
            if (radioButton != null) {
                this.f22565a.add(radioButton);
                radioButton.setOnClickListener(this.f22568d);
            }
        }
    }
}
