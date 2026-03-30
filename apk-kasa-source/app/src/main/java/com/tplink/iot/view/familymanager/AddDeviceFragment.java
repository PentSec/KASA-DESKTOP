package com.tplink.iot.view.familymanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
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
import com.tplink.iot.adapter.familymanager.AddDeviceAdapter;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.viewmodel.familymanager.RoomViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import com.tplink.libiotcloud.repository.FamilyDataManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AddDeviceFragment extends BaseFragment implements AddDeviceAdapter.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AddDeviceAdapter f49927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RoomViewModel f49928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f49929e = false;

    @BindView
    TPRefreshableButton2 mAddDeviceBtn;

    @BindView
    RecyclerView mAddDeviceRecyclerView;

    @BindView
    TextView mNoDeviceAddedTv;

    @BindView
    Toolbar mToolbar;

    @BindView
    TextView mToolbarTitle;

    class a implements TPMaterialDialogV2.d {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AddDeviceFragment addDeviceFragment = AddDeviceFragment.this;
            addDeviceFragment.gd(addDeviceFragment.f49927c.F(), AddDeviceFragment.this.f49927c.G());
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
                f0.A(AddDeviceFragment.this.getActivity(), R.string.operation_failed_try_again);
            } else if (!AddDeviceFragment.this.f49929e) {
                AddDeviceFragment.this.cd();
            } else if (AddDeviceFragment.this.getActivity() != null) {
                AddDeviceFragment.this.getActivity().finish();
            }
        }
    }

    class c implements Observer<List<BaseALIoTDevice>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            AddDeviceFragment.this.kd(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cd() {
        Pc(RoomDetailActivity.class);
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd(List<DeviceBean> list, List<GroupInfo> list2) {
        f0.w(getActivity());
        boolean z11 = true;
        boolean z12 = (list == null || list.isEmpty()) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (list2 == null || list2.isEmpty()) {
            z11 = false;
        } else {
            Iterator<GroupInfo> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
        }
        FamilyDataManager familyDataManager = FamilyDataManager.INSTANCE;
        String familyId = familyDataManager.getCurFamily().getFamilyId();
        String roomId = familyDataManager.getCurRoombean().getRoomId();
        if (z12 && z11) {
            this.f49928d.I(familyId, roomId, list);
            this.f49928d.K(familyId, roomId, arrayList);
        } else if (z12) {
            this.f49928d.I(familyId, roomId, list);
        } else if (z11) {
            this.f49928d.J(familyId, roomId, arrayList);
        }
    }

    private void initView() {
        if (getActivity() != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(this.mToolbar);
        }
        this.mToolbarTitle.setText(R.string.add_devices);
        this.mAddDeviceBtn.setEnabled(false);
        this.mAddDeviceRecyclerView.addItemDecoration(new HomeSpaceItemDecoration(getActivity()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.mAddDeviceRecyclerView.setLayoutManager(linearLayoutManager);
        AddDeviceAdapter addDeviceAdapter = new AddDeviceAdapter(getActivity());
        this.f49927c = addDeviceAdapter;
        this.mAddDeviceRecyclerView.setAdapter(addDeviceAdapter);
        this.f49927c.V(this);
    }

    private void jd() {
        this.f49928d.C().observe(this, new b());
        this.f49928d.w().observe(this, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kd(List<BaseALIoTDevice> list) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        this.f49928d.u(list, map, map2);
        if (map.size() <= 0 && map2.size() <= 0) {
            this.mNoDeviceAddedTv.setVisibility(0);
            this.mAddDeviceRecyclerView.setVisibility(8);
            this.mAddDeviceBtn.setVisibility(8);
        } else {
            this.mNoDeviceAddedTv.setVisibility(8);
            this.mAddDeviceRecyclerView.setVisibility(0);
            this.mAddDeviceBtn.setVisibility(0);
            this.f49927c.T(map, map2);
        }
    }

    @Override // com.tplink.iot.adapter.familymanager.AddDeviceAdapter.e
    public void D0() {
        this.mAddDeviceBtn.setEnabled(this.f49927c.H() > 0);
    }

    @OnClick
    void addDevices() {
        this.mAddDeviceBtn.h();
        if (this.f49927c.H() > 0) {
            new TPMaterialDialogV2.Builder(getActivity()).j(getString(R.string.confirm_move_devices)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_move, R.color.common_iot_main_blue, new a()).g(8, 8).setCancelable(false).c(false).create().show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f49928d = (RoomViewModel) ViewModelProviders.of(this).get(RoomViewModel.class);
        jd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (!this.f49929e) {
            cd();
        } else if (getActivity() != null) {
            getActivity().finish();
        }
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(m.i() ? R.layout.add_device_fragment_kasa : R.layout.add_device_fragment, viewGroup, false);
        setHasOptionsMenu(true);
        ButterKnife.b(this, viewInflate);
        if (getArguments() != null) {
            this.f49929e = getArguments().getBoolean("arg_finish_activity", false);
        }
        initView();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (!this.f49929e) {
            cd();
            return true;
        }
        if (getActivity() == null) {
            return true;
        }
        getActivity().finish();
        return true;
    }
}
