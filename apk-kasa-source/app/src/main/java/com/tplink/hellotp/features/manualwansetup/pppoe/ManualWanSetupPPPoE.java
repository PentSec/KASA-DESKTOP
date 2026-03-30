package com.tplink.hellotp.features.manualwansetup.pppoe;

import android.os.Bundle;
import android.text.TextUtils;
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
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ManualWanSetupPPPoE extends TPFragment implements ci.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EditText f18410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EditText f18411g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ButtonWithProgressView f18412i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ci.b f18413k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.manualwansetup.b f18414o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f18415p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView.OnEditorActionListener f18416q = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualWanSetupPPPoE.this.f18413k.L();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!ManualWanSetupPPPoE.this.Ld() || ManualWanSetupPPPoE.this.f18414o == null || ManualWanSetupPPPoE.this.f18413k == null) {
                Toast.makeText(ManualWanSetupPPPoE.this.getContext(), "Please input valid username and password.", 0).show();
                return;
            }
            ManualWanSetupPPPoE.this.f18414o.I(ManualWanSetupPPPoE.this.f18410f.getText().toString().trim());
            ManualWanSetupPPPoE.this.f18414o.B(ManualWanSetupPPPoE.this.f18411g.getText().toString().trim());
            ManualWanSetupPPPoE.this.f18413k.K();
        }
    }

    class c implements TextView.OnEditorActionListener {
        c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return true;
            }
            ManualWanSetupPPPoE.this.Yc(textView);
            return true;
        }
    }

    private void Ed() {
        ci.b bVar = this.f18413k;
        if (bVar != null) {
            this.f18414o = bVar.M();
        }
    }

    private void Gd() {
        this.f18410f = (EditText) this.f21518b.findViewById(i.username);
        this.f18411g = (EditText) this.f21518b.findViewById(i.password);
        ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) this.f21518b.findViewById(i.pppoe_action_button);
        this.f18412i = buttonWithProgressView;
        buttonWithProgressView.setOnClickListener(this.f18415p);
        this.f18411g.setOnEditorActionListener(this.f18416q);
        this.f21518b.findViewById(i.username_cell).setOnClickListener(new ei.a(this.f18410f));
        this.f21518b.findViewById(i.password_cell).setOnClickListener(new ei.a(this.f18411g));
        ((Toolbar) this.f21518b.findViewById(i.tool_bar)).setNavigationOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ld() {
        return (TextUtils.isEmpty(this.f18410f.getText().toString().trim()) || TextUtils.isEmpty(this.f18411g.getText().toString().trim())) ? false : true;
    }

    @Override // ci.a
    public int K() {
        return i.pppoe_action_button;
    }

    @Override // ci.a
    public String f() {
        return ManualWanSetupPPPoE.class.getSimpleName();
    }

    @Override // ci.a
    public void oa(ci.b bVar) {
        this.f18413k = bVar;
        Ed();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_manual_setup_pppoe, viewGroup, false);
        Gd();
        return this.f21518b;
    }
}
