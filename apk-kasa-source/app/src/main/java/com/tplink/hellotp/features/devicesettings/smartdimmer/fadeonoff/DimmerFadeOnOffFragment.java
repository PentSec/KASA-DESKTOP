package com.tplink.hellotp.features.devicesettings.smartdimmer.fadeonoff;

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
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsRequest;
import java.util.ArrayList;
import pn.d;
import u7.j;
import u7.p;
import vg.b;

/* JADX INFO: loaded from: classes3.dex */
public class DimmerFadeOnOffFragment extends AbstractMvpFragment<b, vg.a> implements b, d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f17271r = "DimmerFadeOnOffFragment";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f17272s = DimmerFadeOnOffFragment.class.getSimpleName() + "_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f17273i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f17274k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f17275o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f17276p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private NumberSeekBarPlus f17277q;

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            if (DimmerFadeOnOffFragment.this.f17274k.isChecked()) {
                DimmerFadeOnOffFragment.this.f17276p.setVisibility(0);
            } else {
                DimmerFadeOnOffFragment.this.f17276p.setVisibility(8);
            }
        }
    }

    @Nullable
    private DeviceContext Gd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17272s;
            if (arguments.containsKey(str)) {
                return this.f21517a.c().z(getArguments().getString(str));
            }
        }
        return null;
    }

    private SetFadeTimeSettingsRequest.Mode Ld() {
        if (getArguments() == null || !getArguments().containsKey("KEY_FADE_SETTINGS_MODE")) {
            return null;
        }
        return (SetFadeTimeSettingsRequest.Mode) getArguments().getSerializable("KEY_FADE_SETTINGS_MODE");
    }

    public static DimmerFadeOnOffFragment Od(DeviceContext deviceContext, SetFadeTimeSettingsRequest.Mode mode) {
        Bundle bundle = new Bundle();
        bundle.putString(f17272s, deviceContext.getDeviceId());
        bundle.putSerializable("KEY_FADE_SETTINGS_MODE", mode);
        DimmerFadeOnOffFragment dimmerFadeOnOffFragment = new DimmerFadeOnOffFragment();
        dimmerFadeOnOffFragment.setArguments(bundle);
        return dimmerFadeOnOffFragment;
    }

    private void Sd(View view) {
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(u7.i.instant);
        this.f17273i = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(getString(p.dimmer_settings_fade_on_off_instant));
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(u7.i.by_second);
        this.f17274k = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(getString(p.text_duration));
        arrayList.add(this.f17273i);
        arrayList.add(this.f17274k);
        this.f17276p = view.findViewById(u7.i.layout_seek_bar);
        NumberSeekBarPlus numberSeekBarPlus = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus);
        this.f17277q = numberSeekBarPlus;
        numberSeekBarPlus.setActivated(true);
        this.f17277q.d(true);
        this.f17277q.setMyPadding(0, 14, 0, 0);
        this.f17277q.setMinValue(1);
        this.f17277q.setMaxValue(60);
        this.f17277q.setNumber(2);
        this.f17277q.setDisplayMode(1);
        c cVar = new c((View[]) arrayList.toArray(new View[0]));
        this.f17275o = cVar;
        cVar.e(new a());
    }

    private void Wd(View view) {
        TextView textView = (TextView) view.findViewById(u7.i.text_title);
        TextView textView2 = (TextView) view.findViewById(u7.i.fade_settings_description);
        if (Ld() != null) {
            if (Ld() == SetFadeTimeSettingsRequest.Mode.FADE_ON) {
                textView.setText(p.fade_on);
                textView2.setText(p.manual_action_fade_on_subtitle);
            } else {
                textView.setText(p.fade_off);
                textView2.setText(p.manual_action_fade_off_subtitle);
            }
        }
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), ln.b.f82009a, true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public vg.a i1() {
        return new vg.c(zd0.a.s(getContext()), Gd());
    }

    @Override // vg.b
    public void H9(Integer num, Integer num2) {
        f1(false);
        if (Ld() != null) {
            if (Ld() != SetFadeTimeSettingsRequest.Mode.FADE_ON) {
                num = num2;
            }
            if (num == null || num.intValue() <= 0) {
                this.f17273i.setChecked(true);
                this.f17276p.setVisibility(8);
            } else {
                this.f17274k.setChecked(true);
                this.f17276p.setVisibility(0);
                this.f17277q.setNumber(num.intValue() / 1000);
            }
        }
    }

    @Override // vg.b
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        int number = this.f17273i.isChecked() ? 0 : this.f17277q.getNumber() * 1000;
        if (Ld() != null) {
            getPresenter().C(number, Ld());
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_manual_controls_fade_on_off, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f1(true);
        getPresenter().J();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Sd(view);
        Wd(view);
    }
}
