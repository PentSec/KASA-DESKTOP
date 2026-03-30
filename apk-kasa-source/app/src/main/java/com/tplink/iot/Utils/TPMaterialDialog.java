package com.tplink.iot.Utils;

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
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes3.dex */
public class TPMaterialDialog extends AlertDialog {
    private c A;
    private View B;
    private View H;
    private boolean I;
    private boolean L;
    private int M;
    private int P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CardView f23111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f23112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f23113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f23114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f23115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FrameLayout f23116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RippleView f23117g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RippleView f23118i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f23119k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f23120o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f23121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f23122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f23123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f23124s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f23125v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f23126w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f23127x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ColorStateList f23128y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f23129z;

    public static class Builder extends AlertDialog.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TPMaterialDialog f23130a;

        public Builder(Context context) {
            super(context);
            this.f23130a = new TPMaterialDialog(context);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPMaterialDialog create() {
            return this.f23130a;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Builder setCancelable(boolean z11) {
            this.f23130a.setCancelable(z11);
            return this;
        }

        public Builder c(boolean z11) {
            this.f23130a.setCanceledOnTouchOutside(z11);
            return this;
        }

        public Builder d(View view) {
            this.f23130a.H = view;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Builder setMessage(int i11) {
            return f(i11, 0);
        }

        public Builder f(int i11, int i12) {
            return h(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder g(String str) {
            return h(str, 0);
        }

        public Builder h(String str, int i11) {
            this.f23130a.f23121p = str;
            if (i11 > 0) {
                this.f23130a.f23122q = i11;
            }
            return this;
        }

        public Builder i(int i11, int i12, c cVar) {
            return j(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, cVar);
        }

        public Builder j(String str, int i11, c cVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(R.color.common_tplink_green_selector);
            this.f23130a.f23127x = str;
            this.f23130a.f23128y = colorStateList;
            this.f23130a.A = cVar;
            return this;
        }

        public Builder k(int i11, int i12, c cVar) {
            return l(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, cVar);
        }

        public Builder l(String str, int i11, c cVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(R.color.common_tplink_green_selector);
            this.f23130a.f23123r = str;
            this.f23130a.f23124s = colorStateList;
            this.f23130a.f23126w = cVar;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Builder setTitle(int i11) {
            return n(i11, 0);
        }

        public Builder n(int i11, int i12) {
            return p(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder o(String str) {
            return p(str, 0);
        }

        public Builder p(String str, int i11) {
            this.f23130a.f23119k = str;
            if (i11 > 0) {
                this.f23130a.f23120o = i11;
            }
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder setView(int i11) {
            return setView(i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f23130a.f23116f, false) : null);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Builder setView(View view) {
            this.f23130a.B = view;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public TPMaterialDialog show() {
            TPMaterialDialog tPMaterialDialogCreate = create();
            tPMaterialDialogCreate.show();
            return tPMaterialDialogCreate;
        }
    }

    class a implements RippleView.b {
        a() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPMaterialDialog.this.I) {
                TPMaterialDialog.this.dismiss();
                if (TPMaterialDialog.this.f23126w != null) {
                    TPMaterialDialog.this.f23126w.onClick(rippleView);
                }
            }
        }
    }

    class b implements RippleView.b {
        b() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPMaterialDialog.this.L) {
                TPMaterialDialog.this.dismiss();
                if (TPMaterialDialog.this.A != null) {
                    TPMaterialDialog.this.A.onClick(rippleView);
                }
            }
        }
    }

    public interface c {
        void onClick(View view);
    }

    protected TPMaterialDialog(Context context) {
        super(context, R.style.TPDialog);
        this.f23119k = "";
        this.f23120o = R.color.common_tplink_dark_gray;
        this.f23121p = "";
        this.f23122q = R.color.common_tplink_dark_gray;
        this.f23123r = "";
        this.f23125v = -1.0f;
        this.f23126w = null;
        this.f23127x = "";
        this.f23129z = -1.0f;
        this.A = null;
        this.B = null;
        this.H = null;
        this.I = true;
        this.L = true;
        this.M = 200;
        this.P = 200;
    }

    private void r(TPMaterialDialog tPMaterialDialog) {
        if (tPMaterialDialog.H != null) {
            tPMaterialDialog.f23111a.removeAllViews();
            tPMaterialDialog.f23111a.addView(tPMaterialDialog.H);
            return;
        }
        if (TextUtils.isEmpty(tPMaterialDialog.f23119k)) {
            tPMaterialDialog.f23112b.setVisibility(8);
        } else {
            tPMaterialDialog.f23112b.setVisibility(0);
            tPMaterialDialog.f23112b.setText(tPMaterialDialog.f23119k);
            tPMaterialDialog.f23112b.setTextColor(getContext().getResources().getColor(tPMaterialDialog.f23120o));
        }
        if (TextUtils.isEmpty(tPMaterialDialog.f23121p)) {
            tPMaterialDialog.f23113c.setVisibility(8);
        } else {
            tPMaterialDialog.f23113c.setVisibility(0);
            tPMaterialDialog.f23113c.setText(tPMaterialDialog.f23121p);
            tPMaterialDialog.f23113c.setTextColor(getContext().getResources().getColor(tPMaterialDialog.f23122q));
        }
        if (this.B != null) {
            tPMaterialDialog.f23113c.setVisibility(8);
            tPMaterialDialog.f23116f.setVisibility(0);
            tPMaterialDialog.f23116f.removeAllViews();
            tPMaterialDialog.f23116f.addView(tPMaterialDialog.B);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tPMaterialDialog.f23117g.getLayoutParams();
            layoutParams.addRule(3, tPMaterialDialog.f23116f.getId());
            tPMaterialDialog.f23117g.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) tPMaterialDialog.f23118i.getLayoutParams();
            layoutParams2.addRule(3, tPMaterialDialog.f23116f.getId());
            tPMaterialDialog.f23118i.setLayoutParams(layoutParams2);
        } else {
            tPMaterialDialog.f23116f.setVisibility(8);
        }
        if (TextUtils.isEmpty(tPMaterialDialog.f23123r)) {
            tPMaterialDialog.f23114d.setVisibility(8);
        } else {
            tPMaterialDialog.f23114d.setVisibility(0);
            tPMaterialDialog.f23114d.setText(tPMaterialDialog.f23123r);
            tPMaterialDialog.f23114d.setTextColor(tPMaterialDialog.f23124s);
            float f11 = this.f23125v;
            if (f11 != -1.0f) {
                tPMaterialDialog.f23114d.setTextSize(f11);
            }
        }
        if (TextUtils.isEmpty(tPMaterialDialog.f23127x)) {
            tPMaterialDialog.f23115e.setVisibility(8);
            return;
        }
        tPMaterialDialog.f23115e.setVisibility(0);
        tPMaterialDialog.f23115e.setText(tPMaterialDialog.f23127x);
        tPMaterialDialog.f23115e.setTextColor(tPMaterialDialog.f23128y);
        float f12 = this.f23129z;
        if (f12 != -1.0f) {
            tPMaterialDialog.f23115e.setTextSize(f12);
        }
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.tp_material_dialog);
        this.f23111a = (CardView) findViewById(R.id.dialog_card);
        this.f23112b = (TextView) findViewById(R.id.title);
        this.f23113c = (TextView) findViewById(R.id.message);
        this.f23116f = (FrameLayout) findViewById(R.id.dialog_content);
        this.f23114d = (Button) findViewById(R.id.btn_positive);
        this.f23115e = (Button) findViewById(R.id.btn_negative);
        this.f23117g = (RippleView) findViewById(R.id.btn_positive_ripple);
        this.f23118i = (RippleView) findViewById(R.id.btn_negative_ripple);
        this.M = this.f23117g.getRippleDuration();
        this.P = this.f23118i.getRippleDuration();
        this.f23117g.setRippleDuration(this.I ? this.M : 0);
        this.f23118i.setRippleDuration(this.L ? this.P : 0);
        this.f23114d.setEnabled(this.I);
        this.f23115e.setEnabled(this.L);
        this.f23117g.setOnRippleCompleteListener(new a());
        this.f23118i.setOnRippleCompleteListener(new b());
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        r(this);
    }
}
