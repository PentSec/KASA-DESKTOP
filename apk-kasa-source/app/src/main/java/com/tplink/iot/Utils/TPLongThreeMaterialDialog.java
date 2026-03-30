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
public class TPLongThreeMaterialDialog extends AlertDialog {
    private e A;
    private String B;
    private ColorStateList H;
    private e I;
    private View L;
    private d M;
    private int M1;
    private View P;
    private d Q;
    private boolean V1;
    private View W;
    private View X;
    private View Y;
    private int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CardView f23078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f23079b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f23080b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f23081b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f23082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f23083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f23084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Button f23085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FrameLayout f23086g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RippleView f23087i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f23088i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private boolean f23089i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RippleView f23090k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RippleView f23091o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f23092p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f23093p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f23094p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f23095p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f23096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f23097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f23098s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f23099v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f23100v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f23101w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorStateList f23102x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f23103x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ColorStateList f23104y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f23105y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e f23106z;

    public static class Builder extends AlertDialog.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TPLongThreeMaterialDialog f23107a;

        public Builder(Context context) {
            super(context);
            this.f23107a = new TPLongThreeMaterialDialog(context);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPLongThreeMaterialDialog create() {
            return this.f23107a;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Builder setCancelable(boolean z11) {
            this.f23107a.setCancelable(z11);
            return this;
        }

        public Builder c(boolean z11) {
            this.f23107a.setCanceledOnTouchOutside(z11);
            return this;
        }

        public Builder d(int i11, int i12) {
            this.f23107a.f23093p0 = i11;
            this.f23107a.f23080b1 = i12;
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
            this.f23107a.f23097r = str;
            if (i11 > 0) {
                this.f23107a.f23098s = i11;
            }
            return this;
        }

        public Builder i(int i11, int i12, e eVar) {
            return k(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, eVar);
        }

        public Builder j(int i11, e eVar) {
            return i(i11, 0, eVar);
        }

        public Builder k(String str, int i11, e eVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(R.color.common_iot_gray_selector);
            this.f23107a.B = str;
            this.f23107a.H = colorStateList;
            this.f23107a.I = eVar;
            return this;
        }

        public Builder l(int i11, int i12, e eVar) {
            return n(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, eVar);
        }

        public Builder m(int i11, e eVar) {
            return l(i11, 0, eVar);
        }

        public Builder n(String str, int i11, e eVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(R.color.common_iot_blue_selector);
            this.f23107a.f23099v = str;
            this.f23107a.f23102x = colorStateList;
            this.f23107a.f23106z = eVar;
            return this;
        }

        public Builder o(int i11, int i12, e eVar) {
            return q(i11 > 0 ? getContext().getResources().getString(i11) : "", i12, eVar);
        }

        public Builder p(int i11, e eVar) {
            return o(i11, 0, eVar);
        }

        public Builder q(String str, int i11, e eVar) {
            ColorStateList colorStateList = i11 > 0 ? getContext().getResources().getColorStateList(i11) : getContext().getResources().getColorStateList(R.color.common_iot_blue_selector);
            this.f23107a.f23101w = str;
            this.f23107a.f23104y = colorStateList;
            this.f23107a.A = eVar;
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
            this.f23107a.f23092p = str;
            if (i11 > 0) {
                this.f23107a.f23096q = i11;
            }
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Builder setView(int i11) {
            return setView(i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f23107a.f23086g, false) : null);
        }

        public Builder w(int i11, int i12) {
            View viewInflate = i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f23107a.f23086g, false) : null;
            this.f23107a.f23095p2 = i12;
            return setView(viewInflate);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder setView(View view) {
            this.f23107a.L = view;
            return this;
        }

        public Builder y(d dVar) {
            this.f23107a.M = dVar;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public TPLongThreeMaterialDialog show() {
            TPLongThreeMaterialDialog tPLongThreeMaterialDialogCreate = create();
            tPLongThreeMaterialDialogCreate.show();
            return tPLongThreeMaterialDialogCreate;
        }
    }

    class a implements RippleView.b {
        a() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPLongThreeMaterialDialog.this.f23088i1) {
                if (TPLongThreeMaterialDialog.this.V1) {
                    TPLongThreeMaterialDialog.this.dismiss();
                }
                if (TPLongThreeMaterialDialog.this.f23106z != null) {
                    TPLongThreeMaterialDialog.this.f23106z.onClick(rippleView);
                }
            }
        }
    }

