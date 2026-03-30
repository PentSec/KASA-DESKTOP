package com.tplink.iot.adapter.smart;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.u0;
import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.model.smart.g;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTriggerAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<g> f24770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FragmentActivity f24771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActionSetupViewModel f24772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SmartThingTriggerUtils.a f24776g;

    public class TriggerHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f24777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f24778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f24779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private LinearLayout f24780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private TextView f24781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private TextView f24782f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private TextView f24783g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private TextView f24784i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private View f24785k;

        TriggerHolder(View view) {
            super(view);
            this.f24777a = (ImageView) view.findViewById(R.id.iv_item_trigger_icon);
            this.f24778b = (ImageView) view.findViewById(R.id.iv_item_right_icon);
            this.f24779c = (TextView) view.findViewById(R.id.item_with_one_tap);
            this.f24780d = (LinearLayout) view.findViewById(R.id.ll_item_text);
            this.f24781e = (TextView) view.findViewById(R.id.item_title_hint);
            this.f24782f = (TextView) view.findViewById(R.id.item_time_and_offset);
            this.f24783g = (TextView) view.findViewById(R.id.item_time_schedule);
            this.f24784i = (TextView) view.findViewById(R.id.current_terminal_not_enabled);
            this.f24785k = view.findViewById(R.id.bottom_divider);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(g gVar, int i11, View view) {
            SmartTriggerAdapter.p(SmartTriggerAdapter.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(g gVar, View view) {
            SmartTriggerAdapter.p(SmartTriggerAdapter.this);
        }

        public void m(final g gVar, final int i11) {
            String str;
            this.itemView.setEnabled(!SmartTriggerAdapter.this.f24775f);
            this.itemView.setOnClickListener(null);
            this.f24777a.setActivated(true);
            this.f24782f.setVisibility(0);
            this.f24784i.setVisibility(8);
            if (SmartTriggerAdapter.this.f24774e) {
                this.f24779c.setVisibility(0);
                this.f24780d.setVisibility(8);
                str = SmartRepository.G[0];
                this.f24785k.setVisibility(i11 == SmartTriggerAdapter.this.getItemCount() - 1 ? 8 : 0);
            } else {
                this.f24779c.setVisibility(8);
                this.f24780d.setVisibility(0);
                if (gVar.getItemType() == 0) {
                    this.f24783g.setVisibility(8);
                    if (gVar.getScheduleSetting() != null) {
                        this.f24781e.setText(SmartTriggerAdapter.this.B(gVar.getScheduleSetting()));
                        this.f24782f.setText(SmartTriggerAdapter.this.A(gVar.getScheduleSetting()));
                    }
                    str = SmartRepository.F[0];
                } else {
                    if (gVar.getItemType() == 1) {
                        this.f24783g.setVisibility(8);
                        this.f24781e.setText(R.string.common_unknown_device);
                        if (gVar.getThingTrigger() != null) {
                            String nickname = gVar.getThingTrigger().getNickname();
                            if (!TextUtils.isEmpty(nickname)) {
                                this.f24781e.setText(nickname);
                            }
                            BaseALIoTDevice baseALIoTDeviceO = SmartTriggerAdapter.this.f24772c.O(gVar.getThingTrigger().getThingName());
                            if (baseALIoTDeviceO != null) {
                                this.f24781e.setText(q.h(SmartTriggerAdapter.this.f24771b, baseALIoTDeviceO.getDeviceType(), baseALIoTDeviceO.getDeviceName(), baseALIoTDeviceO.getDeviceModel()));
                            }
                            q.y(SmartTriggerAdapter.this.f24771b, baseALIoTDeviceO, this.f24777a);
                            this.f24782f.setText(SmartTriggerAdapter.this.y(gVar.getThingTrigger(), baseALIoTDeviceO));
                        }
                    } else if (gVar.getItemType() == 2) {
                        this.f24783g.setVisibility(8);
                        this.f24782f.setVisibility(8);
                        this.f24781e.setText(SmartTriggerAdapter.this.z(gVar.getTerminalTrigger()));
                        if (Utils.O(SmartTriggerAdapter.this.f24772c.f62209p4.getValue(), false) && SmartTriggerAdapter.this.C(gVar.getTerminalTrigger())) {
                            this.f24784i.setVisibility(8);
                        } else {
                            this.f24784i.setVisibility(0);
                        }
                        str = SmartRepository.F[3];
                    }
                    str = null;
                }
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: sp.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f89426a.n(gVar, i11, view);
                    }
                });
                this.f24785k.setVisibility(i11 == SmartTriggerAdapter.this.getItemCount() - 1 ? 8 : 0);
            }
            if (str != null) {
                com.tplink.iot.view.smart.utils.g.f(this.f24777a, str, SmartTriggerAdapter.this.f24774e);
            }
            this.f24782f.setCompoundDrawablesWithIntrinsicBounds(SmartTriggerAdapter.this.D(this.f24782f.getText().toString()) ? ResourcesCompat.getDrawable(SmartTriggerAdapter.this.f24771b.getResources(), R.mipmap.smart_warning_icon, null) : null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f24778b.setVisibility((SmartTriggerAdapter.this.f24773d || SmartTriggerAdapter.this.f24775f) ? 8 : 0);
            if (SmartTriggerAdapter.this.f24773d) {
                return;
            }
            this.f24778b.setOnClickListener(new View.OnClickListener() { // from class: sp.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89429a.o(gVar, view);
                }
            });
        }
    }

    class a implements SmartThingTriggerUtils.a {
        a() {
        }

        @Override // com.tplink.iot.view.smart.utils.SmartThingTriggerUtils.a
        public boolean a() {
            return SmartTriggerAdapter.this.f24772c.V0();
        }
    }

    public interface b {
    }

    public SmartTriggerAdapter(FragmentActivity fragmentActivity, boolean z11) {
        this.f24770a = new ArrayList();
        this.f24774e = false;
        this.f24775f = false;
        this.f24776g = new a();
        this.f24771b = fragmentActivity;
        this.f24773d = z11;
        this.f24772c = (ActionSetupViewModel) new ViewModelProvider(fragmentActivity).get(ActionSetupViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String A(SmartScheduleSetting smartScheduleSetting) {
        return u0.a(this.f24771b, smartScheduleSetting.getDaysOfWeek());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String B(SmartScheduleSetting smartScheduleSetting) {
        return (smartScheduleSetting.getMode() == 2 ? this.f24771b.getResources().getString(R.string.sunset) : smartScheduleSetting.getMode() == 1 ? this.f24771b.getResources().getString(R.string.sunrise) : y.a(this.f24771b, smartScheduleSetting.getTime().intValue())) + SSLClient.WHITE_SPACE + ((smartScheduleSetting.getMode() == 0 || smartScheduleSetting.getOffsetMins() == null) ? "" : y.s(this.f24771b, smartScheduleSetting.getOffsetMins().intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C(SmartTerminalTrigger smartTerminalTrigger) {
        if (smartTerminalTrigger == null || smartTerminalTrigger.getPlaceCondition() == null || smartTerminalTrigger.getPlaceCondition().getTerminalIds() == null) {
            return false;
        }
        return smartTerminalTrigger.getPlaceCondition().getTerminalIds().contains(h.f64140b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean D(@Nullable String str) {
        int[] iArr = {R.string.tip_device_offline, R.string.smart_action_double_click_disabled, R.string.smart_action_tapo_care_not_applied_to_device_hint, R.string.smart_action_tapo_care_subscription_expired_hint, R.string.live_list_camera_state_local};
        for (int i11 = 0; i11 < 5; i11++) {
            if (this.f24771b.getString(iArr[i11]).equals(str)) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ b p(SmartTriggerAdapter smartTriggerAdapter) {
        smartTriggerAdapter.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String y(@Nullable SmartThingTrigger smartThingTrigger, @Nullable BaseALIoTDevice baseALIoTDevice) {
        return SmartThingTriggerUtils.H(smartThingTrigger, baseALIoTDevice, new SmartThingTriggerUtils.b().b(true), this.f24776g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String z(@Nullable SmartTerminalTrigger smartTerminalTrigger) {
        String str;
        if (Objects.equals(smartTerminalTrigger.getPlaceCondition().getEventType(), "ENTER")) {
            str = "[" + this.f24771b.getString(R.string.geofencing_smart_trigger_arrive_title);
        } else {
            str = "[" + this.f24771b.getString(R.string.geofencing_smart_trigger_leave_title);
        }
        return (str + "] ") + smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getName();
    }

    public void E(SmartTrigger smartTrigger) {
        this.f24770a.clear();
        if (smartTrigger != null) {
            this.f24774e = smartTrigger.isManual();
            List<SmartScheduleSetting> schedules = smartTrigger.getSchedules();
            List<SmartThingTrigger> things = smartTrigger.getThings();
            List<SmartTerminalTrigger> terminals = smartTrigger.getTerminals();
            if (this.f24774e) {
                this.f24770a.add(new g());
            } else {
                if (schedules != null) {
                    Iterator<SmartScheduleSetting> it = schedules.iterator();
                    while (it.hasNext()) {
                        this.f24770a.add(new g(0, it.next()));
                    }
                }
                if (things != null) {
                    Iterator<SmartThingTrigger> it2 = things.iterator();
                    while (it2.hasNext()) {
                        this.f24770a.add(new g(1, it2.next()));
                    }
                }
                if (terminals != null) {
                    Iterator<SmartTerminalTrigger> it3 = terminals.iterator();
                    while (it3.hasNext()) {
                        this.f24770a.add(new g(2, it3.next()));
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<g> list = this.f24770a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((TriggerHolder) viewHolder).m(this.f24770a.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new TriggerHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_smart_trigger_time_setting, viewGroup, false));
    }

    public SmartTriggerAdapter(FragmentActivity fragmentActivity, boolean z11, boolean z12) {
        this(fragmentActivity, z11);
        this.f24775f = z12;
    }
}
