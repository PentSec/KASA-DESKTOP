package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.ui.CircleTimePickerView;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import gh.b;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartControlView extends ConstraintLayout implements CircleTimePickerView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private gh.a f13564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CardView f13565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CircleTimePickerView f13566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f13567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f13568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f13569g;

    public interface a {
        void Z(boolean z11);

        void s0(int i11);
    }

    public SmartControlView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(CompoundButton compoundButton, boolean z11) {
        if (this.f13569g != null) {
            v(true);
            this.f13569g.Z(z11);
        }
    }

    private String B(Routine routine) {
        if (routine == null) {
            return this.f13563a.getString(p.manual_on_off_des);
        }
        if (routine.getOnTriggerType() == 0) {
            if (routine.getOffTriggerType() == 0) {
                return this.f13563a.getString(p.manual_on_off_des);
            }
            Context context = this.f13563a;
            return context.getString(p.manual_on_auto_off_des, oc.a.E(context, routine.getOffWaitTime()));
        }
        if (routine.getOnTriggerType() == 1) {
            if (routine.getOffTriggerType() == 0) {
                return this.f13563a.getString(p.motion_on_manual_off_des);
            }
            Context context2 = this.f13563a;
            return context2.getString(p.motion_on_auto_off_des, oc.a.E(context2, routine.getOffWaitTime()));
        }
        if (routine.getOffTriggerType() == 0) {
            return this.f13563a.getString(p.motion_dark_on_manual_off_des);
        }
        Context context3 = this.f13563a;
        return context3.getString(p.motion_dark_on_auto_off_des, oc.a.E(context3, routine.getOffWaitTime()));
    }

    private void G(int i11) {
        if (i11 == -1) {
            this.f13567e.setVisibility(8);
            E(null);
            return;
        }
        this.f13567e.setVisibility(0);
        this.f13567e.setText(this.f13563a.getString(p.app_wide_notification_settings_from) + SSLClient.WHITE_SPACE + oc.a.y(this.f13563a, this.f13566d.getSelectedCirqueStartTime()) + SSLClient.WHITE_SPACE + this.f13563a.getString(p.app_wide_notification_settings_to) + SSLClient.WHITE_SPACE + oc.a.z(this.f13563a, this.f13566d.getSelectedCirqueEndTime()));
    }

    private void v(boolean z11) {
        this.f13564b.A(z11);
    }

    private void y(SmartMode smartMode) {
        List<Routine> routineList = smartMode.getRoutineList();
        if (routineList == null || routineList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int iL = oc.a.l(getContext());
        int i11 = -1;
        for (int i12 = 0; i12 < routineList.size(); i12++) {
            Routine routine = routineList.get(i12);
            arrayList.add(new CircleTimePickerView.b(routine.getStartTime(), routine.getEndTime(), routine.getColor()));
            if (routine.getStartTime() < iL && routine.getEndTime() > iL) {
                this.f13566d.P(i12);
                i11 = i12;
            }
        }
        int i13 = i11 != -1 ? i11 : 0;
        this.f13566d.setTimeCirques(arrayList, i13);
        G(i13);
        E(smartMode.getRoutineList().get(i13));
    }

    public void E(Routine routine) {
        this.f13568f.setText(B(routine));
    }

    public void K(SmartMode smartMode) {
        if (smartMode == null) {
            return;
        }
        if (smartMode.isEnable() == 0) {
            this.f13564b.t(false, true);
            this.f13565c.setVisibility(8);
        } else {
            this.f13564b.t(true, true);
            this.f13565c.setVisibility(0);
        }
        y(smartMode);
    }

    public void R5(boolean z11) {
        v(false);
        this.f13564b.t(z11, true);
        if (z11) {
            this.f13565c.setVisibility(0);
        } else {
            this.f13565c.setVisibility(8);
        }
    }

    @Override // com.tplink.hellotp.ui.CircleTimePickerView.a
    public void e0(int i11) {
        a aVar;
        G(i11);
        if (i11 == -1 || (aVar = this.f13569g) == null) {
            return;
        }
        aVar.s0(i11);
    }

    public a getListener() {
        return this.f13569g;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        gh.a aVar = new gh.a(findViewById(i.smart_mode_switch_view));
        this.f13564b = aVar;
        aVar.a(new b.C0502b().o(this.f13563a.getString(p.smart_control)).u(new CompoundButton.OnCheckedChangeListener() { // from class: nc.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f83292a.A(compoundButton, z11);
            }
        }).n());
        this.f13565c = (CardView) findViewById(i.card_time_picker);
        CircleTimePickerView circleTimePickerView = (CircleTimePickerView) findViewById(i.timer_selector);
        this.f13566d = circleTimePickerView;
        circleTimePickerView.setOnTimeChanged(this);
        this.f13566d.setDragAble(false);
        this.f13566d.setEditMode(true);
        this.f13567e = (TextView) findViewById(i.tv_time_range);
        this.f13568f = (TextView) findViewById(i.time_period_des);
    }

    public void setSmartControlListener(a aVar) {
        this.f13569g = aVar;
    }

    public SmartControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartControlView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13563a = context;
    }

    @Override // com.tplink.hellotp.ui.CircleTimePickerView.a
    public void J6(int i11, int i12, int i13) {
    }
}
