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
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import java.util.ArrayList;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class BrightnessSelectFragment extends AbstractSwitchOnOffFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13666i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f13667k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListItemViewWithCheckBox f13668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f13669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f13670q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private NumberSeekBarPlus f13671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f13672s = new b();

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            if (BrightnessSelectFragment.this.f13667k.isChecked()) {
                BrightnessSelectFragment.this.f13670q.setVisibility(0);
                BrightnessSelectFragment brightnessSelectFragment = BrightnessSelectFragment.this;
                brightnessSelectFragment.Sd(1, brightnessSelectFragment.f13671r.getNumber());
            } else {
                BrightnessSelectFragment.this.f13670q.setVisibility(8);
                BrightnessSelectFragment brightnessSelectFragment2 = BrightnessSelectFragment.this;
                brightnessSelectFragment2.Sd(0, brightnessSelectFragment2.f13671r.getNumber());
            }
        }
    }

    private int Ed() {
        int i11 = this.f13666i;
        if (i11 == 0) {
            return this.f13665g.getOnStatus();
        }
        if (i11 == 1 && this.f13665g.getManualAction().getOnBrightnessResumeType() != null) {
            return this.f13665g.getManualAction().getOnBrightnessResumeType().intValue();
        }
        return 0;
    }

    private int Gd() {
        int i11 = this.f13666i;
        if (i11 == 0) {
            return this.f13665g.getOnBrightness();
        }
        if (i11 == 1 && this.f13665g.getManualAction().getOnBrightnessResumeValue() != null) {
            return this.f13665g.getManualAction().getOnBrightnessResumeValue().intValue();
        }
        return 0;
    }

    private void Ld(View view) {
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(u7.i.brightness);
        this.f13667k = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(getString(p.group_details_tab_brightness));
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(u7.i.last_on_state);
        this.f13668o = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(getString(p.dimmer_setting_last_on_state));
        ((TextView) view.findViewById(u7.i.last_on_state_des)).setText(getString(p.dimmer_setting_last_on_state_description, getString(p.smart_dimmer)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f13667k);
        arrayList.add(this.f13668o);
        this.f13670q = view.findViewById(u7.i.layout_seek_bar);
        NumberSeekBarPlus numberSeekBarPlus = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus);
        this.f13671r = numberSeekBarPlus;
        numberSeekBarPlus.setActivated(true);
        this.f13671r.d(true);
        this.f13671r.setMaxValue(100);
        this.f13671r.setMinValue(1);
        this.f13671r.setDisplayMode(0);
        this.f13671r.setMyPadding(0, 14, 0, 0);
        this.f13671r.setOnSeekBarChangeListener(this.f13672s);
        c cVar = new c((View[]) arrayList.toArray(new View[0]));
        this.f13669p = cVar;
        cVar.e(new a());
    }

    public static BrightnessSelectFragment Od(int i11, int i12) {
        Bundle bundle = new Bundle();
        BrightnessSelectFragment brightnessSelectFragment = new BrightnessSelectFragment();
        bundle.putInt("EXTRA_ROUTINE_POSITION", i11);
        bundle.putInt("BrightnessSelectFragment.EXTRA_BRIGHTNESS_MODE", i12);
        brightnessSelectFragment.setArguments(bundle);
        return brightnessSelectFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd(int i11, int i12) {
        int i13 = this.f13666i;
        if (i13 == 0) {
            this.f13665g.setOnStatus(i11);
            this.f13665g.setOnBrightness(i12);
        } else {
            if (i13 != 1) {
                return;
            }
            this.f13665g.getManualAction().setOnBrightnessResumeType(Integer.valueOf(i11));
            this.f13665g.getManualAction().setOnBrightnessResumeValue(Integer.valueOf(i12));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected int getLayoutId() {
        return j.fragment_manual_controls_brightness;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld(view);
        ud();
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void td() {
        super.td();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("BrightnessSelectFragment.EXTRA_BRIGHTNESS_MODE")) {
            return;
        }
        this.f13666i = arguments.getInt("BrightnessSelectFragment.EXTRA_BRIGHTNESS_MODE", 0);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void ud() {
        int iEd = Ed();
        this.f13671r.setNumber(Gd());
        if (iEd == 0) {
            this.f13668o.setChecked(true);
            this.f13670q.setVisibility(8);
        } else {
            this.f13667k.setChecked(true);
            this.f13670q.setVisibility(0);
        }
    }

    class b implements SeekBar.OnSeekBarChangeListener {
        b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11 && BrightnessSelectFragment.this.f13671r.isActivated()) {
                BrightnessSelectFragment.this.Sd(1, BrightnessSelectFragment.this.f13671r.getNumber());
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            BrightnessSelectFragment.this.Sd(1, BrightnessSelectFragment.this.f13671r.getNumber());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