    class b implements RippleView.b {
        b() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPLongThreeMaterialDialog.this.f23094p1) {
                if (TPLongThreeMaterialDialog.this.f23081b2) {
                    TPLongThreeMaterialDialog.this.dismiss();
                }
                if (TPLongThreeMaterialDialog.this.A != null) {
                    TPLongThreeMaterialDialog.this.A.onClick(rippleView);
                }
            }
        }
    }

    class c implements RippleView.b {
        c() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPLongThreeMaterialDialog.this.f23100v1) {
                if (TPLongThreeMaterialDialog.this.f23089i2) {
                    TPLongThreeMaterialDialog.this.dismiss();
                }
                if (TPLongThreeMaterialDialog.this.I != null) {
                    TPLongThreeMaterialDialog.this.I.onClick(rippleView);
                }
            }
        }
    }

    public interface d {
        void a(TPLongThreeMaterialDialog tPLongThreeMaterialDialog, View view);
    }

    public interface e {
        void onClick(View view);
    }

    protected TPLongThreeMaterialDialog(Context context) {
        super(context, R.style.TPDialog);
        this.f23092p = "";
        this.f23096q = R.color.common_iot_dark_black;
        this.f23097r = "";
        this.f23098s = R.color.common_gray_black_color_transparent_80;
        this.f23099v = "";
        this.f23101w = "";
        this.f23106z = null;
        this.A = null;
        this.B = "";
        this.I = null;
        this.L = null;
        this.M = null;
        this.P = null;
        this.Q = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = -1;
        this.f23093p0 = 0;
        this.f23080b1 = 0;
        this.f23088i1 = true;
        this.f23094p1 = true;
        this.f23100v1 = true;
        this.f23103x1 = 200;
        this.f23105y1 = 200;
        this.M1 = 200;
        this.V1 = true;
        this.f23081b2 = true;
        this.f23089i2 = true;
        this.f23095p2 = 0;
    }

    private void C(TPLongThreeMaterialDialog tPLongThreeMaterialDialog) {
        int i11 = tPLongThreeMaterialDialog.Z;
        if (i11 != -1) {
            tPLongThreeMaterialDialog.f23078a.setRadius(i11);
        }
        if (tPLongThreeMaterialDialog.P != null) {
            tPLongThreeMaterialDialog.f23078a.removeAllViews();
            tPLongThreeMaterialDialog.f23078a.addView(tPLongThreeMaterialDialog.P);
            d dVar = tPLongThreeMaterialDialog.Q;
            if (dVar != null) {
                dVar.a(tPLongThreeMaterialDialog, tPLongThreeMaterialDialog.P);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(tPLongThreeMaterialDialog.f23092p)) {
            tPLongThreeMaterialDialog.f23079b.setVisibility(8);
        } else {
            tPLongThreeMaterialDialog.f23079b.setVisibility(0);
            tPLongThreeMaterialDialog.f23079b.setText(tPLongThreeMaterialDialog.f23092p);
            tPLongThreeMaterialDialog.f23079b.setTextColor(getContext().getResources().getColor(tPLongThreeMaterialDialog.f23096q));
        }
        if (TextUtils.isEmpty(tPLongThreeMaterialDialog.f23097r)) {
            tPLongThreeMaterialDialog.f23082c.setVisibility(8);
        } else {
            tPLongThreeMaterialDialog.f23082c.setVisibility(0);
            tPLongThreeMaterialDialog.f23082c.setText(tPLongThreeMaterialDialog.f23097r);
            tPLongThreeMaterialDialog.f23082c.setTextColor(getContext().getResources().getColor(tPLongThreeMaterialDialog.f23098s));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tPLongThreeMaterialDialog.f23082c.getLayoutParams();
            if (TextUtils.isEmpty(tPLongThreeMaterialDialog.f23092p)) {
                layoutParams.topMargin = wb0.a.a(getContext(), 20.0f);
            } else {
                layoutParams.topMargin = wb0.a.a(getContext(), 15.0f);
            }
            tPLongThreeMaterialDialog.f23082c.setLayoutParams(layoutParams);
        }
        if (this.L != null) {
            tPLongThreeMaterialDialog.f23086g.setVisibility(0);
            tPLongThreeMaterialDialog.f23086g.removeAllViews();
            tPLongThreeMaterialDialog.f23086g.addView(tPLongThreeMaterialDialog.L);
            d dVar2 = this.M;
            if (dVar2 != null) {
                dVar2.a(this, tPLongThreeMaterialDialog.f23086g);
            }
        } else {
            tPLongThreeMaterialDialog.f23086g.setVisibility(8);
        }
        View view = this.Y;
        if (view != null) {
            view.setVisibility(this.f23095p2);
            this.f23086g.setPaddingRelative(0, 0, 0, 0);
        }
        this.W.setVisibility(this.f23093p0);
        this.X.setVisibility(this.f23080b1);
        if (TextUtils.isEmpty(tPLongThreeMaterialDialog.f23099v)) {
            tPLongThreeMaterialDialog.f23083d.setVisibility(8);
        } else {
            tPLongThreeMaterialDialog.f23083d.setVisibility(0);
            tPLongThreeMaterialDialog.f23083d.setText(tPLongThreeMaterialDialog.f23099v);
            tPLongThreeMaterialDialog.f23083d.setTextColor(tPLongThreeMaterialDialog.f23102x);
        }
        if (TextUtils.isEmpty(tPLongThreeMaterialDialog.f23101w)) {
            tPLongThreeMaterialDialog.f23084e.setVisibility(8);
        } else {
            tPLongThreeMaterialDialog.f23084e.setVisibility(0);
            tPLongThreeMaterialDialog.f23084e.setText(tPLongThreeMaterialDialog.f23101w);
            tPLongThreeMaterialDialog.f23084e.setTextColor(tPLongThreeMaterialDialog.f23104y);
        }
        if (TextUtils.isEmpty(tPLongThreeMaterialDialog.B)) {
            tPLongThreeMaterialDialog.f23085f.setVisibility(8);
            return;
        }
        tPLongThreeMaterialDialog.f23085f.setVisibility(0);
        tPLongThreeMaterialDialog.f23085f.setText(tPLongThreeMaterialDialog.B);
        tPLongThreeMaterialDialog.f23085f.setTextColor(tPLongThreeMaterialDialog.H);
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.tp_long_three_material_dialog_v2);
        this.f23078a = (CardView) findViewById(R.id.dialog_card);
        this.f23079b = (TextView) findViewById(R.id.title);
        this.f23082c = (TextView) findViewById(R.id.message);
        this.f23086g = (FrameLayout) findViewById(R.id.dialog_content);
        this.f23083d = (Button) findViewById(R.id.btn_positive_first);
        this.f23084e = (Button) findViewById(R.id.btn_positive_second);
        this.f23085f = (Button) findViewById(R.id.btn_negative);
        this.f23087i = (RippleView) findViewById(R.id.btn_positive_ripple_first);
        this.f23090k = (RippleView) findViewById(R.id.btn_positive_ripple_second);
        this.f23091o = (RippleView) findViewById(R.id.btn_negative_ripple);
        this.f23103x1 = this.f23087i.getRippleDuration();
        this.f23105y1 = this.f23090k.getRippleDuration();
        this.M1 = this.f23091o.getRippleDuration();
        this.f23087i.setRippleDuration(this.f23088i1 ? this.f23103x1 : 0);
        this.f23090k.setRippleDuration(this.f23094p1 ? this.f23105y1 : 0);
        this.f23091o.setRippleDuration(this.f23100v1 ? this.M1 : 0);
        this.f23083d.setEnabled(this.f23088i1);
        this.f23084e.setEnabled(this.f23094p1);
        this.f23085f.setEnabled(this.f23100v1);
        this.W = findViewById(R.id.top_divider);
        this.X = findViewById(R.id.bottom_divider);
        this.Y = findViewById(R.id.button_container);
        this.f23087i.setOnRippleCompleteListener(new a());
        this.f23090k.setOnRippleCompleteListener(new b());
        this.f23091o.setOnRippleCompleteListener(new c());
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        C(this);
    }
}
