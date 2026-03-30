package com.tplink.libbaseui.base.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import com.andexert.library.RippleView;

/* JADX INFO: loaded from: classes6.dex */
public class TPMaterialDialogV3 extends AlertDialog {
    private d A;
    private View B;
    private c H;
    private View I;
    private c L;
    private boolean M;
    private boolean P;
    private int Q;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CardView f64224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f64225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f64226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f64227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f64228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FrameLayout f64229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RippleView f64230g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RippleView f64231i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f64232k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f64233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f64234p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64235q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f64236r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f64237s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f64238v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d f64239w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f64240x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ColorStateList f64241y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f64242z;

    public static class Builder extends AlertDialog.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TPMaterialDialogV3 f64243a;

        public Builder(Context context) {
            super(context);
            this.f64243a = new TPMaterialDialogV3(context);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPMaterialDialogV3 create() {
            return this.f64243a;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Builder setCancelable(boolean z11) {
            this.f64243a.setCancelable(z11);
            return this;
        }

        public Builder c(boolean z11) {
            this.f64243a.setCanceledOnTouchOutside(z11);
            return this;
        }

        public Builder d(int i11) {
            return e(i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f64243a.f64224a, false) : null);
        }

        public Builder e(View view) {
            this.f64243a.I = view;
            return this;
        }

        public Builder f(c cVar) {
            this.f64243a.L = cVar;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Builder setMessage(int i11) {
            return h(i11, 0);
        }

        public Builder h(int i11, int i12) {
            return j(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder i(String str) {
            return j(str, 0);
        }

        public Builder j(String str, int i11) {
            this.f64243a.f64234p = str;
            if (i11 > 0) {
                this.f64243a.f64235q = i11;
            }
            return this;
        }

        public Builder k(int i11, int i12, d dVar) {
            return l(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, dVar);
        }

        public Builder l(String str, int i11, d dVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(rz.d.common_tplink_green_selector);
            this.f64243a.f64240x = str;
            this.f64243a.f64241y = colorStateList;
            this.f64243a.A = dVar;
            return this;
        }

        public Builder m(int i11) {
            return n(i11, 0, null);
        }

        public Builder n(int i11, int i12, d dVar) {
            return p(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, dVar);
        }

        public Builder o(int i11, d dVar) {
            return n(i11, 0, dVar);
        }

        public Builder p(String str, int i11, d dVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(rz.d.common_blue_selector);
            this.f64243a.f64236r = str;
            this.f64243a.f64237s = colorStateList;
            this.f64243a.f64239w = dVar;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder setTitle(int i11) {
            return r(i11, 0);
        }

        public Builder r(int i11, int i12) {
            return t(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder s(String str) {
            return t(str, 0);
        }

        public Builder t(String str, int i11) {
            this.f64243a.f64232k = str;
            if (i11 > 0) {
                this.f64243a.f64233o = i11;
            }
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Builder setView(int i11) {
            return setView(i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f64243a.f64229f, false) : null);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Builder setView(View view) {
            this.f64243a.B = view;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public TPMaterialDialogV3 show() {
            TPMaterialDialogV3 tPMaterialDialogV3Create = create();
            tPMaterialDialogV3Create.show();
            return tPMaterialDialogV3Create;
        }
    }

    class a implements RippleView.b {
        a() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPMaterialDialogV3.this.M) {
                TPMaterialDialogV3.this.dismiss();
                if (TPMaterialDialogV3.this.f64239w != null) {
                    TPMaterialDialogV3.this.f64239w.onClick(rippleView);
                }
            }
        }
    }

    class b implements RippleView.b {
        b() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPMaterialDialogV3.this.P) {
                TPMaterialDialogV3.this.dismiss();
                if (TPMaterialDialogV3.this.A != null) {
                    TPMaterialDialogV3.this.A.onClick(rippleView);
                }
            }
        }
    }

    public interface c {
        void a(TPMaterialDialogV3 tPMaterialDialogV3, View view);
    }

    public interface d {
        void onClick(View view);
    }

    protected TPMaterialDialogV3(Context context) {
        super(context, rz.j.TPDialog);
        this.f64232k = "";
        int i11 = rz.d.common_tplink_dark_gray;
        this.f64233o = i11;
        this.f64234p = "";
        this.f64235q = i11;
        this.f64236r = "";
        this.f64238v = -1.0f;
        this.f64239w = null;
        this.f64240x = "";
        this.f64242z = -1.0f;
        this.A = null;
        this.B = null;
        this.H = null;
        this.I = null;
        this.L = null;
        this.M = true;
        this.P = true;
        this.Q = 200;
        this.W = 200;
    }

    private void u(TPMaterialDialogV3 tPMaterialDialogV3) {
        if (tPMaterialDialogV3.I != null) {
            tPMaterialDialogV3.f64224a.removeAllViews();
            tPMaterialDialogV3.f64224a.addView(tPMaterialDialogV3.I);
            c cVar = tPMaterialDialogV3.L;
            if (cVar != null) {
                cVar.a(tPMaterialDialogV3, tPMaterialDialogV3.I);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(tPMaterialDialogV3.f64232k)) {
            tPMaterialDialogV3.f64225b.setVisibility(8);
        } else {
            tPMaterialDialogV3.f64225b.setVisibility(0);
            tPMaterialDialogV3.f64225b.setText(tPMaterialDialogV3.f64232k);
            tPMaterialDialogV3.f64225b.setTextColor(getContext().getResources().getColor(tPMaterialDialogV3.f64233o));
        }
        if (TextUtils.isEmpty(tPMaterialDialogV3.f64234p)) {
            tPMaterialDialogV3.f64226c.setVisibility(8);
        } else {
            tPMaterialDialogV3.f64226c.setVisibility(0);
            tPMaterialDialogV3.f64226c.setText(tPMaterialDialogV3.f64234p);
            tPMaterialDialogV3.f64226c.setTextColor(getContext().getResources().getColor(tPMaterialDialogV3.f64235q));
        }
        if (this.B != null) {
            tPMaterialDialogV3.f64226c.setVisibility(8);
            tPMaterialDialogV3.f64229f.setVisibility(0);
            tPMaterialDialogV3.f64229f.removeAllViews();
            tPMaterialDialogV3.f64229f.addView(tPMaterialDialogV3.B);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tPMaterialDialogV3.f64230g.getLayoutParams();
            layoutParams.addRule(3, tPMaterialDialogV3.f64229f.getId());
            tPMaterialDialogV3.f64230g.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) tPMaterialDialogV3.f64231i.getLayoutParams();
            layoutParams2.addRule(3, tPMaterialDialogV3.f64229f.getId());
            tPMaterialDialogV3.f64231i.setLayoutParams(layoutParams2);
            c cVar2 = this.H;
            if (cVar2 != null) {
                cVar2.a(this, tPMaterialDialogV3.f64229f);
            }
        } else {
            tPMaterialDialogV3.f64229f.setVisibility(8);
        }
        if (TextUtils.isEmpty(tPMaterialDialogV3.f64236r)) {
            tPMaterialDialogV3.f64227d.setVisibility(8);
        } else {
            tPMaterialDialogV3.f64227d.setVisibility(0);
            tPMaterialDialogV3.f64227d.setText(tPMaterialDialogV3.f64236r);
            tPMaterialDialogV3.f64227d.setTextColor(tPMaterialDialogV3.f64237s);
            float f11 = this.f64238v;
            if (f11 != -1.0f) {
                tPMaterialDialogV3.f64227d.setTextSize(f11);
            }
        }
        if (TextUtils.isEmpty(tPMaterialDialogV3.f64240x)) {
            tPMaterialDialogV3.f64228e.setVisibility(8);
            return;
        }
        tPMaterialDialogV3.f64228e.setVisibility(0);
        tPMaterialDialogV3.f64228e.setText(tPMaterialDialogV3.f64240x);
        tPMaterialDialogV3.f64228e.setTextColor(tPMaterialDialogV3.f64241y);
        float f12 = this.f64242z;
        if (f12 != -1.0f) {
            tPMaterialDialogV3.f64228e.setTextSize(f12);
        }
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(rz.g.tp_material_dialog_v3);
        this.f64224a = (CardView) findViewById(rz.f.dialog_card);
        this.f64225b = (TextView) findViewById(rz.f.title);
        this.f64226c = (TextView) findViewById(rz.f.message);
        this.f64229f = (FrameLayout) findViewById(rz.f.dialog_content);
        this.f64227d = (Button) findViewById(rz.f.btn_positive);
        this.f64228e = (Button) findViewById(rz.f.btn_negative);
        this.f64230g = (RippleView) findViewById(rz.f.btn_positive_ripple);
        this.f64231i = (RippleView) findViewById(rz.f.btn_negative_ripple);
        this.Q = this.f64230g.getRippleDuration();
        this.W = this.f64231i.getRippleDuration();
        this.f64230g.setRippleDuration(this.M ? this.Q : 0);
        this.f64231i.setRippleDuration(this.P ? this.W : 0);
        this.f64227d.setEnabled(this.M);
        this.f64228e.setEnabled(this.P);
        this.f64230g.setOnRippleCompleteListener(new a());
        this.f64231i.setOnRippleCompleteListener(new b());
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        u(this);
    }

    public void t(int i11, boolean z11, int i12) {
        if (i11 == -2) {
            this.P = z11;
            Button button = this.f64228e;
            if (button != null) {
                button.setEnabled(z11);
            }
            RippleView rippleView = this.f64231i;
            if (rippleView != null) {
                rippleView.setRippleDuration(z11 ? this.W : 0);
                return;
            }
            return;
        }
        if (i11 != -1) {
            return;
        }
        this.M = z11;
        ColorStateList colorStateList = i12 > 0 ? getContext().getResources().getColorStateList(i12) : getContext().getResources().getColorStateList(rz.d.common_iot_main_blue);
        Button button2 = this.f64227d;
        if (button2 != null) {
            button2.setEnabled(z11);
            this.f64227d.setTextColor(colorStateList);
        }
        RippleView rippleView2 = this.f64230g;
        if (rippleView2 != null) {
            rippleView2.setRippleDuration(z11 ? this.Q : 0);
        }
    }
}
