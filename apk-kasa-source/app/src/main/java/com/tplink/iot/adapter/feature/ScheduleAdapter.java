package com.tplink.iot.adapter.feature;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.u0;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.iot.devices.lightstrip.widget.LightStripTintView;
import com.tplink.iot.widget.colorbulb.SmallBulbTintView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libbaseui.base.widget.WeekdayView;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import com.tplink.smarthome.model.TpTime;
import java.util.ArrayList;
import java.util.List;
import uo.i;

/* JADX INFO: loaded from: classes4.dex */
public class ScheduleAdapter extends RecyclerView.Adapter<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ScheduleRuleBean> f24018a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f24019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Animation f24020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BaseALIoTDevice f24021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24024g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f24025i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f24026k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private f f24027o;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRuleBean f24028a;

        a(ScheduleRuleBean scheduleRuleBean) {
            this.f24028a = scheduleRuleBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ScheduleAdapter.this.f24027o != null) {
                ScheduleAdapter.this.f24027o.i5(this.f24028a);
            }
        }
    }

    class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRuleBean f24030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24031b;

        b(ScheduleRuleBean scheduleRuleBean, int i11) {
            this.f24030a = scheduleRuleBean;
            this.f24031b = i11;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ScheduleAdapter.this.x(view, this.f24030a, this.f24031b);
            return true;
        }
    }

    class c implements TPSwitchCompat.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRuleBean f24033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f24035c;

        c(ScheduleRuleBean scheduleRuleBean, int i11, e eVar) {
            this.f24033a = scheduleRuleBean;
            this.f24034b = i11;
            this.f24035c = eVar;
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                this.f24033a.setEnable(z11);
                if (ScheduleAdapter.this.f24027o != null) {
                    if (m.i()) {
                        ScheduleAdapter.this.f24027o.ff(this.f24033a, this.f24034b);
                    } else {
                        ScheduleAdapter.this.f24027o.td(this.f24033a);
                    }
                    i.P(ScheduleAdapter.this.f24026k, z11);
                    this.f24035c.f24054v.setAlpha(!z11 ? 0.45f : 1.0f);
                    this.f24035c.f24055w.setAlpha(z11 ? 1.0f : 0.45f);
                }
            }
        }
    }

    class d implements c1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduleRuleBean f24037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24038b;

        d(ScheduleRuleBean scheduleRuleBean, int i11) {
            this.f24037a = scheduleRuleBean;
            this.f24038b = i11;
        }

        @Override // com.tplink.iot.Utils.c1.d
        public void a(View view, int i11) {
            this.f24037a.setDeleting(true);
            ScheduleAdapter.this.notifyItemChanged(this.f24038b);
            if (ScheduleAdapter.this.f24027o != null) {
                ScheduleAdapter.this.f24027o.Q8(this.f24037a);
            }
        }
    }

    class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SmallBulbTintView f24040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LightStripTintView f24041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f24042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f24043d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f24044e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f24045f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        WeekdayView f24046g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        TPSwitchCompat f24047i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        ImageView f24048k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        View f24049o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        TextView f24050p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        ImageView f24051q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        View f24052r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        View f24053s;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        View f24054v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        View f24055w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        TextView f24056x;

        public e(View view) {
            super(view);
            this.f24040a = (SmallBulbTintView) view.findViewById(R.id.iv_color_bulb);
            this.f24041b = (LightStripTintView) view.findViewById(R.id.iv_light_strip_tint);
            this.f24042c = (ImageView) view.findViewById(R.id.iv_device_image);
            this.f24043d = (TextView) view.findViewById(R.id.tv_status_type);
            this.f24044e = (TextView) view.findViewById(R.id.tv_time);
            this.f24045f = (TextView) view.findViewById(R.id.tv_day_tips);
            this.f24046g = (WeekdayView) view.findViewById(R.id.weekday_view);
            this.f24047i = (TPSwitchCompat) view.findViewById(R.id.switch_button);
            this.f24048k = (ImageView) view.findViewById(R.id.iv_delete_item);
            this.f24049o = view.findViewById(R.id.view_cover);
            this.f24050p = (TextView) view.findViewById(R.id.tv_sunrise_sunset_time);
            this.f24051q = (ImageView) view.findViewById(R.id.image_schedule_time);
            this.f24053s = view.findViewById(R.id.layout_sunrise_sunset);
            this.f24054v = view.findViewById(R.id.ll_status);
            this.f24055w = view.findViewById(R.id.ll_schedule_content);
            this.f24052r = view.findViewById(R.id.layout_regular_time);
            this.f24056x = (TextView) view.findViewById(R.id.text_schedule_period);
        }

        public void l() {
            this.f24040a.setVisibility(8);
            this.f24041b.setVisibility(8);
            this.f24042c.setVisibility(8);
        }

        public void m(boolean z11) {
            if (z11) {
                this.f24048k.setVisibility(0);
                this.f24048k.startAnimation(ScheduleAdapter.this.f24020c);
                this.f24047i.setVisibility(8);
                this.f24049o.setVisibility(0);
                return;
            }
            this.f24048k.clearAnimation();
            this.f24048k.setVisibility(8);
            this.f24047i.setVisibility(0);
            this.f24049o.setVisibility(8);
        }
    }

    public ScheduleAdapter(Activity activity, BaseALIoTDevice baseALIoTDevice, boolean z11, boolean z12, boolean z13, String str, String str2) {
        this.f24019b = activity;
        this.f24020c = AnimationUtils.loadAnimation(activity, R.anim.anim_common_roate);
        this.f24026k = str2;
        this.f24021d = baseALIoTDevice;
        this.f24022e = z11;
        this.f24023f = z12;
        this.f24024g = z13;
        this.f24025i = str;
    }

    private boolean r(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALIoTDevice) {
            return ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.BRIGHTNESS);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(View view, ScheduleRuleBean scheduleRuleBean, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f24019b.getString(R.string.common_delete).toUpperCase());
        c1 c1Var = new c1(this.f24019b, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f24019b.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new d(scheduleRuleBean, i11));
        c1Var.j(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ScheduleRuleBean> list = this.f24018a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String q(Context context, int i11, RuleTimeType ruleTimeType) {
        if (i11 == 0) {
            return ruleTimeType == RuleTimeType.SUNRISE ? context.getString(R.string.schedule_at_sunrise) : ruleTimeType == RuleTimeType.SUNSET ? context.getString(R.string.schedule_at_sunset) : "";
        }
        String string = context.getString(i11 < 0 ? R.string.text_before : R.string.text_after);
        int iAbs = Math.abs(i11);
        int i12 = (iAbs / 60) % 6;
        int i13 = iAbs % 60;
        if (i12 == 0) {
            return i13 + SSLClient.WHITE_SPACE + context.getString(R.string.plug_time_unit_min) + SSLClient.WHITE_SPACE + string;
        }
        int i14 = R.string.plug_time_unit_hrs;
        if (i13 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append(SSLClient.WHITE_SPACE);
            if (i12 == 1) {
                i14 = R.string.common_hr;
            }
            sb2.append(context.getString(i14));
            sb2.append(SSLClient.WHITE_SPACE);
            sb2.append(string);
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i12);
        sb3.append(SSLClient.WHITE_SPACE);
        if (i12 == 1) {
            i14 = R.string.common_hr;
        }
        sb3.append(context.getString(i14));
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(i13);
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(context.getString(R.string.plug_time_unit_min));
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(string);
        return sb3.toString();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull e eVar, @SuppressLint({"RecyclerView"}) int i11) {
        ScheduleRuleBean scheduleRuleBean = this.f24018a.get(i11);
        eVar.m(scheduleRuleBean.isDeleting());
        DesiredStatesBean desiredStates = scheduleRuleBean.getDesiredStates();
        boolean z11 = desiredStates != null && desiredStates.isOn();
        boolean z12 = desiredStates != null && desiredStates.isAuto();
        eVar.f24043d.setTextColor(z11 ? this.f24019b.getResources().getColor(R.color.common_iot_main_blue) : this.f24019b.getResources().getColor(R.color.color_999999));
        String string = this.f24019b.getString(R.string.common_off);
        eVar.l();
        BaseALIoTDevice baseALIoTDevice = this.f24021d;
        if (baseALIoTDevice == null || !baseALIoTDevice.isTapoBulb()) {
            BaseALIoTDevice baseALIoTDevice2 = this.f24021d;
            if (baseALIoTDevice2 == null || !baseALIoTDevice2.isTapoEnergy()) {
                eVar.f24042c.setVisibility(0);
                eVar.f24043d.setTextColor(this.f24019b.getResources().getColor(R.color.schedule_action_color));
                int i12 = R.drawable.ic_power_on_small;
                int i13 = R.string.device_on_uppercase;
                if (desiredStates != null) {
                    Activity activity = this.f24019b;
                    if (!desiredStates.isOn()) {
                        i13 = R.string.device_off_uppercase;
                    }
                    String string2 = activity.getString(i13);
                    if (r(this.f24021d)) {
                        int brightness = desiredStates.getBrightness();
                        if (desiredStates.isOn()) {
                            eVar.f24042c.setImageResource(R.drawable.shape_preset_circle);
                            eVar.f24042c.setColorFilter(ds.a.o(brightness));
                            string2 = String.format("%d%%", Integer.valueOf(brightness));
                        } else {
                            eVar.f24042c.setImageResource(R.drawable.ic_power_off_small);
                            eVar.f24042c.clearColorFilter();
                        }
                    } else {
                        ImageView imageView = eVar.f24042c;
                        if (!desiredStates.isOn()) {
                            i12 = R.drawable.ic_power_off_small;
                        }
                        imageView.setImageResource(i12);
                    }
                    eVar.f24043d.setText(string2);
                } else {
                    TextView textView = eVar.f24043d;
                    if (!scheduleRuleBean.isActionOn()) {
                        i13 = R.string.device_off_uppercase;
                    }
                    textView.setText(i13);
                    ImageView imageView2 = eVar.f24042c;
                    if (!scheduleRuleBean.isActionOn()) {
                        i12 = R.drawable.ic_power_off_small;
                    }
                    imageView2.setImageResource(i12);
                }
            } else if (tr.a.q(this.f24021d)) {
                eVar.f24042c.setVisibility(0);
                eVar.f24042c.setActivated(true);
                q.s(this.f24019b, this.f24021d, eVar.f24042c);
                if (desiredStates != null) {
                    boolean zIsFrostProtectionOn = desiredStates.isFrostProtectionOn();
                    if (zIsFrostProtectionOn) {
                        eVar.f24043d.setText(R.string.common_off);
                    } else {
                        eVar.f24043d.setText(tr.a.e(desiredStates.getTargetTemp(), desiredStates.getTempUnit()));
                    }
                    eVar.f24043d.setTextColor(zIsFrostProtectionOn ? this.f24019b.getResources().getColor(R.color.color_999999) : this.f24019b.getResources().getColor(R.color.common_iot_orange));
                } else {
                    eVar.f24043d.setText(R.string.common_off);
                }
            }
        } else {
            if (this.f24021d.isTapoLightStrip()) {
                if (desiredStates == null || desiredStates.getLightingEffectData() == null) {
                    eVar.f24041b.setVisibility(0);
                    eVar.f24041b.setTintColor(jr.b.f(scheduleRuleBean.getDesiredStates()));
                    if (z11 && z12) {
                        string = this.f24019b.getString(R.string.setting_auto);
                    } else if (z11) {
                        string = String.format("%d%%", Integer.valueOf(desiredStates != null ? desiredStates.getBrightness() : 100));
                    }
                } else {
                    eVar.f24042c.setVisibility(0);
                    eVar.f24042c.setImageResource(R.mipmap.icon_lighting_effect_scene);
                    string = this.f24019b.getString(R.string.common_on);
                }
                eVar.f24043d.setText(string);
            } else if (this.f24022e) {
                if (z11 && z12) {
                    string = this.f24019b.getString(R.string.setting_auto);
                } else if (z11) {
                    string = String.format("%d%%", Integer.valueOf(desiredStates != null ? desiredStates.getBrightness() : 100));
                }
                eVar.f24040a.setVisibility(0);
                eVar.f24040a.setTintColor(com.tplink.libbaseui.base.utils.b.h(scheduleRuleBean.getDesiredStates()));
                eVar.f24043d.setText(string);
            } else {
                eVar.f24040a.setVisibility(0);
                eVar.f24040a.setTintColor(com.tplink.iot.Utils.iot.a.h(z11));
                if (z11) {
                    string = String.format("%d%%", Integer.valueOf(desiredStates != null ? desiredStates.getBrightness() : 100));
                }
                eVar.f24043d.setText(string);
            }
        }
        eVar.f24047i.setChecked(scheduleRuleBean.isEnable());
        eVar.f24046g.setWeekdayTime(scheduleRuleBean.getWeekOfDays());
        eVar.f24054v.setAlpha(!scheduleRuleBean.isEnable() ? 0.45f : 1.0f);
        eVar.f24055w.setAlpha(scheduleRuleBean.isEnable() ? 1.0f : 0.45f);
        if (scheduleRuleBean.getStartTimeType() != RuleTimeType.NORMAL) {
            eVar.f24052r.setVisibility(8);
            eVar.f24053s.setVisibility(0);
            eVar.f24051q.setImageResource(scheduleRuleBean.getStartTimeType() == RuleTimeType.SUNRISE ? R.drawable.ic_sunrise_black : R.drawable.ic_sunset_black);
            eVar.f24050p.setText(q(this.f24019b, scheduleRuleBean.getTimeOffset(), scheduleRuleBean.getStartTimeType()));
        } else {
            eVar.f24053s.setVisibility(8);
            eVar.f24052r.setVisibility(0);
            TpTime tpTimeC = TpTime.c(z.c(scheduleRuleBean.getStartTimeMin(), this.f24024g, this.f24025i), this.f24019b);
            if (DateFormat.is24HourFormat(this.f24019b)) {
                eVar.f24056x.setText("");
            } else if (tpTimeC.f71900c == 1) {
                eVar.f24056x.setText(this.f24019b.getResources().getString(R.string.device_list_time_am));
            } else {
                eVar.f24056x.setText(this.f24019b.getResources().getString(R.string.device_list_time_pm));
            }
            eVar.f24044e.setText(tpTimeC.e(this.f24019b).split(SSLClient.WHITE_SPACE)[0]);
        }
        if (scheduleRuleBean.getWeekOfDays() == 0) {
            eVar.f24046g.setVisibility(8);
            eVar.f24045f.setVisibility(0);
            eVar.f24045f.setText(u0.a(this.f24019b, scheduleRuleBean.getWeekOfDays()));
        } else {
            eVar.f24046g.setVisibility(0);
            eVar.f24045f.setVisibility(8);
        }
        eVar.itemView.setOnClickListener(new a(scheduleRuleBean));
        eVar.itemView.setOnLongClickListener(new b(scheduleRuleBean, i11));
        eVar.f24047i.setOnSwitchCheckedChangeListener(new c(scheduleRuleBean, i11, eVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_schedule_old_kasa_style, viewGroup, false));
    }

    public void u(List<ScheduleRuleBean> list) {
        this.f24018a.clear();
        this.f24018a.addAll(list);
        notifyDataSetChanged();
    }

    public void v(int i11, ScheduleRuleBean scheduleRuleBean) {
        this.f24018a.set(i11, scheduleRuleBean);
        notifyItemChanged(i11);
    }

    public void w(f fVar) {
        this.f24027o = fVar;
    }

    public interface f {
        void Q8(ScheduleRuleBean scheduleRuleBean);

        void i5(ScheduleRuleBean scheduleRuleBean);

        void td(ScheduleRuleBean scheduleRuleBean);

        default void ff(ScheduleRuleBean scheduleRuleBean, int i11) {
        }
    }
}
