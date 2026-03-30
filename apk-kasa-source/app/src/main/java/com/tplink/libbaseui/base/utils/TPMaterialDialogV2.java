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
public class TPMaterialDialogV2 extends AlertDialog {
    private c A;
    private View B;
    private c H;
    private View I;
    private View L;
    private int M;
    private int P;
    private int Q;
    private boolean W;
    private boolean X;
    private int Y;
    private int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CardView f64200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f64201b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f64202b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f64203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f64204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f64205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FrameLayout f64206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RippleView f64207g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RippleView f64208i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f64209k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f64210o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f64211p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f64212p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64213q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f64214r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f64215s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f64216v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f64217w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorStateList f64218x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f64219y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f64220z;

    public static class Builder extends AlertDialog.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TPMaterialDialogV2 f64221a;

        public Builder(Context context) {
            super(context);
            this.f64221a = new TPMaterialDialogV2(context);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPMaterialDialogV2 create() {
            return this.f64221a;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Builder setCancelable(boolean z11) {
            this.f64221a.setCancelable(z11);
            return this;
        }

        public Builder c(boolean z11) {
            this.f64221a.setCanceledOnTouchOutside(z11);
            return this;
        }

        public Builder d(int i11) {
            return e(i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f64221a.f64200a, false) : null);
        }

        public Builder e(View view) {
            this.f64221a.B = view;
            return this;
        }

        public Builder f(c cVar) {
            this.f64221a.H = cVar;
            return this;
        }

        public Builder g(int i11, int i12) {
            this.f64221a.P = i11;
            this.f64221a.Q = i12;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Builder setMessage(int i11) {
            return i(i11, 0);
        }

        public Builder i(int i11, int i12) {
            return k(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder j(String str) {
            return k(str, 0);
        }

        public Builder k(String str, int i11) {
            this.f64221a.f64211p = str;
            if (i11 > 0) {
                this.f64221a.f64213q = i11;
            }
            return this;
        }

        public Builder l(int i11, int i12, d dVar) {
            return n(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, dVar);
        }

        public Builder m(int i11, d dVar) {
            return l(i11, 0, dVar);
        }

        public Builder n(String str, int i11, d dVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(rz.d.common_iot_gray_selector);
            this.f64221a.f64217w = str;
            this.f64221a.f64218x = colorStateList;
            this.f64221a.f64219y = dVar;
            return this;
        }

        public Builder o(int i11, int i12, d dVar) {
            return q(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, dVar);
        }

        public Builder p(int i11, d dVar) {
            return o(i11, 0, dVar);
        }

        public Builder q(String str, int i11, d dVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(rz.d.common_iot_blue_selector);
            this.f64221a.f64214r = str;
            this.f64221a.f64215s = colorStateList;
            this.f64221a.f64216v = dVar;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Builder setTitle(int i11) {
            return s(i11, 0);
        }

        public Builder s(int i11, int i12) {
            return u(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder t(String str) {
            return u(str, 0);
        }

        public Builder u(String str, int i11) {
            this.f64221a.f64209k = str;
            if (i11 > 0) {
                this.f64221a.f64210o = i11;
            }
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Builder setView(int i11) {
            return setView(i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f64221a.f64206f, false) : null);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder setView(View view) {
            this.f64221a.f64220z = view;
            return this;
        }

        public Builder x(c cVar) {
            this.f64221a.A = cVar;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public TPMaterialDialogV2 show() {
            TPMaterialDialogV2 tPMaterialDialogV2Create = create();
            tPMaterialDialogV2Create.show();
            return tPMaterialDialogV2Create;
        }
    }

    class a implements RippleView.b {
        a() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPMaterialDialogV2.this.W) {
                if (TPMaterialDialogV2.this.f64212p0) {
                    TPMaterialDialogV2.this.dismiss();
                }
                if (TPMaterialDialogV2.this.f64216v != null) {
                    TPMaterialDialogV2.this.f64216v.onClick(rippleView);
                }
            }
        }
    }

    class b implements RippleView.b {
        b() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPMaterialDialogV2.this.X) {
                if (TPMaterialDialogV2.this.f64202b1) {
                    TPMaterialDialogV2.this.dismiss();
                }
                if (TPMaterialDialogV2.this.f64219y != null) {
                    TPMaterialDialogV2.this.f64219y.onClick(rippleView);
                }
            }
        }
    }

    public interface c {
        void a(TPMaterialDialogV2 tPMaterialDialogV2, View view);
    }

    public interface d {
        void onClick(View view);
    }

    protected TPMaterialDialogV2(Context context) {
        super(context, rz.j.TPDialog);
        this.f64209k = "";
        this.f64210o = rz.d.common_iot_dark_black;
        this.f64211p = "";
        this.f64213q = rz.d.common_gray_black_color_transparent_80;
        this.f64214r = "";
        this.f64216v = null;
        this.f64217w = "";
        this.f64219y = null;
        this.f64220z = null;
        this.A = null;
        this.B = null;
        this.H = null;
        this.I = null;
        this.L = null;
        this.M = -1;
        this.P = 0;
        this.Q = 0;
        this.W = true;
        this.X = true;
        this.Y = 200;
        this.Z = 200;
        this.f64212p0 = true;
        this.f64202b1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(View view) {
        if (this.W) {
            if (this.f64212p0) {
                dismiss();
            }
            d dVar = this.f64216v;
            if (dVar != null) {
                dVar.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(View view) {
        if (this.X) {
            if (this.f64202b1) {
                dismiss();
            }
            d dVar = this.f64219y;
            if (dVar != null) {
                dVar.onClick(view);
            }
        }
    }

    private void C(TPMaterialDialogV2 tPMaterialDialogV2) {
        int i11 = tPMaterialDialogV2.M;
        if (i11 != -1) {
            tPMaterialDialogV2.f64200a.setRadius(i11);
        }
        if (tPMaterialDialogV2.B != null) {
            tPMaterialDialogV2.f64200a.removeAllViews();
            tPMaterialDialogV2.f64200a.addView(tPMaterialDialogV2.B);
            c cVar = tPMaterialDialogV2.H;
            if (cVar != null) {
                cVar.a(tPMaterialDialogV2, tPMaterialDialogV2.B);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(tPMaterialDialogV2.f64209k)) {
            tPMaterialDialogV2.f64201b.setVisibility(8);
        } else {
            tPMaterialDialogV2.f64201b.setVisibility(0);
            tPMaterialDialogV2.f64201b.setText(tPMaterialDialogV2.f64209k);
            tPMaterialDialogV2.f64201b.setTextColor(getContext().getResources().getColor(tPMaterialDialogV2.f64210o));
        }
        if (TextUtils.isEmpty(tPMaterialDialogV2.f64211p)) {
            tPMaterialDialogV2.f64203c.setVisibility(8);
        } else {
            tPMaterialDialogV2.f64203c.setVisibility(0);
            tPMaterialDialogV2.f64203c.setText(tPMaterialDialogV2.f64211p);
            tPMaterialDialogV2.f64203c.setTextColor(getContext().getResources().getColor(tPMaterialDialogV2.f64213q));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tPMaterialDialogV2.f64203c.getLayoutParams();
            if (TextUtils.isEmpty(tPMaterialDialogV2.f64209k)) {
                layoutParams.topMargin = wb0.a.a(getContext(), 20.0f);
            } else {
                layoutParams.topMargin = wb0.a.a(getContext(), 15.0f);
            }
            tPMaterialDialogV2.f64203c.setLayoutParams(layoutParams);
        }
        if (this.f64220z != null) {
            tPMaterialDialogV2.f64206f.setVisibility(0);
            tPMaterialDialogV2.f64206f.removeAllViews();
            tPMaterialDialogV2.f64206f.addView(tPMaterialDialogV2.f64220z);
            c cVar2 = this.A;
            if (cVar2 != null) {
                cVar2.a(this, tPMaterialDialogV2.f64206f);
            }
        } else {
            tPMaterialDialogV2.f64206f.setVisibility(8);
        }
        this.I.setVisibility(this.P);
        this.L.setVisibility(this.Q);
        if (TextUtils.isEmpty(tPMaterialDialogV2.f64214r)) {
            tPMaterialDialogV2.f64204d.setVisibility(8);
        } else {
            tPMaterialDialogV2.f64204d.setVisibility(0);
            tPMaterialDialogV2.f64204d.setText(tPMaterialDialogV2.f64214r);
            tPMaterialDialogV2.f64204d.setTextColor(tPMaterialDialogV2.f64215s);
        }
        if (TextUtils.isEmpty(tPMaterialDialogV2.f64217w)) {
            tPMaterialDialogV2.f64205e.setVisibility(8);
            return;
        }
        tPMaterialDialogV2.f64205e.setVisibility(0);
        tPMaterialDialogV2.f64205e.setText(tPMaterialDialogV2.f64217w);
        tPMaterialDialogV2.f64205e.setTextColor(tPMaterialDialogV2.f64218x);
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(rz.g.tp_material_dialog_v2);
        this.f64200a = (CardView) findViewById(rz.f.dialog_card);
        this.f64201b = (TextView) findViewById(rz.f.title);
        this.f64203c = (TextView) findViewById(rz.f.message);
        this.f64206f = (FrameLayout) findViewById(rz.f.dialog_content);
        this.f64204d = (Button) findViewById(rz.f.btn_positive);
        this.f64205e = (Button) findViewById(rz.f.btn_negative);
        this.f64207g = (RippleView) findViewById(rz.f.btn_positive_ripple);
        this.f64208i = (RippleView) findViewById(rz.f.btn_negative_ripple);
        this.Y = this.f64207g.getRippleDuration();
        this.Z = this.f64208i.getRippleDuration();
        this.f64207g.setRippleDuration(this.W ? this.Y : 0);
        this.f64208i.setRippleDuration(this.X ? this.Z : 0);
        this.f64204d.setEnabled(this.W);
        this.f64205e.setEnabled(this.X);
        this.I = findViewById(rz.f.top_divider);
        this.L = findViewById(rz.f.bottom_divider);
        this.f64207g.setOnRippleCompleteListener(new a());
        this.f64208i.setOnRippleCompleteListener(new b());
        if (u.a(getContext())) {
            this.f64204d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libbaseui.base.utils.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f64267a.A(view);
                }
            });
            this.f64205e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libbaseui.base.utils.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f64268a.B(view);
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        C(this);
    }
}
