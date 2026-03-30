package com.tplink.iot.adapter.home;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.model.home.DeviceInfoHolder;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.model.home.TitleHolder;
import com.tplink.iot.viewmodel.home.j;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt.g;
import nt.i;
import nt.k;
import yc0.c;

/* JADX INFO: loaded from: classes4.dex */
public class RoomDeviceListAdapter extends RecyclerView.Adapter implements DeviceInfoHolder.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f24310a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Animation f24314e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private lp.a f24318k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, g> f24312c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24313d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24315f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24316g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f24317i = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final List<i> f24311b = new ArrayList();

    class a extends GridLayoutManager.SpanSizeLookup {
        a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            return RoomDeviceListAdapter.this.f24311b.get(i11).b() ? 2 : 1;
        }
    }

    public RoomDeviceListAdapter(Activity activity) {
        this.f24310a = activity;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f24310a, R.anim.anim_common_roate);
        this.f24314e = animationLoadAnimation;
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
    }

    protected static String n(Context context, String str, BaseALIoTDevice baseALIoTDevice) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        return EnumDeviceType.TAPO_BULB == enumDeviceTypeFromType ? context.getResources().getString(R.string.iot_bulbs) : EnumDeviceType.TAPO_CAMERA == enumDeviceTypeFromType ? c.k(enumDeviceTypeFromType, baseALIoTDevice.getDeviceModel()) ? context.getResources().getString(R.string.iot_doorbells) : context.getResources().getString(R.string.iot_cameras) : EnumDeviceType.TAPO_DOORBELL == enumDeviceTypeFromType ? context.getResources().getString(R.string.iot_doorbells) : EnumDeviceType.TAPO_HUB == enumDeviceTypeFromType ? context.getResources().getString(R.string.iot_hubs) : EnumDeviceType.TAPO_SENSOR == enumDeviceTypeFromType ? a0.s(baseALIoTDevice) ? context.getResources().getString(R.string.iot_switches) : context.getResources().getString(R.string.iot_sensors) : (EnumDeviceType.TAPO_SWITCH == enumDeviceTypeFromType || EnumDeviceType.TAPO_REMODEL_KASA_SWITCH == enumDeviceTypeFromType) ? context.getResources().getString(R.string.iot_switches) : EnumDeviceType.TAPO_ENERGY == enumDeviceTypeFromType ? context.getResources().getString(R.string.iot_thermostats) : EnumDeviceType.ROBOVAC == enumDeviceTypeFromType ? context.getResources().getString(R.string.iot_robot_vacuums) : context.getResources().getString(R.string.iot_plugs);
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void L0(g gVar) {
        lp.a aVar = this.f24318k;
        if (aVar != null) {
            aVar.L0(gVar);
        }
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void N(g gVar) {
        lp.a aVar = this.f24318k;
        if (aVar != null) {
            aVar.N(gVar);
        }
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void X() {
        lp.a aVar = this.f24318k;
        if (aVar != null) {
            aVar.k(this.f24312c.size());
        }
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public boolean Y() {
        return this.f24313d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24311b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        if (i11 < 0 || i11 >= this.f24311b.size()) {
            return 0L;
        }
        i iVar = this.f24311b.get(i11);
        if (TextUtils.isEmpty(iVar instanceof k ? ((k) iVar).d() : iVar instanceof HomeGroupBean ? ((HomeGroupBean) iVar).d() : iVar instanceof LocalDeviceBean ? ((LocalDeviceBean) iVar).d() : "")) {
            return 0L;
        }
        return r4.hashCode();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (this.f24311b.isEmpty()) {
            return 1;
        }
        return this.f24311b.get(i11).a();
    }

    public void m(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f24312c.remove(ac0.a.h(it.next()));
        }
        notifyDataSetChanged();
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void n1(int i11, g gVar, boolean z11) {
        lp.a aVar = this.f24318k;
        if (aVar != null) {
            aVar.n1(i11, gVar, z11);
        }
    }

    public List<g> o() {
        return new ArrayList(this.f24312c.values());
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void o1(g gVar) {
        this.f24312c.remove(gVar.e());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        ((GridLayoutManager) recyclerView.getLayoutManager()).setSpanSizeLookup(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (viewHolder instanceof DeviceInfoHolder) {
            i iVar = this.f24311b.get(i11);
            if (iVar instanceof g) {
                ((DeviceInfoHolder) viewHolder).G((g) iVar, i11, this);
                return;
            }
            return;
        }
        if (viewHolder instanceof TitleHolder) {
            i iVar2 = this.f24311b.get(i11);
            if (iVar2 instanceof k) {
                ((TitleHolder) viewHolder).k((k) iVar2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new TitleHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_all_devices_category_iot_typet_layout, viewGroup, false)) : new DeviceInfoHolder(this.f24310a, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_device_info, viewGroup, false), this.f24314e, this.f24315f, this.f24316g);
    }

    public boolean p() {
        ArrayList<g> arrayList = new ArrayList(this.f24312c.values());
        if (arrayList.isEmpty()) {
            return false;
        }
        for (g gVar : arrayList) {
            if (gVar instanceof LocalDeviceBean) {
                if (!((LocalDeviceBean) gVar).n()) {
                    return true;
                }
            } else if ((gVar instanceof HomeGroupBean) && !((HomeGroupBean) gVar).j()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public boolean p1(g gVar) {
        return this.f24312c.containsValue(gVar);
    }

    public void q() {
        notifyDataSetChanged();
    }

    public void r(List<g> list) {
        this.f24311b.clear();
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (g gVar : list) {
                if (gVar instanceof LocalDeviceBean) {
                    LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                    if (localDeviceBean.g() != null) {
                        String strC = j.c(localDeviceBean.g());
                        if (EnumDeviceType.KASA_CAMERA.getDeviceType().equals(strC)) {
                            strC = EnumDeviceType.TAPO_CAMERA.getDeviceType();
                        } else if (EnumDeviceType.KASA_BULB.getDeviceType().equals(strC)) {
                            strC = EnumDeviceType.TAPO_BULB.getDeviceType();
                        } else if (EnumDeviceType.KASA_HUB.getDeviceType().equals(strC) || EnumDeviceType.TAPO_REMODEL_KASA_HUB.getDeviceType().equals(strC)) {
                            strC = EnumDeviceType.TAPO_HUB.getDeviceType();
                        } else if (EnumDeviceType.KASA_PLUG.getDeviceType().equals(strC) || EnumDeviceType.TAPO_REMODEL_KASA_PLUG.equals(strC)) {
                            strC = qz.a.f(localDeviceBean.g()) ? EnumDeviceType.TAPO_SWITCH.getDeviceType() : EnumDeviceType.TAPO_PLUG.getDeviceType();
                        } else {
                            EnumDeviceType enumDeviceType = EnumDeviceType.TAPO_ENERGY;
                            if (enumDeviceType.getDeviceType().equals(strC) || EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.getDeviceType().equals(strC)) {
                                strC = enumDeviceType.getDeviceType();
                            }
                        }
                        if (map.get(strC) == null) {
                            map.put(strC, Boolean.TRUE);
                            this.f24311b.add(new k(n(this.f24310a, strC, localDeviceBean.g())));
                        }
                        this.f24311b.add(gVar);
                    }
                } else if ((gVar instanceof HomeGroupBean) && ((HomeGroupBean) gVar).h() != null) {
                    if (map.get(MigrationParams.Trait.GROUP) == null) {
                        map.put(MigrationParams.Trait.GROUP, Boolean.TRUE);
                        this.f24311b.add(new k(this.f24310a.getString(R.string.groups)));
                    }
                    this.f24311b.add(gVar);
                }
            }
        }
        if (map.size() == 1 && !this.f24317i) {
            this.f24311b.remove(0);
        }
        notifyDataSetChanged();
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void r1(boolean z11) {
        this.f24313d = z11;
        if (!z11) {
            this.f24312c.clear();
        }
        notifyDataSetChanged();
    }

    public void s(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            if (!this.f24312c.containsKey(ac0.a.h(str))) {
                for (i iVar : this.f24311b) {
                    if (iVar instanceof g) {
                        g gVar = (g) iVar;
                        if (gVar.e().equals(ac0.a.h(str))) {
                            this.f24312c.put(gVar.e(), gVar);
                        }
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void s1(g gVar) {
        lp.a aVar = this.f24318k;
        if (aVar != null) {
            aVar.E0(gVar);
        }
    }

    public void t(boolean z11) {
        this.f24315f = z11;
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void t1(g gVar) {
        this.f24312c.put(gVar.e(), gVar);
    }

    public void u(lp.a aVar) {
        this.f24318k = aVar;
    }

    public void v(boolean z11) {
        this.f24317i = z11;
    }

    public void w(boolean z11) {
        this.f24316g = z11;
    }
}
