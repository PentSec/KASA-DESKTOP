package com.tplink.hellotp.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Checkable;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CheckableGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f22338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f22339c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<View> f22337a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View.OnClickListener f22340d = new a();

    /* JADX INFO: compiled from: CheckableGroup.java */
    class a implements View.OnClickListener {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.f22339c != null) {
                b.this.f22339c.onClick(view);
            }
            b.this.g(view, ((Checkable) view).isChecked(), false);
        }
    }

    public b(ViewGroup viewGroup) {
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof Checkable) {
                this.f22337a.add(childAt);
                childAt.setOnClickListener(this.f22340d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private Checkable c(View view) {
        for (View view2 : this.f22337a) {
            if (view2.getId() == view.getId()) {
                return (Checkable) view2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(boolean z11) {
        for (View view : this.f22337a) {
            ViewParent parent = view.getParent();
            if (parent.getClass().equals(RadioGroup.class)) {
                ((RadioGroup) parent).clearCheck();
            } else if (view instanceof Checkable) {
                ((Checkable) view).setChecked(false);
            }
        }
        i iVar = this.f22338b;
        if (iVar == null || z11) {
            return;
        }
        iVar.v9(null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public List<Integer> d() {
        ArrayList arrayList = new ArrayList();
        for (View view : this.f22337a) {
            if (((Checkable) view).isChecked()) {
                arrayList.add(Integer.valueOf(view.getId()));
            }
        }
        return arrayList;
    }

    public void e(i iVar) {
        this.f22338b = iVar;
    }

    public void f(View view, int i11, boolean z11) {
        g(view.findViewById(i11), z11, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void g(View view, boolean z11, boolean z12) {
        i iVar;
        Checkable checkableC = c(view);
        boolean z13 = checkableC != null && checkableC.isChecked();
        if (view instanceof Checkable) {
            Checkable checkable = (Checkable) view;
            if (checkable.isChecked() != z11) {
                checkable.setChecked(z11);
            }
        }
        if (z12 || (iVar = this.f22338b) == null) {
            return;
        }
        iVar.v9(checkableC, z13);
    }
}
