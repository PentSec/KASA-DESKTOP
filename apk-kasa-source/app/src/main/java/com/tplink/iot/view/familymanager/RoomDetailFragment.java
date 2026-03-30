package com.tplink.iot.view.familymanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.adapter.familymanager.RoomDetailAdapter;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.viewmodel.familymanager.RoomViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RoomDetailFragment extends BaseFragment implements RoomDetailAdapter.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RoomDetailAdapter f49994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RoomViewModel f49995d;

    @BindView
    Button mDeleteRoomButton;

    @BindView
    RecyclerView mRoomDeviceListRecyclerView;

    @BindView
    Toolbar mToolbar;

    @BindView
    TextView mToolbarTitle;

    class a implements TPMaterialDialogV2.d {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            f0.w(RoomDetailFragment.this.getActivity());
            RoomViewModel roomViewModel = RoomDetailFragment.this.f49995d;
            FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
            roomViewModel.v(familyDataManager.getCurFamily().getFamilyId(), familyDataManager.getCurRoombean().getRoomId());
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool == null || !bool.booleanValue()) {
                f0.A(RoomDetailFragment.this.getActivity(), R.string.operation_failed_try_again);
            } else {
                RoomDetailFragment.this.getActivity().finish();
            }
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool == null || !bool.booleanValue()) {
                f0.A(RoomDetailFragment.this.getActivity(), R.string.operation_failed_try_again);
            } else {
                RoomDetailFragment.this.gd();
            }
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            f0.j();
            if (bool == null || !bool.booleanValue()) {
                f0.A(RoomDetailFragment.this.getActivity(), R.string.operation_failed_try_again);
            } else {
                RoomDetailFragment.this.gd();
            }
        }
    }

    class e implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceBean f50000a;

        e(DeviceBean deviceBean) {
            this.f50000a = deviceBean;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            f0.w(RoomDetailFragment.this.getActivity());
            List<DeviceBean> deviceList = FamilyDataManager.INSTANCE.getCurRoombean().getDeviceList();
            List<String> listB = z.n(this.f50000a.getDeviceModel()) ? z.b(this.f50000a.getDeviceId()) : yc0.c.z(this.f50000a.getDeviceModel()) ? qs.a.f87274a.b(this.f50000a.getDeviceId()) : null;
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f50000a);
            if (listB != null && !listB.isEmpty()) {
                listB.remove(this.f50000a.getDeviceId());
                for (String str : listB) {
                    Iterator<DeviceBean> it = deviceList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            DeviceBean next = it.next();
                            if (str.equals(next.getDeviceId())) {
                                arrayList.add(next);
                                break;
                            }
                        }
                    }
                }
            }
            RoomDetailFragment.this.f49995d.I(FamilyDataManager.INSTANCE.getCurFamily().getFamilyId(), "", arrayList);
        }
    }

    class f implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f50002a;

        f(List list) {
            this.f50002a = list;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            RoomDetailFragment.this.Yc(this.f50002a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yc(List<DeviceBean> list) {
        f0.w(getActivity());
        this.f49995d.I(FamilyDataManager.INSTANCE.getCurFamily().getFamilyId(), "", list);
    }

    private void Zc(List<DeviceBean> list, boolean z11) {
        new TPMaterialDialogV2.Builder(getContext()).j(getString(z11 ? R.string.delete_power_strip_from_room_msg : R.string.delete_switch_from_room_msg)).l(R.string.common_cancel, R.color.common_tplink_light_gray, null).o(R.string.common_delete, R.color.common_iot_main_blue, new f(list)).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void cd() {
        this.f49995d.y().observe(this, new b());
        this.f49995d.C().observe(this, new c());
        this.f49995d.E().observe(this, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd() {
        RoomBean curRoombean = FamilyDataManager.INSTANCE.getCurRoombean();
        if (curRoombean != null) {
            this.f49994c.y(curRoombean.getRoomName(), curRoombean.getDeviceList(), this.f49995d.B(curRoombean.getRoomId()));
        }
    }

    private void initView() {
        if (getActivity() != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(this.mToolbar);
        }
        this.mToolbarTitle.setText(getString(R.string.room_settings));
        this.mRoomDeviceListRecyclerView.addItemDecoration(new HomeSpaceItemDecoration(getActivity()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.mRoomDeviceListRecyclerView.setLayoutManager(linearLayoutManager);
        RoomDetailAdapter roomDetailAdapter = new RoomDetailAdapter(getActivity());
        this.f49994c = roomDetailAdapter;
        this.mRoomDeviceListRecyclerView.setAdapter(roomDetailAdapter);
        this.f49994c.z(this);
    }

    @Override // com.tplink.iot.adapter.familymanager.RoomDetailAdapter.f
    public void E6() {
        Pc(EditRoomNameActivity.class);
    }

    @Override // com.tplink.iot.adapter.familymanager.RoomDetailAdapter.f
    public void J9(DeviceBean deviceBean) {
        DeviceContext deviceContextD = t7.a.d(deviceBean.getDeviceId());
        if (z.n(deviceBean.getDeviceModel()) || yc0.c.z(deviceBean.getDeviceModel())) {
            new TPMaterialDialogV2.Builder(getContext()).j(getString(R.string.remove_power_strip_from_room)).l(R.string.common_cancel, R.color.common_tplink_light_gray, null).o(R.string.delete, R.color.common_iot_main_blue, new e(deviceBean)).g(8, 8).setCancelable(false).c(false).create().show();
            return;
        }
        if (!td0.b.y(deviceContextD)) {
            Yc(Collections.singletonList(deviceBean));
            return;
        }
        List<DeviceContext> listC = t7.a.c(td0.b.i(t7.a.d(deviceBean.getDeviceId())));
        ArrayList arrayList = new ArrayList();
        List<DeviceBean> deviceList = FamilyDataManager.INSTANCE.getCurRoombean().getDeviceList();
        for (DeviceContext deviceContext : listC) {
            Iterator<DeviceBean> it = deviceList.iterator();
            while (true) {
                if (it.hasNext()) {
                    DeviceBean next = it.next();
                    if (next.getDeviceId().equals(deviceContext.getDeviceId())) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
        }
        Zc(arrayList, DeviceType.SMART_PLUG == DeviceType.getDeviceTypeFrom(deviceContextD));
    }

    @Override // com.tplink.iot.adapter.familymanager.RoomDetailAdapter.f
    public void a5() {
        Pc(AddDeviceActivity.class);
    }

    @OnClick
    void deleteRoom() {
        new TPMaterialDialogV2.Builder(getContext()).j(getResources().getString(R.string.confirm_delete_room)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_main_blue, new a()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    @Override // com.tplink.iot.adapter.familymanager.RoomDetailAdapter.f
    public void mb(GroupInfo groupInfo) {
        f0.w(getActivity());
        this.f49995d.L(groupInfo.getId(), "");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f49995d = (RoomViewModel) ViewModelProviders.of(this).get(RoomViewModel.class);
        cd();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(m.i() ? R.layout.room_detail_fragment_kasa : R.layout.room_detail_fragment, viewGroup, false);
        setHasOptionsMenu(true);
        ButterKnife.b(this, viewInflate);
        initView();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        gd();
    }
}
