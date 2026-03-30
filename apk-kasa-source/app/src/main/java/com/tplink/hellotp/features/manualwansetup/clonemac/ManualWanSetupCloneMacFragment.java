package com.tplink.hellotp.features.manualwansetup.clonemac;

import android.os.Bundle;
import android.text.TextUtils;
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
import java.util.regex.Pattern;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ManualWanSetupCloneMacFragment extends TPFragment implements ci.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f18401p = "ManualWanSetupCloneMacFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EditText f18402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f18403g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ButtonWithProgressView f18404i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ci.b f18405k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f18406o = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualWanSetupCloneMacFragment.this.f18405k.L();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualWanSetupCloneMacFragment.this.f18405k.M().x(false);
            ManualWanSetupCloneMacFragment.this.f18405k.K();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strTrim = ManualWanSetupCloneMacFragment.this.f18402f.getText().toString().trim();
            if (ManualWanSetupCloneMacFragment.this.Cd(strTrim)) {
                ManualWanSetupCloneMacFragment.this.f18405k.M().A(strTrim);
                ManualWanSetupCloneMacFragment.this.f18405k.K();
            } else if (TextUtils.isEmpty(strTrim)) {
                ManualWanSetupCloneMacFragment.this.f18405k.M().x(false);
                ManualWanSetupCloneMacFragment.this.f18405k.K();
            } else {
                Toast.makeText(ManualWanSetupCloneMacFragment.this.getActivity(), ManualWanSetupCloneMacFragment.this.getString(p.static_ip_incorrect_input_error_message, ManualWanSetupCloneMacFragment.this.getString(p.wan_manual_setup_input_cell_text)), 0).show();
            }
        }
    }

    private void Ad() {
        this.f18402f = (EditText) this.f21518b.findViewById(i.mac_to_be_clone);
        View view = this.f21518b;
        int i11 = i.skip_text;
        this.f18403g = (TextView) view.findViewById(i11);
        ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) this.f21518b.findViewById(i.clone_mac_action_button);
        this.f18404i = buttonWithProgressView;
        buttonWithProgressView.setOnClickListener(this.f18406o);
        this.f21518b.findViewById(i.clone_mac_cell).setOnClickListener(new ei.a(this.f18402f));
        ((Toolbar) this.f21518b.findViewById(i.tool_bar)).setNavigationOnClickListener(new a());
        this.f21518b.findViewById(i11).setOnClickListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Cd(String str) {
        return Pattern.compile("([0-9a-fA-F][0-9a-fA-F]:){5}([0-9a-fA-F][0-9a-fA-F])").matcher(str).matches();
    }

    @Override // ci.a
    public int K() {
        return i.clone_mac_action_button;
    }

    @Override // ci.a
    public String f() {
        return f18401p;
    }

    @Override // ci.a
    public void oa(ci.b bVar) {
        this.f18405k = bVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.faragment_manual_wan_setup_clone_mac, viewGroup, false);
        Ad();
        return this.f21518b;
    }
}
