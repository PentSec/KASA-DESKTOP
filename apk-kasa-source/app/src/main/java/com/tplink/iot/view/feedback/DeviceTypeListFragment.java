package com.tplink.iot.view.feedback;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.adapter.feedback.DeviceTypeListAdapter;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.robot.tab.RobotAddDeviceActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceTypeListFragment extends BaseFragment implements DeviceTypeListAdapter.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceTypeListAdapter f50118c;

    @BindView
    RecyclerView mDeviceTypeListRecyclerView;

    @BindView
    Toolbar mToolbar;

    @BindView
    TextView mToolbarTitle;

    class a implements TPMaterialDialogV2.c {

        /* JADX INFO: renamed from: com.tplink.iot.view.feedback.DeviceTypeListFragment$a$a, reason: collision with other inner class name */
        class C0388a implements w0.i {
            C0388a() {
            }

            @Override // com.tplink.iot.Utils.w0.i
            public void d() {
                DeviceTypeListFragment.this.Vc();
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f50121a;

            b(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f50121a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                kt.c.k(true);
                kt.c.e();
                f00.a.c(true);
                kt.c.o(true).C();
                TPMaterialDialogV2 tPMaterialDialogV2 = this.f50121a;
                if (tPMaterialDialogV2 != null) {
                    tPMaterialDialogV2.dismiss();
                }
            }
        }

        class c implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f50123a;

            c(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f50123a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                f00.a.c(false);
                TPMaterialDialogV2 tPMaterialDialogV2 = this.f50123a;
                if (tPMaterialDialogV2 != null) {
                    tPMaterialDialogV2.dismiss();
                }
            }
        }

        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
        public void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
            TextView textView = (TextView) view.findViewById(R.id.tv_analytics_remind);
            textView.setText(R.string.join_user_experience_dialog_remind);
            DeviceTypeListFragment deviceTypeListFragment = DeviceTypeListFragment.this;
            w0.j(textView, deviceTypeListFragment.getString(R.string.join_user_experience_dialog_remind, deviceTypeListFragment.getResources().getString(R.string.check_experience_improvement_sub_str)), DeviceTypeListFragment.this.getString(R.string.check_experience_improvement_sub_str), DeviceTypeListFragment.this.getResources().getColor(R.color.common_iot_main_blue), new C0388a());
            ((TextView) view.getRootView().findViewById(R.id.tv_accept_analytics)).setOnClickListener(new b(tPMaterialDialogV2));
            ((TextView) view.findViewById(R.id.tv_not_accept_analytics)).setOnClickListener(new c(tPMaterialDialogV2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vc() {
        Intent intent = new Intent(getActivity(), (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.check_experience_improvement_sub_str));
        intent.putExtra("url", kt.d.h());
        startActivity(intent);
        getActivity().overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    private void Wc() {
        new TPMaterialDialogV2.Builder(getActivity()).d(R.layout.layout_analytics_remind).f(new a()).show();
    }

    private void initView() {
        if (getActivity() != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(this.mToolbar);
        }
        this.mToolbarTitle.setText(R.string.drawer_help);
        this.mDeviceTypeListRecyclerView.addItemDecoration(new HomeSpaceItemDecoration(getActivity()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.mDeviceTypeListRecyclerView.setLayoutManager(linearLayoutManager);
        DeviceTypeListAdapter deviceTypeListAdapter = new DeviceTypeListAdapter(getActivity());
        this.f50118c = deviceTypeListAdapter;
        deviceTypeListAdapter.o();
        this.mDeviceTypeListRecyclerView.setAdapter(this.f50118c);
        this.f50118c.p(this);
    }

    @Override // com.tplink.iot.adapter.feedback.DeviceTypeListAdapter.c
    public void Cb(String str, String str2, EnumFeedbackCategory[] enumFeedbackCategoryArr) {
        if (enumFeedbackCategoryArr[0] == EnumFeedbackCategory.ROBOVAC) {
            RobotAddDeviceActivity.INSTANCE.a(requireContext(), "path_feedback_faq");
        } else {
            HelpAndFeedbackActivity.mh(requireContext(), str, str2, enumFeedbackCategoryArr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.device_type_list_fragment, viewGroup, false);
        setHasOptionsMenu(true);
        ButterKnife.b(this, viewInflate);
        initView();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (kt.c.h()) {
            return;
        }
        kt.c.l(true);
        if (kt.c.g()) {
            return;
        }
        Wc();
    }
}
