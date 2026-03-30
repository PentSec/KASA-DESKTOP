package com.tplink.iot.adapter.deviceshare;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.kasa_android.R;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtpcontrols.TPCircleMaskView;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareUserAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f23886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<TCDeviceUserInfoBean> f23887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f23888c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23889a;

        a(int i11) {
            this.f23889a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceShareUserAdapter.this.f23888c != null) {
                DeviceShareUserAdapter.this.f23888c.c(view, this.f23889a);
            }
        }
    }

    class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23891a;

        b(int i11) {
            this.f23891a = i11;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            DeviceShareUserAdapter.this.p(view, this.f23891a);
            return true;
        }
    }

    class c implements c1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23893a;

        c(int i11) {
            this.f23893a = i11;
        }

        @Override // com.tplink.iot.Utils.c1.d
        public void a(View view, int i11) {
            if (DeviceShareUserAdapter.this.f23888c != null) {
                DeviceShareUserAdapter.this.f23888c.d(view, this.f23893a);
            }
        }
    }

    public interface d {
        void c(View view, int i11);

        void d(View view, int i11);
    }

    private class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f23895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f23897c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TPCircleMaskView f23898d;

        e(View view) {
            super(view);
            this.f23895a = (TextView) view.findViewById(R.id.tv_name);
            this.f23896b = (TextView) view.findViewById(R.id.tv_location);
            this.f23897c = (TextView) view.findViewById(R.id.tv_person);
            this.f23898d = (TPCircleMaskView) view.findViewById(R.id.img_icon);
        }
    }

    public DeviceShareUserAdapter(Activity activity, List<TCDeviceUserInfoBean> list) {
        this.f23886a = activity;
        this.f23887b = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(View view, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f23886a.getString(R.string.common_delete).toUpperCase());
        c1 c1Var = new c1(this.f23886a, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f23886a.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new c(i11));
        c1Var.j(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TCDeviceUserInfoBean> list = this.f23887b;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f23887b.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        List<TCDeviceUserInfoBean> list = this.f23887b;
        return (list == null || list.isEmpty() || i11 < this.f23887b.size()) ? 1 : 2;
    }

    public void o(d dVar) {
        this.f23888c = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        e eVar = (e) viewHolder;
        if (getItemViewType(i11) == 1) {
            TCDeviceUserInfoBean tCDeviceUserInfoBean = this.f23887b.get(i11);
            eVar.f23898d.setImageUrl(tCDeviceUserInfoBean.getAvatarUrl(), R.mipmap.default_profile);
            eVar.f23895a.setText(dv.a.c(tCDeviceUserInfoBean));
            eVar.f23896b.setText(uv.a.c(tCDeviceUserInfoBean.getBindingTime()) + SSLClient.WHITE_SPACE + this.f23886a.getString(R.string._device_share_invite));
            eVar.itemView.setOnClickListener(new a(i11));
            eVar.itemView.setOnLongClickListener(new b(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new e(i11 == 1 ? LayoutInflater.from(this.f23886a).inflate(R.layout.layout_device_share_user_item, viewGroup, false) : LayoutInflater.from(this.f23886a).inflate(R.layout.layout_device_share_user_item_blank, viewGroup, false));
    }
}
