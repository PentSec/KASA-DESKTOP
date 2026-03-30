package com.tplink.iot.kasahome.view.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.iot.Utils.iot.w;
import com.tplink.iot.view.group.create.CreateGroupActivity;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDeviceListActivity;
import com.tplink.iot.viewmodel.quicksetup.QuickDiscoveryViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import java.util.List;
import uo.n;

/* JADX INFO: loaded from: classes4.dex */
public class HomeAddMenuBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f45743g = "HomeAddMenuBottomSheet";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickDiscoveryViewModel f45744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f45745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f45746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f45747d = new View.OnClickListener() { // from class: zs.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f93994a.Uc(view);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f45748e = new View.OnClickListener() { // from class: zs.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f93995a.Vc(view);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f45749f = new View.OnClickListener() { // from class: zs.c
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f93996a.Wc(view);
        }
    };

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HomeAddMenuBottomSheet.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Tc(List<TPDiscoverDevice> list) {
        if (list == null || list.isEmpty()) {
            this.f45745b.setVisibility(8);
            return;
        }
        this.f45745b.setVisibility(0);
        this.f45746c.setText(String.valueOf(list.size()));
        this.f45745b.setOnClickListener(this.f45749f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Uc(View view) {
        w.t(getActivity(), "");
        n.f();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vc(View view) {
        CreateGroupActivity.kh(getContext(), null);
        n.g();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wc(View view) {
        dismiss();
        getActivity().startActivity(new Intent(getActivity(), (Class<?>) DiscoveryDeviceListActivity.class));
    }

    public static HomeAddMenuBottomSheet Yc() {
        return new HomeAddMenuBottomSheet();
    }

    private void Zc() {
        this.f45744a.q().observe(this, new Observer() { // from class: zs.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f93997a.Tc((List) obj);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f45744a = (QuickDiscoveryViewModel) new ViewModelProvider(this).get(QuickDiscoveryViewModel.class);
        Zc();
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @SuppressLint({"RestrictedApi"})
    public void setupDialog(Dialog dialog, int i11) {
        super.setupDialog(dialog, i11);
        View viewInflate = View.inflate(getContext(), R.layout.bottom_sheet_home_add_menu, null);
        viewInflate.findViewById(R.id.add_device_panel).setOnClickListener(this.f45747d);
        viewInflate.findViewById(R.id.add_group_panel).setOnClickListener(this.f45748e);
        this.f45745b = viewInflate.findViewById(R.id.preconfigured_count_layout);
        this.f45746c = (TextView) viewInflate.findViewById(R.id.tv_preconfigured_count);
        viewInflate.findViewById(R.id.button_cancel).setOnClickListener(new a());
        dialog.setContentView(viewInflate);
    }
}
