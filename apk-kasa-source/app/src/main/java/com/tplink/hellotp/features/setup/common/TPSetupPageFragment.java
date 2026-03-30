package com.tplink.hellotp.features.setup.common;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.fragment.TPFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class TPSetupPageFragment extends TPFragment {
    private static final String B;
    private static final String H;
    private static final String I;
    private static final String L;
    private static final String M;
    private static final String P;
    private static final String Q;
    private d A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f20604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f20605g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f20606i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Button f20607k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f20608o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f20609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Toolbar f20610q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f20611r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f20612s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f20613v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f20614w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f20615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f20616y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f20617z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TPSetupPageFragment.this.A.a();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TPSetupPageFragment.this.A.c();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TPSetupPageFragment.this.A instanceof e) {
                ((e) TPSetupPageFragment.this.A).b();
            }
        }
    }

    public interface d {
        void a();

        void c();
    }

    public interface e extends d {
        void b();
    }

    static {
        String simpleName = TPSetupPageFragment.class.getSimpleName();
        B = simpleName + "_TAG_EXTRA_TITLE";
        H = simpleName + "_TAG_EXTRA_TEXT";
        I = simpleName + "_TAG_EXTRA_IMAGE";
        L = simpleName + "_TAG_EXTRA_BUTTON_TEXT";
        M = simpleName + "_TAG_EXTRA_LINK_BUTTON_TEXT";
        P = simpleName + "_TAG_EXTRA_TOOLBAR_TEXT";
        Q = simpleName + "_TAG_EXTRA_TOOLBAR_ICON";
    }

    private void ud() {
        if (getArguments() == null) {
            return;
        }
        Bundle arguments = getArguments();
        String str = B;
        if (arguments.containsKey(str)) {
            this.f20611r = arguments.getString(str);
        }
        String str2 = H;
        if (arguments.containsKey(str2)) {
            this.f20612s = arguments.getString(str2);
        }
        String str3 = I;
        if (arguments.containsKey(str3)) {
            this.f20616y = arguments.getInt(str3, 0);
        }
        String str4 = L;
        if (arguments.containsKey(str4)) {
            this.f20613v = arguments.getString(str4);
        }
        String str5 = M;
        if (arguments.containsKey(str5)) {
            this.f20614w = arguments.getString(str5);
        }
        String str6 = P;
        if (arguments.containsKey(str6)) {
            this.f20615x = arguments.getString(str6);
        }
        String str7 = Q;
        if (arguments.containsKey(str7)) {
            this.f20617z = arguments.getInt(str7, 0);
        }
    }

    private void yd() {
        this.f20604f = (TextView) this.f21518b.findViewById(i.status_title);
        this.f20605g = (TextView) this.f21518b.findViewById(i.status_text);
        this.f20606i = (ImageView) this.f21518b.findViewById(i.status_image);
        this.f20607k = (Button) this.f21518b.findViewById(i.finish_button);
        this.f20608o = (TextView) this.f21518b.findViewById(i.link_button);
        this.f20609p = this.f21518b.findViewById(i.tool_bar_container);
        this.f20610q = (Toolbar) this.f21518b.findViewById(i.tool_bar);
        if (!TextUtils.isEmpty(this.f20611r)) {
            this.f20604f.setText(this.f20611r);
        }
        if (!TextUtils.isEmpty(this.f20612s)) {
            this.f20605g.setText(this.f20612s);
        }
        if (!TextUtils.isEmpty(this.f20613v)) {
            this.f20607k.setText(this.f20613v);
        }
        int i11 = this.f20616y;
        if (i11 != 0) {
            this.f20606i.setImageResource(i11);
        }
        if (TextUtils.isEmpty(this.f20614w)) {
            this.f20608o.setVisibility(8);
        } else {
            this.f20608o.setVisibility(0);
            this.f20608o.setText(this.f20614w);
        }
        if (!TextUtils.isEmpty(this.f20615x)) {
            this.f20609p.setVisibility(0);
            this.f20610q.setTitle(this.f20615x);
        }
        if (this.f20617z != 0) {
            this.f20609p.setVisibility(0);
            this.f20610q.setNavigationIcon(this.f20617z);
        }
        this.f20607k.setOnClickListener(new a());
        this.f20608o.setOnClickListener(new b());
        this.f20610q.setNavigationOnClickListener(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof d)) {
            throw new IllegalArgumentException("holder activity needs to implement SetupPageInterface");
        }
        this.A = (d) activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_tp_setup_page, viewGroup, false);
        ud();
        yd();
        return this.f21518b;
    }
}
