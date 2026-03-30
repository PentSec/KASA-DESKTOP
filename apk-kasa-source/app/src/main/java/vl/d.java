package vl;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.router.iotrouter.xml.ControlCategory;
import com.tplinkra.router.iotrouter.xml.DeviceControl;
import com.tplinkra.router.iotrouter.xml.DeviceProperties;
import com.tplinkra.router.iotrouter.xml.Rule;
import com.tplinkra.router.iotrouter.xml.RuleAction;
import com.tplinkra.router.iotrouter.xml.RuleCondition;
import com.tplinkra.router.iotrouter.xml.RuleSchedule;
import com.tplinkra.scenes.impl.IOTScene;
import java.util.ArrayList;
import java.util.List;
import u7.p;

/* JADX INFO: compiled from: RuleBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements vl.a<d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f91631i = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RouterRuleType f91632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f91633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f91634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f91635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RuleSchedule f91636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f91637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RuleCondition f91638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RuleAction f91639h;

    /* JADX INFO: compiled from: RuleBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f91640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f91641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f91642c;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f91642c = iArr;
            try {
                iArr[RouterRuleType.CONTROL_LIGHTING_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91642c[RouterRuleType.TIMER_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91642c[RouterRuleType.SCENE_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DeviceType.values().length];
            f91641b = iArr2;
            try {
                iArr2[DeviceType.CONTACT_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f91641b[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f91641b[DeviceType.DOOR_LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[Schedule.TimeOption.values().length];
            f91640a = iArr3;
            try {
                iArr3[Schedule.TimeOption.TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f91640a[Schedule.TimeOption.SUNRISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f91640a[Schedule.TimeOption.SUNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private void f() {
        RuleCondition ruleCondition = this.f91638g;
        if (ruleCondition == null || ruleCondition.getDeviceProperties() == null) {
            return;
        }
        List<DeviceProperties> deviceProperties = this.f91638g.getDeviceProperties();
        for (DeviceProperties deviceProperties2 : deviceProperties) {
            if (deviceProperties2.getDeviceControl() != null && ControlCategory.CONTROL_SUNSETSUNRISE.equals(deviceProperties2.getDeviceControl().getCategory())) {
                deviceProperties.remove(deviceProperties2);
            }
        }
        if (deviceProperties.isEmpty()) {
            this.f91638g = null;
        }
    }

    private void n(Schedule.TimeOption timeOption, String str) {
        ArrayList arrayList = new ArrayList();
        DeviceProperties deviceProperties = new DeviceProperties();
        arrayList.add(deviceProperties);
        deviceProperties.setDeviceUid(str + "_9545_5_A1:A1:A1:A1:A1_0");
        DeviceControl deviceControl = new DeviceControl();
        Schedule.TimeOption timeOption2 = Schedule.TimeOption.SUNSET;
        if (timeOption == timeOption2) {
            deviceControl.setStatus(Integer.valueOf(timeOption2.getValue()));
        } else {
            Schedule.TimeOption timeOption3 = Schedule.TimeOption.SUNRISE;
            if (timeOption != timeOption3) {
                r.b(f91631i, "Incorrect TimeOption used for Sunset, Sunrise");
                return;
            }
            deviceControl.setStatus(Integer.valueOf(timeOption3.getValue()));
        }
        deviceControl.setStatusFlag(1);
        deviceControl.setCategory(ControlCategory.CONTROL_SUNSETSUNRISE);
        deviceProperties.setDeviceControl(deviceControl);
        RuleCondition ruleCondition = new RuleCondition();
        this.f91638g = ruleCondition;
        ruleCondition.setDeviceProperties(arrayList);
    }

    @Override // vl.a
    public RouterRuleType a() {
        return this.f91632a;
    }

    public d c(Rule rule) {
        if (rule != null) {
            setName(rule.getRuleName()).s(rule.getSchedule()).t(rule.getSuspend()).m(rule.getCondition()).g(rule.getAction()).b(RouterRuleType.getRuleTypeFrom(rule)).k(rule.getCloudRuleId()).l(rule.getCloudSceneMap());
        }
        return this;
    }

    @NonNull
    public Rule d() {
        Rule rule = new Rule();
        rule.setRuleName(this.f91634c);
        rule.setSuspend(this.f91635d);
        rule.setSchedule(this.f91636e);
        rule.setCloudSceneMap(this.f91637f);
        rule.setCondition(this.f91638g);
        rule.setAction(this.f91639h);
        rule.setCloudRuleId(this.f91633b);
        Boolean bool = Boolean.FALSE;
        rule.setNotifyMobileApp(bool);
        rule.setSuspend(bool);
        return rule;
    }

    @Nullable
    public String e(com.tplink.hellotp.features.rules.d dVar, Context context) {
        IOTScene iOTSceneK;
        Rule ruleD = d();
        int i11 = a.f91642c[this.f91632a.ordinal()];
        if (i11 == 1) {
            DeviceContext deviceContextJ = dVar.j(ruleD);
            if (deviceContextJ == null) {
                return "";
            }
            String deviceAlias = deviceContextJ.getDeviceAlias();
            String string = context.getResources().getString(p.smart_action_set_name_sensor, deviceAlias);
            return string.length() > 32 ? deviceAlias : string;
        }
        if (i11 != 2) {
            if (i11 != 3 || (iOTSceneK = dVar.k(ruleD)) == null) {
                return "";
            }
            String alias = iOTSceneK.getAlias();
            String string2 = context.getResources().getString(p.smart_action_set_name_rule, alias);
            return string2.length() > 32 ? alias : string2;
        }
        DeviceContext deviceContextJ2 = dVar.j(ruleD);
        if (deviceContextJ2 == null) {
            return "";
        }
        String deviceAlias2 = deviceContextJ2.getDeviceAlias();
        String string3 = context.getResources().getString(p.smart_action_set_name_timer, deviceAlias2);
        return string3.length() > 32 ? deviceAlias2 : string3;
    }

    public d g(RuleAction ruleAction) {
        this.f91639h = ruleAction;
        return this;
    }

    @Override // vl.a
    public String getName() {
        return this.f91634c;
    }

    public void h(DeviceContext deviceContext, RouterRuleType routerRuleType) {
        ArrayList arrayList = new ArrayList();
        DeviceProperties deviceProperties = new DeviceProperties();
        arrayList.add(deviceProperties);
        deviceProperties.setDeviceUid(deviceContext.getDeviceId());
        DeviceControl deviceControl = new DeviceControl();
        deviceControl.setCategory(ControlCategory.CONTROL_ON_OFF);
        int i11 = a.f91642c[routerRuleType.ordinal()];
        if (i11 == 1) {
            deviceControl.setConfig(1);
        } else if (i11 == 2) {
            deviceControl.setConfig(0);
        }
        deviceProperties.setDeviceControl(deviceControl);
        if (this.f91639h == null) {
            this.f91639h = new RuleAction();
        }
        this.f91639h.setDeviceProperties(arrayList);
    }

    public void i(int i11) {
        RuleAction ruleAction = this.f91639h;
        if (ruleAction == null || ruleAction.getDeviceProperties() == null || this.f91639h.getDeviceProperties().get(0) == null || this.f91639h.getDeviceProperties().get(0).getDeviceControl() == null) {
            return;
        }
        this.f91639h.getDeviceProperties().get(0).getDeviceControl().setActionLifetime(Integer.valueOf(i11));
    }

    public void j(int i11) {
        RuleAction ruleAction = this.f91639h;
        if (ruleAction == null || ruleAction.getDeviceProperties() == null || this.f91639h.getDeviceProperties().get(0) == null || this.f91639h.getDeviceProperties().get(0).getDeviceControl() == null) {
            return;
        }
        this.f91639h.getDeviceProperties().get(0).getDeviceControl().setActionVettingTime(Integer.valueOf(i11));
    }

    public d k(Long l11) {
        this.f91633b = l11;
        return this;
    }

    public d l(Long l11) {
        this.f91637f = l11;
        return this;
    }

    public d m(RuleCondition ruleCondition) {
        this.f91638g = ruleCondition;
        return this;
    }

    public void o(DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        DeviceProperties deviceProperties = new DeviceProperties();
        arrayList.add(deviceProperties);
        deviceProperties.setDeviceUid(deviceContext.getDeviceId());
        DeviceControl deviceControl = new DeviceControl();
        int i11 = a.f91641b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        if (i11 == 1) {
            deviceControl.setCategory(ControlCategory.CONTROL_OPEN_CLOSE);
            deviceControl.setStatus(1);
        } else if (i11 == 2) {
            deviceControl.setCategory(ControlCategory.CONTROL_ID_MOTION);
            deviceControl.setStatus(1);
        } else if (i11 != 3) {
            deviceControl.setCategory(ControlCategory.CONTROL_ON_OFF);
            deviceControl.setStatus(1);
        } else {
            deviceControl.setCategory(ControlCategory.CONTROL_DOOR_LOCK);
            deviceControl.setStatus(0);
        }
        deviceProperties.setDeviceControl(deviceControl);
        if (this.f91638g == null) {
            this.f91638g = new RuleCondition();
        }
        this.f91638g.setDeviceProperties(arrayList);
    }

    @Override // vl.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public d b(RouterRuleType routerRuleType) {
        this.f91632a = routerRuleType;
        return this;
    }

    @Override // vl.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public d setName(String str) {
        this.f91634c = str;
        return this;
    }

    public void r(Schedule schedule, String str) {
        ArrayList arrayList = new ArrayList(schedule.getWday());
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            sb2.append(Integer.toBinaryString(((Integer) arrayList.get(i11)).intValue()));
        }
        try {
            Integer numValueOf = Integer.valueOf(Integer.parseInt(sb2.reverse().toString(), 2));
            if (this.f91636e == null) {
                this.f91636e = new RuleSchedule();
            }
            this.f91636e.setDaysOfWeek(numValueOf);
            this.f91636e.setEnabled(Boolean.TRUE);
            int i12 = a.f91640a[schedule.getTimeOption().ordinal()];
            if (i12 == 1) {
                this.f91636e.setStartTime(schedule.getMin());
                this.f91636e.setEndTime(Integer.valueOf(schedule.getMin().intValue() + 1));
                f();
            } else if (i12 == 2) {
                this.f91636e.setStartTime(1);
                this.f91636e.setEndTime(1440);
                n(Schedule.TimeOption.SUNRISE, str);
            } else {
                if (i12 != 3) {
                    return;
                }
                this.f91636e.setStartTime(1);
                this.f91636e.setEndTime(1440);
                n(Schedule.TimeOption.SUNSET, str);
            }
        } catch (NumberFormatException e11) {
            r.b(f91631i, Log.getStackTraceString(e11));
        }
    }

    @Override // vl.a
    public void reset() {
        setName(null);
        t(null);
        s(null);
        l(null);
        m(null);
        g(null);
        k(null);
    }

    public d s(RuleSchedule ruleSchedule) {
        this.f91636e = ruleSchedule;
        return this;
    }

    public d t(Boolean bool) {
        this.f91635d = bool;
        return this;
    }
}
