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
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.widget.GroupIconDrawable;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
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
import com.tplinkra.iot.devices.DeviceContext;
import es.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AddDeviceAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f23930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f23931e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23927a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23928b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23929c = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, mt.a> f23932f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f23933g = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<DeviceBean> f23934i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<GroupInfo> f23935k = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Map<String, List<BaseALIoTDevice>> f23936o = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TPIoTClientManager f23937p = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);

    class DeviceTitleViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceTitleTv;

        public DeviceTitleViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class DeviceTitleViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceTitleViewHolder f23939b;

        @UiThread
        public DeviceTitleViewHolder_ViewBinding(DeviceTitleViewHolder deviceTitleViewHolder, View view) {
            this.f23939b = deviceTitleViewHolder;
            deviceTitleViewHolder.mDeviceTitleTv = (TextView) b.c.d(view, R.id.tv_title, "field 'mDeviceTitleTv'", TextView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            DeviceTitleViewHolder deviceTitleViewHolder = this.f23939b;
            if (deviceTitleViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23939b = null;
            deviceTitleViewHolder.mDeviceTitleTv = null;
        }
    }

    static class DeviceViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceCategoryTv;

        @BindView
        ImageView mDeviceImageIv;

        @BindView
        View mDeviceItem;

        @BindView
        TextView mDeviceOfRoomTv;

        @BindView
        ImageView mDeviceSelectIv;

        public DeviceViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class DeviceViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceViewHolder f23940b;

        @UiThread
        public DeviceViewHolder_ViewBinding(DeviceViewHolder deviceViewHolder, View view) {
            this.f23940b = deviceViewHolder;
            deviceViewHolder.mDeviceItem = b.c.c(view, R.id.item_device, "field 'mDeviceItem'");
            deviceViewHolder.mDeviceImageIv = (ImageView) b.c.d(view, R.id.iv_device_image, "field 'mDeviceImageIv'", ImageView.class);
            deviceViewHolder.mDeviceCategoryTv = (TextView) b.c.d(view, R.id.tv_device_category, "field 'mDeviceCategoryTv'", TextView.class);
            deviceViewHolder.mDeviceOfRoomTv = (TextView) b.c.d(view, R.id.tv_device_of_room, "field 'mDeviceOfRoomTv'", TextView.class);
            deviceViewHolder.mDeviceSelectIv = (ImageView) b.c.d(view, R.id.iv_device_select, "field 'mDeviceSelectIv'", ImageView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            DeviceViewHolder deviceViewHolder = this.f23940b;
            if (deviceViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23940b = null;
            deviceViewHolder.mDeviceItem = null;
            deviceViewHolder.mDeviceImageIv = null;
            deviceViewHolder.mDeviceCategoryTv = null;
            deviceViewHolder.mDeviceOfRoomTv = null;
            deviceViewHolder.mDeviceSelectIv = null;
        }
    }

    static class GroupViewHolder extends RecyclerView.ViewHolder {

        @BindView
        TextView mDeviceCategoryTv;

        @BindView
        ImageView mDeviceImageIv;

        @BindView
        View mDeviceItem;

        @BindView
        TextView mDeviceOfRoomTv;

        @BindView
        ImageView mDeviceSelectIv;

        public GroupViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    public class GroupViewHolder_ViewBinding implements Unbinder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private GroupViewHolder f23941b;

        @UiThread
        public GroupViewHolder_ViewBinding(GroupViewHolder groupViewHolder, View view) {
            this.f23941b = groupViewHolder;
            groupViewHolder.mDeviceItem = b.c.c(view, R.id.item_device, "field 'mDeviceItem'");
            groupViewHolder.mDeviceImageIv = (ImageView) b.c.d(view, R.id.iv_device_image, "field 'mDeviceImageIv'", ImageView.class);
            groupViewHolder.mDeviceCategoryTv = (TextView) b.c.d(view, R.id.tv_device_category, "field 'mDeviceCategoryTv'", TextView.class);
            groupViewHolder.mDeviceOfRoomTv = (TextView) b.c.d(view, R.id.tv_device_of_room, "field 'mDeviceOfRoomTv'", TextView.class);
            groupViewHolder.mDeviceSelectIv = (ImageView) b.c.d(view, R.id.iv_device_select, "field 'mDeviceSelectIv'", ImageView.class);
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void j() {
            GroupViewHolder groupViewHolder = this.f23941b;
            if (groupViewHolder == null) {
                throw new IllegalStateException("Bindings already cleared.");
            }
            this.f23941b = null;
            groupViewHolder.mDeviceItem = null;
            groupViewHolder.mDeviceImageIv = null;
            groupViewHolder.mDeviceCategoryTv = null;
            groupViewHolder.mDeviceOfRoomTv = null;
            groupViewHolder.mDeviceSelectIv = null;
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GroupInfo f23942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f23943b;

        a(GroupInfo groupInfo, int i11) {
            this.f23942a = groupInfo;
            this.f23943b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AddDeviceAdapter.this.f23935k.contains(this.f23942a)) {
                AddDeviceAdapter.this.f23935k.remove(this.f23942a);
            } else {
                AddDeviceAdapter.this.f23935k.add(this.f23942a);
            }
            AddDeviceAdapter.this.notifyItemChanged(this.f23943b);
            if (AddDeviceAdapter.this.f23931e != null) {
                AddDeviceAdapter.this.f23931e.D0();
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceBean f23945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f23946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RecyclerView.ViewHolder f23947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f23948d;

        b(DeviceBean deviceBean, List list, RecyclerView.ViewHolder viewHolder, int i11) {
            this.f23945a = deviceBean;
            this.f23946b = list;
            this.f23947c = viewHolder;
            this.f23948d = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AddDeviceAdapter.this.f23934i.contains(this.f23945a)) {
                if (z.n(this.f23945a.getDeviceModel()) || yc0.c.z(this.f23945a.getDeviceModel())) {
                    AddDeviceAdapter.this.D(this.f23945a.getDeviceId(), this.f23946b);
                    if (z.n(this.f23945a.getDeviceModel())) {
                        AddDeviceAdapter.this.W(this.f23947c.itemView.getContext());
                    } else if (yc0.c.z(this.f23945a.getDeviceModel())) {
                        AddDeviceAdapter.this.Z(this.f23947c.itemView.getContext());
                    }
                } else if (AddDeviceAdapter.this.K(this.f23945a.getDeviceId())) {
                    List listE = AddDeviceAdapter.this.E(this.f23945a.getDeviceId());
                    if (listE.size() == 0) {
                        AddDeviceAdapter.this.f23934i.remove(this.f23945a);
                    } else {
                        AddDeviceAdapter.this.P(listE);
                    }
                } else {
                    AddDeviceAdapter.this.f23934i.remove(this.f23945a);
                }
            } else if (z.n(this.f23945a.getDeviceModel()) || yc0.c.z(this.f23945a.getDeviceModel())) {
                AddDeviceAdapter.this.Q(this.f23945a.getDeviceId(), this.f23946b);
                if (z.n(this.f23945a.getDeviceModel())) {
                    AddDeviceAdapter.this.a0(this.f23947c.itemView.getContext(), this.f23945a, this.f23946b);
                } else if (yc0.c.z(this.f23945a.getDeviceModel())) {
                    AddDeviceAdapter.this.b0(this.f23947c.itemView.getContext(), this.f23945a, this.f23946b);
                }
            } else if (AddDeviceAdapter.this.K(this.f23945a.getDeviceId())) {
                List listE2 = AddDeviceAdapter.this.E(this.f23945a.getDeviceId());
                if (listE2.size() == 0) {
                    AddDeviceAdapter.this.f23934i.add(this.f23945a);
                } else {
                    AddDeviceAdapter.this.C(this.f23946b, listE2);
                    AddDeviceAdapter.this.c0(listE2);
                }
            } else {
                AddDeviceAdapter.this.f23934i.add(this.f23945a);
            }
            AddDeviceAdapter.this.notifyItemChanged(this.f23948d);
            if (AddDeviceAdapter.this.f23931e != null) {
                AddDeviceAdapter.this.f23931e.D0();
            }
        }
    }

    class c implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f23950a;

        c(List list) {
            this.f23950a = list;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AddDeviceAdapter.this.P(this.f23950a);
            AddDeviceAdapter.this.notifyDataSetChanged();
            if (AddDeviceAdapter.this.f23931e != null) {
                AddDeviceAdapter.this.f23931e.D0();
            }
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23952a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f23952a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_CAMERA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23952a[EnumDeviceType.TAPO_DOORBELL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f23952a[EnumDeviceType.KASA_BULB.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f23952a[EnumDeviceType.KASA_HUB.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f23952a[EnumDeviceType.KASA_PLUG.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f23952a[EnumDeviceType.KASA_CAMERA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public interface e {
        void D0();
    }

    public AddDeviceAdapter(Context context) {
        this.f23930d = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(List<DeviceBean> list, List<String> list2) {
        if (list2 == null || list == null) {
            return;
        }
        for (String str : list2) {
            for (DeviceBean deviceBean : list) {
                if (deviceBean.getDeviceId().equals(str)) {
                    this.f23934i.add(deviceBean);
                }
            }
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(String str, List<DeviceBean> list) {
        List<String> listB = z.b(str);
        if (listB == null || listB.isEmpty()) {
            return;
        }
        for (String str2 : listB) {
            Iterator<DeviceBean> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    DeviceBean next = it.next();
                    if (str2.equals(next.getDeviceId()) && this.f23934i.contains(next)) {
                        this.f23934i.remove(next);
                        break;
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> E(String str) {
        DeviceContext parentDeviceContext;
        ArrayList arrayList = new ArrayList();
        DeviceContext deviceContextD = t7.a.d(str);
        if (deviceContextD == null || (parentDeviceContext = deviceContextD.getParentDeviceContext()) == null) {
            return arrayList;
        }
        Iterator<DeviceContext> it = t7.a.c(parentDeviceContext).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getDeviceId());
        }
        return arrayList;
    }

    private boolean I(mt.a aVar) {
        List<DeviceBean> listB = aVar.b();
        return listB != null && listB.size() > 0;
    }

    private boolean J(mt.a aVar) {
        List<GroupInfo> listC = aVar.c();
        return listC != null && listC.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K(String str) {
        return td0.b.y(t7.a.d(str));
    }

    private boolean L() {
        return m.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(DeviceBean deviceBean, List list, View view) {
        D(deviceBean.getDeviceId(), list);
        e eVar = this.f23931e;
        if (eVar != null) {
            eVar.D0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(DeviceBean deviceBean, List list, View view) {
        D(deviceBean.getDeviceId(), list);
        e eVar = this.f23931e;
        if (eVar != null) {
            eVar.D0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(List<String> list) {
        if (list == null || this.f23934i == null) {
            return;
        }
        for (String str : list) {
            Iterator<DeviceBean> it = this.f23934i.iterator();
            while (it.hasNext()) {
                if (it.next().getDeviceId().equals(str)) {
                    it.remove();
                }
            }
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(String str, List<DeviceBean> list) {
        List<String> listB = z.b(str);
        if (listB == null || listB.isEmpty()) {
            return;
        }
        for (String str2 : listB) {
            Iterator<DeviceBean> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    DeviceBean next = it.next();
                    if (str2.equals(next.getDeviceId()) && !this.f23934i.contains(next)) {
                        this.f23934i.add(next);
                        break;
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void R(java.lang.String r1, android.widget.ImageView r2, java.lang.String r3) {
        /*
            r0 = this;
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L15
            java.lang.String r1 = ac0.a.h(r3)
            com.tplink.libbasenetwork.base.BaseALIoTDevice r1 = com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager.W0(r1)
            boolean r3 = r1 instanceof com.tplink.libtapocameranetwork.bean.ALCameraDevice
            if (r3 == 0) goto L15
            com.tplink.libtapocameranetwork.bean.ALCameraDevice r1 = (com.tplink.libtapocameranetwork.bean.ALCameraDevice) r1
            goto L16
        L15:
            r1 = 0
        L16:
            android.content.Context r3 = r0.f23930d
            com.tplink.iot.Utils.iot.m.Y(r3, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.adapter.familymanager.AddDeviceAdapter.R(java.lang.String, android.widget.ImageView, java.lang.String):void");
    }

    private void U(String str, String str2, ImageView imageView, String str3, String str4, String str5) {
        switch (d.f23952a[EnumDeviceType.fromType(str).ordinal()]) {
            case 1:
                if (!jr.b.i(str4)) {
                    imageView.setImageResource(com.tplink.iot.Utils.iot.a.e(EnumBulbAvatarType.fromString(str2), str4));
                } else {
                    imageView.setImageResource(jr.b.b(EnumLightStripAvatarType.fromString(str2)));
                }
                break;
            case 2:
            case 3:
                imageView.setImageResource(y.n(EnumIoTAvatarType.fromString(str2), str4, str5));
                break;
            case 4:
                imageView.setImageResource(v.f(EnumHubAvatarType.fromString(str2), str4));
            case 5:
                imageView.setImageResource(bs.a.a(EnumKasaHubAvatarType.fromString(str2), true));
                break;
            case 6:
                imageView.setImageResource(a0.j(str2, str4, str5));
                break;
            case 7:
            case 8:
                imageView.setImageResource(pr.a.d(EnumSwitchAvatarType.fromString(str2), str4));
                break;
            case 9:
                imageView.setImageResource(tr.a.i(EnumSubGCommonAvatarType.fromString(str2)));
            case 10:
                imageView.setImageResource(g.a(EnumKasaTRVAvatarType.fromString(str2), str4, true));
                break;
            case 11:
            case 12:
                R(str2, imageView, str3);
                break;
            case 13:
            case 14:
            case 15:
            case 16:
                q.u(this.f23930d, this.f23937p.s1(ac0.a.h(str3)), imageView);
                break;
            default:
                imageView.setImageResource(R.mipmap.iot_bulb_36);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(Context context) {
        new TPMaterialDialogV2.Builder(context).j(context.getString(R.string.all_multi_outlet_deselected_msg)).o(R.string.common_ok, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(true).c(true).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(Context context) {
        new TPMaterialDialogV2.Builder(context).j(context.getString(R.string.all_switch_strip_deselected_msg)).o(R.string.common_ok, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(true).c(true).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(Context context, final DeviceBean deviceBean, final List<DeviceBean> list) {
        new TPMaterialDialogV2.Builder(context).j(context.getString(R.string.all_multi_outlet_child_devices_selected_msg)).l(R.string.text_deselect_all, R.color.common_tplink_light_gray, new TPMaterialDialogV2.d() { // from class: ip.b
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f79590a.M(deviceBean, list, view);
            }
        }).o(R.string.common_ok, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(Context context, final DeviceBean deviceBean, final List<DeviceBean> list) {
        new TPMaterialDialogV2.Builder(context).j(context.getString(R.string.all_switch_strip_child_devices_selected_msg)).l(R.string.text_deselect_all, R.color.common_tplink_light_gray, new TPMaterialDialogV2.d() { // from class: ip.a
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f79587a.O(deviceBean, list, view);
            }
        }).o(R.string.common_ok, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(List<String> list) {
        new TPMaterialDialogV2.Builder(this.f23930d).j(this.f23930d.getString(R.string.all_power_strip_child_devices_selected_msg)).l(R.string.text_deselect_all, R.color.common_tplink_light_gray, new c(list)).o(R.string.common_ok, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void d0(Map<String, mt.a> map) {
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            mt.a aVar = map.get(it.next());
            if (aVar != null) {
                List<DeviceBean> listB = aVar.b();
                if (listB != null && listB.size() > 1) {
                    ky.a.c(listB);
                }
                List<GroupInfo> listC = aVar.c();
                if (listC != null && listC.size() > 1) {
                    ky.a.d(listC);
                }
            }
        }
    }

    public List<DeviceBean> F() {
        return this.f23934i;
    }

    public List<GroupInfo> G() {
        return this.f23935k;
    }

    public int H() {
        List<DeviceBean> list = this.f23934i;
        int size = list == null ? 0 : list.size();
        List<GroupInfo> list2 = this.f23935k;
        return size + (list2 != null ? list2.size() : 0);
    }

    public void T(Map<String, mt.a> map, Map<String, List<BaseALIoTDevice>> map2) {
        if (map == null) {
            return;
        }
        this.f23932f.clear();
        this.f23932f.putAll(map);
        d0(this.f23932f);
        this.f23933g.clear();
        this.f23933g.addAll(this.f23932f.keySet());
        this.f23936o.clear();
        if (map2 != null && map2.size() > 0) {
            this.f23936o.putAll(map2);
            this.f23933g.addAll(this.f23936o.keySet());
        }
        notifyDataSetChanged();
    }

    public void V(e eVar) {
        this.f23931e = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int iE = 0;
        for (String str : this.f23933g) {
            iE = iE + (this.f23932f.containsKey(str) ? this.f23932f.get(str).e() : this.f23936o.get(str).size()) + 1;
        }
        return iE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        int size;
        int iD;
        if (i11 == 0) {
            return 1;
        }
        int i12 = 0;
        for (String str : this.f23933g) {
            if (this.f23932f.containsKey(str)) {
                size = this.f23932f.get(str).e();
                iD = this.f23932f.get(str).d();
            } else {
                size = this.f23936o.get(str).size();
                iD = 0;
            }
            i12 = i12 + size + 1;
            if (i11 == i12) {
                return 1;
            }
            if (i11 >= i12 - iD && i11 < i12) {
                return 3;
            }
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
        int i12;
        DeviceBean deviceBean;
        GroupInfo groupInfo;
        if (i11 == 0) {
            ((DeviceTitleViewHolder) viewHolder).mDeviceTitleTv.setText(this.f23933g.get(0));
            return;
        }
        Iterator<String> it = this.f23933g.iterator();
        int iE = 0;
        while (true) {
            int i13 = iE;
            if (!it.hasNext()) {
                return;
            }
            String next = it.next();
            iE += (this.f23932f.containsKey(next) ? this.f23932f.get(next).e() : this.f23936o.get(next).size()) + 1;
            if (i13 == i11) {
                ((DeviceTitleViewHolder) viewHolder).mDeviceTitleTv.setText(next);
                return;
            }
            if (i11 > i13 && i11 < iE) {
                boolean zContainsKey = this.f23932f.containsKey(next);
                int i14 = R.mipmap.radio_button_off;
                if (!zContainsKey) {
                    DeviceViewHolder deviceViewHolder = (DeviceViewHolder) viewHolder;
                    int i15 = (i11 - i13) - 1;
                    List<BaseALIoTDevice> list = this.f23936o.get(next);
                    if (list == null || list.isEmpty() || i15 < 0 || i15 >= list.size()) {
                        return;
                    }
                    BaseALIoTDevice baseALIoTDevice = list.get(i15);
                    deviceViewHolder.mDeviceCategoryTv.setText(q.h(this.f23930d, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
                    q.y(this.f23930d, baseALIoTDevice, deviceViewHolder.mDeviceImageIv);
                    deviceViewHolder.mDeviceSelectIv.setImageResource(R.mipmap.radio_button_off);
                    deviceViewHolder.mDeviceItem.setAlpha(0.4f);
                    deviceViewHolder.mDeviceItem.setEnabled(false);
                    deviceViewHolder.mDeviceOfRoomTv.setVisibility(8);
                    if (list.size() == 1) {
                        com.tplink.libbaseui.base.utils.d.g(deviceViewHolder.itemView);
                        return;
                    }
                    if (i15 == 0) {
                        com.tplink.libbaseui.base.utils.d.i(deviceViewHolder.itemView);
                        return;
                    } else if (i15 == list.size() - 1) {
                        com.tplink.libbaseui.base.utils.d.b(deviceViewHolder.itemView);
                        return;
                    } else {
                        com.tplink.libbaseui.base.utils.d.e(deviceViewHolder.itemView);
                        return;
                    }
                }
                mt.a aVar = this.f23932f.get(next);
                if (aVar == null) {
                    return;
                }
                if (!(viewHolder instanceof GroupViewHolder)) {
                    DeviceViewHolder deviceViewHolder2 = (DeviceViewHolder) viewHolder;
                    List<DeviceBean> listB = aVar.b();
                    if (listB == null || listB.isEmpty() || (i11 - i13) - 1 < 0 || i12 >= listB.size() || (deviceBean = listB.get(i12)) == null) {
                        return;
                    }
                    if (!deviceViewHolder2.mDeviceItem.isEnabled()) {
                        deviceViewHolder2.mDeviceItem.setAlpha(1.0f);
                        deviceViewHolder2.mDeviceItem.setEnabled(true);
                    }
                    deviceViewHolder2.mDeviceCategoryTv.setText(q.h(this.f23930d, deviceBean.getDeviceType(), deviceBean.getDeviceName(), deviceBean.getDeviceModel()));
                    deviceViewHolder2.mDeviceOfRoomTv.setText(deviceBean.getRoomName());
                    deviceViewHolder2.mDeviceOfRoomTv.setVisibility(0);
                    if (this.f23934i.contains(deviceBean)) {
                        i14 = R.mipmap.radio_button_on;
                    }
                    deviceViewHolder2.mDeviceSelectIv.setImageResource(i14);
                    deviceViewHolder2.mDeviceSelectIv.setClickable(false);
                    U(deviceBean.getDeviceType(), deviceBean.getAvatarUrl(), deviceViewHolder2.mDeviceImageIv, deviceBean.getDeviceId(), deviceBean.getDeviceModel(), deviceBean.getSpecs());
                    deviceViewHolder2.mDeviceImageIv.setActivated(true);
                    deviceViewHolder2.itemView.setOnClickListener(new b(deviceBean, listB, viewHolder, i11));
                    View view = deviceViewHolder2.itemView;
                    if (J(aVar)) {
                        if (i12 == 0) {
                            com.tplink.libbaseui.base.utils.d.i(view);
                            return;
                        } else {
                            com.tplink.libbaseui.base.utils.d.e(view);
                            return;
                        }
                    }
                    if (listB.size() == 1) {
                        com.tplink.libbaseui.base.utils.d.g(view);
                        return;
                    }
                    if (i12 == 0) {
                        com.tplink.libbaseui.base.utils.d.i(view);
                        return;
                    } else if (i12 == listB.size() - 1) {
                        com.tplink.libbaseui.base.utils.d.b(view);
                        return;
                    } else {
                        com.tplink.libbaseui.base.utils.d.e(view);
                        return;
                    }
                }
                List<GroupInfo> listC = aVar.c();
                if (listC == null || listC.isEmpty()) {
                    return;
                }
                int size = listC.size();
                int i16 = (i11 + size) - iE;
                if (i16 < 0 || i16 >= size || (groupInfo = listC.get(i16)) == null) {
                    return;
                }
                GroupViewHolder groupViewHolder = (GroupViewHolder) viewHolder;
                groupViewHolder.mDeviceCategoryTv.setText(t.d(this.f23930d, groupInfo.getName()));
                groupViewHolder.mDeviceOfRoomTv.setText(t.a(groupInfo));
                if (this.f23935k.contains(groupInfo)) {
                    i14 = R.mipmap.radio_button_on;
                }
                groupViewHolder.mDeviceSelectIv.setImageResource(i14);
                groupViewHolder.mDeviceSelectIv.setClickable(false);
                if (L()) {
                    t.i(groupInfo, groupViewHolder.mDeviceImageIv);
                    groupViewHolder.mDeviceImageIv.setActivated(true);
                } else {
                    groupViewHolder.mDeviceImageIv.setImageDrawable(new GroupIconDrawable(this.f23930d, groupInfo));
                }
                groupViewHolder.itemView.setOnClickListener(new a(groupInfo, i11));
                View view2 = groupViewHolder.itemView;
                if (I(aVar)) {
                    if (size == 1 || i16 == size - 1) {
                        com.tplink.libbaseui.base.utils.d.b(view2);
                        return;
                    } else {
                        com.tplink.libbaseui.base.utils.d.e(view2);
                        return;
                    }
                }
                if (size == 1) {
                    com.tplink.libbaseui.base.utils.d.g(view2);
                    return;
                }
                if (i16 == 0) {
                    com.tplink.libbaseui.base.utils.d.i(view2);
                    return;
                } else if (i16 == size - 1) {
                    com.tplink.libbaseui.base.utils.d.b(view2);
                    return;
                } else {
                    com.tplink.libbaseui.base.utils.d.f(view2);
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        RecyclerView.ViewHolder deviceTitleViewHolder;
        if (i11 != 1) {
            int i12 = R.layout.item_device_kasa;
            if (i11 == 2) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f23930d);
                if (!L()) {
                    i12 = R.layout.item_device;
                }
                deviceTitleViewHolder = new DeviceViewHolder(layoutInflaterFrom.inflate(i12, viewGroup, false));
            } else if (i11 != 3) {
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(this.f23930d);
                if (!L()) {
                    i12 = R.layout.item_device;
                }
                deviceTitleViewHolder = new DeviceViewHolder(layoutInflaterFrom2.inflate(i12, viewGroup, false));
            } else {
                deviceTitleViewHolder = new GroupViewHolder(LayoutInflater.from(this.f23930d).inflate(L() ? R.layout.item_group_kasa : R.layout.item_group, viewGroup, false));
            }
        } else {
            deviceTitleViewHolder = new DeviceTitleViewHolder(LayoutInflater.from(this.f23930d).inflate(L() ? R.layout.item_list_title_kasa : R.layout.item_list_title, viewGroup, false));
        }
        return deviceTitleViewHolder;
    }
}
