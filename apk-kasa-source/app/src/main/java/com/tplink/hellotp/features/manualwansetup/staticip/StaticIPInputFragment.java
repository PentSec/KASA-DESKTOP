package com.tplink.hellotp.features.manualwansetup.staticip;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import java.util.Map;
import java.util.TreeMap;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class StaticIPInputFragment extends TPFragment implements ci.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    EditText f18436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    EditText f18437g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    EditText f18438i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    EditText f18439k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    EditText f18440o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ButtonWithProgressView f18441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Map<Input, EditText> f18442q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ci.b f18443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.tplink.hellotp.features.manualwansetup.b f18444s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextWatcher f18445v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView.OnEditorActionListener f18446w = new d();

    enum Input {
        IP,
        SUBNET_MASK,
        DEFAULT_GATEWAY,
        PRIMARY_DNS,
        SECONDARY_DNS
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (StaticIPInputFragment.this.fe()) {
                StaticIPInputFragment.this.Ed();
                StaticIPInputFragment.this.f18443r.K();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StaticIPInputFragment.this.f18443r.L();
        }
    }

    class d implements TextView.OnEditorActionListener {
        d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return true;
            }
            StaticIPInputFragment.this.Yc(textView);
            return true;
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18452a;

        static {
            int[] iArr = new int[Input.values().length];
            f18452a = iArr;
            try {
                iArr[Input.IP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18452a[Input.SUBNET_MASK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18452a[Input.DEFAULT_GATEWAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18452a[Input.PRIMARY_DNS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18452a[Input.SECONDARY_DNS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private boolean Dd(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Patterns.IP_ADDRESS.matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed() {
        this.f18444s.y(Ld(this.f18436f));
        this.f18444s.G(Ld(this.f18437g));
        this.f18444s.w(Ld(this.f18438i));
        this.f18444s.C(Ld(this.f18439k));
        if (TextUtils.isEmpty(Ld(this.f18440o))) {
            return;
        }
        this.f18444s.D(Ld(this.f18440o));
    }

    private String Gd(Input input) {
        int i11 = e.f18452a[input.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : getString(p.static_ip_setup_secondary_dns) : getString(p.static_ip_setup_primary_dns) : getString(p.static_ip_setup_default_gateway) : getString(p.static_ip_setup_subnet_mask) : getString(p.static_ip_setup_ip_address);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Ld(EditText editText) {
        return editText.getText().toString().trim();
    }

    private void Od() {
        ci.b bVar = this.f18443r;
        if (bVar != null) {
            this.f18444s = bVar.M();
        }
    }

    private void Sd() {
        TreeMap treeMap = new TreeMap();
        this.f18442q = treeMap;
        treeMap.put(Input.IP, this.f18436f);
        this.f18442q.put(Input.SUBNET_MASK, this.f18437g);
        this.f18442q.put(Input.DEFAULT_GATEWAY, this.f18438i);
        this.f18442q.put(Input.PRIMARY_DNS, this.f18439k);
    }

    private void Wd() {
        this.f21518b.findViewById(i.ip_address_cell).setOnClickListener(new ei.a(this.f18436f));
        this.f21518b.findViewById(i.subnet_mask_cell).setOnClickListener(new ei.a(this.f18437g));
        this.f21518b.findViewById(i.default_gateway_cell).setOnClickListener(new ei.a(this.f18438i));
        this.f21518b.findViewById(i.primary_dns_cell).setOnClickListener(new ei.a(this.f18439k));
        this.f21518b.findViewById(i.secondary_dns_cell).setOnClickListener(new ei.a(this.f18440o));
        this.f18436f.addTextChangedListener(this.f18445v);
        this.f18437g.addTextChangedListener(this.f18445v);
        this.f18438i.addTextChangedListener(this.f18445v);
        this.f18439k.addTextChangedListener(this.f18445v);
        this.f18440o.setOnEditorActionListener(this.f18446w);
    }

    private void ce(Input input, EditText editText) {
        if (this.f21519c) {
            editText.requestFocus();
            Toast.makeText(getContext(), getString(p.static_ip_incorrect_input_error_message, Gd(input)), 0).show();
        }
    }

    private void de() {
        this.f18436f = (EditText) this.f21518b.findViewById(i.ip_address);
        View view = this.f21518b;
        int i11 = i.subnet_mask;
        this.f18437g = (EditText) view.findViewById(i11);
        this.f18438i = (EditText) this.f21518b.findViewById(i.default_gateway);
        this.f18439k = (EditText) this.f21518b.findViewById(i.primary_dns);
        this.f18440o = (EditText) this.f21518b.findViewById(i.secondary_dns);
        Wd();
        Sd();
        this.f18436f.setNextFocusDownId(i11);
        ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) this.f21518b.findViewById(i.static_next_button);
        this.f18441p = buttonWithProgressView;
        buttonWithProgressView.setOnClickListener(new a());
        ((Toolbar) this.f21518b.findViewById(i.tool_bar)).setNavigationOnClickListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fe() {
        Map<Input, EditText> map = this.f18442q;
        if (map == null) {
            return false;
        }
        for (Input input : map.keySet()) {
            EditText editText = this.f18442q.get(input);
            if (editText != null) {
                if (!Dd(Ld(editText))) {
                    ce(input, editText);
                }
            }
            return false;
        }
        if (TextUtils.isEmpty(Ld(this.f18440o)) || Dd(Ld(this.f18440o))) {
            return true;
        }
        ce(Input.SECONDARY_DNS, this.f18440o);
        return false;
    }

    @Override // ci.a
    public int K() {
        return i.static_next_button;
    }

    @Override // ci.a
    public String f() {
        return StaticIPInputFragment.class.getSimpleName();
    }

    @Override // ci.a
    public void oa(ci.b bVar) {
        this.f18443r = bVar;
        Od();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_static_ip, viewGroup, false);
        de();
        return this.f21518b;
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            StaticIPInputFragment staticIPInputFragment = StaticIPInputFragment.this;
            if (!TextUtils.isEmpty(staticIPInputFragment.Ld(staticIPInputFragment.f18436f))) {
                StaticIPInputFragment staticIPInputFragment2 = StaticIPInputFragment.this;
                if (!TextUtils.isEmpty(staticIPInputFragment2.Ld(staticIPInputFragment2.f18437g))) {
                    StaticIPInputFragment staticIPInputFragment3 = StaticIPInputFragment.this;
                    if (!TextUtils.isEmpty(staticIPInputFragment3.Ld(staticIPInputFragment3.f18438i))) {
                        StaticIPInputFragment staticIPInputFragment4 = StaticIPInputFragment.this;
                        if (!TextUtils.isEmpty(staticIPInputFragment4.Ld(staticIPInputFragment4.f18439k))) {
                            StaticIPInputFragment.this.f18441p.setEnabled(true);
                            return;
                        }
                    }
                }
            }
            StaticIPInputFragment.this.f18441p.setEnabled(false);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
