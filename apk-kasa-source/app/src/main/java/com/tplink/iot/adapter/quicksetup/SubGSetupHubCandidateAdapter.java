package com.tplink.iot.adapter.quicksetup;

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
public class SubGSetupHubCandidateAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f24629b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f24630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DeviceLoadInfo.LoadType f24631d;

    private class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f24632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f24635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ImageView f24636e;

        a(View view) {
            super(view);
            this.f24632a = (ImageView) view.findViewById(R.id.device_avatar);
            this.f24633b = (TextView) view.findViewById(R.id.device_name);
            this.f24634c = (TextView) view.findViewById(R.id.device_location);
            this.f24635d = (TextView) view.findViewById(R.id.device_load_status);
            this.f24636e = (ImageView) view.findViewById(R.id.iv_update_hint);
        }

        void k(String str, @ColorRes int i11, @DrawableRes int i12) {
            this.f24635d.setText(str);
            this.f24635d.setTextColor(SubGSetupHubCandidateAdapter.this.f24628a.getResources().getColor(i11));
            this.f24635d.setCompoundDrawablesRelativeWithIntrinsicBounds(i12 != -1 ? ContextCompat.getDrawable(SubGSetupHubCandidateAdapter.this.f24628a, i12) : null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public SubGSetupHubCandidateAdapter(Context context, DeviceLoadInfo.LoadType loadType) {
        this.f24628a = context;
        this.f24631d = loadType;
    }

    private Comparator<b> r() {
        return new Comparator() { // from class: qp.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.f87260a.t((ot.b) obj, (ot.b) obj2);
            }
        };
    }

    private Comparator<b> s() {
        return new Comparator() { // from class: qp.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.f87261a.u((ot.b) obj, (ot.b) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int t(b bVar, b bVar2) {
        String strE = bVar.e(this.f24631d);
        String strE2 = bVar2.e(this.f24631d);
        if (strE2 == null) {
            return -1;
        }
        if (strE == null) {
            return 1;
        }
        return LoadInfoBean.getLoadLevelInt(strE) - LoadInfoBean.getLoadLevelInt(strE2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int u(b bVar, b bVar2) {
        return bVar.b(this.f24631d) - bVar2.b(this.f24631d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(RecyclerView.ViewHolder viewHolder, View view) {
        e eVar = this.f24630c;
        if (eVar != null) {
            eVar.c(view, viewHolder.getAdapterPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<b> list = this.f24629b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    public void onBindViewHolder(@NonNull final RecyclerView.ViewHolder viewHolder, int i11) {
        a aVar = (a) viewHolder;
        b bVar = this.f24629b.get(i11);
        BaseALIoTDevice baseALIoTDevice = bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String();
        q.t(this.f24628a, baseALIoTDevice, aVar.f24632a);
        aVar.f24633b.setText(q.h(this.f24628a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
        String strE = q.e(this.f24628a, baseALIoTDevice);
        if (TextUtils.isEmpty(strE)) {
            aVar.f24634c.setText("");
            aVar.f24634c.setVisibility(8);
        } else {
            aVar.f24634c.setText(strE);
            aVar.f24634c.setVisibility(0);
        }
        aVar.itemView.setAlpha(baseALIoTDevice.isOnline() ? 1.0f : 0.5f);
        aVar.itemView.setEnabled(baseALIoTDevice.isOnline());
        aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: qp.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f87258a.v(viewHolder, view);
            }
        });
        String strE2 = bVar.e(this.f24631d);
        if (strE2 == null || !baseALIoTDevice.isOnline()) {
            aVar.f24635d.setVisibility(8);
        } else {
            aVar.f24635d.setVisibility(0);
            int loadLevelInt = LoadInfoBean.getLoadLevelInt(strE2);
            String string = this.f24628a.getString(R.string.hub_paired_cameras, Integer.valueOf(bVar.b(this.f24631d)));
            if (loadLevelInt == 2) {
                if (this.f24631d != DeviceLoadInfo.LoadType.CAMERA) {
                    string = this.f24628a.getString(R.string.hub_setting_load_level) + ": " + this.f24628a.getString(R.string.setting_load_level_middle);
                }
                aVar.k(string, R.color.common_iot_orange, R.mipmap.icon_warning_yellow);
            } else if (loadLevelInt == 3) {
                if (this.f24631d != DeviceLoadInfo.LoadType.CAMERA) {
                    string = this.f24628a.getString(R.string.hub_setting_load_level) + ": " + this.f24628a.getString(R.string.setting_load_level_high);
                }
                aVar.k(string, R.color.common_iot_red, R.mipmap.smart_warning_icon);
            } else {
                if (this.f24631d != DeviceLoadInfo.LoadType.CAMERA) {
                    string = this.f24628a.getString(R.string.hub_setting_load_level) + ": " + this.f24628a.getString(R.string.hub_load_level_light);
                }
                aVar.k(string, R.color.common_iot_light_black, -1);
            }
        }
        if (bVar.f() && baseALIoTDevice.isOnline()) {
            aVar.f24636e.setVisibility(0);
        } else {
            aVar.f24636e.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(this.f24628a).inflate(R.layout.item_subg_hub_layout, viewGroup, false));
    }

    @Nullable
    public b q(int i11) {
        if (i11 < 0 || i11 >= getItemCount()) {
            return null;
        }
        return this.f24629b.get(i11);
    }

    public void w(List<b> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f24629b.clear();
        if (this.f24631d == DeviceLoadInfo.LoadType.CAMERA) {
            Collections.sort(list, s());
        } else {
            Collections.sort(list, r());
        }
        this.f24629b.addAll(list);
        notifyDataSetChanged();
    }

    public void x(e eVar) {
        this.f24630c = eVar;
    }
}
