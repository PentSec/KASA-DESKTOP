package com.tplink.iot.adapter.familymanager;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.d;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FamilyListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f23976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<FamilyBean> f23977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f23978c;

    class HomeListViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceNumbersTv;

        @BindView
        TextView mHomeNameTv;

        @BindView
        TextView mRoomNumbersTv;

        public HomeListViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class HomeListViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HomeListViewHolder f23980b;

        @UiThread
        public HomeListViewHolder_ViewBinding(HomeListViewHolder homeListViewHolder, View view) {
            this.f23980b = homeListViewHolder;
            homeListViewHolder.mHomeNameTv = (TextView) c.d(view, R.id.tv_home_name, "field 'mHomeNameTv'", TextView.class);
            homeListViewHolder.mRoomNumbersTv = (TextView) c.d(view, R.id.tv_room_numbers, "field 'mRoomNumbersTv'", TextView.class);
            homeListViewHolder.mDeviceNumbersTv = (TextView) c.d(view, R.id.tv_device_numbers, "field 'mDeviceNumbersTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            HomeListViewHolder homeListViewHolder = this.f23980b;
            if (homeListViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23980b = null;
            homeListViewHolder.mHomeNameTv = null;
            homeListViewHolder.mRoomNumbersTv = null;
            homeListViewHolder.mDeviceNumbersTv = null;
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FamilyBean f23981a;

        a(FamilyBean familyBean) {
            this.f23981a = familyBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FamilyListAdapter.this.f23978c != null) {
                FamilyListAdapter.this.f23978c.f6(this.f23981a);
            }
        }
    }

    public interface b {
        void f6(FamilyBean familyBean);
    }

    public FamilyListAdapter(Context context) {
        this.f23976a = context;
    }

    private void o(View view, int i11) {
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
        List<FamilyBean> list = this.f23977b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(List<FamilyBean> list) {
        if (this.f23977b == null) {
            this.f23977b = new ArrayList();
        }
        this.f23977b.clear();
        this.f23977b.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        FamilyBean familyBean = this.f23977b.get(i11);
        HomeListViewHolder homeListViewHolder = (HomeListViewHolder) viewHolder;
        if (familyBean.getDefault() && familyBean.getFamilyName() != null && familyBean.getFamilyName().isEmpty()) {
            homeListViewHolder.mHomeNameTv.setText(this.f23976a.getResources().getString(R.string.home_default_family));
        } else {
            homeListViewHolder.mHomeNameTv.setText(familyBean.getFamilyName());
        }
        homeListViewHolder.mRoomNumbersTv.setText(familyBean.getRoomList().size() > 0 ? this.f23976a.getResources().getQuantityString(R.plurals.rooms_num, familyBean.getRoomList().size(), Integer.valueOf(familyBean.getRoomList().size())) : this.f23976a.getResources().getString(R.string.no_rooms));
        homeListViewHolder.mDeviceNumbersTv.setText(familyBean.getDeviceCount() > 0 ? this.f23976a.getResources().getQuantityString(R.plurals.devices_num, familyBean.getDeviceCount(), Integer.valueOf(familyBean.getDeviceCount())) : this.f23976a.getResources().getString(R.string.no_devices));
        homeListViewHolder.itemView.setOnClickListener(new a(familyBean));
        o(homeListViewHolder.itemView, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new HomeListViewHolder(LayoutInflater.from(this.f23976a).inflate(m.i() ? R.layout.item_home_list_kasa : R.layout.item_home_list, viewGroup, false));
    }

    public void p(b bVar) {
        this.f23978c = bVar;
    }
}
