package com.tplink.smarthome;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.smarthome.ScheduleTimePickerFragment;
import com.tplink.smarthome.model.AntiTheftRule;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.CreateAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetAwayModeScheduleRequest;
import com.tplinkra.iot.devices.common.GetAwayModeScheduleResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.UpdateAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateAwayModeScheduledEventResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import org.joda.time.LocalDate;
import u7.p;

/* JADX INFO: loaded from: classes6.dex */
public class AntiTheftActivity extends TPActivity implements ScheduleTimePickerFragment.g {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final String f71650x2 = "com.tplink.smarthome.AntiTheftActivity";
    private ImageView A;
    private ImageView B;
    private boolean H;
    private View I;
    private View L;
    private LinearLayout M;
    private TpTime M1;
    private LinearLayout P;
    private TextView Q;
    private int V1;
    private TextView W;
    private TextView X;
    private TextView Y;
    private TextView Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f71651b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private Button f71652b2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    InfoDialogFragment f71655i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f71656i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private TextView f71657i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AntiTheftRule f71658k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AntiTheftRule f71659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private x7.k f71660p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f71661p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f71662p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f71663p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f71664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceContext f71665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ViewPager f71666s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private l f71667v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f71668v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f71670w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f71671x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private TpTime f71672x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ViewPager f71673y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f71674y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private l f71675z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f71653f = "START_TIME_PICKER_TAG";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f71654g = "END_TIME_PICKER_TAG";

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f71669v2 = false;

    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractSmartDevice f71676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ IOTContext f71677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f71678f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, AbstractSmartDevice abstractSmartDevice, IOTContext iOTContext, DeviceContext deviceContext) {
            super(bVar);
            this.f71676d = abstractSmartDevice;
            this.f71677e = iOTContext;
            this.f71678f = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (((TPActivity) AntiTheftActivity.this).f10593e) {
                AntiTheftActivity.this.fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
                if (td0.c.c(iOTResponse, GetAwayModeScheduleResponse.class)) {
                    List<Schedule> awayModeSchedules = ((GetAwayModeScheduleResponse) iOTResponse.getData()).getAwayModeSchedules();
                    if (awayModeSchedules == null) {
                        awayModeSchedules = Collections.emptyList();
                    }
                    if (awayModeSchedules.size() > 1) {
                        ArrayList arrayList = new ArrayList();
                        Schedule schedule = null;
                        for (Schedule schedule2 : awayModeSchedules) {
                            if (org.apache.commons.lang.b.d(schedule2.getEnabled()) && schedule == null) {
                                schedule = schedule2;
                            }
                            arrayList.add(schedule2.getId());
                        }
                        if (schedule == null) {
                            schedule = awayModeSchedules.get(0);
                        }
                        arrayList.remove(schedule.getId());
                        AntiTheftActivity.this.Nh(this.f71676d, this.f71677e, arrayList);
                        AntiTheftActivity.this.ci(AntiTheftRule.fromAwayModeSchedule(schedule));
                    } else if (awayModeSchedules.size() == 1) {
                        AntiTheftActivity.this.ci(AntiTheftRule.fromAwayModeSchedule(awayModeSchedules.get(0)));
                    }
                }
                AntiTheftActivity.this.ji(true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(AntiTheftActivity.f71650x2, Log.getStackTraceString(iOTResponse.getException()));
            if (((TPActivity) AntiTheftActivity.this).f10593e) {
                AntiTheftActivity.this.fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
                AntiTheftActivity.this.ji(true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(AntiTheftActivity.f71650x2, "onFailed to get anti-theft rules for device - " + this.f71678f.getDeviceAlias());
            if (((TPActivity) AntiTheftActivity.this).f10593e) {
                AntiTheftActivity.this.fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
                AntiTheftActivity.this.ji(true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            AntiTheftActivity.this.fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
    }

    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f71680d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, String str) {
            super(bVar);
            this.f71680d = str;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(AntiTheftActivity.f71650x2, "onComplete delete anti-theft rule - " + this.f71680d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(AntiTheftActivity.f71650x2, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(AntiTheftActivity.f71650x2, "onFailed delete anti-theft rule - " + this.f71680d);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AntiTheftActivity.this.f71666s.setCurrentItem(AntiTheftActivity.this.f71666s.getCurrentItem() + 1, true);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AntiTheftActivity.this.f71666s.setCurrentItem(AntiTheftActivity.this.f71666s.getCurrentItem() - 1, true);
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AntiTheftActivity.this.f71673y.setCurrentItem(AntiTheftActivity.this.f71673y.getCurrentItem() + 1, true);
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AntiTheftActivity.this.f71673y.setCurrentItem(AntiTheftActivity.this.f71673y.getCurrentItem() - 1, true);
        }
    }

    class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AntiTheftActivity.this.bi();
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AntiTheftActivity antiTheftActivity = AntiTheftActivity.this;
            antiTheftActivity.f71659o = antiTheftActivity.f71658k;
            AntiTheftActivity.this.f71659o.enable(false);
            AntiTheftActivity.this.Jh();
            AntiTheftActivity.this.f71655i.dismiss();
        }
    }

    class k extends com.tplink.hellotp.util.c {
        k(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            AntiTheftActivity.this.Th(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            AntiTheftActivity.this.Th(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            AntiTheftActivity.this.Th(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            AntiTheftActivity.this.fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
    }

    private class l extends FragmentStatePagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TpTime f71691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f71692b;

        public l(FragmentManager fragmentManager, TpTime tpTime, String str) {
            super(fragmentManager);
            this.f71691a = tpTime;
            this.f71692b = str;
        }

        public void a(TpTime tpTime) {
            ScheduleTimePickerFragment scheduleTimePickerFragment;
            this.f71691a = tpTime;
            if (tpTime == null || getItem(1) == null || (scheduleTimePickerFragment = (ScheduleTimePickerFragment) getItem(1)) == null) {
                return;
            }
            scheduleTimePickerFragment.le(this.f71691a);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
            try {
                super.destroyItem(viewGroup, i11, obj);
            } catch (IllegalStateException e11) {
                r.b(AntiTheftActivity.f71650x2, Log.getStackTraceString(e11));
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 3;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i11) {
            if (i11 == 0) {
                return new ScheduleSunriseFragment();
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    return null;
                }
                return new ScheduleSunsetFragment();
            }
            ScheduleTimePickerFragment scheduleTimePickerFragment = new ScheduleTimePickerFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("ScheduleTimePickerFragment.ARGS_TIME", this.f71691a.getMins());
            bundle.putInt("ScheduleTimePickerFragment.ARGS_PERIOD", this.f71691a.f71900c);
            bundle.putString("ScheduleTimePickerFragment.ARGS_TAG", this.f71692b);
            scheduleTimePickerFragment.setArguments(bundle);
            return scheduleTimePickerFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh() {
        Request request;
        if (this.f71659o != null) {
            nh(getString(p.toast_waiting), "AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            try {
                DeviceContext deviceContext = this.f71665r;
                SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
                if (this.f71663p2) {
                    CreateAwayModeScheduledEventRequest createAwayModeScheduledEventRequest = new CreateAwayModeScheduledEventRequest();
                    createAwayModeScheduledEventRequest.setAwayModeSchedule(AntiTheftRule.toSchedule(this.f71659o));
                    request = createAwayModeScheduledEventRequest;
                } else {
                    UpdateAwayModeScheduledEventRequest updateAwayModeScheduledEventRequest = new UpdateAwayModeScheduledEventRequest();
                    updateAwayModeScheduledEventRequest.setAwayModeSchedule(AntiTheftRule.toSchedule(this.f71659o));
                    request = updateAwayModeScheduledEventRequest;
                }
                IOTContext iOTContextI = td0.c.i(zd0.a.s(getApplicationContext()), deviceContext);
                smartDeviceResolve.invoke(new IOTRequest(iOTContextI, request), new k(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f()));
            } catch (UnknownDeviceException e11) {
                r.b(f71650x2, Log.getStackTraceString(e11));
                if (this.f10593e) {
                    fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
                    ji(false);
                }
            }
        }
    }

    private void Kh() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Lh(ViewPager viewPager) {
        if (vm.i.c(this.f10589a.i().a().g())) {
            return true;
        }
        mh(getString(p.location_required_title), getString(p.location_required_text_sunset_sunrise), "AntiTheftActivity.TAG_INFO_DIALOG_FRAGMENT");
        viewPager.setCurrentItem(1);
        return false;
    }

    private boolean Mh() {
        String str = f71650x2;
        com.tplink.common.j.d(str, "checkValidty...");
        int mins = (int) this.f71672x1.getMins();
        int mins2 = (int) this.M1.getMins();
        if (mins > mins2) {
            new o8.a(this.f71657i2, this).d(getString(p.error_away_mode_must_in_same_day_6_1_sdp61));
            return false;
        }
        if (this.f71666s.getCurrentItem() == 2 && this.f71673y.getCurrentItem() == 0) {
            new o8.a(this.f71657i2, this).d(getString(p.error_away_mode_must_in_same_day_6_1_sdp61));
            return false;
        }
        if (this.f71666s.getCurrentItem() == 1 && this.f71673y.getCurrentItem() == 1 && mins == mins2) {
            new o8.a(this.f71657i2, this).d(getString(p.error_event_incorrect_start_end_time_6_4_sdp61));
            return false;
        }
        if (this.f71666s.getCurrentItem() != 1 && this.f71673y.getCurrentItem() != 1 && this.f71666s.getCurrentItem() == this.f71673y.getCurrentItem()) {
            new o8.a(this.f71657i2, this).d(getString(p.error_event_incorrect_start_end_time_6_4_sdp61));
            return false;
        }
        this.f71659o = Rh();
        com.tplink.common.j.d(str, "mNewRule enable: " + this.f71659o.enable());
        if (!this.f71663p2) {
            this.f71659o.setId(this.f71658k.getId());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh(AbstractSmartDevice abstractSmartDevice, IOTContext iOTContext, List<String> list) {
        for (String str : list) {
            DeleteAwayModeScheduledEventRequest deleteAwayModeScheduledEventRequest = new DeleteAwayModeScheduledEventRequest();
            deleteAwayModeScheduledEventRequest.setId(str);
            abstractSmartDevice.invoke(new IOTRequest(iOTContext, deleteAwayModeScheduledEventRequest), new b(new b.C0358b().g(iOTContext.getDeviceContext()).j(iOTContext.getUserContext()).i(Boolean.TRUE).f(), str));
        }
    }

    private String Oh(IOTResponse iOTResponse) {
        if (iOTResponse == null || iOTResponse.getData() == null) {
            return null;
        }
        if (iOTResponse.getData() instanceof CreateAwayModeScheduledEventResponse) {
            return ((CreateAwayModeScheduledEventResponse) iOTResponse.getData()).getConflictId();
        }
        if (iOTResponse.getData() instanceof UpdateAwayModeScheduledEventResponse) {
            return ((UpdateAwayModeScheduledEventResponse) iOTResponse.getData()).getConflictId();
        }
        return null;
    }

    private DeviceContext Ph() {
        if (getIntent() == null || getIntent().getExtras() == null) {
            return null;
        }
        Intent intent = getIntent();
        if (!intent.hasExtra("AntiTheftActivity.ARG_DEVICE_ID")) {
            return null;
        }
        String stringExtra = intent.getStringExtra("AntiTheftActivity.ARG_DEVICE_ID");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return this.f10589a.c().z(stringExtra);
    }

    private void Qh() {
        nh(getString(p.toast_waiting), "AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        DeviceContext deviceContext = this.f71665r;
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
            GetAwayModeScheduleRequest getAwayModeScheduleRequest = new GetAwayModeScheduleRequest();
            IOTContext iOTContextI = td0.c.i(zd0.a.s(getApplicationContext()), deviceContext);
            abstractSmartDevice.invoke(new IOTRequest(iOTContextI, getAwayModeScheduleRequest), new a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), abstractSmartDevice, iOTContextI, deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f71650x2, Log.getStackTraceString(e11));
            if (this.f10593e) {
                fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
                ji(true);
            }
        }
    }

    private AntiTheftRule Rh() {
        boolean z11;
        int i11;
        int i12;
        int i13;
        int iC;
        int i14;
        com.tplink.common.j.d(f71650x2, "getNewRule...");
        AntiTheftRule antiTheftRule = new AntiTheftRule();
        int childCount = this.P.getChildCount();
        int[] iArr = new int[7];
        int i15 = this.f71651b1;
        int i16 = this.f71656i1;
        int i17 = this.f71662p1;
        int i18 = this.f71668v1;
        if (this.H) {
            AntiTheftRule antiTheftRule2 = this.f71658k;
            antiTheftRule2.enable(false);
            return antiTheftRule2;
        }
        antiTheftRule.setOneShortDate(i15, i16, i17);
        if (Uh()) {
            int i19 = 0;
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt = this.P.getChildAt(i21);
                if ((childAt instanceof CheckBox) && i19 < 7) {
                    if (((CheckBox) childAt).isChecked()) {
                        i14 = i19 + 1;
                        iArr[i19] = 1;
                    } else {
                        i14 = i19 + 1;
                        iArr[i19] = 0;
                    }
                    i19 = i14;
                }
            }
            z11 = true;
        } else {
            z11 = false;
        }
        int mins = (int) this.f71672x1.getMins();
        int i22 = this.f71666s.getCurrentItem() == 0 ? 1 : this.f71666s.getCurrentItem() == 1 ? 0 : this.f71666s.getCurrentItem() == 2 ? 2 : -1;
        int mins2 = (int) this.M1.getMins();
        int i23 = this.f71673y.getCurrentItem() == 0 ? 1 : this.f71673y.getCurrentItem() == 1 ? 0 : this.f71673y.getCurrentItem() == 2 ? 2 : -1;
        Calendar calendar = Calendar.getInstance();
        long j11 = (calendar.get(11) * 60) + calendar.get(12);
        if (z11) {
            antiTheftRule.setRepeatIntervalTime(iArr, mins, i22, mins2, i23);
        } else {
            if (mins2 < j11) {
                Calendar calendarE = com.tplink.common.c.e(1);
                int iF = com.tplink.common.c.f(calendarE);
                int iD = com.tplink.common.c.d(calendarE);
                int iA = com.tplink.common.c.a(calendarE);
                iC = com.tplink.common.c.c(calendarE);
                i13 = iA;
                i12 = iD;
                i11 = iF;
            } else {
                i11 = i15;
                i12 = i16;
                i13 = i17;
                iC = i18;
            }
            antiTheftRule.setOneShortIntervalTime(i11, i12, i13, iC, mins, i22, mins2, i23);
        }
        antiTheftRule.enable(true);
        return antiTheftRule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Th(IOTResponse iOTResponse) {
        if (this.f10593e) {
            fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            if (iOTResponse == null) {
                r.a(f71650x2, "update away rule failed.");
            } else if (iOTResponse.getStatus() != IOTResponseStatus.SUCCESS || iOTResponse.getData() == null) {
                if (iOTResponse.getErrorCode() != null) {
                    if ((iOTResponse.getErrorCode().intValue() == -12 || iOTResponse.getErrorCode().intValue() == -12000) && !TextUtils.isEmpty(Oh(iOTResponse))) {
                        new o8.a(this.f71657i2, this).d(getString(p.event_conflict_away));
                        return;
                    } else if (iOTResponse.getErrorCode().intValue() == -10) {
                        new o8.a(this.f71657i2, this).d(getString(p.error_event_exceed_maximum_number_reached));
                        return;
                    }
                }
                r.a(f71650x2, "update away rule failed: " + iOTResponse.getMsg());
            } else {
                if (this.f71663p2 && (iOTResponse.getData() instanceof CreateAwayModeScheduledEventResponse)) {
                    this.f71659o.setId(((CreateAwayModeScheduledEventResponse) iOTResponse.getData()).getId());
                }
                this.f71658k = this.f71659o;
                zd0.c.i().k(this.f71659o);
                Qh();
            }
            ji(false);
        }
    }

    private boolean Uh() {
        int childCount = this.P.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.P.getChildAt(i11);
            if ((childAt instanceof CheckBox) && ((CheckBox) childAt).isChecked()) {
                return true;
            }
        }
        return false;
    }

    private boolean Vh() {
        return new LocalDate().getDayOfMonth() == this.f71658k.getOneShortDay();
    }

    private boolean Wh() {
        return DateFormat.is24HourFormat(this.f71664q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Xh(View view) {
        finish();
    }

    private void Yh(boolean z11) {
        String strSh = Sh();
        if (!z11 || this.f71658k.getStartOpt() <= 0) {
            this.W.setTextSize(18.0f);
            ei(this.Q, this.W, true);
            this.X.setVisibility(8);
        } else {
            this.X.setVisibility(0);
            this.Q.setText(this.f71658k.getStartStr(this.f71664q));
            String string = "(" + this.f71658k.getStartTimeStr(this.f71664q) + ")";
            if (Vh()) {
                string = getResources().getString(p.away_sunset_sunrise_holder, this.f71658k.getStartTimeStr(this.f71664q));
            }
            this.W.setTextSize(28.0f);
            this.W.setText(string);
            this.X.setText(strSh);
        }
        if (!z11 || this.f71658k.getEndOpt() <= 0) {
            this.Z.setTextSize(18.0f);
            ei(this.Y, this.Z, false);
            this.f71661p0.setVisibility(8);
        } else {
            this.f71661p0.setVisibility(0);
            this.Y.setText(this.f71658k.getEndStr(this.f71664q));
            String string2 = "(" + this.f71658k.getEndTimeStr(this.f71664q) + ")";
            if (Vh()) {
                string2 = getResources().getString(p.away_sunset_sunrise_holder, this.f71658k.getEndTimeStr(this.f71664q));
            }
            this.Z.setTextSize(28.0f);
            this.Z.setText(string2);
            this.f71661p0.setText(strSh);
        }
        ai(this.M);
        di(this.M);
    }

    private void Zh() {
        TpTime tpTimeC = TpTime.c(this.f71658k.getStartMins(), this.f71664q);
        this.f71674y1 = this.f71658k.getStartOpt();
        this.f71672x1 = tpTimeC;
        if (this.f71667v == null) {
            this.f71667v = new l(getSupportFragmentManager(), this.f71672x1, this.f71653f);
        }
        this.f71667v.a(tpTimeC);
        this.f71666s.setAdapter(this.f71667v);
        int i11 = this.f71674y1;
        if (i11 == 0) {
            this.f71666s.setCurrentItem(1, false);
            this.f71667v.a(this.f71672x1);
        } else if (i11 == 1) {
            this.f71666s.setCurrentItem(0, false);
            this.f71671x.setVisibility(4);
        } else if (i11 == 2) {
            this.f71666s.setCurrentItem(2, false);
            this.f71670w.setVisibility(4);
        } else {
            this.f71666s.setCurrentItem(1, false);
        }
        TpTime tpTimeC2 = TpTime.c(this.f71658k.getEndMins(), this.f71664q);
        this.V1 = this.f71658k.getEndOpt();
        this.M1 = tpTimeC2;
        if (this.f71675z == null) {
            this.f71675z = new l(getSupportFragmentManager(), this.M1, this.f71654g);
        }
        this.f71675z.a(tpTimeC2);
        this.f71673y.setAdapter(this.f71675z);
        int i12 = this.V1;
        if (i12 == 0) {
            this.f71673y.setCurrentItem(1, false);
        } else if (i12 == 1) {
            this.f71673y.setCurrentItem(0, false);
            this.B.setVisibility(4);
        } else if (i12 == 2) {
            this.f71673y.setCurrentItem(2, false);
            this.A.setVisibility(4);
        } else {
            this.f71673y.setCurrentItem(1, false);
        }
        ai(this.P);
        di(this.P);
    }

    private void ai(LinearLayout linearLayout) {
        int repeatType = this.f71658k.getRepeatType();
        if (1 != repeatType) {
            if (repeatType == 0) {
                int childCount = linearLayout.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = linearLayout.getChildAt(i11);
                    if (childAt instanceof CheckBox) {
                        ((CheckBox) childAt).setChecked(false);
                    }
                }
                return;
            }
            return;
        }
        boolean[] wdays = this.f71658k.getWdays();
        int childCount2 = linearLayout.getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = linearLayout.getChildAt(i13);
            if ((childAt2 instanceof CheckBox) && i12 < wdays.length) {
                ((CheckBox) childAt2).setChecked(wdays[i12]);
                i12++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bi() {
        if (Mh()) {
            com.tplink.common.j.a(f71650x2, "saveRule");
            Jh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ci(AntiTheftRule antiTheftRule) {
        zd0.c.i().k(antiTheftRule);
        this.f71658k = antiTheftRule;
        this.f71663p2 = false;
    }

    private void di(LinearLayout linearLayout) {
        List listAsList = Arrays.asList(getString(p.weekdays_sunday), getString(p.weekdays_monday), getString(p.weekdays_tuesday), getString(p.weekdays_wednesday), getString(p.weekdays_thursday), getString(p.weekdays_friday), getString(p.weekdays_saturday));
        boolean[] wdays = this.f71658k.getWdays();
        int childCount = linearLayout.getChildCount();
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = linearLayout.getChildAt(i12);
            if ((childAt instanceof CheckBox) && i11 < wdays.length) {
                if (linearLayout.getId() == this.P.getId()) {
                    childAt.setContentDescription((CharSequence) listAsList.get(i11));
                } else {
                    childAt.setImportantForAccessibility(2);
                }
                i11++;
            }
        }
        if (1 != this.f71658k.getRepeatType()) {
            if (linearLayout.getId() == this.M.getId()) {
                linearLayout.setContentDescription(getString(p.plug_schedule_one_time));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i13 = 0; i13 < wdays.length; i13++) {
            if (wdays[i13]) {
                sb2.append((String) listAsList.get(i13));
                sb2.append(", ");
            }
        }
        if (linearLayout.getId() == this.M.getId()) {
            linearLayout.setContentDescription(getString(p.talkback_schedule_repeat_description, sb2.toString()));
        }
    }

    private void ei(TextView textView, TextView textView2, boolean z11) {
        if (Wh()) {
            if (z11) {
                textView.setText(this.f71658k.getStartStr(this.f71664q));
                textView2.setText("");
                return;
            } else {
                textView.setText(this.f71658k.getEndStr(this.f71664q));
                textView2.setText("");
                return;
            }
        }
        if (z11) {
            if (this.f71658k.getStartStr(this.f71664q).length() < 5) {
                return;
            }
            textView.setText(this.f71658k.getStartStr(this.f71664q).substring(0, 5));
            textView2.setText(this.f71658k.getStartStr(this.f71664q).substring(5));
            return;
        }
        if (this.f71658k.getEndStr(this.f71664q).length() < 5) {
            return;
        }
        textView.setText(this.f71658k.getEndStr(this.f71664q).substring(0, 5));
        textView2.setText(this.f71658k.getEndStr(this.f71664q).substring(5));
    }

    private boolean fi(TpTime tpTime, TpTime tpTime2) {
        return !DateFormat.is24HourFormat(this) && tpTime.f71898a == 11 && tpTime2.f71898a == 12;
    }

    private void gi() {
        this.I.setVisibility(0);
        this.L.setVisibility(8);
        this.f71652b2.setText(getString(p.button_stop).toUpperCase());
    }

    private void hi() {
        this.I.setVisibility(8);
        this.L.setVisibility(0);
        this.f71652b2.setText(p.button_start_uppercase);
    }

    private void ii(String str, String str2, View.OnClickListener onClickListener) {
        r.e(f71650x2, "showInfoDialog() - Message: " + str2);
        this.f71655i = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        this.f71655i.setArguments(bundle);
        this.f71655i.setCancelable(false);
        this.f71655i.Jc(onClickListener);
        this.f71655i.show(getSupportFragmentManager(), "AntiTheftActivity.TAG_INFO_DIALOG_FRAGMENT");
    }

    private void initData() {
        this.f71663p2 = true;
        this.H = false;
        this.f71665r = Ph();
        if (this.f71658k != null) {
            r.e(f71650x2, "found active AT rule: " + this.f71658k.getId());
        }
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(getApplicationContext());
        this.f71651b1 = timeZoneInfo.getYear();
        this.f71656i1 = timeZoneInfo.getMonth();
        this.f71662p1 = timeZoneInfo.getDay();
        this.f71668v1 = timeZoneInfo.getDayOfWeek();
        TpTime tpTimeC = TpTime.c((timeZoneInfo.getHour() * 60) + timeZoneInfo.getMin(), this.f71664q);
        TpTime tpTimeC2 = TpTime.c(r2 + 2, this.f71664q);
        TpTime tpTimeC3 = TpTime.c(r2 + 62, this.f71664q);
        if (fi(tpTimeC, tpTimeC2)) {
            int i11 = tpTimeC.f71900c == 1 ? 2 : 1;
            tpTimeC2.f71900c = i11;
            tpTimeC3.f71900c = i11;
        }
        this.f71672x1 = tpTimeC2;
        this.M1 = tpTimeC3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ji(boolean z11) {
        AntiTheftRule antiTheftRule = this.f71658k;
        if (antiTheftRule == null) {
            hi();
            return;
        }
        if (this.H && antiTheftRule.enable() && ((this.f71658k.getStartOpt() != 0 || this.f71658k.getEndOpt() != 0) && Math.abs(this.f71658k.getEndMins() - this.f71658k.getStartMins()) >= 210 && this.f71658k.getEndMins() - this.f71658k.getStartMins() <= 0)) {
            ii(getString(p.away_invalid_time), getString(p.away_invalid_times_desc), new j());
        }
        if (this.f71658k.enable()) {
            this.H = true;
            gi();
            Yh(z11);
        } else {
            this.H = false;
            hi();
            Zh();
        }
    }

    public static void ki(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) AntiTheftActivity.class);
        intent.putExtra("AntiTheftActivity.ARG_DEVICE_ID", str);
        activity.startActivity(intent);
    }

    public String Sh() {
        return z.f(this.f10589a.d().getTimezoneId(), true);
    }

    @Override // com.tplink.smarthome.ScheduleTimePickerFragment.g
    public void b2(String str, long j11) {
        if (str.equals(this.f71653f)) {
            this.f71672x1 = TpTime.c(j11, this.f71664q);
        } else if (str.equals(this.f71654g)) {
            this.M1 = TpTime.c(j11, this.f71664q);
        }
    }

    public void initView() {
        com.tplink.common.j.d(f71650x2, "initView...");
        Toolbar toolbar = (Toolbar) findViewById(u7.i.toolbar);
        if (toolbar != null) {
            toolbar.setTitle(p.away_title);
            toolbar.setNavigationIcon(u7.h.icon_back);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: xd0.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f92729a.Xh(view);
                }
            });
            setSupportActionBar(toolbar);
        }
        ImageView imageView = (ImageView) findViewById(u7.i.start_right_arrow);
        this.f71670w = imageView;
        imageView.setOnClickListener(new c());
        ImageView imageView2 = (ImageView) findViewById(u7.i.start_left_arrow);
        this.f71671x = imageView2;
        imageView2.setOnClickListener(new d());
        this.f71667v = new l(getSupportFragmentManager(), this.f71672x1, this.f71653f);
        ViewPager viewPager = (ViewPager) findViewById(u7.i.start_time_pager);
        this.f71666s = viewPager;
        viewPager.setAdapter(this.f71667v);
        this.f71666s.setOnPageChangeListener(new e());
        this.f71666s.setCurrentItem(1, false);
        ImageView imageView3 = (ImageView) findViewById(u7.i.end_right_arrow);
        this.A = imageView3;
        imageView3.setOnClickListener(new f());
        ImageView imageView4 = (ImageView) findViewById(u7.i.end_left_arrow);
        this.B = imageView4;
        imageView4.setOnClickListener(new g());
        this.f71675z = new l(getSupportFragmentManager(), this.M1, this.f71654g);
        ViewPager viewPager2 = (ViewPager) findViewById(u7.i.end_time_pager);
        this.f71673y = viewPager2;
        viewPager2.setAdapter(this.f71675z);
        this.f71673y.setOnPageChangeListener(new h());
        this.f71673y.setCurrentItem(1, false);
        this.I = findViewById(u7.i.away_active_panel);
        this.L = findViewById(u7.i.away_inactive_panel);
        this.M = (LinearLayout) findViewById(u7.i.active_schedule_edit_repeat_date);
        this.P = (LinearLayout) findViewById(u7.i.inactive_schedule_edit_repeat_date);
        this.Q = (TextView) findViewById(u7.i.start_time);
        this.W = (TextView) findViewById(u7.i.start_time_period);
        this.X = (TextView) findViewById(u7.i.start_sunrise_timezone);
        this.Y = (TextView) findViewById(u7.i.end_time);
        this.Z = (TextView) findViewById(u7.i.end_time_period);
        this.f71661p0 = (TextView) findViewById(u7.i.end_sunrise_timezone);
        Button button = (Button) findViewById(u7.i.button_action);
        this.f71652b2 = button;
        button.setOnClickListener(new i());
        this.f71657i2 = (TextView) findViewById(u7.i.error_message);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        Kh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_anti_theft);
        this.f71664q = x7.i.e();
        this.f71660p = new x7.k(this, "STORE_DEVICEMANAGER");
        initData();
        initView();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fh("AntiTheftActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Qh();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f10593e = false;
    }

    class e implements ViewPager.OnPageChangeListener {
        e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            int currentItem = AntiTheftActivity.this.f71666s.getCurrentItem();
            if (currentItem > 0) {
                AntiTheftActivity.this.f71671x.setVisibility(0);
            } else {
                AntiTheftActivity.this.f71671x.setVisibility(4);
            }
            if (currentItem < 2) {
                AntiTheftActivity.this.f71670w.setVisibility(0);
            } else {
                AntiTheftActivity.this.f71670w.setVisibility(4);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (i11 == 0 || i11 == 2) {
                AntiTheftActivity antiTheftActivity = AntiTheftActivity.this;
                antiTheftActivity.Lh(antiTheftActivity.f71666s);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    class h implements ViewPager.OnPageChangeListener {
        h() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            int currentItem = AntiTheftActivity.this.f71673y.getCurrentItem();
            if (currentItem > 0) {
                AntiTheftActivity.this.B.setVisibility(0);
            } else {
                AntiTheftActivity.this.B.setVisibility(4);
            }
            if (currentItem < 2) {
                AntiTheftActivity.this.A.setVisibility(0);
            } else {
                AntiTheftActivity.this.A.setVisibility(4);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (i11 == 0 || i11 == 2) {
                AntiTheftActivity antiTheftActivity = AntiTheftActivity.this;
                antiTheftActivity.Lh(antiTheftActivity.f71673y);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
