package com.tplink.iot.robot.customclean.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotCustomCleanListBinding;
import com.tplink.iot.robot.customclean.adapter.RobotCustomCleanSortableAdapter;
import com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanListViewModel;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import cu.RobotCustomCleanItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: RobotCustomCleanListActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b)\u0010*J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0002J\u0014\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0006H\u0014J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\u0012\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016R\u0016\u0010\u001a\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/tplink/iot/robot/customclean/view/RobotCustomCleanListActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "", "sortable", "save", "Lpf0/j;", "ih", "", "customId", "lh", "initData", "initView", "qh", "nh", "oh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "onBackPressed", "Landroid/view/View;", "v", "onClick", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/databinding/ActivityRobotCustomCleanListBinding;", "b", "Lcom/tplink/iot/databinding/ActivityRobotCustomCleanListBinding;", "mBinding", "Lcom/tplink/iot/robot/customclean/viewmodel/RobotCustomCleanListViewModel;", "c", "Lpf0/f;", "kh", "()Lcom/tplink/iot/robot/customclean/viewmodel/RobotCustomCleanListViewModel;", "mViewModel", "Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter;", "d", "Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter;", "mSortableAdapter", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomCleanListActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityRobotCustomCleanListBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private RobotCustomCleanSortableAdapter mSortableAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f46888e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<RobotCustomCleanListViewModel>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanListActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RobotCustomCleanListViewModel invoke() {
            RobotCustomCleanListActivity robotCustomCleanListActivity = this.this$0;
            RobotCustomCleanListActivity robotCustomCleanListActivity2 = this.this$0;
            return (RobotCustomCleanListViewModel) new ViewModelProvider(robotCustomCleanListActivity, new RobotViewModelFactory(robotCustomCleanListActivity2, robotCustomCleanListActivity2.mDeviceIdMD5)).get(RobotCustomCleanListViewModel.class);
        }
    });

    /* JADX INFO: compiled from: RobotCustomCleanListActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/robot/customclean/view/RobotCustomCleanListActivity$b", "Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter$a;", "", "customId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotCustomCleanSortableAdapter.a {
        b() {
        }

        @Override // com.tplink.iot.robot.customclean.adapter.RobotCustomCleanSortableAdapter.a
        public void a(String customId) {
            j.h(customId, "customId");
            RobotCustomCleanListActivity.this.lh(customId);
        }
    }

    private final void ih(boolean z11, boolean z12) {
        RobotCustomCleanSortableAdapter robotCustomCleanSortableAdapter = this.mSortableAdapter;
        if (robotCustomCleanSortableAdapter != null) {
            robotCustomCleanSortableAdapter.z(z11);
            kh().q(z11);
            if (z12) {
                List<RobotCustomCleanItem> listR = robotCustomCleanSortableAdapter.r();
                if (listR != null) {
                    kh().z(listR);
                    return;
                }
                return;
            }
            List<RobotCustomCleanItem> it = kh().s().getValue();
            if (it != null) {
                j.g(it, "it");
                robotCustomCleanSortableAdapter.D(it);
            }
        }
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void initView() {
        com.tplink.iot.view.quicksetup.base.j.l0(this, R.color.standard_background);
        ActivityRobotCustomCleanListBinding activityRobotCustomCleanListBinding = this.mBinding;
        if (activityRobotCustomCleanListBinding == null) {
            j.y("mBinding");
            activityRobotCustomCleanListBinding = null;
        }
        RecyclerView recyclerView = activityRobotCustomCleanListBinding.f29047i;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        RobotCustomCleanSortableAdapter robotCustomCleanSortableAdapter = new RobotCustomCleanSortableAdapter(this);
        this.mSortableAdapter = robotCustomCleanSortableAdapter;
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new RobotCustomCleanSortableAdapter.SortTouchHelperCallback(robotCustomCleanSortableAdapter));
        itemTouchHelper.attachToRecyclerView(recyclerView);
        robotCustomCleanSortableAdapter.A(itemTouchHelper);
        recyclerView.setAdapter(robotCustomCleanSortableAdapter);
    }

    static /* synthetic */ void jh(RobotCustomCleanListActivity robotCustomCleanListActivity, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        robotCustomCleanListActivity.ih(z11, z12);
    }

    private final RobotCustomCleanListViewModel kh() {
        return (RobotCustomCleanListViewModel) this.mViewModel.getValue();
    }

    static /* synthetic */ void mh(RobotCustomCleanListActivity robotCustomCleanListActivity, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        robotCustomCleanListActivity.lh(str);
    }

    private final void nh() {
        RobotCustomCleanSortableAdapter robotCustomCleanSortableAdapter = this.mSortableAdapter;
        if (robotCustomCleanSortableAdapter != null) {
            robotCustomCleanSortableAdapter.y(new b());
        }
    }

    private final void oh() {
        LiveData<List<RobotCustomCleanItem>> liveDataS = kh().s();
        final l<List<? extends RobotCustomCleanItem>, pf0.j> lVar = new l<List<? extends RobotCustomCleanItem>, pf0.j>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanListActivity$initSubscribe$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends RobotCustomCleanItem> list) {
                invoke2((List<RobotCustomCleanItem>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RobotCustomCleanItem> it) {
                RobotCustomCleanSortableAdapter robotCustomCleanSortableAdapter = this.this$0.mSortableAdapter;
                if (robotCustomCleanSortableAdapter != null) {
                    j.g(it, "it");
                    robotCustomCleanSortableAdapter.D(it);
                }
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.robot.customclean.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCustomCleanListActivity.ph(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void qh() {
        kh().r();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (j.c(kh().y().getValue(), Boolean.TRUE)) {
            ih(false, false);
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_custom_clean_back) {
            finish();
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_robot_custom_clean_more) || (numValueOf != null && numValueOf.intValue() == R.id.tv_add_robot_custom_clean)) {
            mh(this, null, 1, null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_custom_clean_resort) {
            jh(this, true, false, 2, null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_resort_custom_clean_cancel) {
            jh(this, false, false, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_resort_custom_clean_done) {
            ih(false, true);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_robot_custom_clean_list);
        ActivityRobotCustomCleanListBinding activityRobotCustomCleanListBinding = (ActivityRobotCustomCleanListBinding) contentView;
        activityRobotCustomCleanListBinding.setLifecycleOwner(this);
        activityRobotCustomCleanListBinding.d(this);
        activityRobotCustomCleanListBinding.e(kh());
        j.g(contentView, "setContentView<ActivityR…el = mViewModel\n        }");
        this.mBinding = activityRobotCustomCleanListBinding;
        initView();
        qh();
        nh();
        oh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        oh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lh(String str) {
    }
}
