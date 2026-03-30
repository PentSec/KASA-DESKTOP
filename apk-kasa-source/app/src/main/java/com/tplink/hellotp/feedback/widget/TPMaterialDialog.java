package com.tplink.hellotp.feedback.widget;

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
import u7.f;
import u7.i;
import u7.j;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class TPMaterialDialog extends AlertDialog {
    private View A;
    private boolean B;
    private boolean H;
    private int I;
    private int L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CardView f21205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f21206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f21207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f21208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f21209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FrameLayout f21210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RippleView f21211g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RippleView f21212i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f21213k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f21214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f21215p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21216q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f21217r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f21218s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f21219v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f21220w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorStateList f21221x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f21222y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f21223z;

    public static class Builder extends AlertDialog.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TPMaterialDialog f21224a;

        public Builder(Context context) {
            super(context);
            this.f21224a = new TPMaterialDialog(context);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TPMaterialDialog create() {
            return this.f21224a;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Builder setCancelable(boolean z11) {
            this.f21224a.setCancelable(z11);
            return this;
        }

        public Builder c(boolean z11) {
            this.f21224a.setCanceledOnTouchOutside(z11);
            return this;
        }

        public Builder d(View view) {
            this.f21224a.A = view;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Builder setMessage(int i11) {
            return f(i11, 0);
        }

        public Builder f(int i11, int i12) {
            return g(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder g(String str, int i11) {
            this.f21224a.f21215p = str;
            if (i11 > 0) {
                this.f21224a.f21216q = i11;
            }
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Builder setTitle(int i11) {
            return i(i11, 0);
        }

        public Builder i(int i11, int i12) {
            return j(i11 > 0 ? getContext().getResources().getString(i11) : "", i12);
        }

        public Builder j(String str, int i11) {
            this.f21224a.f21213k = str;
            if (i11 > 0) {
                this.f21224a.f21214o = i11;
            }
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Builder setView(int i11) {
            return setView(i11 > 0 ? LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f21224a.f21210f, false) : null);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Builder setView(View view) {
            this.f21224a.f21223z = view;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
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
            if (TPMaterialDialog.this.B) {
                TPMaterialDialog.this.dismiss();
                TPMaterialDialog.b(TPMaterialDialog.this);
            }
        }
    }

    class b implements RippleView.b {
        b() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            if (TPMaterialDialog.this.H) {
                TPMaterialDialog.this.dismiss();
                TPMaterialDialog.g(TPMaterialDialog.this);
            }
        }
    }

    public interface c {
    }

    protected TPMaterialDialog(Context context) {
        super(context, q.TPDialog);
        this.f21213k = "";
        int i11 = f.common_tplink_dark_gray;
        this.f21214o = i11;
        this.f21215p = "";
        this.f21216q = i11;
        this.f21217r = "";
        this.f21219v = -1.0f;
        this.f21220w = "";
        this.f21222y = -1.0f;
        this.f21223z = null;
        this.A = null;
        this.B = true;
        this.H = true;
        this.I = 200;
        this.L = 200;
    }

    static /* synthetic */ c b(TPMaterialDialog tPMaterialDialog) {
        tPMaterialDialog.getClass();
        return null;
    }

    static /* synthetic */ c g(TPMaterialDialog tPMaterialDialog) {
        tPMaterialDialog.getClass();
        return null;
    }

    private void l(TPMaterialDialog tPMaterialDialog) {
        if (tPMaterialDialog.A != null) {
            tPMaterialDialog.f21205a.removeAllViews();
            tPMaterialDialog.f21205a.addView(tPMaterialDialog.A);
            return;
        }
        if (TextUtils.isEmpty(tPMaterialDialog.f21213k)) {
            tPMaterialDialog.f21206b.setVisibility(8);
        } else {
            tPMaterialDialog.f21206b.setVisibility(0);
            tPMaterialDialog.f21206b.setText(tPMaterialDialog.f21213k);
            tPMaterialDialog.f21206b.setTextColor(getContext().getResources().getColor(tPMaterialDialog.f21214o));
        }
        if (TextUtils.isEmpty(tPMaterialDialog.f21215p)) {
            tPMaterialDialog.f21207c.setVisibility(8);
        } else {
            tPMaterialDialog.f21207c.setVisibility(0);
            tPMaterialDialog.f21207c.setText(tPMaterialDialog.f21215p);
            tPMaterialDialog.f21207c.setTextColor(getContext().getResources().getColor(tPMaterialDialog.f21216q));
        }
        if (this.f21223z != null) {
            tPMaterialDialog.f21207c.setVisibility(8);
            tPMaterialDialog.f21210f.setVisibility(0);
            tPMaterialDialog.f21210f.removeAllViews();
            tPMaterialDialog.f21210f.addView(tPMaterialDialog.f21223z);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tPMaterialDialog.f21211g.getLayoutParams();
            layoutParams.addRule(3, tPMaterialDialog.f21210f.getId());
            tPMaterialDialog.f21211g.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) tPMaterialDialog.f21212i.getLayoutParams();
            layoutParams2.addRule(3, tPMaterialDialog.f21210f.getId());
            tPMaterialDialog.f21212i.setLayoutParams(layoutParams2);
        } else {
            tPMaterialDialog.f21210f.setVisibility(8);
        }
        if (TextUtils.isEmpty(tPMaterialDialog.f21217r)) {
            tPMaterialDialog.f21208d.setVisibility(8);
        } else {
            tPMaterialDialog.f21208d.setVisibility(0);
            tPMaterialDialog.f21208d.setText(tPMaterialDialog.f21217r);
            tPMaterialDialog.f21208d.setTextColor(tPMaterialDialog.f21218s);
            float f11 = this.f21219v;
            if (f11 != -1.0f) {
                tPMaterialDialog.f21208d.setTextSize(f11);
            }
        }
        if (TextUtils.isEmpty(tPMaterialDialog.f21220w)) {
            tPMaterialDialog.f21209e.setVisibility(8);
            return;
        }
        tPMaterialDialog.f21209e.setVisibility(0);
        tPMaterialDialog.f21209e.setText(tPMaterialDialog.f21220w);
        tPMaterialDialog.f21209e.setTextColor(tPMaterialDialog.f21221x);
        float f12 = this.f21222y;
        if (f12 != -1.0f) {
            tPMaterialDialog.f21209e.setTextSize(f12);
        }
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.material_dialog_feedback);
        this.f21205a = (CardView) findViewById(i.dialog_card);
        this.f21206b = (TextView) findViewById(i.title);
        this.f21207c = (TextView) findViewById(i.message);
        this.f21210f = (FrameLayout) findViewById(i.dialog_content);
        this.f21208d = (Button) findViewById(i.btn_positive);
        this.f21209e = (Button) findViewById(i.btn_negative);
        this.f21211g = (RippleView) findViewById(i.btn_positive_ripple);
        this.f21212i = (RippleView) findViewById(i.btn_negative_ripple);
        this.I = this.f21211g.getRippleDuration();
        this.L = this.f21212i.getRippleDuration();
        this.f21211g.setRippleDuration(this.B ? this.I : 0);
        this.f21212i.setRippleDuration(this.H ? this.L : 0);
        this.f21208d.setEnabled(this.B);
        this.f21209e.setEnabled(this.H);
        this.f21211g.setOnRippleCompleteListener(new a());
        this.f21212i.setOnRippleCompleteListener(new b());
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        l(this);
    }
}
