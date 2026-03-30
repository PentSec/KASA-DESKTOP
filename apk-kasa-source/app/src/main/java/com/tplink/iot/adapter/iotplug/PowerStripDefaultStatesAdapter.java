package com.tplink.iot.adapter.iotplug;

import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.LayoutPowerStripDefaultStatesItemBinding;
import com.tplink.iot.view.bulb.settings.BulbDefaultStateActivity;
import com.tplink.iot.view.iotplug.settings.PlugSettingPowerOnAgainActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtpnetwork.enumerate.EnumPowerOnState;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripDefaultStatesAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<BaseALIoTDevice> f24405a = new ArrayList();

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f24406a;

        a(b bVar) {
            this.f24406a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                PowerStripDefaultStatesAdapter.this.p(this.f24406a.itemView, (BaseALIoTDevice) PowerStripDefaultStatesAdapter.this.f24405a.get(this.f24406a.getBindingAdapterPosition()));
            } catch (Exception e11) {
                qb0.a.g("PowerStrip", e11, "PowerStripDefaultStates no device", new Object[0]);
            }
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LayoutPowerStripDefaultStatesItemBinding f24408a;

        public b(@NonNull View view) {
            super(view);
            this.f24408a = (LayoutPowerStripDefaultStatesItemBinding) DataBindingUtil.bind(view);
        }

        public void k(@NonNull BaseALIoTDevice baseALIoTDevice) {
            PowerStripDefaultStatesAdapter.t(this.f24408a.f37696a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getLocalIoTDevice() instanceof IoTPowerStripDevice ? ((IoTPowerStripDevice) baseALIoTDevice.getLocalIoTDevice()).getDefaultStates() : null);
            LayoutPowerStripDefaultStatesItemBinding layoutPowerStripDefaultStatesItemBinding = this.f24408a;
            layoutPowerStripDefaultStatesItemBinding.f37696a.setItemTitleHint(q.f(layoutPowerStripDefaultStatesItemBinding.getRoot().getContext(), baseALIoTDevice));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(View view, @NonNull BaseALIoTDevice baseALIoTDevice) {
        Intent intent = new Intent(view.getContext(), (Class<?>) (baseALIoTDevice.isPlug() ? PlugSettingPowerOnAgainActivity.class : BulbDefaultStateActivity.class));
        intent.putExtra("device_id_md5", ac0.a.h(baseALIoTDevice.getDeviceId()));
        view.getContext().startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(@NonNull ItemSettingLayout itemSettingLayout, @Nullable String str, @Nullable DefaultStatesBean defaultStatesBean) {
        if (!TextUtils.equals(str, EnumDeviceType.TAPO_PLUG.getDeviceType()) && !TextUtils.equals(str, EnumDeviceType.TAPO_REMODEL_KASA_PLUG.getDeviceType())) {
            if (!TextUtils.equals(str, EnumDeviceType.TAPO_BULB.getDeviceType()) || defaultStatesBean == null || defaultStatesBean.getBrightness() == null) {
                return;
            }
            if (TextUtils.equals(defaultStatesBean.getBrightness().getType(), "custom")) {
                itemSettingLayout.setItemInfo(String.format("%s%%", Integer.valueOf(defaultStatesBean.getBrightness().getValue())));
                return;
            } else {
                itemSettingLayout.setItemInfo(com.tplink.libbaseui.base.utils.q.b(R.string.last_on_state));
                return;
            }
        }
        if (defaultStatesBean == null || EnumPowerOnState.LAST_STATES.getType().equals(defaultStatesBean.getType())) {
            itemSettingLayout.setItemInfo(itemSettingLayout.getContext().getString(R.string.last_on_state));
            return;
        }
        if (defaultStatesBean.getLightState() == null) {
            itemSettingLayout.setItemInfo(itemSettingLayout.getContext().getString(R.string.last_on_state));
        } else if (defaultStatesBean.getLightState().isOn()) {
            itemSettingLayout.setItemInfo(itemSettingLayout.getContext().getString(R.string.status_on));
        } else {
            itemSettingLayout.setItemInfo(itemSettingLayout.getContext().getString(R.string.status_off));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24405a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i11) {
        bVar.k(this.f24405a.get(i11));
        bVar.itemView.setOnClickListener(new a(bVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_power_strip_default_states_item, viewGroup, false));
    }

    public void s(List<BaseALIoTDevice> list) {
        this.f24405a.clear();
        this.f24405a.addAll(list);
        notifyDataSetChanged();
    }
}
