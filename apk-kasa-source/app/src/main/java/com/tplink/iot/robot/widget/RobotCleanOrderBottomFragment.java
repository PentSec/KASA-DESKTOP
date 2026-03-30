package com.tplink.iot.robot.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.FragmentRobotCleanOrderBinding;
import com.tplink.iot.robot.customclean.adapter.RobotCleanOrderAdapter;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCleanOrderBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotCleanOrderBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotCleanOrderBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/robot/customclean/adapter/RobotCleanOrderAdapter;", "g", "Lcom/tplink/iot/robot/customclean/adapter/RobotCleanOrderAdapter;", "mAdapter", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "i", "Ljava/util/List;", "mCleanItemList", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCleanOrderBottomFragment extends BaseBottomSheetFragment<FragmentRobotCleanOrderBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RobotCleanOrderAdapter mAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<RobotCleanItemParams> mCleanItemList;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f48985k = new LinkedHashMap();

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48985k.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_clean_order;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentRobotCleanOrderBinding mBinding = getMBinding();
        mBinding.setLifecycleOwner(this);
        mBinding.d(this);
        RecyclerView recyclerView = mBinding.f34061a;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.j.g(context, "context");
        RobotCleanOrderAdapter robotCleanOrderAdapter = new RobotCleanOrderAdapter(context);
        robotCleanOrderAdapter.o(this.mCleanItemList);
        this.mAdapter = robotCleanOrderAdapter;
        Context context2 = recyclerView.getContext();
        kotlin.jvm.internal.j.g(context2, "context");
        new ItemTouchHelper(new RobotCleanOrderAdapter.CleanOrderTouchHelperCallback(context2, robotCleanOrderAdapter)).attachToRecyclerView(recyclerView);
        recyclerView.setAdapter(robotCleanOrderAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_clean_order_save) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
