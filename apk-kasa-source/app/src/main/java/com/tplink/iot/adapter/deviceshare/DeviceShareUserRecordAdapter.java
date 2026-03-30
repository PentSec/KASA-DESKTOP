package com.tplink.iot.adapter.deviceshare;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtpcontrols.TPCircleMaskView;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareUserRecordAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f23917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<TCDeviceUserInfoBean> f23918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f23919c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23920a;

        a(int i11) {
            this.f23920a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceShareUserRecordAdapter.this.f23919c != null) {
                DeviceShareUserRecordAdapter.this.f23919c.c(view, this.f23920a);
            }
        }
    }

    public interface b {
        void c(View view, int i11);
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f23922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f23924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TPCircleMaskView f23925d;

        c(View view) {
            super(view);
            this.f23922a = (TextView) view.findViewById(R.id.tv_name);
            this.f23923b = (TextView) view.findViewById(R.id.tv_location);
            this.f23924c = (TextView) view.findViewById(R.id.tv_person);
            this.f23925d = (TPCircleMaskView) view.findViewById(R.id.img_icon);
        }
    }

    public DeviceShareUserRecordAdapter(Context context, List<TCDeviceUserInfoBean> list) {
        this.f23917a = context;
        this.f23918b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TCDeviceUserInfoBean> list = this.f23918b;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f23918b.size();
    }

    public void n(b bVar) {
        this.f23919c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        c cVar = (c) viewHolder;
        TCDeviceUserInfoBean tCDeviceUserInfoBean = this.f23918b.get(i11);
        cVar.f23925d.setImageUrl(tCDeviceUserInfoBean.getAvatarUrl(), R.mipmap.default_profile);
        cVar.f23922a.setText(dv.a.c(tCDeviceUserInfoBean));
        cVar.f23923b.setText(tCDeviceUserInfoBean.getCloudUserName());
        cVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(this.f23917a).inflate(R.layout.layout_device_share_user_item, viewGroup, false));
    }
}
