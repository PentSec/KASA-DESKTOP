package com.tplink.iot.adapter.deviceshare;

import a30.d;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceResult;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import g80.p;
import g80.r;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceSharePullingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f23870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ShareDeviceResult> f23871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f23872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23873d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ShareDeviceResult f23874a;

        a(ShareDeviceResult shareDeviceResult) {
            this.f23874a = shareDeviceResult;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceSharePullingAdapter.this.f23872c != null) {
                DeviceSharePullingAdapter.this.f23872c.m9(this.f23874a);
            }
        }
    }

    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f23876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f23878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f23879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f23880e;

        public b(View view) {
            super(view);
            this.f23876a = (ImageView) view.findViewById(R.id.iv_iot_avatar);
            this.f23877b = (TextView) view.findViewById(R.id.tv_iot_name);
            this.f23878c = (TextView) view.findViewById(R.id.tv_from_user);
            this.f23879d = (TextView) view.findViewById(R.id.tv_decline);
            this.f23880e = (TextView) view.findViewById(R.id.tv_accept);
        }
    }

    public interface c {
        void F5(ShareDeviceResult shareDeviceResult);

        void m9(ShareDeviceResult shareDeviceResult);
    }

    public DeviceSharePullingAdapter(Activity activity, List<ShareDeviceResult> list) {
        this.f23873d = 0;
        this.f23870a = activity;
        this.f23871b = list;
        int i11 = activity.getResources().getDisplayMetrics().widthPixels;
        int iA = d.a(180, activity);
        if (i11 > iA * 2.1666667f || i11 < iA * 2) {
            return;
        }
        this.f23873d = ((i11 * 6) / 13) - d.a(10, activity);
    }

    private int p(EnumDeviceType enumDeviceType, String str) {
        if (enumDeviceType == EnumDeviceType.TAPO_BULB) {
            return jr.b.i(str) ? R.mipmap.iot_light_strip_48 : R.mipmap.iot_bulb_48;
        }
        if (enumDeviceType == EnumDeviceType.TAPO_CAMERA) {
            return yc0.c.k(enumDeviceType, str) ? R.mipmap.iot_doorbell_48 : R.mipmap.iot_camera_54;
        }
        if (enumDeviceType == EnumDeviceType.TAPO_DOORBELL) {
            return R.mipmap.iot_doorbell_48;
        }
        if (enumDeviceType == EnumDeviceType.TAPO_HUB || enumDeviceType == EnumDeviceType.TAPO_REMODEL_KASA_HUB) {
            return yc0.c.h(str) ? R.mipmap.iot_hub_h200_48 : R.mipmap.iot_hub_48;
        }
        if (enumDeviceType == EnumDeviceType.TAPO_SENSOR) {
            return yc0.c.v(str) ? R.mipmap.iot_sensor_48 : yc0.c.p(str) ? R.mipmap.iot_sensor_t110_48 : yc0.c.e(str) ? R.mipmap.iot_button_s200b_48 : yc0.c.A(str) ? str.startsWith("T315") ? R.mipmap.iot_sensor_t315_48 : R.mipmap.iot_sensor_t310_48 : yc0.c.B(str) ? R.mipmap.iot_sensor_t300_48 : R.mipmap.iot_share_sensor_54;
        }
        if (enumDeviceType != EnumDeviceType.TAPO_SWITCH && enumDeviceType != EnumDeviceType.TAPO_REMODEL_KASA_SWITCH) {
            return (enumDeviceType == EnumDeviceType.TAPO_ENERGY || enumDeviceType == EnumDeviceType.TAPO_REMODEL_KASA_ENERGY) ? R.mipmap.iot_trv_48 : enumDeviceType == EnumDeviceType.ROBOVAC ? R.mipmap.iot_vac_48 : y.o(EnumIoTAvatarType.PLUG, str, p.a(str));
        }
        if ("S210".equals(str)) {
            return R.mipmap.iot_switch_s210_48;
        }
        if ("S500D".equals(str) || "S505D".equals(str)) {
            return 2131234819;
        }
        if ("S500".equals(str) || "S505".equals(str)) {
            return 2131234816;
        }
        return R.mipmap.iot_switch_48;
    }

    private static String q(Context context, String str, String str2, boolean z11) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        return !TextUtils.isEmpty(str2) ? yc0.c.i(enumDeviceTypeFromType) ? str2 : r.a(str2) : (context == null || enumDeviceTypeFromType == EnumDeviceType.UNKNOWN) ? "" : q.g(context, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(ShareDeviceResult shareDeviceResult, View view) {
        c cVar = this.f23872c;
        if (cVar != null) {
            cVar.F5(shareDeviceResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(ShareDeviceResult shareDeviceResult, View view) {
        c cVar = this.f23872c;
        if (cVar != null) {
            cVar.m9(shareDeviceResult);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ShareDeviceResult> list = this.f23871b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (this.f23873d != 0) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            layoutParams.width = this.f23873d;
            viewHolder.itemView.setLayoutParams(layoutParams);
        }
        b bVar = (b) viewHolder;
        final ShareDeviceResult shareDeviceResult = this.f23871b.get(i11);
        bVar.f23876a.setImageResource(p(EnumDeviceType.fromType(shareDeviceResult.getDeviceType()), shareDeviceResult.getDeviceName()));
        bVar.f23877b.setText(q(this.f23870a, shareDeviceResult.getDeviceType(), shareDeviceResult.getNickname(), shareDeviceResult.isSubThing()));
        bVar.f23878c.setText(this.f23870a.getString(R.string.share_device_share_from) + SSLClient.WHITE_SPACE + dv.a.e(shareDeviceResult));
        bVar.f23879d.setOnClickListener(new a(shareDeviceResult));
        bVar.f23880e.setOnClickListener(new View.OnClickListener() { // from class: hp.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77490a.r(shareDeviceResult, view);
            }
        });
        bVar.f23879d.setOnClickListener(new View.OnClickListener() { // from class: hp.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77492a.s(shareDeviceResult, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_device_share_from_other_pulling, viewGroup, false));
    }

    public void t(List<ShareDeviceResult> list) {
        this.f23871b = list;
        notifyDataSetChanged();
    }

    public void u(c cVar) {
        this.f23872c = cVar;
    }
}
