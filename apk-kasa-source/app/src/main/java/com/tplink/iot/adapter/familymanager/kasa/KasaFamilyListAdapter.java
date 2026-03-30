package com.tplink.iot.adapter.familymanager.kasa;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.d;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaFamilyListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24006a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24007b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f24008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<FamilyBean> f24009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f24010e;

    class AddHomeViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mAddRooms;

        public AddHomeViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
            this.mAddRooms.setText(R.string.add_home_item);
        }
    }

    public class AddHomeViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AddHomeViewHolder f24012b;

        @UiThread
        public AddHomeViewHolder_ViewBinding(AddHomeViewHolder addHomeViewHolder, View view) {
            this.f24012b = addHomeViewHolder;
            addHomeViewHolder.mAddRooms = (TextView) b.c.d(view, R.id.tv_add_rooms, "field 'mAddRooms'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            AddHomeViewHolder addHomeViewHolder = this.f24012b;
            if (addHomeViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f24012b = null;
            addHomeViewHolder.mAddRooms = null;
        }
    }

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
        private HomeListViewHolder f24014b;

        @UiThread
        public HomeListViewHolder_ViewBinding(HomeListViewHolder homeListViewHolder, View view) {
            this.f24014b = homeListViewHolder;
            homeListViewHolder.mHomeNameTv = (TextView) b.c.d(view, R.id.tv_home_name, "field 'mHomeNameTv'", TextView.class);
            homeListViewHolder.mRoomNumbersTv = (TextView) b.c.d(view, R.id.tv_room_numbers, "field 'mRoomNumbersTv'", TextView.class);
            homeListViewHolder.mDeviceNumbersTv = (TextView) b.c.d(view, R.id.tv_device_numbers, "field 'mDeviceNumbersTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            HomeListViewHolder homeListViewHolder = this.f24014b;
            if (homeListViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f24014b = null;
            homeListViewHolder.mHomeNameTv = null;
            homeListViewHolder.mRoomNumbersTv = null;
            homeListViewHolder.mDeviceNumbersTv = null;
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FamilyBean f24015a;

        a(FamilyBean familyBean) {
            this.f24015a = familyBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaFamilyListAdapter.this.f24010e != null) {
                KasaFamilyListAdapter.this.f24010e.hb(this.f24015a);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaFamilyListAdapter.this.f24010e.y4();
        }
    }

    public interface c {
        void hb(FamilyBean familyBean);

        void y4();
    }

    public KasaFamilyListAdapter(Context context) {
        this.f24008c = context;
    }

    private void p(View view, int i11) {
        if (view == null || i11 < 0 || i11 > getItemCount() - 1) {
            return;
        }
        if (n() == 1) {
            d.g(view);
            return;
        }
        if (i11 == 0) {
            d.i(view);
        } else if (i11 == n() - 1) {
            d.b(view);
        } else {
            d.e(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<FamilyBean> list = this.f24009d;
        if (list == null) {
            return 0;
        }
        return list.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return i11 == getItemCount() - 1 ? 1 : 0;
    }

    public int n() {
        List<FamilyBean> list = this.f24009d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void o(List<FamilyBean> list) {
        if (this.f24009d == null) {
            this.f24009d = new ArrayList();
        }
        this.f24009d.clear();
        this.f24009d.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (!(viewHolder instanceof HomeListViewHolder)) {
            if (viewHolder instanceof AddHomeViewHolder) {
                AddHomeViewHolder addHomeViewHolder = (AddHomeViewHolder) viewHolder;
                addHomeViewHolder.itemView.setOnClickListener(new b());
                d.g(addHomeViewHolder.itemView);
                return;
            }
            return;
        }
        FamilyBean familyBean = this.f24009d.get(i11);
        HomeListViewHolder homeListViewHolder = (HomeListViewHolder) viewHolder;
        if (familyBean.getDefault() && familyBean.getFamilyName() != null && familyBean.getFamilyName().isEmpty()) {
            homeListViewHolder.mHomeNameTv.setText(this.f24008c.getResources().getString(R.string.home_default_family));
        } else {
            homeListViewHolder.mHomeNameTv.setText(familyBean.getFamilyName());
        }
        homeListViewHolder.mRoomNumbersTv.setText(familyBean.getRoomList().size() > 0 ? this.f24008c.getResources().getQuantityString(R.plurals.rooms_num, familyBean.getRoomList().size(), Integer.valueOf(familyBean.getRoomList().size())) : this.f24008c.getResources().getString(R.string.no_rooms));
        homeListViewHolder.mDeviceNumbersTv.setText(familyBean.getDeviceCount() > 0 ? this.f24008c.getResources().getQuantityString(R.plurals.devices_num, familyBean.getDeviceCount(), Integer.valueOf(familyBean.getDeviceCount())) : this.f24008c.getResources().getString(R.string.no_devices));
        homeListViewHolder.itemView.setOnClickListener(new a(familyBean));
        p(homeListViewHolder.itemView, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 != 0 ? i11 != 1 ? new HomeListViewHolder(LayoutInflater.from(this.f24008c).inflate(R.layout.item_home_list_kasa, viewGroup, false)) : new AddHomeViewHolder(LayoutInflater.from(this.f24008c).inflate(R.layout.item_add_rooms_kasa, viewGroup, false)) : new HomeListViewHolder(LayoutInflater.from(this.f24008c).inflate(R.layout.item_home_list_kasa, viewGroup, false));
    }

    public void q(c cVar) {
        this.f24010e = cVar;
    }
}
