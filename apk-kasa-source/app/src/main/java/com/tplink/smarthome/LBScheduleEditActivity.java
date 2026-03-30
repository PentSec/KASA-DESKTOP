package com.tplink.smarthome;

import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.tplink.common.l;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity;
import com.tplink.hellotp.model.LightState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplink.net.ControlResult;
import com.tplink.smarthome.ScheduleTimePickerFragment;
import com.tplink.smarthome.model.ScheduleRule;
import com.tplink.smarthome.model.SmartDevice;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes6.dex */
public class LBScheduleEditActivity extends TPActivity implements ScheduleTimePickerFragment.g, View.OnClickListener {

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private static final String f71730y4 = "com.tplink.smarthome.LBScheduleEditActivity";
    private ImageView A;
    private ImageView B;
    private ImageView H;
    private BulbPreferredStateView I;
    private BulbPreferredStateView L;
    private BulbPreferredStateView M;
    private i M1;
    private BulbPreferredStateView P;
    private TextView Q;
    private ImageView V1;
    private TextView W;
    private TextView X;
    private TextView Y;
    private TextView Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private TextView f71731b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private ImageView f71732b2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private le.b f71733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SmartBulb f71734g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f71735i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TextView f71736i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private GradientDrawable f71737i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ScheduleRule f71738k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private int f71739m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private int f71740n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ScheduleRule f71741o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private SyncLocationDialogFragment f71742o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private zd0.c f71743p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f71744p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private TextView f71745p1;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private LinearLayout f71747p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private int f71748p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Button f71749q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private int f71750q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Button f71751r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private TpTime f71752r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f71753s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private TextView f71754s4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f71757v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private TextView f71758v1;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private int f71760v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f71761v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f71762w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f71764x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private TextView f71765x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ImageView f71768y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private ViewPager f71769y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f71771z;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private ArrayList<TextView> f71746p2 = new ArrayList<>(11);

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private ArrayList<ImageView> f71759v2 = new ArrayList<>(7);

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private ArrayList<BulbPreferredStateView> f71766x2 = new ArrayList<>(4);

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private String f71770y2 = "ON_TIME_PICKER_TAG";
    private String V2 = "OFF_TIME_PICKER_TAG";

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private LightState f71755t4 = new LightState();

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private LightState f71756u4 = new LightState();

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private boolean f71763w4 = false;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private Handler f71767x4 = new a();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (!LBScheduleEditActivity.this.isFinishing()) {
                LBScheduleEditActivity.this.fh("ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            }
            if (message.what != 0) {
                return;
            }
            try {
                ControlResult controlResult = (ControlResult) message.obj;
                if (controlResult != null) {
                    if (controlResult.f()) {
                        LBScheduleEditActivity.this.finish();
                    } else {
                        l.b(LBScheduleEditActivity.this, LBScheduleEditActivity.this.getString(p.event_delete_fail) + controlResult.d());
                    }
                }
            } catch (ClassCastException e11) {
                e11.printStackTrace();
                r.b(LBScheduleEditActivity.f71730y4, "param wrong, debug it!");
                LBScheduleEditActivity lBScheduleEditActivity = LBScheduleEditActivity.this;
                l.b(lBScheduleEditActivity, lBScheduleEditActivity.getString(p.event_delete_fail));
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LBScheduleEditActivity.this.Wh();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LBScheduleEditActivity.this.Jh();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int currentItem = LBScheduleEditActivity.this.f71769y1.getCurrentItem() + 1;
            if ((currentItem == 0 || currentItem == 2) && !LBScheduleEditActivity.this.Eh()) {
                return;
            }
            LBScheduleEditActivity.this.f71769y1.setCurrentItem(currentItem, true);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int currentItem = LBScheduleEditActivity.this.f71769y1.getCurrentItem() - 1;
            if ((currentItem == 0 || currentItem == 2) && !LBScheduleEditActivity.this.Eh()) {
                return;
            }
            LBScheduleEditActivity.this.f71769y1.setCurrentItem(currentItem, true);
        }
    }

    class g extends AsyncTask<Void, Void, ControlResult> {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ControlResult doInBackground(Void... voidArr) {
            String strVh = LBScheduleEditActivity.this.Vh();
            return LBScheduleEditActivity.this.f71761v4 ? LBScheduleEditActivity.this.f71733f.c(LBScheduleEditActivity.this.f71741o, strVh) : LBScheduleEditActivity.this.f71733f.o(LBScheduleEditActivity.this.f71741o, strVh);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(ControlResult controlResult) {
            if (!LBScheduleEditActivity.this.isFinishing()) {
                LBScheduleEditActivity.this.fh("ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            }
            try {
                if (controlResult == null) {
                    LBScheduleEditActivity lBScheduleEditActivity = LBScheduleEditActivity.this;
                    l.b(lBScheduleEditActivity, lBScheduleEditActivity.getString(p.event_update_fail_message));
                    return;
                }
                if (controlResult.f()) {
                    if (LBScheduleEditActivity.this.f71761v4) {
                        LBScheduleEditActivity.this.f71741o.setId((String) controlResult.b());
                        LBScheduleEditActivity.this.f71743p.a(LBScheduleEditActivity.this.f71741o);
                        LBScheduleEditActivity.this.f71743p.g().setEnable(true);
                    } else {
                        LBScheduleEditActivity.this.f71743p.q(LBScheduleEditActivity.this.f71741o);
                    }
                    LBScheduleEditActivity.this.Dh();
                    return;
                }
                if (controlResult.c() == -12000) {
                    new o8.a(LBScheduleEditActivity.this.f71754s4, LBScheduleEditActivity.this).d(LBScheduleEditActivity.this.getString(p.error_event_conflict_with_another_one_6_2_sdp52));
                    return;
                }
                if (controlResult.c() == -11000) {
                    new o8.a(LBScheduleEditActivity.this.f71754s4, LBScheduleEditActivity.this).d(LBScheduleEditActivity.this.getString(p.error_event_exceed_maximum_number_16));
                    return;
                }
                l.b(LBScheduleEditActivity.this, LBScheduleEditActivity.this.getString(p.event_update_fail_sub) + controlResult.d());
            } catch (ClassCastException e11) {
                e11.printStackTrace();
                r.b(LBScheduleEditActivity.f71730y4, "param wrong, debug it!");
                LBScheduleEditActivity lBScheduleEditActivity2 = LBScheduleEditActivity.this;
                l.b(lBScheduleEditActivity2, lBScheduleEditActivity2.getString(p.event_update_fail_message));
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            LBScheduleEditActivity lBScheduleEditActivity = LBScheduleEditActivity.this;
            lBScheduleEditActivity.nh(lBScheduleEditActivity.getString(p.toast_waiting), "ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
    }

    class h extends AsyncTask<Void, Void, ControlResult> {
        h() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ControlResult doInBackground(Void... voidArr) {
            return LBScheduleEditActivity.this.f71733f.e(LBScheduleEditActivity.this.f71738k);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(ControlResult controlResult) {
            super.onPostExecute(controlResult);
            if (!LBScheduleEditActivity.this.isFinishing()) {
                LBScheduleEditActivity.this.fh("ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            }
            if (controlResult != null) {
                try {
                    if (controlResult.f()) {
                        LBScheduleEditActivity.this.finish();
                    } else {
                        l.b(LBScheduleEditActivity.this, LBScheduleEditActivity.this.getString(p.event_delete_fail) + controlResult.d());
                    }
                } catch (ClassCastException e11) {
                    e11.printStackTrace();
                    r.b(LBScheduleEditActivity.f71730y4, "param wrong, debug it!");
                    LBScheduleEditActivity lBScheduleEditActivity = LBScheduleEditActivity.this;
                    l.b(lBScheduleEditActivity, lBScheduleEditActivity.getString(p.event_delete_fail));
                }
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            LBScheduleEditActivity lBScheduleEditActivity = LBScheduleEditActivity.this;
            lBScheduleEditActivity.nh(lBScheduleEditActivity.getString(p.toast_waiting), "ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
    }

    private class i extends FragmentStatePagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TpTime f71780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f71781b;

        public i(FragmentManager fragmentManager, TpTime tpTime, String str) {
            super(fragmentManager);
            this.f71780a = tpTime;
            this.f71781b = str;
        }

        public void a(TpTime tpTime) {
            ScheduleTimePickerFragment scheduleTimePickerFragment;
            this.f71780a = tpTime;
            if (tpTime == null || getItem(1) == null || (scheduleTimePickerFragment = (ScheduleTimePickerFragment) getItem(1)) == null) {
                return;
            }
            scheduleTimePickerFragment.le(this.f71780a);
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
            bundle.putLong("ScheduleTimePickerFragment.ARGS_TIME", this.f71780a.getMins());
            bundle.putString("ScheduleTimePickerFragment.ARGS_TAG", this.f71781b);
            scheduleTimePickerFragment.setArguments(bundle);
            return scheduleTimePickerFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh() {
        Intent intent = new Intent(this, (Class<?>) ScheduleActivity.class);
        intent.addFlags(603979776);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Eh() {
        if (vm.i.c(this.f10589a.i().a().g())) {
            return true;
        }
        Xh(p.location_required_text_sunset_sunrise);
        this.f71769y1.setCurrentItem(1);
        return false;
    }

    private boolean Fh() {
        String str = f71730y4;
        r.e(str, "checkValidty...");
        this.f71741o = Lh();
        r.e(str, "mNewRule enable: " + this.f71741o.enable());
        if (this.f71761v4) {
            return true;
        }
        this.f71741o.setId(this.f71738k.getId());
        return true;
    }

    private void Gh(boolean z11) {
        if (!z11 && !vm.i.c(this.f10589a.i().a().g())) {
            Xh(p.location_required_text_circadian);
        } else {
            Zh(3, -1, 3);
            this.f71755t4.setMode("circadian");
        }
    }

    private void Hh() {
        Zh(6, -1, 6);
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f10589a.c().z(this.f71734g.getDeviceId()), LightDeviceState.class);
        if (lightDeviceState != null && lightDeviceState.getLightState() != null) {
            this.f71756u4 = LightState.getLightState(lightDeviceState.getLightState());
        }
        this.f71755t4.setMode(LightState.MODE_CUSTOMIZE_PRESET);
        this.f71755t4.setHue(this.f71756u4.getHue());
        this.f71755t4.setSaturation(this.f71756u4.getSaturation());
        this.f71755t4.setBrightness(this.f71756u4.getBrightness());
        this.f71755t4.setColorTemp(this.f71756u4.getColorTemp());
        if (this.f71755t4.getHue() == 0 && this.f71755t4.getSaturation() == 0 && this.f71755t4.getColorTemp() == 0) {
            this.f71755t4.setColorTemp(2700);
        }
        this.f71737i2.setColor(Kh(this.f71755t4.getHue(), this.f71755t4.getSaturation(), this.f71755t4.getBrightness(), this.f71755t4.getColorTemp()));
        this.f71731b1.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf(this.f71755t4.getBrightness())));
    }

    private void Ih() {
        Zh(2, -1, 2);
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.f10589a.c().z(this.f71734g.getDeviceId()), LightDeviceState.class);
        if (lightDeviceState != null && lightDeviceState.getLightState() != null) {
            this.f71756u4.setBrightness(Utils.J(lightDeviceState.getLightState().getBrightness(), 1));
        }
        this.f71755t4.setMode(LightState.MODE_CUSTOMIZE_PRESET);
        this.f71755t4.setBrightness(this.f71756u4.getBrightness());
        ((GradientDrawable) this.f71768y.getBackground()).setColor(Kh(this.f71755t4.getHue(), this.f71755t4.getSaturation(), this.f71755t4.getBrightness(), this.f71755t4.getColorTemp()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh() {
        new h().execute(new Void[0]);
    }

    private int Kh(int i11, int i12, int i13, int i14) {
        return ae.a.g(this.f71734g.getDeviceContext(), ae.b.a(i11, i12, i13, i14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tplink.smarthome.model.ScheduleRule] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    private ScheduleRule Lh() {
        boolean z11;
        long j11;
        ?? r15;
        int i11;
        int i12;
        int i13;
        int iC;
        int i14;
        r.e(f71730y4, "getNewRule...");
        ?? scheduleRule = new ScheduleRule();
        int childCount = this.f71747p3.getChildCount();
        int[] iArr = new int[7];
        int i15 = this.f71760v3;
        int i16 = this.f71739m4;
        int i17 = this.f71740n4;
        int i18 = this.f71748p4;
        if (Mh()) {
            int i19 = 0;
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt = this.f71747p3.getChildAt(i21);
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
        Calendar calendar = Calendar.getInstance();
        long j12 = (calendar.get(11) * 60) + calendar.get(12);
        if (LightState.MODE_UNKOWN.equalsIgnoreCase(this.f71755t4.getMode())) {
            j11 = j12;
            r15 = 1;
            scheduleRule.setSLightState(LightState.MODE_LAST_STATUS, 0, 0, 0, 0, 0);
        } else {
            j11 = j12;
            boolean z12 = true;
            if (LightState.MODE_CUSTOMIZE_PRESET.equalsIgnoreCase(this.f71755t4.getMode())) {
                scheduleRule.setSLightState(this.f71755t4.getMode(), 1, this.f71755t4.getHue(), this.f71755t4.getSaturation(), this.f71755t4.getBrightness(), this.f71755t4.getColorTemp());
                r15 = z12;
            } else {
                scheduleRule.setSLightState(this.f71755t4.getMode(), 1, 0, 0, 0, 0);
                r15 = z12;
            }
        }
        ?? r82 = this.f71769y1.getCurrentItem() == 0 ? r15 : this.f71769y1.getCurrentItem() == r15 ? 0 : this.f71769y1.getCurrentItem() == 2 ? 2 : -1;
        int mins = (int) this.f71752r4.getMins();
        if (z11) {
            ?? r12 = r82;
            if (r15 != z11) {
                r.b(f71730y4, "invalid repeatType.");
                return null;
            }
            scheduleRule.setRepeatPointTime(iArr, mins, 2, r12 == true ? 1 : 0);
        } else {
            if (mins < j11) {
                Calendar calendarE = com.tplink.common.c.e(r15);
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
            scheduleRule.setOneShortPointTime(i11, i12, i13, iC, mins, 2, r82 == true ? 1 : 0);
        }
        scheduleRule.enable(r15);
        return scheduleRule;
    }

    private boolean Mh() {
        int childCount = this.f71747p3.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.f71747p3.getChildAt(i11);
            if ((childAt instanceof CheckBox) && ((CheckBox) childAt).isChecked()) {
                return true;
            }
        }
        return false;
    }

    private void Nh() {
        Zh(4, -1, 4);
        this.f71755t4.setMode(LightState.MODE_LAST_STATUS);
    }

    private void Oh() {
        Zh(0, -1, 0);
        this.f71755t4.setMode(LightState.MODE_LAST_STATUS);
    }

    private void Ph() {
        Zh(5, -1, 5);
        this.f71755t4.setMode(LightState.MODE_UNKOWN);
        this.f71755t4.setOnOff(0);
    }

    private void Qh() {
        Zh(1, -1, 1);
        this.f71755t4.setMode(LightState.MODE_UNKOWN);
        this.f71755t4.setOnOff(0);
    }

    private void Rh() {
        Zh(-1, 0, 7);
        this.f71755t4.setMode(LightState.MODE_CUSTOMIZE_PRESET);
        this.f71755t4.setOnOff(1);
        this.f71755t4.setHue(this.f71734g.getLightPreferredState(0).getHue());
        this.f71755t4.setSaturation(this.f71734g.getLightPreferredState(0).getSaturation());
        this.f71755t4.setBrightness(this.f71734g.getLightPreferredState(0).getBrightness());
        this.f71755t4.setColorTemp(this.f71734g.getLightPreferredState(0).getColorTemp());
    }

    private void Sh() {
        Zh(-1, 1, 8);
        this.f71755t4.setMode(LightState.MODE_CUSTOMIZE_PRESET);
        this.f71755t4.setOnOff(1);
        this.f71755t4.setHue(this.f71734g.getLightPreferredState(1).getHue());
        this.f71755t4.setSaturation(this.f71734g.getLightPreferredState(1).getSaturation());
        this.f71755t4.setBrightness(this.f71734g.getLightPreferredState(1).getBrightness());
        this.f71755t4.setColorTemp(this.f71734g.getLightPreferredState(1).getColorTemp());
    }

    private void Th() {
        Zh(-1, 2, 9);
        this.f71755t4.setMode(LightState.MODE_CUSTOMIZE_PRESET);
        this.f71755t4.setOnOff(1);
        this.f71755t4.setHue(this.f71734g.getLightPreferredState(2).getHue());
        this.f71755t4.setSaturation(this.f71734g.getLightPreferredState(2).getSaturation());
        this.f71755t4.setBrightness(this.f71734g.getLightPreferredState(2).getBrightness());
        this.f71755t4.setColorTemp(this.f71734g.getLightPreferredState(2).getColorTemp());
    }

    private void Uh() {
        Zh(-1, 3, 10);
        this.f71755t4.setMode(LightState.MODE_CUSTOMIZE_PRESET);
        this.f71755t4.setOnOff(1);
        this.f71755t4.setHue(this.f71734g.getLightPreferredState(3).getHue());
        this.f71755t4.setSaturation(this.f71734g.getLightPreferredState(3).getSaturation());
        this.f71755t4.setBrightness(this.f71734g.getLightPreferredState(3).getBrightness());
        this.f71755t4.setColorTemp(this.f71734g.getLightPreferredState(3).getColorTemp());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public String Vh() {
        int id2;
        for (int i11 = 0; i11 < this.f71759v2.size(); i11++) {
            ImageView imageView = this.f71759v2.get(i11);
            if (imageView.isSelected()) {
                int id3 = imageView.getId();
                if (id3 == u7.i.bulb_schedule_custom_icon) {
                    return "current";
                }
                if (id3 == u7.i.bulb_schedule_circadian_icon) {
                    return "auto_white";
                }
                if (id3 == u7.i.bulb_schedule_last_on_icon) {
                    return "last_on_state";
                }
                if (id3 == u7.i.bulb_schedule_off_icon) {
                    return "off";
                }
            }
        }
        for (int i12 = 0; i12 < this.f71766x2.size(); i12++) {
            BulbPreferredStateView bulbPreferredStateView = this.f71766x2.get(i12);
            if (bulbPreferredStateView.isSelected() && ((id2 = bulbPreferredStateView.getId()) == u7.i.bulb_schedule_preset_icon_0 || id2 == u7.i.bulb_schedule_preset_icon_1 || id2 == u7.i.bulb_schedule_preset_icon_2 || id2 == u7.i.bulb_schedule_preset_icon_3)) {
                return EnumAutoLightControlType.TYPE_PRESET;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wh() {
        if (Fh()) {
            if (!this.B.isSelected() || Eh()) {
                r.a(f71730y4, "saveRule");
                if (this.f71741o != null) {
                    new g().execute(new Void[0]);
                }
            }
        }
    }

    private void Xh(int i11) {
        SyncLocationDialogFragment syncLocationDialogFragmentCd = SyncLocationDialogFragment.cd(getString(p.location_required_title), getString(i11));
        this.f71742o4 = syncLocationDialogFragmentCd;
        syncLocationDialogFragmentCd.jd(this, "LBScheduleEditActivity.TAG_INFO_DIALOG_FRAGMENT");
    }

    private void Yh() {
        if (this.f71761v4) {
            Location locationG = this.f10589a.i().a().g();
            if (locationG == null || locationG.getLatitude() == null || locationG.getLongitude() == null) {
                Nh();
                return;
            } else {
                if (this.f71734g.isSupportCircadianMode()) {
                    Gh(true);
                    return;
                }
                Oh();
            }
        }
        int startMins = this.f71738k.getStartMins();
        this.f71738k.getStartAction();
        int startOpt = this.f71738k.getStartOpt();
        this.f71752r4 = TpTime.c(startMins, x7.i.e());
        this.f71750q4 = startOpt;
        int repeatType = this.f71738k.getRepeatType();
        if (1 == repeatType) {
            boolean[] wdays = this.f71738k.getWdays();
            int childCount = this.f71747p3.getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = this.f71747p3.getChildAt(i12);
                if ((childAt instanceof CheckBox) && i11 < wdays.length) {
                    ((CheckBox) childAt).setChecked(wdays[i11]);
                    i11++;
                }
            }
        } else if (repeatType != 0) {
            r.b(f71730y4, "repeatType: " + repeatType + " is not support now!");
        }
        int i13 = this.f71750q4;
        if (i13 == 0) {
            this.f71769y1.setCurrentItem(1, false);
            this.M1.a(this.f71752r4);
        } else if (i13 == 1) {
            this.f71769y1.setCurrentItem(0, false);
        } else if (i13 == 2) {
            this.f71769y1.setCurrentItem(2, false);
        }
        if (this.f71738k.getSLightState().getOnOff() == 0) {
            Ph();
            return;
        }
        String mode = this.f71738k.getSLightState().getMode();
        mode.hashCode();
        switch (mode) {
            case "customize_preset":
                this.f71755t4.setMode(LightState.MODE_CUSTOMIZE_PRESET);
                this.f71755t4.setOnOff(1);
                this.f71755t4.setHue(this.f71738k.getSLightState().getHue());
                this.f71755t4.setSaturation(this.f71738k.getSLightState().getSaturation());
                this.f71755t4.setBrightness(this.f71738k.getSLightState().getBrightness());
                this.f71755t4.setColorTemp(this.f71738k.getSLightState().getColorTemp());
                ai();
                break;
            case "circadian":
                Gh(true);
                break;
            case "last_status":
                Nh();
                break;
        }
    }

    private void Zh(int i11, int i12, int i13) {
        for (int i14 = 0; i14 < this.f71759v2.size(); i14++) {
            if (i14 != i11) {
                this.f71759v2.get(i14).setSelected(false);
            } else {
                this.f71759v2.get(i14).setSelected(true);
            }
        }
        for (int i15 = 0; i15 < this.f71746p2.size(); i15++) {
            if (i15 != i13) {
                this.f71746p2.get(i15).setTextColor(getResources().getColor(u7.f.dark_gray));
            } else {
                this.f71746p2.get(i15).setTextColor(getResources().getColor(u7.f.muted_blue));
            }
        }
        for (int i16 = 0; i16 < this.f71766x2.size(); i16++) {
            if (i16 != i12) {
                this.f71766x2.get(i16).setIsSlected(false);
            } else {
                this.f71766x2.get(i16).setIsSlected(true);
            }
        }
    }

    private void ai() {
        boolean z11;
        for (int i11 = 0; i11 < 4; i11++) {
            if (this.f71734g.isSupportCircadianMode()) {
                if (this.f71734g.getLightPreferredState(i11).getHue() == this.f71738k.getSLightState().getHue() && this.f71734g.getLightPreferredState(i11).getSaturation() == this.f71738k.getSLightState().getSaturation() && this.f71734g.getLightPreferredState(i11).getBrightness() == this.f71738k.getSLightState().getBrightness() && this.f71734g.getLightPreferredState(i11).getColorTemp() == this.f71738k.getSLightState().getColorTemp()) {
                    Zh(-1, i11, i11 + 7);
                    z11 = true;
                    break;
                }
            } else {
                if (this.f71734g.getLightPreferredState(i11).getBrightness() == this.f71738k.getSLightState().getBrightness()) {
                    Zh(-1, i11, i11 + 7);
                    z11 = true;
                    break;
                }
            }
        }
        z11 = false;
        if (z11) {
            return;
        }
        Zh(6, -1, 6);
        this.f71756u4.setMode(LightState.MODE_CUSTOMIZE_PRESET);
        this.f71756u4.setOnOff(1);
        this.f71756u4.setHue(this.f71738k.getSLightState().getHue());
        this.f71756u4.setSaturation(this.f71738k.getSLightState().getSaturation());
        this.f71756u4.setBrightness(this.f71738k.getSLightState().getBrightness());
        this.f71756u4.setColorTemp(this.f71738k.getSLightState().getColorTemp());
        this.f71737i2.setColor(Kh(this.f71738k.getSLightState().getHue(), this.f71738k.getSLightState().getSaturation(), this.f71738k.getSLightState().getBrightness(), this.f71738k.getSLightState().getColorTemp()));
        this.f71731b1.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf(this.f71738k.getSLightState().getBrightness())));
    }

    private void initData() {
        Intent intent = getIntent();
        this.f71761v4 = intent.getBooleanExtra(AppSettingsData.STATUS_NEW, true);
        String stringExtra = intent.getStringExtra("ScheduleEditActivity.EXTRA_DEVICE_ID");
        if (!TextUtils.isEmpty(stringExtra)) {
            DeviceContext deviceContextZ = this.f10589a.c().z(stringExtra);
            this.f71735i = deviceContextZ;
            this.f71734g = (SmartBulb) SmartDevice.getSmartDevice(deviceContextZ);
        }
        if (!this.f71761v4) {
            this.f71738k = this.f71743p.d();
        }
        if (this.f71734g != null) {
            this.f71733f = new le.b(this.f71734g, this.f10589a.c().z(stringExtra), this.f71743p.e());
        }
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(getApplicationContext());
        this.f71760v3 = timeZoneInfo.getYear();
        this.f71739m4 = timeZoneInfo.getMonth();
        this.f71740n4 = timeZoneInfo.getDay();
        this.f71748p4 = timeZoneInfo.getDayOfWeek();
        int hour = (timeZoneInfo.getHour() * 60) + timeZoneInfo.getMin();
        this.f71750q4 = 0;
        this.f71752r4 = TpTime.c(hour + 2, x7.i.e());
    }

    @Override // com.tplink.smarthome.ScheduleTimePickerFragment.g
    public void b2(String str, long j11) {
        if (str.equals(this.f71770y2)) {
            this.f71752r4 = TpTime.c(j11, x7.i.e());
        }
    }

    public void handleClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.bulb_schedule_custom_icon_white) {
            Ih();
            return;
        }
        if (id2 == u7.i.bulb_schedule_off_icon_white) {
            Qh();
            return;
        }
        if (id2 == u7.i.bulb_schedule_last_on_icon_white) {
            Oh();
            return;
        }
        if (id2 == u7.i.bulb_schedule_custom_icon) {
            Hh();
            return;
        }
        if (id2 == u7.i.bulb_schedule_circadian_icon) {
            Gh(false);
            return;
        }
        if (id2 == u7.i.bulb_schedule_last_on_icon) {
            Nh();
            return;
        }
        if (id2 == u7.i.bulb_schedule_off_icon) {
            Ph();
            return;
        }
        if (id2 == u7.i.bulb_schedule_preset_icon_0) {
            Rh();
            return;
        }
        if (id2 == u7.i.bulb_schedule_preset_icon_1) {
            Sh();
        } else if (id2 == u7.i.bulb_schedule_preset_icon_2) {
            Th();
        } else if (id2 == u7.i.bulb_schedule_preset_icon_3) {
            Uh();
        }
    }

    public void initView() {
        r.e(f71730y4, "initView...");
        this.f71751r = (Button) findViewById(u7.i.delete_button);
        if (this.f71761v4) {
            getSupportActionBar().setTitle(p.schedule_create_event_title);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeAsUpIndicator(getResources().getDrawable(u7.h.icon_close));
            findViewById(u7.i.button_seperator).setVisibility(8);
            this.f71751r.setVisibility(8);
        } else {
            getSupportActionBar().setTitle(p.schedule_edit_event_title);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeAsUpIndicator(getResources().getDrawable(u7.h.icon_back));
        }
        Button button = (Button) findViewById(u7.i.save_button);
        this.f71749q = button;
        button.setOnClickListener(new b());
        this.f71751r.setOnClickListener(new c());
        this.f71747p3 = (LinearLayout) findViewById(u7.i.schedule_edit_repeat_date);
        ImageView imageView = (ImageView) findViewById(u7.i.on_right_arrow);
        this.V1 = imageView;
        imageView.setOnClickListener(new d());
        ImageView imageView2 = (ImageView) findViewById(u7.i.on_left_arrow);
        this.f71732b2 = imageView2;
        imageView2.setOnClickListener(new e());
        this.M1 = new i(getSupportFragmentManager(), this.f71752r4, this.f71770y2);
        ViewPager viewPager = (ViewPager) findViewById(u7.i.on_time_pager);
        this.f71769y1 = viewPager;
        viewPager.setAdapter(this.M1);
        this.f71769y1.setOnPageChangeListener(new f());
        this.f71769y1.setCurrentItem(1, false);
        this.f71754s4 = (TextView) findViewById(u7.i.error_message);
        this.f71753s = findViewById(u7.i.preset_layout);
        View viewFindViewById = findViewById(u7.i.no_preset_layout);
        this.f71757v = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f71753s.setVisibility(0);
        View viewFindViewById2 = findViewById(u7.i.bulb_schedule_circadian_parent_view);
        if (this.f71734g.isSupportCircadianMode()) {
            viewFindViewById2.setVisibility(0);
        } else {
            viewFindViewById2.setVisibility(8);
        }
        ImageView imageView3 = (ImageView) findViewById(u7.i.bulb_schedule_last_on_icon_white);
        this.f71762w = imageView3;
        imageView3.setOnClickListener(this);
        this.f71759v2.add(this.f71762w);
        ImageView imageView4 = (ImageView) findViewById(u7.i.bulb_schedule_off_icon_white);
        this.f71764x = imageView4;
        imageView4.setOnClickListener(this);
        this.f71759v2.add(this.f71764x);
        ImageView imageView5 = (ImageView) findViewById(u7.i.bulb_schedule_custom_icon_white);
        this.f71768y = imageView5;
        imageView5.setOnClickListener(this);
        this.f71759v2.add(this.f71768y);
        ImageView imageView6 = (ImageView) findViewById(u7.i.bulb_schedule_circadian_icon);
        this.B = imageView6;
        imageView6.setOnClickListener(this);
        this.f71759v2.add(this.B);
        ImageView imageView7 = (ImageView) findViewById(u7.i.bulb_schedule_last_on_icon);
        this.A = imageView7;
        imageView7.setOnClickListener(this);
        this.f71759v2.add(this.A);
        ImageView imageView8 = (ImageView) findViewById(u7.i.bulb_schedule_off_icon);
        this.f71771z = imageView8;
        imageView8.setOnClickListener(this);
        this.f71759v2.add(this.f71771z);
        ImageView imageView9 = (ImageView) findViewById(u7.i.bulb_schedule_custom_icon);
        this.H = imageView9;
        imageView9.setOnClickListener(this);
        this.f71759v2.add(this.H);
        GradientDrawable gradientDrawable = (GradientDrawable) this.H.getBackground();
        this.f71737i2 = gradientDrawable;
        gradientDrawable.setColor(0);
        BulbPreferredStateView bulbPreferredStateView = (BulbPreferredStateView) findViewById(u7.i.bulb_schedule_preset_icon_0);
        this.I = bulbPreferredStateView;
        bulbPreferredStateView.setOnClickListener(this);
        this.I.setIsDrawNumber(false);
        this.I.setIsCircadianMode(false);
        this.I.setColor(ae.a.f(this.f71734g.getDeviceContext(), this.f71734g.getLightPreferredState(0)));
        this.I.setCurrentBrightness(this.f71734g.getLightPreferredState(0).brightness);
        this.f71766x2.add(this.I);
        BulbPreferredStateView bulbPreferredStateView2 = (BulbPreferredStateView) findViewById(u7.i.bulb_schedule_preset_icon_1);
        this.L = bulbPreferredStateView2;
        bulbPreferredStateView2.setOnClickListener(this);
        this.L.setIsDrawNumber(false);
        this.L.setIsCircadianMode(false);
        this.L.setColor(ae.a.f(this.f71734g.getDeviceContext(), this.f71734g.getLightPreferredState(1)));
        this.L.setCurrentBrightness(this.f71734g.getLightPreferredState(1).brightness);
        this.f71766x2.add(this.L);
        BulbPreferredStateView bulbPreferredStateView3 = (BulbPreferredStateView) findViewById(u7.i.bulb_schedule_preset_icon_2);
        this.M = bulbPreferredStateView3;
        bulbPreferredStateView3.setOnClickListener(this);
        this.M.setIsDrawNumber(false);
        this.M.setIsCircadianMode(false);
        this.M.setColor(ae.a.f(this.f71734g.getDeviceContext(), this.f71734g.getLightPreferredState(2)));
        this.M.setCurrentBrightness(this.f71734g.getLightPreferredState(2).brightness);
        this.f71766x2.add(this.M);
        BulbPreferredStateView bulbPreferredStateView4 = (BulbPreferredStateView) findViewById(u7.i.bulb_schedule_preset_icon_3);
        this.P = bulbPreferredStateView4;
        bulbPreferredStateView4.setOnClickListener(this);
        this.P.setIsDrawNumber(false);
        this.P.setIsCircadianMode(false);
        this.P.setColor(ae.a.f(this.f71734g.getDeviceContext(), this.f71734g.getLightPreferredState(3)));
        this.P.setCurrentBrightness(this.f71734g.getLightPreferredState(3).brightness);
        this.f71766x2.add(this.P);
        TextView textView = (TextView) findViewById(u7.i.bulb_schedule_last_on_text_white);
        this.Q = textView;
        this.f71746p2.add(textView);
        TextView textView2 = (TextView) findViewById(u7.i.bulb_schedule_off_text_white);
        this.W = textView2;
        this.f71746p2.add(textView2);
        TextView textView3 = (TextView) findViewById(u7.i.bulb_schedule_custom_text_white);
        this.X = textView3;
        this.f71746p2.add(textView3);
        TextView textView4 = (TextView) findViewById(u7.i.bulb_schedule_circadian_text);
        this.f71744p0 = textView4;
        this.f71746p2.add(textView4);
        TextView textView5 = (TextView) findViewById(u7.i.bulb_schedule_last_on_text);
        this.Z = textView5;
        this.f71746p2.add(textView5);
        TextView textView6 = (TextView) findViewById(u7.i.bulb_schedule_off_text);
        this.Y = textView6;
        this.f71746p2.add(textView6);
        TextView textView7 = (TextView) findViewById(u7.i.bulb_schedule_custom_text);
        this.f71731b1 = textView7;
        this.f71746p2.add(textView7);
        TextView textView8 = (TextView) findViewById(u7.i.bulb_schedule_preset_text_0);
        this.f71736i1 = textView8;
        textView8.setText(this.f71734g.getLightPreferredState(0).brightness + "%");
        this.f71746p2.add(this.f71736i1);
        TextView textView9 = (TextView) findViewById(u7.i.bulb_schedule_preset_text_1);
        this.f71745p1 = textView9;
        textView9.setText(this.f71734g.getLightPreferredState(1).brightness + "%");
        this.f71746p2.add(this.f71745p1);
        TextView textView10 = (TextView) findViewById(u7.i.bulb_schedule_preset_text_2);
        this.f71758v1 = textView10;
        textView10.setText(this.f71734g.getLightPreferredState(2).brightness + "%");
        this.f71746p2.add(this.f71758v1);
        TextView textView11 = (TextView) findViewById(u7.i.bulb_schedule_preset_text_3);
        this.f71765x1 = textView11;
        textView11.setText(this.f71734g.getLightPreferredState(3).brightness + "%");
        this.f71746p2.add(this.f71765x1);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            return;
        }
        if (i11 == SyncLocationDialogFragment.f12206p) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("LBScheduleEditActivity.TAG_INFO_DIALOG_FRAGMENT");
            if (fragmentFindFragmentByTag != null) {
                fragmentFindFragmentByTag.onActivityResult(i11, i12, intent);
                return;
            }
            return;
        }
        if (intent != null) {
            if (i11 == LBChooseLightStateScheduleActivity.P) {
                this.f71756u4 = (LightState) intent.getSerializableExtra("LBChooseLightStateActivity.EXTRA_LIGHTSTATE");
            } else if (i11 == LightPickerActivity.A) {
                this.f71756u4 = LightState.getLightState(LightPickerActivity.xh(intent));
            }
            this.f71755t4.setHue(this.f71756u4.getHue());
            this.f71755t4.setSaturation(this.f71756u4.getSaturation());
            this.f71755t4.setBrightness(this.f71756u4.getBrightness());
            if (this.f71734g.isSupportCircadianMode()) {
                this.f71755t4.setColorTemp(this.f71756u4.getColorTemp());
            } else {
                this.f71755t4.setColorTemp(2700);
            }
            this.f71737i2.setColor(Kh(this.f71755t4.getHue(), this.f71755t4.getSaturation(), this.f71755t4.getBrightness(), this.f71755t4.getColorTemp()));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        Dh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        handleClick(view);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        pn.b.u().n(this);
        setContentView(j.activity_lb_schedule_edit);
        this.f71743p = zd0.c.i();
        initData();
        if (this.f71734g.getLightPreferredState() != null && this.f71734g.getLightPreferredState().size() != 0) {
            initView();
            Yh();
        } else {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f71734g.getDeviceContext();
            deviceContextImpl.setDeviceState(null);
            this.f10589a.c().getDiscoveryManager().z(deviceContextImpl);
            hh();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        pn.b.u().s(this);
        fh("ScheduleEditActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    public void onEventMainThread(pn.c cVar) {
        onActivityResult(cVar.b(), cVar.c(), cVar.a());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    class f implements ViewPager.OnPageChangeListener {
        f() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            int currentItem = LBScheduleEditActivity.this.f71769y1.getCurrentItem();
            if (currentItem > 0) {
                LBScheduleEditActivity.this.f71732b2.setVisibility(0);
            } else {
                LBScheduleEditActivity.this.f71732b2.setVisibility(4);
            }
            if (currentItem < 2) {
                LBScheduleEditActivity.this.V1.setVisibility(0);
            } else {
                LBScheduleEditActivity.this.V1.setVisibility(4);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (i11 == 0 || i11 == 2) {
                LBScheduleEditActivity.this.Eh();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }
}
