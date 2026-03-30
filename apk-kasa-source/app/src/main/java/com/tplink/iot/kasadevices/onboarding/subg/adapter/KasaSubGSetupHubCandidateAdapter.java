package com.tplink.iot.kasadevices.onboarding.subg.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.kasadevices.onboarding.subg.adapter.KasaSubGSetupHubCandidateAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import ot.b;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGSetupHubCandidateAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f44570b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f44571c;

    private class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f44572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f44573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f44574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f44575d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ImageView f44576e;

        a(View view) {
            super(view);
            this.f44572a = (ImageView) view.findViewById(R.id.device_avatar);
            this.f44573b = (TextView) view.findViewById(R.id.device_name);
            this.f44574c = (TextView) view.findViewById(R.id.device_location);
            this.f44575d = (TextView) view.findViewById(R.id.device_load_status);
            this.f44576e = (ImageView) view.findViewById(R.id.iv_arrow);
        }

        void k(String str, @ColorRes int i11, @DrawableRes int i12) {
            this.f44575d.setText(str);
            this.f44575d.setTextColor(KasaSubGSetupHubCandidateAdapter.this.f44569a.getResources().getColor(i11));
            this.f44575d.setCompoundDrawablesRelativeWithIntrinsicBounds(i12 != -1 ? ContextCompat.getDrawable(KasaSubGSetupHubCandidateAdapter.this.f44569a, i12) : null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public KasaSubGSetupHubCandidateAdapter(Context context) {
        this.f44569a = context;
    }

    private Comparator<b> q() {
        return new Comparator() { // from class: hs.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return KasaSubGSetupHubCandidateAdapter.r((ot.b) obj, (ot.b) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int r(b bVar, b bVar2) {
        DeviceLoadInfo.LoadType loadType = DeviceLoadInfo.LoadType.IOT;
        String strE = bVar.e(loadType);
        String strE2 = bVar2.e(loadType);
        if (strE2 == null) {
            return -1;
        }
        if (strE == null) {
            return 1;
        }
        return LoadInfoBean.getLoadLevelInt(strE) - LoadInfoBean.getLoadLevelInt(strE2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(RecyclerView.ViewHolder viewHolder, View view) {
        e eVar = this.f44571c;
        if (eVar != null) {
            eVar.c(view, viewHolder.getAdapterPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<b> list = this.f44570b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    public void onBindViewHolder(@NonNull final RecyclerView.ViewHolder viewHolder, int i11) {
        a aVar = (a) viewHolder;
        b bVar = this.f44570b.get(i11);
        BaseALIoTDevice baseALIoTDevice = bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String();
        q.t(this.f44569a, baseALIoTDevice, aVar.f44572a);
        aVar.f44573b.setText(q.h(this.f44569a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
        String strE = q.e(this.f44569a, baseALIoTDevice);
        if (TextUtils.isEmpty(strE)) {
            aVar.f44574c.setText("");
            aVar.f44574c.setVisibility(8);
        } else {
            aVar.f44574c.setText(strE);
            aVar.f44574c.setVisibility(0);
        }
        aVar.itemView.setAlpha(baseALIoTDevice.isOnline() ? 1.0f : 0.5f);
        aVar.itemView.setEnabled(baseALIoTDevice.isOnline());
        aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: hs.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77519a.s(viewHolder, view);
            }
        });
        String strE2 = bVar.e(DeviceLoadInfo.LoadType.IOT);
        if (strE2 == null || !baseALIoTDevice.isOnline()) {
            aVar.f44575d.setVisibility(8);
        } else {
            aVar.f44575d.setVisibility(0);
            int loadLevelInt = LoadInfoBean.getLoadLevelInt(strE2);
            if (loadLevelInt == 2) {
                aVar.k(this.f44569a.getString(R.string.hub_setting_load_level) + ": " + this.f44569a.getString(R.string.setting_load_level_middle), R.color.common_iot_orange, R.mipmap.icon_warning_yellow);
            } else if (loadLevelInt == 3) {
                aVar.k(this.f44569a.getString(R.string.hub_setting_load_level) + ": " + this.f44569a.getString(R.string.setting_load_level_high), R.color.common_iot_red, R.mipmap.smart_warning_icon);
            } else {
                aVar.k(this.f44569a.getString(R.string.hub_setting_load_level) + ": " + this.f44569a.getString(R.string.hub_load_level_light), R.color.common_iot_light_black, -1);
            }
        }
        if (bVar.f() && baseALIoTDevice.isOnline()) {
            aVar.f44576e.setImageResource(R.drawable.icon_arrow_right_with_hint);
        } else {
            aVar.f44576e.setImageResource(R.drawable.icon_arrow_right);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(this.f44569a).inflate(R.layout.item_kasa_subg_hub_layout, viewGroup, false));
    }

    @Nullable
    public b p(int i11) {
        if (i11 < 0 || i11 >= getItemCount()) {
            return null;
        }
        return this.f44570b.get(i11);
    }

    public void t(List<b> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f44570b.clear();
        Collections.sort(list, q());
        this.f44570b.addAll(list);
        notifyDataSetChanged();
    }

    public void u(e eVar) {
        this.f44571c = eVar;
    }
}
