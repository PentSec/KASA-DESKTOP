package com.tplink.iot.adapter.familymanager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.widget.GroupIconDrawable;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaHubAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumLightStripAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import es.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RoomDetailAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23983a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23984b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23985c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23986d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23987e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f23988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<DeviceBean> f23989g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<GroupInfo> f23990i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f23991k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private f f23992o;

    static class AddDeviceViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mAddDeviceTv;

        public AddDeviceViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
            this.mAddDeviceTv.setText(R.string.add_devices);
        }
    }

    public class AddDeviceViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AddDeviceViewHolder f23993b;

        @UiThread
        public AddDeviceViewHolder_ViewBinding(AddDeviceViewHolder addDeviceViewHolder, View view) {
            this.f23993b = addDeviceViewHolder;
            addDeviceViewHolder.mAddDeviceTv = (TextView) b.c.d(view, R.id.tv_add_rooms, "field 'mAddDeviceTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            AddDeviceViewHolder addDeviceViewHolder = this.f23993b;
            if (addDeviceViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23993b = null;
            addDeviceViewHolder.mAddDeviceTv = null;
        }
    }

    class DeviceTitleViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceTitle;

        public DeviceTitleViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
            this.mDeviceTitle.setText(R.string.devices);
        }
    }

    public class DeviceTitleViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceTitleViewHolder f23995b;

        @UiThread
        public DeviceTitleViewHolder_ViewBinding(DeviceTitleViewHolder deviceTitleViewHolder, View view) {
            this.f23995b = deviceTitleViewHolder;
            deviceTitleViewHolder.mDeviceTitle = (TextView) b.c.d(view, R.id.tv_title, "field 'mDeviceTitle'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            DeviceTitleViewHolder deviceTitleViewHolder = this.f23995b;
            if (deviceTitleViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23995b = null;
            deviceTitleViewHolder.mDeviceTitle = null;
        }
    }

    static class DeviceViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceCategoryTv;

        @BindView
        ImageView mDeviceDeleteIv;

        @BindView
        ImageView mDeviceImageIv;

        public DeviceViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class DeviceViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceViewHolder f23996b;

        @UiThread
        public DeviceViewHolder_ViewBinding(DeviceViewHolder deviceViewHolder, View view) {
            this.f23996b = deviceViewHolder;
            deviceViewHolder.mDeviceImageIv = (ImageView) b.c.d(view, R.id.iv_device_image, "field 'mDeviceImageIv'", ImageView.class);
            deviceViewHolder.mDeviceCategoryTv = (TextView) b.c.d(view, R.id.tv_device_category, "field 'mDeviceCategoryTv'", TextView.class);
            deviceViewHolder.mDeviceDeleteIv = (ImageView) b.c.d(view, R.id.iv_device_select, "field 'mDeviceDeleteIv'", ImageView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            DeviceViewHolder deviceViewHolder = this.f23996b;
            if (deviceViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23996b = null;
            deviceViewHolder.mDeviceImageIv = null;
            deviceViewHolder.mDeviceCategoryTv = null;
            deviceViewHolder.mDeviceDeleteIv = null;
        }
    }

    static class GroupViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceCategoryTv;

        @BindView
        ImageView mDeviceDeleteIv;

        @BindView
        ImageView mDeviceImageIv;

        public GroupViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class GroupViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private GroupViewHolder f23997b;

        @UiThread
        public GroupViewHolder_ViewBinding(GroupViewHolder groupViewHolder, View view) {
            this.f23997b = groupViewHolder;
            groupViewHolder.mDeviceImageIv = (ImageView) b.c.d(view, R.id.iv_device_image, "field 'mDeviceImageIv'", ImageView.class);
            groupViewHolder.mDeviceCategoryTv = (TextView) b.c.d(view, R.id.tv_device_category, "field 'mDeviceCategoryTv'", TextView.class);
            groupViewHolder.mDeviceDeleteIv = (ImageView) b.c.d(view, R.id.iv_device_select, "field 'mDeviceDeleteIv'", ImageView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            GroupViewHolder groupViewHolder = this.f23997b;
            if (groupViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23997b = null;
            groupViewHolder.mDeviceImageIv = null;
            groupViewHolder.mDeviceCategoryTv = null;
            groupViewHolder.mDeviceDeleteIv = null;
        }
    }

    static class RoomNameViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mRoomNameTv;

        @BindView
        TextView mRoomTitleTv;

        public RoomNameViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
            this.mRoomTitleTv.setText(R.string.room_name);
            this.mRoomNameTv.setText("");
        }
    }

    public class RoomNameViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RoomNameViewHolder f23998b;

        @UiThread
        public RoomNameViewHolder_ViewBinding(RoomNameViewHolder roomNameViewHolder, View view) {
            this.f23998b = roomNameViewHolder;
            roomNameViewHolder.mRoomTitleTv = (TextView) b.c.d(view, R.id.tv_home_detail_title, "field 'mRoomTitleTv'", TextView.class);
            roomNameViewHolder.mRoomNameTv = (TextView) b.c.d(view, R.id.tv_home_detail_name, "field 'mRoomNameTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            RoomNameViewHolder roomNameViewHolder = this.f23998b;
            if (roomNameViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23998b = null;
            roomNameViewHolder.mRoomTitleTv = null;
            roomNameViewHolder.mRoomNameTv = null;
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RoomDetailAdapter.this.f23992o != null) {
                RoomDetailAdapter.this.f23992o.E6();
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24000a;

        b(int i11) {
            this.f24000a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RoomDetailAdapter.this.f23992o != null) {
                RoomDetailAdapter.this.f23992o.J9((DeviceBean) RoomDetailAdapter.this.f23989g.get(this.f24000a - RoomDetailAdapter.this.s()));
            }
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24002a;

        c(int i11) {
            this.f24002a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RoomDetailAdapter.this.f23992o != null) {
                RoomDetailAdapter.this.f23992o.mb((GroupInfo) RoomDetailAdapter.this.f23990i.get(this.f24002a - RoomDetailAdapter.this.u()));
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RoomDetailAdapter.this.f23992o.a5();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24005a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f24005a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24005a[EnumDeviceType.TAPO_HUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24005a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24005a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24005a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24005a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24005a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24005a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24005a[EnumDeviceType.TAPO_PLUG.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public interface f {
        void E6();

        void J9(DeviceBean deviceBean);

        void a5();

        void mb(GroupInfo groupInfo);
    }

    public RoomDetailAdapter(Context context) {
        this.f23988f = context;
    }

    private int r() {
        List<DeviceBean> list = this.f23989g;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int s() {
        return t() + 2;
    }

    private int t() {
        List<GroupInfo> list = this.f23990i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int u() {
        return 2;
    }

    private int v(String str, String str2, String str3, String str4) {
        switch (e.f24005a[EnumDeviceType.fromType(str).ordinal()]) {
            case 1:
                return jr.b.i(str2) ? jr.b.c(EnumLightStripAvatarType.fromString(str3)) : com.tplink.iot.Utils.iot.a.f(EnumBulbAvatarType.fromString(str3), str2);
            case 2:
                return v.g(EnumHubAvatarType.fromString(str3), str2);
            case 3:
                return bs.a.a(EnumKasaHubAvatarType.fromString(str3), true);
            case 4:
                return a0.k(str3, str2, str4);
            case 5:
            case 6:
                return pr.a.e(EnumSwitchAvatarType.fromString(str3), str2);
            case 7:
                return tr.a.j(EnumSubGCommonAvatarType.fromString(str3));
            case 8:
                return g.a(EnumKasaTRVAvatarType.fromString(str3), str2, true);
            default:
                return y.o(EnumIoTAvatarType.fromString(str3), str2, str4);
        }
    }

    private int w() {
        return r() + t();
    }

    private boolean x() {
        return m.i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (w() == 0) {
            return 3;
        }
        return 3 + w();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return 1;
        }
        if (i11 == getItemCount() - 1) {
            return 4;
        }
        return i11 < t() + 2 ? 3 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
        if (viewHolder instanceof RoomNameViewHolder) {
            ((RoomNameViewHolder) viewHolder).mRoomNameTv.setText(this.f23991k);
            viewHolder.itemView.setOnClickListener(new a());
            com.tplink.libbaseui.base.utils.d.g(viewHolder.itemView);
            return;
        }
        if (viewHolder instanceof DeviceTitleViewHolder) {
            return;
        }
        if (viewHolder instanceof DeviceViewHolder) {
            DeviceViewHolder deviceViewHolder = (DeviceViewHolder) viewHolder;
            DeviceBean deviceBean = this.f23989g.get(i11 - s());
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(deviceBean.getDeviceId()));
            if (baseALIoTDeviceW0 != null) {
                deviceViewHolder.mDeviceCategoryTv.setText(q.h(this.f23988f, baseALIoTDeviceW0.getDeviceType(), baseALIoTDeviceW0.getDeviceName(), baseALIoTDeviceW0.getDeviceModel()));
                q.t(this.f23988f, baseALIoTDeviceW0, deviceViewHolder.mDeviceImageIv);
            } else {
                deviceViewHolder.mDeviceCategoryTv.setText(q.h(this.f23988f, deviceBean.getDeviceType(), deviceBean.getDeviceName(), deviceBean.getDeviceModel()));
                deviceViewHolder.mDeviceImageIv.setImageResource(v(deviceBean.getDeviceType(), deviceBean.getDeviceModel(), deviceBean.getAvatarUrl(), deviceBean.getSpecs()));
            }
            deviceViewHolder.mDeviceImageIv.setActivated(true);
            deviceViewHolder.mDeviceDeleteIv.setOnClickListener(new b(i11));
            if (this.f23989g.size() == 1) {
                if (this.f23990i.size() == 0) {
                    com.tplink.libbaseui.base.utils.d.g(deviceViewHolder.itemView);
                    return;
                } else {
                    com.tplink.libbaseui.base.utils.d.b(deviceViewHolder.itemView);
                    return;
                }
            }
            if (this.f23990i.size() != 0) {
                if (i11 - s() == this.f23989g.size() - 1) {
                    com.tplink.libbaseui.base.utils.d.b(deviceViewHolder.itemView);
                    return;
                } else {
                    com.tplink.libbaseui.base.utils.d.e(deviceViewHolder.itemView);
                    return;
                }
            }
            if (i11 - s() == 0) {
                com.tplink.libbaseui.base.utils.d.i(deviceViewHolder.itemView);
                return;
            } else if (i11 - s() == this.f23989g.size() - 1) {
                com.tplink.libbaseui.base.utils.d.b(deviceViewHolder.itemView);
                return;
            } else {
                com.tplink.libbaseui.base.utils.d.e(deviceViewHolder.itemView);
                return;
            }
        }
        if (!(viewHolder instanceof GroupViewHolder)) {
            if (viewHolder instanceof AddDeviceViewHolder) {
                viewHolder.itemView.setOnClickListener(new d());
                com.tplink.libbaseui.base.utils.d.g(viewHolder.itemView);
                return;
            }
            return;
        }
        GroupViewHolder groupViewHolder = (GroupViewHolder) viewHolder;
        GroupInfo groupInfo = this.f23990i.get(i11 - u());
        groupViewHolder.mDeviceCategoryTv.setText(t.d(this.f23988f, groupInfo.getName()));
        if (m.i()) {
            groupViewHolder.mDeviceImageIv.setImageResource(R.drawable.ic_groups_icon);
            groupViewHolder.mDeviceImageIv.setActivated(true);
        } else {
            groupViewHolder.mDeviceImageIv.setImageDrawable(new GroupIconDrawable(this.f23988f, groupInfo));
        }
        groupViewHolder.mDeviceDeleteIv.setOnClickListener(new c(i11));
        if (this.f23990i.size() == 1) {
            if (this.f23989g.size() == 0) {
                com.tplink.libbaseui.base.utils.d.g(groupViewHolder.itemView);
                return;
            } else {
                com.tplink.libbaseui.base.utils.d.i(groupViewHolder.itemView);
                return;
            }
        }
        if (this.f23989g.size() != 0) {
            if (i11 == 2) {
                com.tplink.libbaseui.base.utils.d.i(groupViewHolder.itemView);
                return;
            } else {
                com.tplink.libbaseui.base.utils.d.e(groupViewHolder.itemView);
                return;
            }
        }
        int i12 = i11 - 2;
        if (i12 == 0) {
            com.tplink.libbaseui.base.utils.d.i(groupViewHolder.itemView);
        } else if (i12 == this.f23990i.size() - 1) {
            com.tplink.libbaseui.base.utils.d.b(groupViewHolder.itemView);
        } else {
            com.tplink.libbaseui.base.utils.d.e(groupViewHolder.itemView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        RecyclerView.ViewHolder roomNameViewHolder;
        int i12 = R.layout.item_home_detail_normal_kasa;
        if (i11 == 0) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f23988f);
            if (!x()) {
                i12 = R.layout.item_home_detail_normal;
            }
            roomNameViewHolder = new RoomNameViewHolder(layoutInflaterFrom.inflate(i12, viewGroup, false));
        } else if (i11 == 1) {
            roomNameViewHolder = new DeviceTitleViewHolder(LayoutInflater.from(this.f23988f).inflate(x() ? R.layout.item_list_title_kasa : R.layout.item_list_title, viewGroup, false));
        } else if (i11 == 2) {
            roomNameViewHolder = new DeviceViewHolder(LayoutInflater.from(this.f23988f).inflate(x() ? R.layout.item_device_family_kasa : R.layout.item_device_family, viewGroup, false));
        } else if (i11 == 3) {
            roomNameViewHolder = new GroupViewHolder(LayoutInflater.from(this.f23988f).inflate(x() ? R.layout.item_group_family_kasa : R.layout.item_group_family, viewGroup, false));
        } else if (i11 != 4) {
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(this.f23988f);
            if (!x()) {
                i12 = R.layout.item_home_detail_normal;
            }
            roomNameViewHolder = new DeviceViewHolder(layoutInflaterFrom2.inflate(i12, viewGroup, false));
        } else {
            roomNameViewHolder = new AddDeviceViewHolder(LayoutInflater.from(this.f23988f).inflate(x() ? R.layout.item_add_rooms_kasa : R.layout.item_add_rooms, viewGroup, false));
        }
        return roomNameViewHolder;
    }

    public void y(String str, List<DeviceBean> list, List<GroupInfo> list2) {
        if (str == null) {
            return;
        }
        this.f23991k = str;
        if (this.f23989g == null) {
            this.f23989g = new ArrayList();
        }
        this.f23989g.clear();
        if (list != null) {
            this.f23989g.addAll(list);
        }
        if (this.f23990i == null) {
            this.f23990i = new ArrayList();
        }
        this.f23990i.clear();
        if (list2 != null) {
            this.f23990i.addAll(list2);
        }
        notifyDataSetChanged();
    }

    public void z(f fVar) {
        this.f23992o = fVar;
    }
}
