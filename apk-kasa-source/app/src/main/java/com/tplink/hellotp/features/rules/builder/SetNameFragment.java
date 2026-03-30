package com.tplink.hellotp.features.rules.builder;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.dialogfragment.TPDialogFragment;
import com.tplink.hellotp.features.activitycenterold.setting.builder.SettingBuildingStepFragment;
import com.tplink.hellotp.ui.SetNameView;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class SetNameFragment extends TPDialogFragment implements yl.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f20264g = "SetNameFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SetNameView f20265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private yl.b f20266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Toolbar f20267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.hellotp.features.rules.d f20268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f20269e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f20270f = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetNameFragment.this.f20266b != null) {
                String nameText = SetNameFragment.this.f20265a.getNameText();
                if (!TextUtils.isEmpty(nameText)) {
                    SetNameFragment.this.f20266b.getBuilder().setName(nameText);
                    if (SetNameFragment.this.f20266b.e()) {
                        SetNameFragment.this.gd();
                        SetNameFragment.this.dismiss();
                    }
                    SetNameFragment.this.f20266b.K();
                }
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetNameFragment.this.Lc(view);
            if (SetNameFragment.this.f20266b != null) {
                SetNameFragment.this.f20266b.L();
            }
        }
    }

    private int Wc() {
        if (this.f20266b.getBuilder() == null || this.f20266b.getBuilder().a() == null) {
            return 0;
        }
        return vl.b.b(this.f20266b.getBuilder().a());
    }

    private int Yc() {
        if (this.f20266b.getBuilder() == null || this.f20266b.getBuilder().a() == null) {
            return 0;
        }
        return vl.b.c(this.f20266b.getBuilder().a());
    }

    public static SetNameFragment Zc() {
        Bundle bundle = new Bundle();
        SetNameFragment setNameFragment = new SetNameFragment();
        setNameFragment.setArguments(bundle);
        return setNameFragment;
    }

    private void cd() {
        if (this.f20266b == null || (!TextUtils.isEmpty(this.f20265a.getNameText()))) {
            return;
        }
        vl.a builder = this.f20266b.getBuilder();
        String name = builder.getName();
        if (TextUtils.isEmpty(name) && (builder instanceof vl.d)) {
            name = ((vl.d) builder).e(this.f20268d, getContext());
        } else if (TextUtils.isEmpty(name) && (builder instanceof com.tplink.hellotp.features.activitycenterold.setting.builder.a)) {
            name = ((com.tplink.hellotp.features.activitycenterold.setting.builder.a) builder).e();
        }
        this.f20265a.setNameView(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd() {
        Fragment targetFragment = getTargetFragment();
        if (targetFragment instanceof SettingBuildingStepFragment) {
            targetFragment.onActivityResult(getTargetRequestCode(), -1, null);
        }
    }

    @Override // yl.a
    public int K() {
        return i.action_button;
    }

    @Override // yl.a
    public String f() {
        return f20264g;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_app_theme);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_rule_building_set_name, viewGroup, false);
        this.f20268d = x7.i.u().m().a();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Toolbar toolbar = (Toolbar) view.findViewById(i.toolbar);
        this.f20267c = toolbar;
        toolbar.setTitle(Yc());
        this.f20267c.setNavigationOnClickListener(this.f20270f);
        yl.b bVar = this.f20266b;
        if (bVar != null && bVar.e()) {
            this.f20267c.setNavigationIcon(h.close);
        }
        SetNameView setNameView = (SetNameView) view.findViewById(i.set_name_view);
        this.f20265a = setNameView;
        setNameView.setActionButtonClickListener(this.f20269e);
        this.f20265a.setActionButtonText(getResources().getString(p.button_save_uppercase));
        cd();
        ((TextView) view.findViewById(i.tv_set_name_display)).setText(Wc());
        yl.b bVar2 = this.f20266b;
        if (bVar2 == null || bVar2.e()) {
            return;
        }
        this.f20265a.setImeVisibility(true);
    }

    @Override // yl.a
    public void w3(yl.b bVar) {
        this.f20266b = bVar;
    }
}
