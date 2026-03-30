package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchOnOffModeSelectFragment extends AbstractSwitchOnOffFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f13735i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f13736k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f13737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f13738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13739q;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SwitchOnOffModeSelectFragment.this.f13739q) {
                SwitchOnOffModeSelectFragment.this.f13665g.setOnTriggerType(2);
            } else {
                SwitchOnOffModeSelectFragment.this.f13665g.setOffTriggerType(2);
            }
            SwitchOnOffModeSelectFragment.this.ud();
        }
    }

    private void Cd(View view) {
        if (this.f13665g == null) {
            return;
        }
        ((TextView) view.findViewById(i.text_title)).setText(getString(this.f13739q ? p.switch_on : p.switch_off));
        View viewFindViewById = view.findViewById(i.select_mode_manual);
        this.f13735i = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: rc.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f87931a.Dd(view2);
            }
        });
        View viewFindViewById2 = view.findViewById(i.select_mode_auto);
        this.f13736k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new a());
        this.f13737o = (ImageView) view.findViewById(i.iv_radio_btn_manual);
        this.f13738p = (ImageView) view.findViewById(i.iv_radio_btn_auto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(View view) {
        if (this.f13739q) {
            this.f13665g.setOnTriggerType(0);
        } else {
            this.f13665g.setOffTriggerType(0);
        }
        ud();
    }

    public static SwitchOnOffModeSelectFragment Ed(int i11, boolean z11) {
        Bundle bundle = new Bundle();
        SwitchOnOffModeSelectFragment switchOnOffModeSelectFragment = new SwitchOnOffModeSelectFragment();
        bundle.putInt("EXTRA_ROUTINE_POSITION", i11);
        bundle.putBoolean("SwitchOnOffModeChangeFragment.EXTRA_IS_ON", z11);
        switchOnOffModeSelectFragment.setArguments(bundle);
        return switchOnOffModeSelectFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected int getLayoutId() {
        return j.fragment_on_off_mode_select;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Cd(view);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void td() {
        super.td();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("SwitchOnOffModeChangeFragment.EXTRA_IS_ON")) {
            return;
        }
        this.f13739q = arguments.getBoolean("SwitchOnOffModeChangeFragment.EXTRA_IS_ON", false);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void ud() {
        if (this.f13739q) {
            if (this.f13665g.getOnTriggerType() == 0) {
                this.f13737o.setImageResource(h.ic_radio_selected_green);
                this.f13738p.setImageResource(h.ic_radio_not_selected);
                return;
            } else {
                this.f13737o.setImageResource(h.ic_radio_not_selected);
                this.f13738p.setImageResource(h.ic_radio_selected_green);
                return;
            }
        }
        if (this.f13665g.getOffTriggerType() == 0) {
            this.f13737o.setImageResource(h.ic_radio_selected_green);
            this.f13738p.setImageResource(h.ic_radio_not_selected);
        } else {
            this.f13737o.setImageResource(h.ic_radio_not_selected);
            this.f13738p.setImageResource(h.ic_radio_selected_green);
        }
    }
}
