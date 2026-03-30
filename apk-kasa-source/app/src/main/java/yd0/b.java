package yd0;

import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.tplink.common.l;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.LightState;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.net.ControlResult;
import com.tplink.smarthome.ScheduleActivity;
import com.tplink.smarthome.model.ScheduleRule;
import com.tplink.smarthome.model.SmartDevice;
import com.tplink.smarthome.model.TimeControlRule;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.Action;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import u7.p;

/* JADX INFO: compiled from: ScheduleListAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends BaseAdapter {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f93275q = b.class.toString();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduleActivity f93276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.c f93277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f93278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<ScheduleRule> f93279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartDevice f93280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f93281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TimeControlRule f93282g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private le.b f93283i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f93284k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Map<Integer, Boolean> f93285o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ActionDialogFragment f93286p = null;

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93287a;

        static {
            int[] iArr = new int[Action.values().length];
            f93287a = iArr;
            try {
                iArr[Action.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93287a[Action.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93287a[Action.PATROL_OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93287a[Action.PATROL_ON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: yd0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class C0814b implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f93288a;

        C0814b(int i11) {
            this.f93288a = i11;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (compoundButton.isPressed()) {
                b.this.f93285o.put(Integer.valueOf(this.f93288a), Boolean.valueOf(z11));
            }
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f93290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CheckBox f93291b;

        c(int i11, CheckBox checkBox) {
            this.f93290a = i11;
            this.f93291b = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!b.this.f93284k) {
                b.this.f93276a.Gh(this.f93290a);
            } else if (b.this.f93284k) {
                this.f93291b.setChecked(!r2.isChecked());
            }
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class d implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f93293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f93294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ScheduleRule f93295c;

        d(k kVar, int i11, ScheduleRule scheduleRule) {
            this.f93293a = kVar;
            this.f93294b = i11;
            this.f93295c = scheduleRule;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            k kVar = this.f93293a;
            if (kVar.f93319h) {
                kVar.f93319h = false;
                b.this.m(kVar, this.f93294b, z11, this.f93295c.getStartAction());
            }
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f93297a;

        e(k kVar) {
            this.f93297a = kVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 3) {
                this.f93297a.f93318g.setChecked(!r2.f93320i);
            }
            this.f93297a.f93319h = true;
            return false;
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class f implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f93299a;

        f(int i11) {
            this.f93299a = i11;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            b bVar = b.this;
            bVar.t(bVar.getItem(this.f93299a));
            return true;
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRule f93301a;

        g(ScheduleRule scheduleRule) {
            this.f93301a = scheduleRule;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.p(this.f93301a);
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class h extends AsyncTask<Integer, Void, ControlResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRule f93303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f93304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f93305c;

        h(ScheduleRule scheduleRule, boolean z11, k kVar) {
            this.f93303a = scheduleRule;
            this.f93304b = z11;
            this.f93305c = kVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ControlResult doInBackground(Integer... numArr) {
            return b.this.q(this.f93303a, this.f93304b);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(ControlResult controlResult) {
            b.this.f93276a.fh("ScheduleListAdapter.SetLocationActivity");
            if (controlResult == null) {
                this.f93303a.enable(!this.f93304b);
                b.this.o(this.f93305c, !this.f93304b, this.f93303a);
                l.b(b.this.f93276a, "failed");
            } else {
                if (controlResult.f()) {
                    com.tplink.common.j.d(b.f93275q, "success!");
                    return;
                }
                this.f93303a.enable(!this.f93304b);
                b.this.o(this.f93305c, !this.f93304b, this.f93303a);
                if (controlResult.c() == b.this.w()) {
                    l.b(b.this.f93276a, b.this.f93276a.getString(p.error_event_conflict_with_another_one_6_2_sdp52));
                    return;
                }
                l.b(b.this.f93276a, "fail to change rule state: " + controlResult.d());
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            b.this.f93276a.nh(b.this.f93276a.getString(p.toast_waiting), "ScheduleListAdapter.SetLocationActivity");
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class i extends AsyncTask<Void, Void, ControlResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRule f93307a;

        i(ScheduleRule scheduleRule) {
            this.f93307a = scheduleRule;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ControlResult doInBackground(Void... voidArr) {
            return b.this.f93283i.e(this.f93307a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(ControlResult controlResult) {
            super.onPostExecute(controlResult);
            b.this.f93276a.fh("ScheduleListAdapter.SetLocationActivity");
            if (controlResult == null || !controlResult.f()) {
                l.b(b.this.f93276a, "delete rule failed.");
            } else {
                b.this.f93279d.remove(this.f93307a);
                b.this.notifyDataSetChanged();
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            ActionDialogFragment actionDialogFragment = b.this.f93286p;
            if (actionDialogFragment != null) {
                actionDialogFragment.dismissAllowingStateLoss();
            }
            b.this.f93276a.nh(b.this.f93276a.getString(p.toast_waiting), "ScheduleListAdapter.SetLocationActivity");
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    class j extends AsyncTask<Integer, Void, ControlResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRule f93309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f93310b;

        j(ScheduleRule scheduleRule, int i11) {
            this.f93309a = scheduleRule;
            this.f93310b = i11;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ControlResult doInBackground(Integer... numArr) {
            return b.this.q(this.f93309a, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(ControlResult controlResult) {
            b.this.f93276a.fh("ScheduleListAdapter.SetLocationActivity");
            if (controlResult.f()) {
                b.this.f93279d.set(this.f93310b, this.f93309a);
            }
            b.this.notifyDataSetChanged();
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            b.this.f93276a.nh(b.this.f93276a.getString(p.toast_waiting), "ScheduleListAdapter.SetLocationActivity");
        }
    }

    /* JADX INFO: compiled from: ScheduleListAdapter.java */
    static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f93312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f93313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f93314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f93315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f93316e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f93317f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        SwitchCompat f93318g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f93319h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f93320i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        CheckBox f93321j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f93322k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        ImageView f93323l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        TextView f93324m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        BulbPreferredStateView f93325n;

        k() {
        }
    }

    public b(ScheduleActivity scheduleActivity, zd0.c cVar, SmartDevice smartDevice) {
        this.f93279d = new ArrayList();
        this.f93276a = scheduleActivity;
        this.f93277b = cVar;
        this.f93278c = LayoutInflater.from(scheduleActivity);
        this.f93280e = smartDevice;
        TimeControlRule timeControlRuleG = cVar.g();
        this.f93282g = timeControlRuleG;
        if (timeControlRuleG != null) {
            this.f93279d = timeControlRuleG.getTimeRules();
        }
        this.f93284k = false;
        this.f93285o = new HashMap();
        String deviceId = smartDevice.getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            return;
        }
        this.f93283i = new le.b(smartDevice, x7.i.u().c().z(deviceId), cVar.e());
        this.f93281f = x7.i.u().c().z(deviceId);
    }

    private ScheduleRule B(ScheduleRule scheduleRule) {
        if (scheduleRule.getRepeatType() == 0) {
            TimeZoneInfo timeZoneInfo = new TimeZoneInfo(x7.i.e());
            int year = timeZoneInfo.getYear();
            int month = timeZoneInfo.getMonth();
            int day = timeZoneInfo.getDay();
            int dayOfWeek = timeZoneInfo.getDayOfWeek();
            Calendar calendar = Calendar.getInstance();
            if (scheduleRule.getStartMins() < (calendar.get(11) * 60) + calendar.get(12)) {
                Calendar calendarE = com.tplink.common.c.e(1);
                year = com.tplink.common.c.f(calendarE);
                month = com.tplink.common.c.d(calendarE);
                day = com.tplink.common.c.a(calendarE);
                dayOfWeek = com.tplink.common.c.c(calendarE);
            }
            scheduleRule.setOneshortTime(year, month, day, dayOfWeek);
        }
        return scheduleRule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(k kVar, int i11, boolean z11, int i12) {
        ScheduleRule item = getItem(i11);
        o(kVar, z11, item);
        if (this.f93281f.isLocal().booleanValue() || this.f93281f.isRemote().booleanValue() || !this.f93277b.h()) {
            new h(item, z11, kVar).execute(new Integer[0]);
        } else {
            o(kVar, !z11, item);
            l.a(this.f93276a, p.network_error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(k kVar, boolean z11, ScheduleRule scheduleRule) {
        kVar.f93318g.setChecked(z11);
        kVar.f93320i = z11;
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f93281f);
        if (z11) {
            if (DeviceType.SMART_DIMMER.equals(deviceTypeFrom)) {
                if (scheduleRule.getStartAction() == 3) {
                    kVar.f93313b.setImageResource(u7.h.schedule_on);
                    kVar.f93314c.setText(p.device_on_uppercase);
                    kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                    x(kVar, scheduleRule);
                    return;
                }
                if (scheduleRule.getStartAction() != 1) {
                    kVar.f93313b.setImageResource(u7.h.schedule_off);
                    kVar.f93314c.setText(p.device_off_uppercase);
                    kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                    return;
                }
                kVar.f93313b.setImageResource(u7.h.schedule_on);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                kVar.f93322k.setVisibility(0);
                kVar.f93324m.setVisibility(4);
                kVar.f93325n.setVisibility(4);
                kVar.f93323l.setVisibility(0);
                kVar.f93323l.setImageResource(u7.h.last_state_status);
                return;
            }
            if (u()) {
                kVar.f93313b.setImageResource(v(scheduleRule.getStartAction(), false));
                y(scheduleRule.getStartAction(), kVar.f93314c, false);
                return;
            }
            if (scheduleRule.getStartAction() == 1) {
                kVar.f93313b.setImageResource(u7.h.schedule_on);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                return;
            } else if (scheduleRule.getStartAction() != 2) {
                kVar.f93313b.setImageResource(u7.h.schedule_off);
                kVar.f93314c.setText(p.device_off_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                return;
            } else if (scheduleRule.getSLightState().getOnOff() != 1) {
                kVar.f93313b.setImageResource(u7.h.schedule_off);
                kVar.f93314c.setText(p.device_off_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                return;
            } else {
                kVar.f93313b.setImageResource(u7.h.schedule_on);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                x(kVar, scheduleRule);
                return;
            }
        }
        if (DeviceType.SMART_DIMMER.equals(deviceTypeFrom)) {
            if (scheduleRule.getStartAction() == 3) {
                kVar.f93313b.setImageResource(u7.h.schedule_on_disabled);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
                x(kVar, scheduleRule);
                return;
            }
            if (scheduleRule.getStartAction() != 1) {
                kVar.f93313b.setImageResource(u7.h.schedule_off_disabled);
                kVar.f93314c.setText(p.device_off_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
                kVar.f93322k.setVisibility(8);
                return;
            }
            kVar.f93313b.setImageResource(u7.h.schedule_on_disabled);
            kVar.f93314c.setText(p.device_on_uppercase);
            kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
            kVar.f93322k.setVisibility(0);
            kVar.f93324m.setVisibility(4);
            kVar.f93325n.setVisibility(4);
            kVar.f93323l.setVisibility(0);
            kVar.f93323l.setImageResource(u7.h.last_state_status);
            return;
        }
        if (u()) {
            kVar.f93313b.setImageResource(v(scheduleRule.getStartAction(), true));
            y(scheduleRule.getStartAction(), kVar.f93314c, true);
            return;
        }
        if (scheduleRule.getStartAction() == 1) {
            kVar.f93313b.setImageResource(u7.h.schedule_on_disabled);
            kVar.f93314c.setText(p.device_on_uppercase);
            kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
            return;
        }
        if (scheduleRule.getStartAction() != 2) {
            kVar.f93313b.setImageResource(u7.h.schedule_off_disabled);
            kVar.f93314c.setText(p.device_off_uppercase);
            kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
        } else {
            if (scheduleRule.getSLightState().getOnOff() == 1) {
                kVar.f93313b.setImageResource(u7.h.schedule_on_disabled);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
                x(kVar, scheduleRule);
                return;
            }
            if (this.f93280e.isSmartBulb()) {
                kVar.f93322k.setVisibility(8);
            }
            kVar.f93313b.setImageResource(u7.h.schedule_off_disabled);
            kVar.f93314c.setText(p.device_off_uppercase);
            kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(ScheduleRule scheduleRule) {
        new i(scheduleRule).execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ControlResult q(ScheduleRule scheduleRule, boolean z11) {
        if (scheduleRule == null) {
            return null;
        }
        B(scheduleRule);
        scheduleRule.enable(z11);
        return this.f93283i.n(scheduleRule);
    }

    private int r(int i11, int i12, int i13, int i14) {
        return ae.a.g(this.f93280e.getDeviceContext(), ae.b.a(i11, i12, i13, i14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(ScheduleRule scheduleRule) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(scheduleRule.getTimeStr(this.f93276a));
        if (scheduleRule.isStartBulbOn()) {
            str = SSLClient.WHITE_SPACE + this.f93276a.getString(p.device_on_uppercase);
        } else {
            str = SSLClient.WHITE_SPACE + this.f93276a.getString(p.device_off_uppercase);
        }
        sb2.append(str);
        z(sb2.toString(), this.f93276a.getString(p.event_delete_schedule), p.button_ok_uppercase, new g(scheduleRule));
    }

    private boolean u() {
        DeviceContext deviceContext = this.f93281f;
        if (deviceContext == null) {
            return false;
        }
        return DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(deviceContext.getDeviceType());
    }

    private int v(int i11, boolean z11) {
        Action actionFromValue = Action.fromValue(i11);
        if (actionFromValue == null) {
            return z11 ? u7.h.ic_schedule_camera_power_on_disabled : u7.h.ic_schedule_camera_power_on_enabled;
        }
        int i12 = a.f93287a[actionFromValue.ordinal()];
        return i12 != 1 ? i12 != 2 ? i12 != 3 ? i12 != 4 ? z11 ? u7.h.ic_schedule_camera_power_on_disabled : u7.h.ic_schedule_camera_power_on_enabled : z11 ? u7.h.ic_patrol_on_disabled : u7.h.ic_patrol_on_enabled : z11 ? u7.h.ic_patrol_off_disabled : u7.h.ic_patrol_off_enabled : z11 ? u7.h.ic_schedule_camera_power_off_disabled : u7.h.ic_schedule_camera_power_off_enabled : z11 ? u7.h.ic_schedule_camera_power_on_disabled : u7.h.ic_schedule_camera_power_on_enabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int w() {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f93281f);
        if (DeviceType.SMART_DIMMER.equals(deviceTypeFrom) || DeviceType.SMART_PLUG.equals(deviceTypeFrom) || DeviceType.SMART_PLUG_MINI.equals(deviceTypeFrom) || DeviceType.SMART_SWITCH.equals(deviceTypeFrom)) {
            return -12;
        }
        if (DeviceType.IP_CAMERA.equals(deviceTypeFrom)) {
            return -41115;
        }
        if (DeviceType.SMART_BULB.equals(deviceTypeFrom) || DeviceType.IOT_ROUTER_SMART_BULB.equals(deviceTypeFrom)) {
            return -12000;
        }
        return DeviceType.EXTENDER_SMART_PLUG.equals(deviceTypeFrom) ? 20101 : -12;
    }

    private void x(k kVar, ScheduleRule scheduleRule) {
        kVar.f93322k.setVisibility(0);
        LightState.LightStateMode modeInEnum = scheduleRule.getSLightState().getModeInEnum();
        if (modeInEnum == LightState.LightStateMode.CIRCADIAN) {
            kVar.f93324m.setVisibility(4);
            kVar.f93325n.setVisibility(4);
            kVar.f93323l.setVisibility(0);
            kVar.f93323l.setImageResource(u7.h.circadian_current_status);
            return;
        }
        if (modeInEnum == LightState.LightStateMode.LAST_STATUS) {
            kVar.f93324m.setVisibility(4);
            kVar.f93325n.setVisibility(4);
            kVar.f93323l.setVisibility(0);
            kVar.f93323l.setImageResource(u7.h.last_state_status);
            return;
        }
        if (modeInEnum == LightState.LightStateMode.PRESET) {
            kVar.f93323l.setVisibility(4);
            kVar.f93324m.setVisibility(0);
            kVar.f93325n.setVisibility(0);
            kVar.f93324m.setText(scheduleRule.getSLightState().getBrightness() + "%");
            kVar.f93325n.setColor(r(scheduleRule.getSLightState().getHue(), scheduleRule.getSLightState().getSaturation(), scheduleRule.getSLightState().getBrightness(), scheduleRule.getSLightState().getColorTemp()));
        }
    }

    private void y(int i11, TextView textView, boolean z11) {
        Action actionFromValue = Action.fromValue(i11);
        if (actionFromValue == null) {
            actionFromValue = Action.OFF;
        }
        int i12 = a.f93287a[actionFromValue.ordinal()];
        if (i12 == 1 || i12 == 2) {
            textView.setVisibility(8);
            return;
        }
        if (i12 == 3) {
            textView.setText(p.device_off_uppercase);
            textView.setTextColor(z11 ? this.f93276a.getResources().getColor(u7.f.warm_grey) : this.f93276a.getResources().getColor(u7.f.apple_green_90));
            textView.setVisibility(0);
        } else {
            if (i12 != 4) {
                return;
            }
            textView.setText(p.device_on_uppercase);
            textView.setTextColor(z11 ? this.f93276a.getResources().getColor(u7.f.warm_grey) : this.f93276a.getResources().getColor(u7.f.apple_green_90));
            textView.setVisibility(0);
        }
    }

    private void z(String str, String str2, int i11, View.OnClickListener onClickListener) {
        r.a(f93275q, "showActionDialog() - title: " + str);
        this.f93286p = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        this.f93286p.setArguments(bundle);
        this.f93286p.setCancelable(false);
        this.f93286p.Pc(i11);
        this.f93286p.Lc(onClickListener);
        this.f93286p.show(this.f93276a.getSupportFragmentManager(), "ScheduleListAdapter.TAG_ACTION_DIALOG_FRAGMENT");
    }

    public void A(ScheduleActivity scheduleActivity) {
        this.f93276a = scheduleActivity;
    }

    public void C(TimeControlRule timeControlRule) {
        this.f93282g = timeControlRule;
        if (timeControlRule != null) {
            this.f93279d = timeControlRule.getTimeRules();
        } else {
            this.f93279d = null;
        }
        this.f93284k = false;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ScheduleRule> list = this.f93279d;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.f93279d.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View viewInflate;
        k kVar;
        if (view == null) {
            kVar = new k();
            viewInflate = this.f93278c.inflate(u7.j.listitem_schedule, (ViewGroup) null);
            kVar.f93312a = viewInflate.findViewById(u7.i.schedule_panel);
            kVar.f93313b = (ImageView) viewInflate.findViewById(u7.i.state_image);
            kVar.f93314c = (TextView) viewInflate.findViewById(u7.i.state_text);
            kVar.f93315d = (TextView) viewInflate.findViewById(u7.i.schedule_desc);
            kVar.f93316e = (TextView) viewInflate.findViewById(u7.i.schedule_desc2);
            kVar.f93317f = (TextView) viewInflate.findViewById(u7.i.schedule_repeat);
            kVar.f93318g = (SwitchCompat) viewInflate.findViewById(u7.i.schedule_slip);
            kVar.f93321j = (CheckBox) viewInflate.findViewById(u7.i.schedule_sel_checkbox);
            kVar.f93322k = viewInflate.findViewById(u7.i.mode_layout);
            kVar.f93323l = (ImageView) viewInflate.findViewById(u7.i.mode_image);
            kVar.f93324m = (TextView) viewInflate.findViewById(u7.i.color_text);
            BulbPreferredStateView bulbPreferredStateView = (BulbPreferredStateView) viewInflate.findViewById(u7.i.color_state);
            kVar.f93325n = bulbPreferredStateView;
            bulbPreferredStateView.setIsDrawNumber(false);
            viewInflate.setTag(kVar);
        } else {
            viewInflate = view;
            kVar = (k) view.getTag();
        }
        if (this.f93284k) {
            kVar.f93318g.setVisibility(8);
            kVar.f93321j.setVisibility(0);
            kVar.f93321j.setChecked(this.f93285o.get(Integer.valueOf(i11)).booleanValue());
            kVar.f93321j.setOnCheckedChangeListener(new C0814b(i11));
        } else {
            kVar.f93318g.setVisibility(0);
            kVar.f93321j.setVisibility(8);
        }
        ScheduleRule item = getItem(i11);
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f93281f);
        if (item.enable()) {
            if (DeviceType.SMART_DIMMER.equals(deviceTypeFrom)) {
                if (item.getStartAction() == 3) {
                    kVar.f93313b.setImageResource(u7.h.schedule_on);
                    kVar.f93314c.setText(p.device_on_uppercase);
                    kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                    x(kVar, item);
                } else if (item.getStartAction() == 1) {
                    kVar.f93313b.setImageResource(u7.h.schedule_on);
                    kVar.f93314c.setText(p.device_on_uppercase);
                    kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                    kVar.f93322k.setVisibility(0);
                    kVar.f93324m.setVisibility(4);
                    kVar.f93325n.setVisibility(4);
                    kVar.f93323l.setVisibility(0);
                    kVar.f93323l.setImageResource(u7.h.last_state_status);
                } else {
                    kVar.f93313b.setImageResource(u7.h.schedule_off);
                    kVar.f93314c.setText(p.device_off_uppercase);
                    kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                    kVar.f93322k.setVisibility(8);
                }
            } else if (u()) {
                kVar.f93313b.setImageResource(v(item.getStartAction(), false));
                y(item.getStartAction(), kVar.f93314c, false);
            } else if (item.getStartAction() == 1) {
                kVar.f93313b.setImageResource(u7.h.schedule_on);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
            } else if (item.getStartAction() != 2) {
                kVar.f93313b.setImageResource(u7.h.schedule_off);
                kVar.f93314c.setText(p.device_off_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
            } else if (item.getSLightState().getOnOff() == 1) {
                kVar.f93313b.setImageResource(u7.h.schedule_on);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                x(kVar, item);
            } else {
                kVar.f93313b.setImageResource(u7.h.schedule_off);
                kVar.f93314c.setText(p.device_off_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.apple_green_90));
                if (this.f93280e.isSmartBulb()) {
                    kVar.f93322k.setVisibility(8);
                }
            }
        } else if (DeviceType.SMART_DIMMER.equals(deviceTypeFrom)) {
            if (item.getStartAction() == 3) {
                kVar.f93313b.setImageResource(u7.h.schedule_on_disabled);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
                x(kVar, item);
            } else if (item.getStartAction() == 1) {
                kVar.f93313b.setImageResource(u7.h.schedule_on_disabled);
                kVar.f93314c.setText(p.device_on_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
                kVar.f93322k.setVisibility(0);
                kVar.f93324m.setVisibility(4);
                kVar.f93325n.setVisibility(4);
                kVar.f93323l.setVisibility(0);
                kVar.f93323l.setImageResource(u7.h.last_state_status);
            } else {
                kVar.f93313b.setImageResource(u7.h.schedule_off_disabled);
                kVar.f93314c.setText(p.device_off_uppercase);
                kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
                kVar.f93322k.setVisibility(8);
            }
        } else if (u()) {
            kVar.f93313b.setImageResource(v(item.getStartAction(), true));
            y(item.getStartAction(), kVar.f93314c, true);
        } else if (item.getStartAction() == 1) {
            kVar.f93313b.setImageResource(u7.h.schedule_on_disabled);
            kVar.f93314c.setText(p.device_on_uppercase);
            kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
        } else if (item.getStartAction() != 2) {
            kVar.f93313b.setImageResource(u7.h.schedule_off_disabled);
            kVar.f93314c.setText(p.device_off_uppercase);
            kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
        } else if (item.getSLightState().getOnOff() == 1) {
            kVar.f93313b.setImageResource(u7.h.schedule_on_disabled);
            kVar.f93314c.setText(p.device_on_uppercase);
            kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
            x(kVar, item);
        } else {
            if (this.f93280e.isSmartBulb()) {
                kVar.f93322k.setVisibility(8);
            }
            kVar.f93313b.setImageResource(u7.h.schedule_off_disabled);
            kVar.f93314c.setText(p.device_off_uppercase);
            kVar.f93314c.setTextColor(this.f93276a.getResources().getColor(u7.f.warm_grey));
        }
        kVar.f93315d.setText(item.getRuleDesc(this.f93276a));
        kVar.f93316e.setText(item.getRuleDesc2(this.f93276a));
        kVar.f93317f = item.getRepeatString(this.f93276a, kVar.f93317f);
        kVar.f93318g.setChecked(item.enable());
        kVar.f93320i = item.enable();
        kVar.f93312a.setOnClickListener(new c(i11, kVar.f93321j));
        kVar.f93318g.setOnCheckedChangeListener(new d(kVar, i11, item));
        kVar.f93318g.setOnTouchListener(new e(kVar));
        kVar.f93312a.setOnLongClickListener(new f(i11));
        return viewInflate;
    }

    public void n(String str) {
        r.a(f93275q, "checkRuleEnabled: " + str);
        if (TextUtils.isEmpty(str) || this.f93279d == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f93279d.size(); i11++) {
            ScheduleRule scheduleRule = this.f93279d.get(i11);
            if (str.equals(scheduleRule.getId()) && !scheduleRule.enable()) {
                new j(scheduleRule, i11).execute(new Integer[0]);
            }
        }
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ScheduleRule getItem(int i11) {
        List<ScheduleRule> list = this.f93279d;
        if (list != null) {
            return list.get(i11);
        }
        return null;
    }
}
