package com.tplink.hellotp.ui;

import android.view.View;
import android.view.ViewParent;
import android.widget.Checkable;
import android.widget.RadioGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.p;

/* JADX INFO: compiled from: CheckableRadioGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f22356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f22357c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<View> f22355a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View.OnClickListener f22358d = new a();

    /* JADX INFO: compiled from: CheckableRadioGroup.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (c.this.f22357c != null) {
                c.this.f22357c.onClick(view);
            }
            c.this.g(view);
        }
    }

    public c(View... viewArr) {
        for (View view : viewArr) {
            if (view instanceof Checkable) {
                this.f22355a.add(view);
                view.setOnClickListener(this.f22358d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        for (View view : this.f22355a) {
            ViewParent parent = view.getParent();
            if (parent.getClass().equals(RadioGroup.class)) {
                ((RadioGroup) parent).clearCheck();
            } else if (view instanceof Checkable) {
                ((Checkable) view).setChecked(false);
            }
        }
        i iVar = this.f22356b;
        if (iVar != null) {
            iVar.v9(null, false);
        }
    }

    public Checkable c() {
        Iterator<View> it = this.f22355a.iterator();
        while (it.hasNext()) {
            Checkable checkable = (Checkable) ((View) it.next());
            if (checkable.isChecked()) {
                return checkable;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int d() {
        for (View view : this.f22355a) {
            if (((Checkable) view).isChecked()) {
                return view.getId();
            }
        }
        return -1;
    }

    public void e(i iVar) {
        this.f22356b = iVar;
    }

    public void f() {
        Iterator<View> it = this.f22355a.iterator();
        while (it.hasNext()) {
            Checkable checkable = (Checkable) ((View) it.next());
            if (checkable instanceof CheckableImageView) {
                CheckableImageView checkableImageView = (CheckableImageView) checkable;
                if (checkableImageView.isChecked()) {
                    checkableImageView.setContentDescription(checkableImageView.getContext().getString(p.talkback_state_checked));
                } else {
                    checkableImageView.setContentDescription(checkableImageView.getContext().getString(p.talkback_state_unchecked));
                }
            }
        }
    }

    public void g(View view) {
        i(view, false);
    }

    public void h(View view, int i11) {
        g(view.findViewById(i11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i(View view, boolean z11) {
        boolean z12;
        i iVar;
        Iterator<View> it = this.f22355a.iterator();
        while (true) {
            z12 = false;
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            ViewParent parent = next.getParent();
            if (parent.getClass().equals(RadioGroup.class)) {
                ((RadioGroup) parent).clearCheck();
            } else if (next instanceof Checkable) {
                ((Checkable) next).setChecked(false);
            }
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(true);
        }
        Checkable checkableC = c();
        if (checkableC != null && checkableC.isChecked()) {
            z12 = true;
        }
        if (z11 || (iVar = this.f22356b) == null) {
            return;
        }
        iVar.v9(checkableC, z12);
    }
}
