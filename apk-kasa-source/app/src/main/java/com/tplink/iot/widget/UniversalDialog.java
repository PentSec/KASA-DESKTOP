package com.tplink.iot.widget;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;

/* JADX INFO: loaded from: classes6.dex */
public class UniversalDialog extends DialogFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f62797f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private TextView f62798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private TextView f62799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private TextView f62800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private TextView f62801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f62802e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f62803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f62804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f62805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f62806d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f62808f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f62809g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f62810h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private e f62811i;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f62807e = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f62812j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f62813k = true;

        static /* synthetic */ b d(a aVar) {
            aVar.getClass();
            return null;
        }

        public UniversalDialog m() {
            UniversalDialog universalDialog = new UniversalDialog();
            universalDialog.Uc(this);
            return universalDialog;
        }

        public a n(boolean z11) {
            this.f62812j = z11;
            return this;
        }

        public a o(boolean z11) {
            this.f62813k = z11;
            return this;
        }

        public a p(@LayoutRes int i11) {
            this.f62810h = Integer.valueOf(i11);
            return this;
        }

        public a q(@LayoutRes int i11, e eVar) {
            this.f62810h = Integer.valueOf(i11);
            this.f62811i = eVar;
            return this;
        }

        public a r(String str) {
            this.f62804b = str;
            return this;
        }

        public a s(c cVar) {
            this.f62809g = cVar;
            return this;
        }

        public a t(String str) {
            this.f62805c = str;
            return this;
        }

        public a u(d dVar) {
            this.f62808f = dVar;
            return this;
        }

        public a v(String str) {
            this.f62806d = str;
            return this;
        }

        public a w(@ColorInt int i11) {
            this.f62807e = i11;
            return this;
        }

        public a x(String str) {
            this.f62803a = str;
            return this;
        }
    }

    public interface b {
    }

    public interface c {
        void a();
    }

    public interface d {
        void a();
    }

    public interface e {
        void a(View view);
    }

    static {
        if (m.i()) {
            f62797f = -16724812;
        } else {
            f62797f = -14955521;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rc(View view) {
        if (this.f62802e.f62808f != null) {
            this.f62802e.f62808f.a();
        }
        dismissAllowingStateLoss();
        a.d(this.f62802e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Tc(View view) {
        dismissAllowingStateLoss();
        if (this.f62802e.f62809g != null) {
            this.f62802e.f62809g.a();
        }
        a.d(this.f62802e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Uc(a aVar) {
        this.f62802e = aVar;
    }

    public void Vc(String str) {
        TextView textView = this.f62799b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        a aVar = this.f62802e;
        View viewInflate = layoutInflater.inflate((aVar == null || aVar.f62810h == null) ? R.layout.dialog_universal : this.f62802e.f62810h.intValue(), viewGroup);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
            a aVar2 = this.f62802e;
            if (aVar2 != null && !aVar2.f62813k) {
                dialog.setCanceledOnTouchOutside(false);
            }
        }
        this.f62798a = (TextView) viewInflate.findViewById(R.id.dialog_title);
        this.f62799b = (TextView) viewInflate.findViewById(R.id.dialog_message);
        this.f62800c = (TextView) viewInflate.findViewById(R.id.dialog_positive_btn);
        this.f62801d = (TextView) viewInflate.findViewById(R.id.dialog_negative_btn);
        TextView textView = this.f62798a;
        if (textView != null) {
            a aVar3 = this.f62802e;
            textView.setText((aVar3 == null || aVar3.f62803a == null) ? "" : this.f62802e.f62803a);
            TextView textView2 = this.f62798a;
            a aVar4 = this.f62802e;
            textView2.setVisibility((aVar4 == null || aVar4.f62803a == null) ? 8 : 0);
        }
        TextView textView3 = this.f62799b;
        if (textView3 != null) {
            a aVar5 = this.f62802e;
            textView3.setText(aVar5 != null ? aVar5.f62804b : "");
        }
        TextView textView4 = this.f62800c;
        if (textView4 != null) {
            a aVar6 = this.f62802e;
            if (aVar6 == null) {
                textView4.setAllCaps(false);
            } else {
                textView4.setAllCaps(aVar6.f62812j);
            }
            a aVar7 = this.f62802e;
            if (aVar7 == null || aVar7.f62806d == null) {
                this.f62800c.setVisibility(8);
            } else {
                this.f62800c.setText(this.f62802e.f62806d);
                this.f62800c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f63355a.Rc(view);
                    }
                });
            }
            a aVar8 = this.f62802e;
            if (aVar8 == null || aVar8.f62807e == -1) {
                this.f62800c.setTextColor(f62797f);
            } else {
                this.f62800c.setTextColor(this.f62802e.f62807e);
            }
        }
        TextView textView5 = this.f62801d;
        if (textView5 != null) {
            a aVar9 = this.f62802e;
            if (aVar9 == null) {
                textView5.setAllCaps(false);
            } else {
                textView5.setAllCaps(aVar9.f62812j);
            }
            a aVar10 = this.f62802e;
            if (aVar10 == null || aVar10.f62805c == null) {
                this.f62801d.setVisibility(8);
            } else {
                this.f62801d.setText(this.f62802e.f62805c);
                this.f62801d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f63356a.Tc(view);
                    }
                });
            }
        }
        a aVar11 = this.f62802e;
        if (aVar11 != null && aVar11.f62811i != null) {
            this.f62802e.f62811i.a(viewInflate);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            super.show(fragmentManager, str);
        } catch (Exception unused) {
            qb0.a.e("dialog show Exception");
        }
    }
}
