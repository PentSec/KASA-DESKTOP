package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.os.Bundle;
import android.view.View;
import android.widget.Checkable;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.NumberSeekBarPlus;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import java.util.ArrayList;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class FadeOnOffFragment extends AbstractSwitchOnOffFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f13675i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f13676k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f13677o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f13678p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private NumberSeekBarPlus f13679q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13680r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f13681s = new a();

    private int Dd() {
        int iIntValue;
        int i11 = this.f13680r;
        if (i11 == 0) {
            return this.f13665g.getOnFadeTime();
        }
        if (i11 != 1) {
            if (i11 == 2) {
                return this.f13665g.getOffFadeTime();
            }
            if (i11 != 3 || this.f13665g.getManualAction().getOnFadeOutTime() == null) {
                return 0;
            }
            iIntValue = this.f13665g.getManualAction().getOnFadeOutTime().intValue();
        } else {
            if (this.f13665g.getManualAction().getOnFadeInTime() == null) {
                return 0;
            }
            iIntValue = this.f13665g.getManualAction().getOnFadeInTime().intValue();
        }
        return iIntValue;
    }

    private void Ed(View view) {
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(i.instant);
        this.f13675i = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(getString(p.dimmer_settings_fade_on_off_instant));
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(i.by_second);
        this.f13676k = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(getString(p.device_setting_fade_on_off_by_second));
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f13675i);
        arrayList.add(this.f13676k);
        this.f13678p = view.findViewById(i.layout_seek_bar);
        NumberSeekBarPlus numberSeekBarPlus = (NumberSeekBarPlus) view.findViewById(i.number_seek_bar_plus);
        this.f13679q = numberSeekBarPlus;
        numberSeekBarPlus.setActivated(true);
        this.f13679q.d(true);
        this.f13679q.setMyPadding(0, 14, 0, 0);
        this.f13679q.setMinValue(1);
        this.f13679q.setMaxValue(60);
        this.f13679q.setNumber(2);
        this.f13679q.setDisplayMode(1);
        this.f13679q.setOnSeekBarChangeListener(this.f13681s);
        c cVar = new c((View[]) arrayList.toArray(new View[0]));
        this.f13677o = cVar;
        cVar.e(new com.tplink.hellotp.ui.i() { // from class: rc.a
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                this.f87914a.Gd(checkable, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gd(Checkable checkable, boolean z11) {
        if (this.f13676k.isChecked()) {
            this.f13678p.setVisibility(0);
            Sd(this.f13679q.getNumber());
        } else {
            this.f13678p.setVisibility(8);
            Sd(0);
        }
    }

    public static FadeOnOffFragment Ld(int i11, int i12) {
        Bundle bundle = new Bundle();
        FadeOnOffFragment fadeOnOffFragment = new FadeOnOffFragment();
        bundle.putInt("EXTRA_ROUTINE_POSITION", i11);
        bundle.putInt("FadeOnOffFragment.EXTRA_FADE_ON_OFF_MODE", i12);
        fadeOnOffFragment.setArguments(bundle);
        return fadeOnOffFragment;
    }

    private void Od(View view) {
        TextView textView = (TextView) view.findViewById(i.text_title);
        TextView textView2 = (TextView) view.findViewById(i.fade_settings_description);
        int i11 = this.f13680r;
        if (i11 == 0 || i11 == 1) {
            textView.setText(p.fade_on);
            textView2.setText(p.device_setting_fade_on_description);
        } else {
            textView.setText(p.fade_off);
            textView2.setText(p.device_setting_fade_off_description);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd(int i11) {
        int i12 = this.f13680r;
        if (i12 == 0) {
            this.f13665g.setOnFadeTime(i11);
            return;
        }
        if (i12 == 1) {
            this.f13665g.getManualAction().setOnFadeInTime(Integer.valueOf(i11));
        } else if (i12 == 2) {
            this.f13665g.setOffFadeTime(i11);
        } else {
            if (i12 != 3) {
                return;
            }
            this.f13665g.getManualAction().setOnFadeOutTime(Integer.valueOf(i11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected int getLayoutId() {
        return j.fragment_manual_controls_fade_on_off;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ed(view);
        Od(view);
        ud();
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void td() {
        super.td();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("FadeOnOffFragment.EXTRA_FADE_ON_OFF_MODE")) {
            return;
        }
        this.f13680r = arguments.getInt("FadeOnOffFragment.EXTRA_FADE_ON_OFF_MODE", 0);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void ud() {
        int iDd = Dd();
        if (iDd <= 0) {
            this.f13678p.setVisibility(8);
            this.f13675i.setChecked(true);
        } else {
            this.f13676k.setChecked(true);
            this.f13678p.setVisibility(0);
            this.f13679q.setNumber(iDd);
        }
    }

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11 && FadeOnOffFragment.this.f13679q.isActivated()) {
                FadeOnOffFragment.this.Sd(FadeOnOffFragment.this.f13679q.getNumber());
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            FadeOnOffFragment.this.Sd(FadeOnOffFragment.this.f13679q.getNumber());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
