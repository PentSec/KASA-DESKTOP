package com.tplink.iot.adapter.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.iot.widget.colorbulb.NextEventBulbTintView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.d;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NextEventListAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentActivity f24257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ThingNextEvent> f24258b;

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f24259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f24262d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ImageView f24263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        NextEventBulbTintView f24264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ImageView f24265g;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ BaseALIoTDevice f24267a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f24268b;

            a(BaseALIoTDevice baseALIoTDevice, String str) {
                this.f24267a = baseALIoTDevice;
                this.f24268b = str;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BaseALIoTDevice baseALIoTDevice = this.f24267a;
                if (baseALIoTDevice != null) {
                    if (baseALIoTDevice.getDeviceState() == EnumIoTDeviceState.LOADING) {
                        f0.F(NextEventListAdapter.this.f24257a, R.string.tip_device_loading);
                        return;
                    }
                    if (this.f24267a.getDeviceState() == EnumIoTDeviceState.OFFLINE) {
                        f0.F(NextEventListAdapter.this.f24257a, R.string.tip_device_offline);
                    } else if (!this.f24267a.isKasa()) {
                        com.tplink.iot.devicecommon.utils.a.b(NextEventListAdapter.this.f24257a, this.f24268b);
                    } else {
                        y00.a.a(NextEventListAdapter.this.f24257a, (ALKasaDevice) this.f24267a);
                    }
                }
            }
        }

        private void l() {
            this.f24264f.setVisibility(8);
            this.f24265g.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(ThingNextEvent thingNextEvent) {
            String strH = ac0.a.h(thingNextEvent.getThingName());
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH);
            if (baseALIoTDeviceW0 != null) {
                q.t(NextEventListAdapter.this.f24257a, baseALIoTDeviceW0, this.f24259a);
                this.f24259a.setActivated(baseALIoTDeviceW0.isDeviceOn());
                this.f24260b.setText(q.h(NextEventListAdapter.this.f24257a, baseALIoTDeviceW0.getDeviceType(), thingNextEvent.getNickname(), baseALIoTDeviceW0.getDeviceModel()));
            } else {
                this.f24259a.setImageResource(com.tplink.iot.Utils.iot.a.f(EnumBulbAvatarType.fromString(thingNextEvent.getAvatarUrl()), null));
                this.f24260b.setText(q.g(NextEventListAdapter.this.f24257a, EnumDeviceType.TAPO_BULB.getDeviceType(), thingNextEvent.getNickname()));
            }
            this.f24261c.setText(thingNextEvent.getRoomName());
            NextEvent nextEvent = thingNextEvent.getNextEvent();
            if (this.f24262d != null && nextEvent != null) {
                this.f24263e.setImageResource(com.tplink.iot.Utils.q.b(nextEvent.getType()));
                this.f24262d.setText(com.tplink.iot.Utils.q.e(NextEventListAdapter.this.f24257a, nextEvent, baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceRegion() : null));
            }
            l();
            if (com.tplink.iot.Utils.q.i(nextEvent)) {
                this.f24265g.setVisibility(0);
            } else {
                this.f24264f.setTintColor(com.tplink.iot.Utils.q.d(nextEvent));
            }
            this.itemView.setOnClickListener(new a(baseALIoTDeviceW0, strH));
        }

        private b(View view) {
            super(view);
            this.f24259a = (ImageView) view.findViewById(R.id.device_avatar);
            this.f24260b = (TextView) view.findViewById(R.id.tv_device_name);
            this.f24261c = (TextView) view.findViewById(R.id.tv_location);
            this.f24262d = (TextView) view.findViewById(R.id.tv_next_event);
            this.f24263e = (ImageView) view.findViewById(R.id.iv_next_event_type);
            this.f24264f = (NextEventBulbTintView) view.findViewById(R.id.next_event_bulb_tint_view);
            this.f24265g = (ImageView) view.findViewById(R.id.iv_lighting_effect);
        }
    }

    public NextEventListAdapter(FragmentActivity fragmentActivity) {
        this.f24257a = fragmentActivity;
    }

    private void q(View view, int i11) {
        if (view == null || i11 < 0 || i11 > getItemCount() - 1) {
            return;
        }
        if (getItemCount() == 1) {
            d.g(view);
            return;
        }
        if (i11 == 0) {
            d.i(view);
        } else if (i11 == getItemCount() - 1) {
            d.b(view);
        } else {
            d.e(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ThingNextEvent> list = this.f24258b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        bVar.m(this.f24258b.get(i11));
        q(bVar.itemView, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(m.i() ? R.layout.item_kasa_next_event_list : R.layout.item_next_event_list, viewGroup, false));
    }

    public void p(List<ThingNextEvent> list) {
        this.f24258b = list;
        notifyDataSetChanged();
    }
}
