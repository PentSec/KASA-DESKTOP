package com.tplink.hellotp.features.manualwansetup.pptpandl2dp;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.WanConnectionType;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ManualWanSetupPPTPAndL2DP extends TPFragment implements ci.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<di.a> f18420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private bi.a f18421g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ButtonWithProgressView f18422i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListView f18423k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EditText f18424o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EditText f18425p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EditText f18426q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private di.a f18427r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ci.b f18428s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.tplink.hellotp.features.manualwansetup.b f18429v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f18430w = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView.OnEditorActionListener f18431x = new c();

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            ManualWanSetupPPTPAndL2DP manualWanSetupPPTPAndL2DP = ManualWanSetupPPTPAndL2DP.this;
            manualWanSetupPPTPAndL2DP.f18427r = (di.a) manualWanSetupPPTPAndL2DP.f18420f.get(i11);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!ManualWanSetupPPTPAndL2DP.this.je() || ManualWanSetupPPTPAndL2DP.this.f18429v == null || ManualWanSetupPPTPAndL2DP.this.f18428s == null) {
                Toast.makeText(ManualWanSetupPPTPAndL2DP.this.getContext(), "Please input valid username and password.", 0).show();
                return;
            }
            ManualWanSetupPPTPAndL2DP.this.f18429v.E(ManualWanSetupPPTPAndL2DP.this.f18424o.getText().toString().trim());
            ManualWanSetupPPTPAndL2DP.this.f18429v.I(ManualWanSetupPPTPAndL2DP.this.f18426q.getText().toString().trim());
            ManualWanSetupPPTPAndL2DP.this.f18429v.B(ManualWanSetupPPTPAndL2DP.this.f18425p.getText().toString().trim());
            if (ManualWanSetupPPTPAndL2DP.this.f18427r.b() == WanConnectionType.DHCP) {
                ManualWanSetupPPTPAndL2DP.this.f18429v.H(true);
            } else {
                ManualWanSetupPPTPAndL2DP.this.f18429v.H(false);
            }
            ManualWanSetupPPTPAndL2DP.this.f18428s.K();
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
            ManualWanSetupPPTPAndL2DP.this.Yc(textView);
            return true;
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualWanSetupPPTPAndL2DP.this.f18428s.L();
        }
    }

    private void Sd() {
        this.f18420f = new ArrayList();
        Resources resources = getResources();
        this.f18420f.add(di.a.a(WanConnectionType.DHCP, resources));
        this.f18420f.add(di.a.a(WanConnectionType.STATIC, resources));
    }

    private void Wd() {
        Sd();
        this.f18421g = new bi.a(this.f18420f);
        this.f18427r = this.f18420f.get(0);
        this.f18423k.setAdapter((ListAdapter) this.f18421g);
        this.f18423k.setOnItemClickListener(new a());
        this.f18423k.setItemChecked(0, true);
    }

    private void ce() {
        ci.b bVar = this.f18428s;
        if (bVar != null) {
            this.f18429v = bVar.M();
        }
    }

    private void de() {
        Toolbar toolbar = (Toolbar) this.f21518b.findViewById(i.tool_bar);
        toolbar.setNavigationOnClickListener(new d());
        com.tplink.hellotp.features.manualwansetup.b bVar = this.f18429v;
        if (bVar != null) {
            toolbar.setTitle(ei.b.b(bVar.p()));
        }
    }

    private void fe() {
        this.f18425p = (EditText) this.f21518b.findViewById(i.username);
        this.f18426q = (EditText) this.f21518b.findViewById(i.password);
        this.f18424o = (EditText) this.f21518b.findViewById(i.server_name);
        ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) this.f21518b.findViewById(i.pptp_l2dp_action_button);
        this.f18422i = buttonWithProgressView;
        buttonWithProgressView.setOnClickListener(this.f18430w);
        this.f18426q.setOnEditorActionListener(this.f18431x);
        this.f21518b.findViewById(i.username_cell).setOnClickListener(new ei.a(this.f18425p));
        this.f21518b.findViewById(i.password_cell).setOnClickListener(new ei.a(this.f18426q));
        this.f21518b.findViewById(i.server_name_cell).setOnClickListener(new ei.a(this.f18424o));
        de();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean je() {
        return (TextUtils.isEmpty(this.f18425p.getText().toString().trim()) || TextUtils.isEmpty(this.f18426q.getText().toString().trim()) || TextUtils.isEmpty(this.f18424o.getText().toString().trim())) ? false : true;
    }

    @Override // ci.a
    public int K() {
        return i.pptp_l2dp_action_button;
    }

    @Override // ci.a
    public String f() {
        return ManualWanSetupPPTPAndL2DP.class.getSimpleName();
    }

    @Override // ci.a
    public void oa(ci.b bVar) {
        this.f18428s = bVar;
        ce();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_manual_setup_pptp_l2dp, viewGroup, false);
        this.f21518b = viewInflate;
        this.f18423k = (ListView) viewInflate.findViewById(i.list);
        Wd();
        fe();
        return this.f21518b;
    }
}
