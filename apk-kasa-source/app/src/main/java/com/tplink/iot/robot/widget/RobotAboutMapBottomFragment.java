package com.tplink.iot.robot.widget;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.databinding.FragmentRobotAboutMapBinding;
import com.tplink.iot.robot.detail.adapter.RobotAboutMapAdapter;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotAboutMapBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0006\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAboutMapBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotAboutMapBinding;", "Lkotlin/Function0;", "Lpf0/j;", "dismissListener", "qd", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroidx/fragment/app/FragmentManager;", "fm", "rd", "g", "Lyf0/a;", "", "Lcom/tplink/iot/robot/detail/adapter/RobotAboutMapAdapter$a;", "i", "Ljava/util/List;", "itemList", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAboutMapBottomFragment extends BaseBottomSheetFragment<FragmentRobotAboutMapBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> dismissListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f48923k = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<RobotAboutMapAdapter.Item> itemList = kotlin.collections.r.l(new RobotAboutMapAdapter.Item(R.string.robot_map_smart_optimize, R.string.robot_map_smart_optimize_tip2, R.mipmap.img_robot_map_optimize), new RobotAboutMapAdapter.Item(R.string.robot_map_edit_title, R.string.robot_map_edit_tip, R.mipmap.img_robot_edit_map));

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotAboutMapBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotAboutMapBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¨\u0006\t"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAboutMapBottomFragment$a;", "", "Lkotlin/Function0;", "Lpf0/j;", "dismissListener", "Lcom/tplink/iot/robot/widget/RobotAboutMapBottomFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotAboutMapBottomFragment a(yf0.a<pf0.j> aVar) {
            RobotAboutMapBottomFragment robotAboutMapBottomFragment = new RobotAboutMapBottomFragment();
            robotAboutMapBottomFragment.qd(aVar);
            return robotAboutMapBottomFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(RobotAboutMapBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.a<pf0.j> aVar = this$0.dismissListener;
        if (aVar != null) {
            aVar.invoke();
        }
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(RobotAboutMapBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.a<pf0.j> aVar = this$0.dismissListener;
        if (aVar != null) {
            aVar.invoke();
        }
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48923k.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_about_map;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true).cancelable(true).hideable(true).draggable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentRobotAboutMapBinding mBinding = getMBinding();
        ViewPager2 viewPager2 = mBinding.f33911e;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        viewPager2.setAdapter(new RobotAboutMapAdapter(contextRequireContext, this.itemList));
        mBinding.f33911e.setOffscreenPageLimit(2);
        mBinding.f33911e.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.robot.widget.RobotAboutMapBottomFragment$initView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                super.onPageSelected(i11);
                Button button = this.f48924a.getMBinding().f33907a;
                kotlin.jvm.internal.j.g(button, "mBinding.btnGotIt");
                button.setVisibility(i11 == this.f48924a.itemList.size() - 1 ? 0 : 8);
            }
        });
        CircleIndicatorView circleIndicatorView = mBinding.f33908b;
        ViewPager2 viewPager22 = mBinding.f33911e;
        kotlin.jvm.internal.j.g(viewPager22, "viewPager2");
        circleIndicatorView.setUpWithViewPager(viewPager22);
        mBinding.f33908b.setCount(this.itemList.size());
        mBinding.f33907a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotAboutMapBottomFragment.kd(this.f49137a, view);
            }
        });
        mBinding.f33909c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotAboutMapBottomFragment.pd(this.f49139a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void qd(yf0.a<pf0.j> aVar) {
        this.dismissListener = aVar;
    }

    public final void rd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        showSingle(fm2);
    }
}
