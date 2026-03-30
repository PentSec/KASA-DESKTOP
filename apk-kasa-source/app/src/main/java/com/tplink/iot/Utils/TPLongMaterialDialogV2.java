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
public class TPLongMaterialDialogV2 extends AlertDialog {
    private View A;
    private View B;
    private View H;
    private int I;
    private int L;
    private int M;
    private boolean P;
    private boolean Q;
    private int W;
    private int X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CardView f23056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f23057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f23058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f23059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f23060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FrameLayout f23061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RippleView f23062g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RippleView f23063i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f23064k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f23065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f23066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f23067q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f23068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f23069s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f23070v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f23071w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorStateList f23072x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private c f23073y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f23074z;

    public static class Builder extends AlertDialog.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TPLongMaterialDialogV2 f23075a;

        public Builder(Context context) {
            super(context);
            this.f23075a = new TPLongMaterialDialogV2(context);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPLongMaterialDialogV2 create() {
            return this.f23075a;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Builder setCancelable(boolean z11) {
            this.f23075a.setCancelable(z11);
            return this;
        }

        public Builder c(boolean z11) {
            this.f23075a.setCanceledOnTouchOutside(z11);
            return this;
        }

        public Builder d(int i11, int i12) {
            this.f23075a.L = i11;
            this.f23075a.M = i12;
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
            this.f23075a.f23066p = str;
            if (i11 > 0) {
                this.f23075a.f23067q = i11;
            }
            return this;
        }

        public Builder i(int i11, int i12, c cVar) {
            return k(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, cVar);
        }

        public Builder j(int i11, c cVar) {
            return i(i11, 0, cVar);
        }

        public Builder k(String str, int i11, c cVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(R.color.common_iot_gray_selector);
            this.f23075a.f23071w = str;
            this.f23075a.f23072x = colorStateList;
            this.f23075a.f23073y = cVar;
            return this;
        }

        public Builder l(int i11, int i12, c cVar) {
            return n(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, cVar);
        }

        public Builder m(int i11, c cVar) {
            return l(i11, 0, cVar);
        }

        public Builder n(String str, int i11, c cVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(R.color.common_iot_blue_selector);
            this.f23075a.f23068r = str;
            this.f23075a.f23069s = colorStateList;
            this.f23075a.f23070v = cVar;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Builder setTitle(int i11) {
            return p(i11, 0);
        }

        public Builder p(int i11, int i12) {
            return r(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder q(String str) {
            return r(str, 0);
        }

        public Builder r(String str, int i11) {
            this.f23075a.f23064k = str;
            if (i11 > 0) {
                this.f23075a.f23065o = i11;
            }
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Builder setView(int i11) {
            return setView(i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f23075a.f23061f, false) : null);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Builder setView(View view) {
            this.f23075a.f23074z = view;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public TPLongMaterialDialogV2 show() {
            TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = create();
            tPLongMaterialDialogV2Create.show();
            return tPLongMaterialDialogV2Create;
        }
    }

    class a implements RippleView.b {
        a() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPLongMaterialDialogV2.this.P) {
                if (TPLongMaterialDialogV2.this.Y) {
                    TPLongMaterialDialogV2.this.dismiss();
                }
                if (TPLongMaterialDialogV2.this.f23070v != null) {
                    TPLongMaterialDialogV2.this.f23070v.onClick(rippleView);
                }
            }
        }
    }

    class b implements RippleView.b {
        b() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPLongMaterialDialogV2.this.Q) {
                if (TPLongMaterialDialogV2.this.Z) {
                    TPLongMaterialDialogV2.this.dismiss();
                }
                if (TPLongMaterialDialogV2.this.f23073y != null) {
                    TPLongMaterialDialogV2.this.f23073y.onClick(rippleView);
                }
            }
        }
    }

    public interface c {
        void onClick(View view);
    }

    protected TPLongMaterialDialogV2(Context context) {
        super(context, R.style.TPDialog);
        this.f23064k = "";
        this.f23065o = R.color.common_iot_dark_black;
        this.f23066p = "";
        this.f23067q = R.color.common_gray_black_color_transparent_80;
        this.f23068r = "";
        this.f23070v = null;
        this.f23071w = "";
        this.f23073y = null;
        this.f23074z = null;
        this.A = null;
        this.B = null;
        this.H = null;
        this.I = -1;
        this.L = 0;
        this.M = 0;
        this.P = true;
        this.Q = true;
        this.W = 200;
        this.X = 200;
        this.Y = true;
        this.Z = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(View view) {
        if (this.P) {
            if (this.Y) {
                dismiss();
            }
            c cVar = this.f23070v;
            if (cVar != null) {
                cVar.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(View view) {
        if (this.Q) {
            if (this.Z) {
                dismiss();
            }
            c cVar = this.f23073y;
            if (cVar != null) {
                cVar.onClick(view);
            }
        }
    }

    private void y(TPLongMaterialDialogV2 tPLongMaterialDialogV2) {
        int i11 = tPLongMaterialDialogV2.I;
        if (i11 != -1) {
            tPLongMaterialDialogV2.f23056a.setRadius(i11);
        }
        if (tPLongMaterialDialogV2.A != null) {
            tPLongMaterialDialogV2.f23056a.removeAllViews();
            tPLongMaterialDialogV2.f23056a.addView(tPLongMaterialDialogV2.A);
            return;
        }
        if (TextUtils.isEmpty(tPLongMaterialDialogV2.f23064k)) {
            tPLongMaterialDialogV2.f23057b.setVisibility(8);
        } else {
            tPLongMaterialDialogV2.f23057b.setVisibility(0);
            tPLongMaterialDialogV2.f23057b.setText(tPLongMaterialDialogV2.f23064k);
            tPLongMaterialDialogV2.f23057b.setTextColor(getContext().getResources().getColor(tPLongMaterialDialogV2.f23065o));
        }
        if (TextUtils.isEmpty(tPLongMaterialDialogV2.f23066p)) {
            tPLongMaterialDialogV2.f23058c.setVisibility(8);
        } else {
            tPLongMaterialDialogV2.f23058c.setVisibility(0);
            tPLongMaterialDialogV2.f23058c.setText(tPLongMaterialDialogV2.f23066p);
            tPLongMaterialDialogV2.f23058c.setTextColor(getContext().getResources().getColor(tPLongMaterialDialogV2.f23067q));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tPLongMaterialDialogV2.f23058c.getLayoutParams();
            if (TextUtils.isEmpty(tPLongMaterialDialogV2.f23064k)) {
                layoutParams.topMargin = wb0.a.a(getContext(), 20.0f);
            } else {
                layoutParams.topMargin = wb0.a.a(getContext(), 15.0f);
            }
            tPLongMaterialDialogV2.f23058c.setLayoutParams(layoutParams);
        }
        if (this.f23074z != null) {
            tPLongMaterialDialogV2.f23061f.setVisibility(0);
            tPLongMaterialDialogV2.f23061f.removeAllViews();
            tPLongMaterialDialogV2.f23061f.addView(tPLongMaterialDialogV2.f23074z);
        } else {
            tPLongMaterialDialogV2.f23061f.setVisibility(8);
        }
        this.B.setVisibility(this.L);
        this.H.setVisibility(this.M);
        if (TextUtils.isEmpty(tPLongMaterialDialogV2.f23068r)) {
            tPLongMaterialDialogV2.f23059d.setVisibility(8);
        } else {
            tPLongMaterialDialogV2.f23059d.setVisibility(0);
            tPLongMaterialDialogV2.f23059d.setText(tPLongMaterialDialogV2.f23068r);
            tPLongMaterialDialogV2.f23059d.setTextColor(tPLongMaterialDialogV2.f23069s);
        }
        if (TextUtils.isEmpty(tPLongMaterialDialogV2.f23071w)) {
            tPLongMaterialDialogV2.f23060e.setVisibility(8);
            return;
        }
        tPLongMaterialDialogV2.f23060e.setVisibility(0);
        tPLongMaterialDialogV2.f23060e.setText(tPLongMaterialDialogV2.f23071w);
        tPLongMaterialDialogV2.f23060e.setTextColor(tPLongMaterialDialogV2.f23072x);
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.tp_long_material_dialog_v2);
        this.f23056a = (CardView) findViewById(R.id.dialog_card);
        this.f23057b = (TextView) findViewById(R.id.title);
        this.f23058c = (TextView) findViewById(R.id.message);
        this.f23061f = (FrameLayout) findViewById(R.id.dialog_content);
        this.f23059d = (Button) findViewById(R.id.btn_positive);
        this.f23060e = (Button) findViewById(R.id.btn_negative);
        this.f23062g = (RippleView) findViewById(R.id.btn_positive_ripple);
        this.f23063i = (RippleView) findViewById(R.id.btn_negative_ripple);
        this.W = this.f23062g.getRippleDuration();
        this.X = this.f23063i.getRippleDuration();
        this.f23062g.setRippleDuration(this.P ? this.W : 0);
        this.f23063i.setRippleDuration(this.Q ? this.X : 0);
        this.f23059d.setEnabled(this.P);
        this.f23060e.setEnabled(this.Q);
        this.B = findViewById(R.id.top_divider);
        this.H = findViewById(R.id.bottom_divider);
        this.f23062g.setOnRippleCompleteListener(new a());
        this.f23063i.setOnRippleCompleteListener(new b());
        if (com.tplink.libbaseui.base.utils.u.a(getContext())) {
            this.f23059d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.a1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f23139a.w(view);
                }
            });
            this.f23060e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.Utils.b1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f23142a.x(view);
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        y(this);
    }
}
