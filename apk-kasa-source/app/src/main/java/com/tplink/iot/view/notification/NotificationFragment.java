package com.tplink.iot.view.notification;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.ArrayList;
import java.util.List;
import uo.q;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SwitchCompat f55505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SwitchCompat f55506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SwitchCompat f55507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f55508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f55509g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f55510i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f55511k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f55512o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MessagePushViewModel f55513p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<BaseALIoTDevice> f55514q = new ArrayList();

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            NotificationFragment.this.f55513p.R(z11);
            q.t(z11, "Promotional");
        }
    }

    class b implements Observer<List<BaseALIoTDevice>> {

        class a implements CompoundButton.OnCheckedChangeListener {
            a() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                if (NotificationFragment.this.f55514q == null || NotificationFragment.this.f55514q.size() <= 0) {
                    return;
                }
                NotificationFragment.this.f55513p.Y(NotificationFragment.this.f55514q, z11);
                q.t(z11, NotificationMsgBean.MsgType.NEW_FIRMWARE);
            }
        }

        /* JADX INFO: renamed from: com.tplink.iot.view.notification.NotificationFragment$b$b, reason: collision with other inner class name */
        class C0395b implements CompoundButton.OnCheckedChangeListener {
            C0395b() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                if (NotificationFragment.this.f55514q == null || NotificationFragment.this.f55514q.size() <= 0) {
                    return;
                }
                NotificationFragment.this.f55513p.T(NotificationFragment.this.f55514q, z11);
                q.t(z11, "tapoCameraSD");
            }
        }

        class c implements CompoundButton.OnCheckedChangeListener {
            c() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                w10.c.e1(z11);
                q.t(z11, "tapoCameraSD");
            }
        }

        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            if (list == null || list.size() <= 0) {
                NotificationFragment.this.f55508f.setVisibility(8);
                NotificationFragment.this.f55506d.setChecked(NotificationFragment.this.f55513p.J());
                NotificationFragment.this.f55506d.setOnCheckedChangeListener(new c());
                return;
            }
            NotificationFragment.this.f55514q.clear();
            NotificationFragment.this.f55514q.addAll(list);
            NotificationFragment.this.f55506d.setChecked(NotificationFragment.this.f55513p.J());
            NotificationFragment.this.f55506d.setOnCheckedChangeListener(new a());
            NotificationFragment.this.f55507e.setChecked(NotificationFragment.this.f55513p.G());
            NotificationFragment.this.f55507e.setOnCheckedChangeListener(new C0395b());
            if (NotificationFragment.this.f55513p.F(list)) {
                NotificationFragment.this.f55511k.setVisibility(0);
            } else {
                NotificationFragment.this.f55511k.setVisibility(8);
            }
        }
    }

    private void jd(View view) {
        this.f55505c = (SwitchCompat) view.findViewById(R.id.iac_promotion_msg_switch);
        this.f55506d = (SwitchCompat) view.findViewById(R.id.firmware_update_switch);
        this.f55507e = (SwitchCompat) view.findViewById(R.id.switch_sd_card_status);
        this.f55508f = view.findViewById(R.id.layout_camera_notification);
        this.f55509g = view.findViewById(R.id.layout_firmware_notification);
        this.f55511k = view.findViewById(R.id.layout_device_triggered);
        this.f55510i = view.findViewById(R.id.layout_item_device_status);
        this.f55512o = view.findViewById(R.id.layout_weekly_report_notification);
        this.f55510i.setOnClickListener(new View.OnClickListener() { // from class: ax.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f881a.kd(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(View view) {
        Pc(DeviceTriggeredAllActivity.class);
    }

    private void pd() {
        this.f55505c.setChecked(this.f55513p.K());
        this.f55505c.setOnCheckedChangeListener(new a());
        this.f55513p.y().observe(getViewLifecycleOwner(), new b());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f55513p = (MessagePushViewModel) ViewModelProviders.of(this).get(MessagePushViewModel.class);
        pd();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_notification_setting, viewGroup, false);
        jd(viewInflate);
        return viewInflate;
    }
}
