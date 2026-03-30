package com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.NumberSeekBarPlus;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import java.util.ArrayList;
import pn.d;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ManualControlsFadeOnOffFragment extends AbstractMvpFragment<b, com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.a> implements b, d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f17370r = "ManualControlsFadeOnOffFragment";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f17371s = ManualControlsFadeOnOffFragment.class.getSimpleName() + "_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f17372i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f17373k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.ui.c f17374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f17375p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private NumberSeekBarPlus f17376q;

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            if (ManualControlsFadeOnOffFragment.this.f17373k.isChecked()) {
                ManualControlsFadeOnOffFragment.this.f17375p.setVisibility(0);
            } else {
                ManualControlsFadeOnOffFragment.this.f17375p.setVisibility(8);
            }
        }
    }

    private DeviceContext Gd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17371s;
            if (arguments.containsKey(str)) {
                return this.f21517a.c().z(getArguments().getString(str));
            }
        }
        return null;
    }

    private int Ld() {
        if (getArguments() == null || !getArguments().containsKey("KEY_FADE_ON_OFF_MODE")) {
            return 0;
        }
        return getArguments().getInt("KEY_FADE_ON_OFF_MODE");
    }

    public static ManualControlsFadeOnOffFragment Od(DeviceContext deviceContext, int i11) {
        Bundle bundle = new Bundle();
        bundle.putString(f17371s, deviceContext.getDeviceId());
        bundle.putInt("KEY_FADE_ON_OFF_MODE", i11);
        ManualControlsFadeOnOffFragment manualControlsFadeOnOffFragment = new ManualControlsFadeOnOffFragment();
        manualControlsFadeOnOffFragment.setArguments(bundle);
        return manualControlsFadeOnOffFragment;
    }

    private void Sd(int i11) {
        if (i11 <= 0) {
            this.f17375p.setVisibility(8);
            this.f17372i.setChecked(true);
        } else {
            this.f17373k.setChecked(true);
            this.f17375p.setVisibility(0);
            this.f17376q.setNumber(i11);
        }
    }

    private void Wd(View view) {
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(u7.i.instant);
        this.f17372i = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(getString(p.dimmer_settings_fade_on_off_instant));
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(u7.i.by_second);
        this.f17373k = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(getString(p.text_duration));
        arrayList.add(this.f17372i);
        arrayList.add(this.f17373k);
        this.f17375p = view.findViewById(u7.i.layout_seek_bar);
        NumberSeekBarPlus numberSeekBarPlus = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus);
        this.f17376q = numberSeekBarPlus;
        numberSeekBarPlus.setActivated(true);
        this.f17376q.d(true);
        this.f17376q.setMyPadding(0, 14, 0, 0);
        this.f17376q.setMinValue(1);
        this.f17376q.setMaxValue(60);
        this.f17376q.setNumber(2);
        this.f17376q.setDisplayMode(1);
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c((View[]) arrayList.toArray(new View[0]));
        this.f17374o = cVar;
        cVar.e(new a());
    }

    private void ce(View view) {
        TextView textView = (TextView) view.findViewById(u7.i.text_title);
        TextView textView2 = (TextView) view.findViewById(u7.i.fade_settings_description);
        if (Ld() == 0) {
            textView.setText(p.fade_on);
            textView2.setText(p.manual_action_fade_on_subtitle);
        } else {
            textView.setText(p.fade_off);
            textView2.setText(p.manual_action_fade_off_subtitle);
        }
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.b((AppCompatActivity) getActivity(), ln.b.f82009a);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.a i1() {
        return new c(zd0.a.s(getContext()), Gd());
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b
    public void Vd(ManualAction manualAction) {
        f1(false);
        this.f17374o.b();
        if (Ld() == 0) {
            Sd(manualAction.getOnFadeInTime() != null ? manualAction.getOnFadeInTime().intValue() : 0);
        } else {
            Sd(manualAction.getOnFadeOutTime() != null ? manualAction.getOnFadeOutTime().intValue() : 0);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (getPresenter() != null) {
            int number = this.f17372i.isChecked() ? 0 : this.f17376q.getNumber();
            ManualAction manualAction = new ManualAction();
            if (Ld() == 0) {
                manualAction.setOnFadeInTime(Integer.valueOf(number));
            } else {
                manualAction.setOnFadeOutTime(Integer.valueOf(number));
            }
            getPresenter().q6(manualAction);
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_manual_controls_fade_on_off, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getPresenter() != null) {
            f1(true);
            getPresenter().w();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Wd(view);
        ce(view);
    }
}
