package xk;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.o;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.core.AppContext;
import u7.g;
import u7.i;
import u7.p;
import u7.q;

/* JADX INFO: compiled from: PageViewDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f92782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f92783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private TextView f92784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private TextView f92785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private TextView f92786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private TextView f92787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private ImageView f92788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private ViewStub f92789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private TextView f92790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private KasaLottieAnimationView f92791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private AppSVGImageView f92792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private AppSVGImageView f92793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private ImageView f92794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private View f92795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private ImageView f92796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private TextView f92797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private ImageView f92798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FragmentActivity f92799r;

    /* JADX INFO: renamed from: xk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PageViewDelegate.java */
    class ViewOnClickListenerC0800a implements View.OnClickListener {

        /* JADX INFO: renamed from: xk.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PageViewDelegate.java */
        class DialogInterfaceOnClickListenerC0801a implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0801a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                w00.a.i(a.this.f92799r);
            }
        }

        ViewOnClickListenerC0800a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r.a("PageViewDelegate", "setMenuCloseImage closed...");
            AppContext appContext = AppContext.f64084c;
            if (appContext == null || a.this.f92799r == null) {
                r.a("PageViewDelegate", "context or fragmentManager is null...");
                return;
            }
            String string = appContext.getResources().getString(p.confirm_exit);
            AlertDialog.Builder builderPc = AlertStyleDialogFragment.Pc(a.this.f92799r, q.AppAlertDialog);
            builderPc.setPositiveButton(p.button_exit, new DialogInterfaceOnClickListenerC0801a());
            AlertStyleDialogFragment.gd("", string, builderPc).sd(a.this.f92799r, "ConfirmExitDialogFragment");
        }
    }

    public a(View view) {
        e(view);
    }

    private void b(b bVar) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int i11 = ((ViewGroup.MarginLayoutParams) this.f92783b.getLayoutParams()).bottomMargin;
        boolean z11 = (bVar.o() == null || this.f92788g == null) ? false : true;
        boolean z12 = (bVar.p() == 0 || this.f92788g == null) ? false : true;
        if (z11 || z12) {
            dimensionPixelSize = this.f92783b.getResources().getDimensionPixelSize(g.margin_top_title_text_small);
            dimensionPixelSize2 = 0;
            dimensionPixelSize3 = 0;
        } else {
            dimensionPixelSize2 = this.f92783b.getResources().getDimensionPixelSize(g.margin_left_title_text);
            dimensionPixelSize3 = this.f92783b.getResources().getDimensionPixelSize(g.margin_right_title_text);
            dimensionPixelSize = this.f92783b.getResources().getDimensionPixelSize(g.margin_top_title_text);
        }
        p(this.f92783b, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize3, i11);
    }

    private View c(View view, int i11) {
        ViewGroup viewGroup;
        if (i11 == 0 || (viewGroup = (ViewGroup) view.getParent()) == null) {
            return view;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int id2 = view.getId();
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = view.getPaddingTop();
        int paddingRight = view.getPaddingRight();
        int paddingBottom = view.getPaddingBottom();
        int iIndexOfChild = viewGroup.indexOfChild(view);
        if (iIndexOfChild == -1) {
            return view;
        }
        viewGroup.removeView(view);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
        viewInflate.setLayoutParams(layoutParams);
        viewInflate.setId(id2);
        viewInflate.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        viewGroup.addView(viewInflate, iIndexOfChild);
        return viewInflate;
    }

    private void e(View view) {
        this.f92782a = view;
        this.f92783b = (TextView) view.findViewById(i.text_title);
        this.f92784c = (TextView) view.findViewById(i.text_subtitle);
        this.f92785d = (TextView) view.findViewById(i.button_primary);
        this.f92786e = (TextView) view.findViewById(i.button_secondary);
        this.f92787f = (TextView) view.findViewById(i.button_link_text);
        this.f92788g = (ImageView) view.findViewById(i.image_nav_back);
        this.f92789h = (ViewStub) view.findViewById(i.view_stub_content);
        this.f92790i = (TextView) view.findViewById(i.text_description);
        this.f92791j = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        this.f92792k = (AppSVGImageView) view.findViewById(i.svg_image_view);
        this.f92793l = (AppSVGImageView) view.findViewById(i.image_svg_foreground);
        this.f92794m = (ImageView) view.findViewById(i.image_center);
        this.f92796o = (ImageView) view.findViewById(i.background_image_view);
        this.f92797p = (TextView) view.findViewById(i.text_nav_action);
        this.f92798q = (ImageView) view.findViewById(i.image_menu_close);
    }

    private void f(View view, b bVar) {
        if (this.f92796o == null) {
            this.f92796o = (ImageView) view.findViewById(bVar.c());
        }
    }

    private SpannableStringBuilder i(Context context, SpannableStringBuilder spannableStringBuilder) {
        CustomTypefaceSpan[] customTypefaceSpanArr = (CustomTypefaceSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), CustomTypefaceSpan.class);
        for (int i11 = 0; i11 < customTypefaceSpanArr.length; i11++) {
            CustomTypefaceSpan customTypefaceSpan = customTypefaceSpanArr[i11];
            if (!TextUtils.isEmpty(customTypefaceSpan.b())) {
                CustomTypefaceSpan customTypefaceSpan2 = new CustomTypefaceSpan("", o.a(context, customTypefaceSpan.b()));
                customTypefaceSpan2.c(customTypefaceSpan.b());
                customTypefaceSpanArr[i11] = customTypefaceSpan2;
                int spanStart = spannableStringBuilder.getSpanStart(customTypefaceSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(customTypefaceSpan);
                int spanFlags = spannableStringBuilder.getSpanFlags(customTypefaceSpan);
                spannableStringBuilder.removeSpan(customTypefaceSpan);
                spannableStringBuilder.setSpan(customTypefaceSpan2, spanStart, spanEnd, spanFlags);
            }
        }
        return spannableStringBuilder;
    }

    private void l(b bVar) {
        if (this.f92794m == null || bVar.d() == 0) {
            return;
        }
        this.f92794m.setVisibility(0);
        this.f92794m.setImageResource(bVar.d());
    }

    private void p(View view, int i11, int i12, int i13, int i14) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMargins(i11, i12, i13, i14);
            view.requestLayout();
        }
    }

    private void q(b bVar) {
        if (this.f92798q == null) {
            return;
        }
        if (bVar.l() == 0) {
            this.f92798q.setVisibility(8);
            return;
        }
        this.f92798q.setVisibility(0);
        this.f92798q.setImageResource(bVar.l());
        this.f92798q.setOnClickListener(new ViewOnClickListenerC0800a());
    }

    private void s(b bVar) {
        if (this.f92797p == null) {
            return;
        }
        if (TextUtils.isEmpty(bVar.m())) {
            this.f92797p.setVisibility(4);
        } else {
            this.f92797p.setVisibility(0);
            this.f92797p.setText(bVar.m());
        }
        this.f92797p.setOnClickListener(bVar.n());
    }

    private void w(b bVar) {
        if (this.f92786e == null) {
            return;
        }
        if (bVar.v() != 0) {
            this.f92786e = (TextView) c(this.f92786e, bVar.v());
        }
        if (TextUtils.isEmpty(bVar.w())) {
            this.f92786e.setVisibility(8);
        } else {
            this.f92786e.setVisibility(0);
            this.f92786e.setText(bVar.w());
            if (bVar.t() != null) {
                TextView textView = this.f92786e;
                if (textView instanceof TextViewPlus) {
                    ((TextViewPlus) textView).setAnimationRes(bVar.t());
                }
            }
        }
        this.f92786e.setOnClickListener(bVar.u());
    }

    public void d(@NonNull b bVar) {
        f(this.f92782a, bVar);
        y(bVar);
        x(bVar);
        t(bVar);
        w(bVar);
        o(bVar);
        r(bVar);
        z(bVar);
        m(bVar);
        j(bVar);
        k(bVar);
        u(bVar);
        v(bVar);
        l(bVar);
        b(bVar);
        s(bVar);
        q(bVar);
    }

    @Nullable
    public View g() {
        return this.f92795n;
    }

    public void h() {
        KasaLottieAnimationView kasaLottieAnimationView = this.f92791j;
        if (kasaLottieAnimationView == null) {
            return;
        }
        kasaLottieAnimationView.setProgress(0.0f);
        this.f92791j.q();
    }

    public void j(b bVar) {
        if (this.f92791j == null || TextUtils.isEmpty(bVar.a())) {
            return;
        }
        this.f92791j.setVisibility(0);
        this.f92791j.setAnimation(bVar.a());
        this.f92791j.o(bVar.j());
        h();
    }

    public void k(b bVar) {
        if (this.f92796o == null || bVar.b() == 0) {
            return;
        }
        this.f92796o.setVisibility(0);
        this.f92796o.setImageDrawable(ContextCompat.getDrawable(this.f92796o.getContext(), bVar.b()));
    }

    public void m(b bVar) {
        if (this.f92790i == null) {
            return;
        }
        if (TextUtils.isEmpty(bVar.f())) {
            this.f92790i.setVisibility(8);
        } else {
            this.f92790i.setVisibility(0);
            this.f92790i.setText(bVar.f());
        }
    }

    public void n(FragmentActivity fragmentActivity) {
        this.f92799r = fragmentActivity;
    }

    public void o(b bVar) {
        if (this.f92787f == null) {
            return;
        }
        if (bVar.h() != 0) {
            this.f92787f = (TextView) c(this.f92787f, bVar.h());
        }
        if (TextUtils.isEmpty(bVar.i())) {
            this.f92787f.setVisibility(4);
        } else {
            this.f92787f.setVisibility(0);
            this.f92787f.setText(bVar.i());
        }
        this.f92787f.setOnClickListener(bVar.g());
    }

    public void r(b bVar) {
        if (this.f92788g == null) {
            return;
        }
        if (bVar.p() != 0) {
            this.f92788g.setImageResource(bVar.p());
        }
        if (bVar.o() == null && bVar.p() == 0) {
            this.f92788g.setVisibility(8);
        } else {
            this.f92788g.setVisibility(0);
        }
        this.f92788g.setOnClickListener(bVar.o());
    }

    public void t(b bVar) {
        if (this.f92785d == null) {
            return;
        }
        if (bVar.r() != 0) {
            this.f92785d = (TextView) c(this.f92785d, bVar.r());
        }
        if (TextUtils.isEmpty(bVar.s())) {
            this.f92785d.setVisibility(8);
        } else {
            this.f92785d.setVisibility(0);
            this.f92785d.setText(bVar.s());
        }
        this.f92785d.setOnClickListener(bVar.q());
        this.f92785d.setEnabled(bVar.D());
    }

    public void u(b bVar) {
        if (this.f92792k == null || TextUtils.isEmpty(bVar.A())) {
            return;
        }
        this.f92792k.setVisibility(0);
        this.f92792k.setImageAsset(bVar.A());
    }

    public void v(b bVar) {
        if (this.f92793l == null || TextUtils.isEmpty(bVar.B())) {
            return;
        }
        this.f92793l.setVisibility(0);
        this.f92793l.setImageAsset(bVar.B());
    }

    public void x(b bVar) {
        if (this.f92784c == null) {
            return;
        }
        if (TextUtils.isEmpty(bVar.x()) && TextUtils.isEmpty(bVar.z())) {
            this.f92784c.setVisibility(8);
            return;
        }
        if (bVar.z() != null) {
            this.f92784c.setText(i(this.f92784c.getContext(), bVar.z()));
        } else {
            this.f92784c.setText(bVar.x());
        }
        this.f92784c.setVisibility(0);
        if (bVar.y() != 0) {
            this.f92784c.setGravity(bVar.y());
        }
    }

    public void y(b bVar) {
        if (TextUtils.isEmpty(bVar.C())) {
            return;
        }
        this.f92783b.setText(bVar.C());
    }

    public void z(b bVar) {
        if (this.f92789h == null || bVar.e() == 0) {
            return;
        }
        this.f92789h.setLayoutResource(bVar.e());
        this.f92795n = this.f92789h.inflate();
    }
}
