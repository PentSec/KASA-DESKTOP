package gh;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import u7.i;

/* JADX INFO: compiled from: ControlRowViewDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f76597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private TextView f76598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private TextView f76599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private TextView f76600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private ImageView f76601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private ImageView f76602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private View f76603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private SwitchWithProgressView f76604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private Checkable f76605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private View f76606j;

    public a(View view) {
        b(view);
    }

    private void C(boolean z11) {
        TextView textView = this.f76600d;
        if (textView == null) {
            return;
        }
        textView.setVisibility(z11 ? 0 : 8);
    }

    private void D(boolean z11) {
        SwitchWithProgressView switchWithProgressView = this.f76604h;
        if (switchWithProgressView == null) {
            return;
        }
        if (z11) {
            switchWithProgressView.b();
        } else {
            switchWithProgressView.a();
        }
    }

    private void b(@NonNull View view) {
        this.f76597a = view;
        this.f76598b = (TextView) view.findViewById(i.text_control_name);
        this.f76599c = (TextView) view.findViewById(i.text_control_value);
        this.f76600d = (TextView) view.findViewById(i.text_control_subtext);
        this.f76603g = view.findViewById(i.progress_control_view);
        this.f76602f = (ImageView) view.findViewById(i.image_row_end);
        this.f76604h = (SwitchWithProgressView) view.findViewById(i.switch_with_progress_view);
        this.f76605i = (Checkable) view.findViewById(i.checkable);
        this.f76601e = (ImageView) view.findViewById(i.image_row_start);
        this.f76606j = view.findViewById(i.image_navigation_arrow);
    }

    private void c(View view, b bVar) {
        if (this.f76598b == null) {
            this.f76598b = (TextView) view.findViewById(bVar.b());
        }
        if (this.f76599c == null) {
            this.f76599c = (TextView) view.findViewById(bVar.k());
        }
        if (this.f76603g == null) {
            this.f76603g = view.findViewById(bVar.c());
        }
        if (this.f76602f == null) {
            this.f76602f = (ImageView) view.findViewById(bVar.f());
        }
    }

    private void g(b bVar) {
        if (this.f76598b == null || TextUtils.isEmpty(bVar.a())) {
            return;
        }
        this.f76598b.setText(bVar.a());
    }

    private void j(b bVar) {
        View view = this.f76597a;
        if (view == null) {
            return;
        }
        view.setOnClickListener(bVar.d());
    }

    private void l(b bVar) {
        k(bVar.e());
    }

    private void p(b bVar) {
        n(bVar.g());
    }

    private void w(b bVar) {
        x(bVar.j());
    }

    private void z(boolean z11) {
        Object obj = this.f76605i;
        if (obj != null && (obj instanceof View)) {
            ((View) obj).setVisibility(z11 ? 0 : 4);
        }
    }

    public void A(boolean z11) {
        View view = this.f76603g;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 4);
        E(!z11);
        D(z11);
        z(!z11);
    }

    public void B(boolean z11) {
        ImageView imageView = this.f76602f;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(z11 ? 0 : 8);
    }

    public void E(boolean z11) {
        TextView textView = this.f76599c;
        if (textView == null) {
            return;
        }
        textView.setVisibility(z11 ? 0 : 4);
    }

    public void a(@NonNull b bVar) {
        c(this.f76597a, bVar);
        j(bVar);
        g(bVar);
        w(bVar);
        q(bVar);
        v(bVar);
        l(bVar);
        p(bVar);
    }

    @NonNull
    public View d() {
        return this.f76597a;
    }

    @Nullable
    public String e() {
        TextView textView = this.f76599c;
        if (textView == null) {
            return null;
        }
        return textView.getText().toString();
    }

    public boolean f() {
        SwitchWithProgressView switchWithProgressView = this.f76604h;
        if (switchWithProgressView == null) {
            return false;
        }
        return switchWithProgressView.isEnabled();
    }

    public void h(String str) {
        if (this.f76598b == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f76598b.setText(str);
    }

    public void i(boolean z11) {
        View view = this.f76606j;
        if (view == null) {
            return;
        }
        if (z11) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }

    public void k(int i11) {
        ImageView imageView = this.f76602f;
        if (imageView == null) {
            return;
        }
        if (i11 == 0) {
            B(false);
        } else {
            imageView.setImageResource(i11);
            B(true);
        }
    }

    public void m(boolean z11) {
        ImageView imageView = this.f76601e;
        if (imageView == null) {
            return;
        }
        imageView.setActivated(z11);
    }

    public void n(int i11) {
        ImageView imageView = this.f76601e;
        if (imageView == null) {
            return;
        }
        if (i11 == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(i11);
            this.f76601e.setVisibility(0);
        }
    }

    public void o(Drawable drawable) {
        ImageView imageView = this.f76601e;
        if (imageView == null) {
            return;
        }
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
            this.f76601e.setVisibility(0);
        }
    }

    public void q(b bVar) {
        if (this.f76600d == null) {
            return;
        }
        if (TextUtils.isEmpty(bVar.h())) {
            C(false);
        } else {
            this.f76600d.setText(bVar.h());
            C(true);
        }
    }

    public void r(String str) {
        if (this.f76600d == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f76600d.setText(str);
    }

    public void s(boolean z11) {
        t(z11, false);
    }

    public void t(boolean z11, boolean z12) {
        SwitchWithProgressView switchWithProgressView = this.f76604h;
        if (switchWithProgressView == null) {
            return;
        }
        switchWithProgressView.setEnableState(z11, z12);
    }

    public void u(boolean z11, boolean z12) {
        SwitchWithProgressView switchWithProgressView = this.f76604h;
        if (switchWithProgressView == null) {
            return;
        }
        switchWithProgressView.setEnableStateWhileProgress(z11, z12);
    }

    public void v(b bVar) {
        if (this.f76604h == null || bVar.i() == null) {
            return;
        }
        this.f76604h.setOnCheckedChangeListener(bVar.i());
    }

    public void x(String str) {
        if (this.f76599c == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            E(false);
        } else {
            this.f76599c.setText(str);
            E(true);
        }
    }

    public void y(boolean z11) {
        View view = this.f76597a;
        if (view == null) {
            return;
        }
        view.setEnabled(z11);
        this.f76597a.setAlpha(z11 ? 1.0f : 0.4f);
    }
}
