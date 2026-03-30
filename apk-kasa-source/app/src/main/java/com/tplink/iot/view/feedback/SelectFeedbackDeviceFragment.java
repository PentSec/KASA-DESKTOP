package com.tplink.iot.view.feedback;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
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
import com.tplink.iot.adapter.feedback.SelectFeedbackDeviceAdapter;
import com.tplink.iot.adapter.home.HomeSpaceItemDecoration;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;
import com.tplink.iot.viewmodel.feedback.SelectFeedbackDeviceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SelectFeedbackDeviceFragment extends BaseFragment implements SelectFeedbackDeviceAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SelectFeedbackDeviceAdapter f50169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SelectFeedbackDeviceViewModel f50170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f50171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50172f;

    @BindView
    TextView mFeedbackBtn;

    @BindView
    RecyclerView mSelectFeedbackDeviceRV;

    @BindView
    TipsBar mTipsBar;

    @BindView
    Toolbar mToolbar;

    @BindView
    TextView mToolbarTitle;

    private void Vc(List<BaseALIoTDevice> list) {
        String strC = kt.d.c(getActivity(), list, this.f50172f);
        Intent intent = new Intent(getActivity(), (Class<?>) FeedBackWebActivity.class);
        intent.putExtra("feed_back_faq_params", strC);
        if (list != null && !list.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<BaseALIoTDevice> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDeviceId());
            }
            intent.putStringArrayListExtra("feed_back_faq_devices", arrayList);
        }
        startActivity(intent);
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wc(List list) {
        f0.j();
        if (list == null || list.size() <= 0) {
            Vc(null);
            return;
        }
        List<BaseALIoTDevice> listV = this.f50170d.v(list, this.f50171e);
        if (listV == null || listV.size() <= 0) {
            Vc(null);
        } else {
            this.f50169c.p(listV);
        }
    }

    private void Yc() {
        this.f50170d.w().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.feedback.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f50183a.Wc((List) obj);
            }
        });
    }

    private void initView() {
        if (getActivity() != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(this.mToolbar);
        }
        this.mToolbarTitle.setText(R.string.feed_back_choose_devices);
        this.mFeedbackBtn.setEnabled(false);
        this.mSelectFeedbackDeviceRV.addItemDecoration(new HomeSpaceItemDecoration(getActivity()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.mSelectFeedbackDeviceRV.setLayoutManager(linearLayoutManager);
        SelectFeedbackDeviceAdapter selectFeedbackDeviceAdapter = new SelectFeedbackDeviceAdapter(getActivity());
        this.f50169c = selectFeedbackDeviceAdapter;
        this.mSelectFeedbackDeviceRV.setAdapter(selectFeedbackDeviceAdapter);
        this.f50169c.q(this);
    }

    @Override // com.tplink.iot.adapter.feedback.SelectFeedbackDeviceAdapter.b
    public void D0() {
        if (this.f50169c.o() == null || this.f50169c.o().size() <= 0) {
            this.mFeedbackBtn.setEnabled(false);
        } else {
            this.mFeedbackBtn.setEnabled(true);
        }
    }

    @Override // com.tplink.iot.adapter.feedback.SelectFeedbackDeviceAdapter.b
    public void T6(boolean z11) {
        if (z11) {
            this.mTipsBar.m(getString(R.string.feedback_device_select_limit), 3000L);
        }
    }

    @OnClick
    void feedback() {
        if (this.f50169c.o() == null || this.f50169c.o().size() <= 0) {
            return;
        }
        Vc(this.f50169c.o());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getArguments() != null) {
            this.f50171e = getArguments().getStringArray("help_feed_back_feedback_category");
            this.f50172f = getArguments().getString("help_feed_back_total_product_type");
        }
        this.f50170d = (SelectFeedbackDeviceViewModel) ViewModelProviders.of(this).get(SelectFeedbackDeviceViewModel.class);
        Yc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.menu_done, menu);
        menu.findItem(R.id.action_done).setTitle(R.string.common_skip);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.select_feedback_device_fragment, viewGroup, false);
        setHasOptionsMenu(true);
        ButterKnife.b(this, viewInflate);
        initView();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_done == menuItem.getItemId()) {
            Vc(null);
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
