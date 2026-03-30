package com.tplink.hellotp.features.activitycenterold.setting.builder;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.google.gson.JsonSyntaxException;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.devicepicker.NotificationPickerActivity;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.SetNameFragment;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.notifications.model.NotificationSettingSchedule;
import com.tplinkra.notifications.model.ThrottleSettings;
import java.util.List;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SettingBuildingStepFragment extends TPFragment implements yl.a {
    public static final String W = "SettingBuildingStepFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Toolbar f11973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ButtonPlus f11974g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RouterRuleType f11976k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private yl.b f11977o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceImageResolver f11978p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.tplink.hellotp.features.activitycenterold.setting.builder.e f11979q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<zl.b> f11980r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11981s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f11982v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private aa.e f11985y;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListView f11975i = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11983w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Schedule[] f11984x = new Schedule[2];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ThrottleSettings f11986z = new ThrottleSettings();
    private boolean A = false;
    private int B = pn.a.a();
    private AdapterView.OnItemClickListener H = new c();
    private View.OnClickListener I = new d();
    private CompoundButton.OnCheckedChangeListener L = new e();
    private CompoundButton.OnCheckedChangeListener M = new f();
    private View.OnClickListener P = new g();
    private View.OnClickListener Q = new h();

    class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NotificationSettingSchedule f11987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.tplink.hellotp.features.activitycenterold.setting.builder.a f11988b;

        a(NotificationSettingSchedule notificationSettingSchedule, com.tplink.hellotp.features.activitycenterold.setting.builder.a aVar) {
            this.f11987a = notificationSettingSchedule;
            this.f11988b = aVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            NotificationSettingSchedule notificationSettingSchedule = this.f11987a;
            if (notificationSettingSchedule != null && Utils.O(notificationSettingSchedule.getEnabled(), false)) {
                SettingBuildingStepFragment.this.f11979q.h();
            }
            if (this.f11988b.k() == null) {
                SettingBuildingStepFragment.this.me(false);
            }
            if (!Utils.O(this.f11988b.k().getEnabled(), false)) {
                SettingBuildingStepFragment.this.f11979q.m();
            }
            SettingBuildingStepFragment.this.f11975i.removeOnLayoutChangeListener(this);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SettingBuildingStepFragment.this.f11977o != null) {
                SettingBuildingStepFragment.this.f11977o.L();
            }
        }
    }

    class c implements AdapterView.OnItemClickListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (view.isEnabled()) {
                SettingBuildingStepFragment.this.f11981s = i11;
                SettingBuildingStepFragment settingBuildingStepFragment = SettingBuildingStepFragment.this;
                settingBuildingStepFragment.Fe(settingBuildingStepFragment.f11982v, ((zl.b) SettingBuildingStepFragment.this.f11980r.get(i11)).d());
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SettingBuildingStepFragment.this.f11977o != null) {
                SettingBuildingStepFragment.this.f11977o.K();
            }
        }
    }

    class e extends com.tplink.hellotp.ui.e {
        e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            SettingBuildingStepFragment.this.f11981s = 1;
            if (SettingBuildingStepFragment.this.pe()) {
                int id2 = compoundButton.getId();
                if (id2 == u7.i.radio_detail) {
                    if (SettingBuildingStepFragment.this.f11983w) {
                        SettingBuildingStepFragment.this.ve(true);
                    } else {
                        SettingBuildingStepFragment.this.ve(false);
                        NotificationPickerActivity.vh(SettingBuildingStepFragment.this.getActivity(), RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE);
                    }
                    SettingBuildingStepFragment settingBuildingStepFragment = SettingBuildingStepFragment.this;
                    settingBuildingStepFragment.le(settingBuildingStepFragment.f11984x);
                } else if (id2 == u7.i.radio_always) {
                    SettingBuildingStepFragment.this.ve(true);
                    SettingBuildingStepFragment.this.le(null);
                }
                SettingBuildingStepFragment.this.f11979q.notifyDataSetChanged();
            }
        }
    }

    class f extends com.tplink.hellotp.ui.e {
        f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int id2 = compoundButton.getId();
            if (id2 == u7.i.radio_always) {
                SettingBuildingStepFragment.this.me(true);
            } else if (id2 == u7.i.radio_detail) {
                SettingBuildingStepFragment.this.me(false);
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NotificationPickerActivity.wh(SettingBuildingStepFragment.this.getActivity(), RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE, SettingBuildingStepFragment.this.f11984x[0], SettingBuildingStepFragment.this.f11984x[1]);
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r.a(SettingBuildingStepFragment.W, "editing notification name");
            SetNameFragment setNameFragmentZc = SetNameFragment.Zc();
            FragmentManager fragmentManager = SettingBuildingStepFragment.this.getFragmentManager();
            setNameFragmentZc.w3(SettingBuildingStepFragment.this.f11977o);
            SettingBuildingStepFragment settingBuildingStepFragment = SettingBuildingStepFragment.this;
            setNameFragmentZc.setTargetFragment(settingBuildingStepFragment, settingBuildingStepFragment.B);
            setNameFragmentZc.show(fragmentManager, SetNameFragment.f20264g);
        }
    }

    static /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11997a;

        static {
            int[] iArr = new int[RuleBuildingType.values().length];
            f11997a = iArr;
            try {
                iArr[RuleBuildingType.RULE_BUILDING_STEP_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11997a[RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void De() {
        Toolbar toolbar = this.f11973f;
        if (toolbar != null) {
            toolbar.setNavigationIcon(u7.h.icon_back);
            if (this.A) {
                this.f11973f.setTitle(getString(p.notification_edit_notification_title));
            } else {
                this.f11973f.setTitle(vl.b.d(this.f11976k));
            }
            this.f11973f.setNavigationOnClickListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fe(String str, RuleBuildingType ruleBuildingType) {
        if (TextUtils.isEmpty(str)) {
            NotificationPickerActivity.th(getActivity(), ruleBuildingType);
        } else {
            NotificationPickerActivity.uh(getActivity(), ruleBuildingType, str, 0L, this.f11976k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r2v3, types: [zl.b] */
    private void Ke(Intent intent) {
        String string;
        String str;
        ?? r12;
        Drawable drawable;
        String strD;
        Drawable drawable2;
        String strF;
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        RuleBuildingType ruleBuildingTypeD = this.f11980r.get(this.f11981s).d();
        zl.b bVar = this.f11980r.get(this.f11981s);
        int i11 = u7.h.icon_edit_blue;
        int i12 = i.f11997a[ruleBuildingTypeD.ordinal()];
        String str2 = null;
        str2 = null;
        Drawable drawable3 = null;
        str2 = null;
        if (i12 == 1) {
            try {
                DeviceContext deviceContext = (DeviceContext) JsonUtils.c(intent.getExtras().getString("EXTRA_SELECTED_DEVICE_DATA"), DeviceContextImpl.class);
                this.f11982v = deviceContext.getDeviceId();
                String string2 = intent.getExtras().getString("EXTRA_NOTIFICATION_ITEM_TITLE");
                try {
                    string = getString(intent.getExtras().getInt("EXTRA_RULE_ITEM_DETAIL"));
                } catch (JsonSyntaxException | IndexOutOfBoundsException e11) {
                    e = e11;
                    string = null;
                    str2 = string2;
                    str = string;
                    r.b(W, e.getMessage());
                    r12 = str;
                    bVar.m(str2);
                    bVar.l(string);
                    bVar.j(i11);
                    bVar.k(r12);
                    this.f11979q.a(this.f11980r);
                    ve(this.f11979q.f());
                }
                try {
                    string = string.replace("\n", SSLClient.WHITE_SPACE);
                    StateListDrawable stateListDrawableA = this.f11978p.a(deviceContext);
                    fe(deviceContext);
                    je(deviceContext);
                    if (DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType())) {
                        this.f11980r.get(this.f11981s + 1).n(true);
                    } else {
                        this.f11980r.get(this.f11981s + 1).n(false);
                    }
                    str2 = string2;
                    r12 = stateListDrawableA;
                } catch (JsonSyntaxException | IndexOutOfBoundsException e12) {
                    e = e12;
                    str2 = string2;
                    str = null;
                    r.b(W, e.getMessage());
                    r12 = str;
                }
            } catch (JsonSyntaxException | IndexOutOfBoundsException e13) {
                e = e13;
                string = null;
            }
        } else if (i12 != 2) {
            string = null;
            r12 = 0;
        } else {
            try {
                Schedule schedule = (Schedule) JsonUtils.c(intent.getExtras().getString("EXTRA_KEY_FROM_SCHEDULE"), Schedule.class);
                Schedule schedule2 = (Schedule) JsonUtils.c(intent.getExtras().getString("EXTRA_KEY_TO_SCHEDULE"), Schedule.class);
                Schedule[] scheduleArr = this.f11984x;
                scheduleArr[0] = schedule;
                scheduleArr[1] = schedule2;
                strF = this.f11985y.f(schedule, schedule2);
                try {
                    strD = zl.c.d(getActivity(), schedule.getWday());
                } catch (JsonSyntaxException e14) {
                    e = e14;
                    strD = null;
                    str2 = strF;
                    drawable = null;
                }
            } catch (JsonSyntaxException e15) {
                e = e15;
                drawable = null;
                strD = null;
            }
            try {
                drawable3 = ContextCompat.getDrawable(getContext(), u7.h.icon_timer_blue);
                le(this.f11984x);
                this.f11983w = true;
                drawable2 = drawable3;
                str2 = strF;
            } catch (JsonSyntaxException e16) {
                e = e16;
                Drawable drawable4 = drawable3;
                str2 = strF;
                drawable = drawable4;
                r.b(W, e.getMessage());
                drawable2 = drawable;
            }
            string = strD;
            r12 = drawable2;
        }
        bVar.m(str2);
        bVar.l(string);
        bVar.j(i11);
        bVar.k(r12);
        this.f11979q.a(this.f11980r);
        ve(this.f11979q.f());
    }

    private void fe(DeviceContext deviceContext) {
        yl.b bVar = this.f11977o;
        if (bVar == null || !(bVar.getBuilder() instanceof com.tplink.hellotp.features.activitycenterold.setting.builder.a)) {
            return;
        }
        ((com.tplink.hellotp.features.activitycenterold.setting.builder.a) this.f11977o.getBuilder()).m(deviceContext);
    }

    private void je(DeviceContext deviceContext) {
        yl.b bVar = this.f11977o;
        if (bVar == null || !(bVar.getBuilder() instanceof com.tplink.hellotp.features.activitycenterold.setting.builder.a)) {
            return;
        }
        ((com.tplink.hellotp.features.activitycenterold.setting.builder.a) this.f11977o.getBuilder()).n(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le(Schedule[] scheduleArr) {
        yl.b bVar = this.f11977o;
        if (bVar == null || !(bVar.getBuilder() instanceof com.tplink.hellotp.features.activitycenterold.setting.builder.a)) {
            return;
        }
        ((com.tplink.hellotp.features.activitycenterold.setting.builder.a) this.f11977o.getBuilder()).t(scheduleArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me(boolean z11) {
        yl.b bVar = this.f11977o;
        if (bVar == null || !(bVar.getBuilder() instanceof com.tplink.hellotp.features.activitycenterold.setting.builder.a)) {
            return;
        }
        com.tplink.hellotp.features.activitycenterold.setting.builder.a aVar = (com.tplink.hellotp.features.activitycenterold.setting.builder.a) this.f11977o.getBuilder();
        this.f11986z.setEnabled(Boolean.valueOf(z11));
        aVar.u(this.f11986z);
    }

    private void ne() {
        if (getArguments() == null || !getArguments().containsKey("EXTRA_KEY_IS_EDIT_MODE")) {
            return;
        }
        this.A = getArguments().getBoolean("EXTRA_KEY_IS_EDIT_MODE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean pe() {
        yl.b bVar = this.f11977o;
        return (bVar == null || !(bVar.getBuilder() instanceof com.tplink.hellotp.features.activitycenterold.setting.builder.a) || ((com.tplink.hellotp.features.activitycenterold.setting.builder.a) this.f11977o.getBuilder()).f() == null) ? false : true;
    }

    public static SettingBuildingStepFragment re(boolean z11) {
        Bundle bundle = new Bundle();
        SettingBuildingStepFragment settingBuildingStepFragment = new SettingBuildingStepFragment();
        bundle.putBoolean("EXTRA_KEY_IS_EDIT_MODE", z11);
        settingBuildingStepFragment.setArguments(bundle);
        return settingBuildingStepFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve(boolean z11) {
        this.f11974g.setEnabled(z11);
        this.f11974g.setBackgroundColor(z11 ? getResources().getColor(u7.f.theme_lt_blue) : getResources().getColor(u7.f.pinkish_grey));
    }

    private void xe() {
        yl.b bVar = this.f11977o;
        if (bVar == null || !(bVar.getBuilder() instanceof com.tplink.hellotp.features.activitycenterold.setting.builder.a)) {
            return;
        }
        com.tplink.hellotp.features.activitycenterold.setting.builder.a aVar = (com.tplink.hellotp.features.activitycenterold.setting.builder.a) this.f11977o.getBuilder();
        zl.b bVar2 = this.f11980r.get(0);
        wd.a aVarA = wd.a.a(aVar.g(), this.f11978p);
        bVar2.m(aVarA.e());
        bVar2.l(getString(aVarA.n()).replace("\n", SSLClient.WHITE_SPACE));
        int i11 = u7.h.icon_edit_blue;
        bVar2.j(i11);
        bVar2.k(this.f11978p.a(aVar.g()));
        if (DeviceRegistry.IOT_CAMERA.equals(aVar.g().getDeviceType())) {
            this.f11980r.get(this.f11981s + 1).n(true);
        }
        NotificationSettingSchedule notificationSettingScheduleI = aVar.i();
        if (notificationSettingScheduleI != null && Utils.O(notificationSettingScheduleI.getEnabled(), false)) {
            this.f11984x = this.f11985y.e(notificationSettingScheduleI);
            this.f11983w = true;
            zl.b bVar3 = this.f11980r.get(1);
            aa.e eVar = this.f11985y;
            Schedule[] scheduleArr = this.f11984x;
            bVar3.m(eVar.f(scheduleArr[0], scheduleArr[1]));
            bVar3.l(zl.c.d(getActivity(), this.f11984x[0].getWday()));
            bVar3.k(ContextCompat.getDrawable(getContext(), u7.h.icon_timer_blue));
            bVar3.j(i11);
        }
        this.f11980r.get(3).m(aVar.h().getAlias());
        this.f11979q.notifyDataSetChanged();
        this.f11975i.addOnLayoutChangeListener(new a(notificationSettingScheduleI, aVar));
    }

    @Override // yl.a
    public int K() {
        return u7.i.button_complete;
    }

    @Override // yl.a
    public String f() {
        return W;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        yl.b bVar;
        super.onActivityResult(i11, i12, intent);
        r.a(W, " on Activity Result");
        if (i11 == this.B && i12 == -1 && (bVar = this.f11977o) != null && (bVar.getBuilder() instanceof com.tplink.hellotp.features.activitycenterold.setting.builder.a)) {
            this.f11980r.get(3).m(((com.tplink.hellotp.features.activitycenterold.setting.builder.a) this.f11977o.getBuilder()).getName());
            this.f11979q.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        pn.b.u().n(this);
        ne();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_rule_building_steps, viewGroup, false);
        this.f11976k = RouterRuleType.NOTIFICATION_RULE;
        this.f11977o.getBuilder().b(this.f11976k);
        this.f11978p = new DeviceImageResolver(PortraitManager.D(getActivity()), getResources(), getActivity());
        this.f11985y = new aa.e(this.f21517a.c(), this.f11978p, getActivity());
        this.f11973f = (Toolbar) this.f21518b.findViewById(u7.i.toolbar);
        De();
        ButtonPlus buttonPlus = (ButtonPlus) this.f21518b.findViewById(u7.i.button_complete);
        this.f11974g = buttonPlus;
        buttonPlus.setOnClickListener(this.I);
        ListView listView = (ListView) this.f21518b.findViewById(u7.i.listview);
        this.f11975i = listView;
        listView.setOnItemClickListener(this.H);
        this.f11980r = vl.b.a(this.f11976k, this.A);
        com.tplink.hellotp.features.activitycenterold.setting.builder.e eVar = new com.tplink.hellotp.features.activitycenterold.setting.builder.e(this.f11980r, getActivity());
        this.f11979q = eVar;
        eVar.j(this.L);
        this.f11979q.n(this.M);
        this.f11979q.l(this.P);
        this.f11979q.i(this.Q);
        this.f11975i.setAdapter((ListAdapter) this.f11979q);
        if (this.A) {
            xe();
        } else {
            ve(false);
            me(true);
        }
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        pn.b.u().s(this);
    }

    public void onEventMainThread(pn.c cVar) {
        int iB = cVar.b();
        int iC = cVar.c();
        Intent intentA = cVar.a();
        if (iB == NotificationPickerActivity.f15265f && iC == -1) {
            Ke(intentA);
        }
    }

    @Override // yl.a
    public void w3(yl.b bVar) {
        this.f11977o = bVar;
    }
}
