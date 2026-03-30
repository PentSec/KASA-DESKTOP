package com.tplink.iot.robot.tab;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.FragmentRobotErrorStatusBinding;
import com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter;
import com.tplink.iot.robot.detail.model.RobotErrorInfo;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotErrorStatusBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u000b\u001a\u00020\u00032\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tJ\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotErrorStatusBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotErrorStatusBinding;", "Lpf0/j;", "kd", "initView", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "rd", "Lkotlin/Function0;", "backListener", "qd", "", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroidx/fragment/app/FragmentManager;", "fm", "sd", "", "g", "Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Ljava/util/ArrayList;", "Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "Lkotlin/collections/ArrayList;", "i", "Ljava/util/ArrayList;", "errorStatusList", "k", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", "errorStatusAdapterListener", "o", "Lyf0/a;", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotErrorStatusBottomFragment extends BaseBottomSheetFragment<FragmentRobotErrorStatusBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RobotErrorStatusListAdapter.a errorStatusAdapterListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> backListener;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f48694p = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String title = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ArrayList<RobotErrorInfo> errorStatusList = new ArrayList<>();

    /* JADX INFO: renamed from: com.tplink.iot.robot.tab.RobotErrorStatusBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotErrorStatusBottomFragment.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotErrorStatusBottomFragment$a;", "", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Ljava/util/ArrayList;", "Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "Lkotlin/collections/ArrayList;", "errorStatusList", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function0;", "Lpf0/j;", "backListener", "Lcom/tplink/iot/robot/tab/RobotErrorStatusBottomFragment;", "a", "KEY_CONTENT", "Ljava/lang/String;", "KEY_TITLE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotErrorStatusBottomFragment a(String str, ArrayList<RobotErrorInfo> arrayList, RobotErrorStatusListAdapter.a aVar, yf0.a<pf0.j> aVar2) {
            RobotErrorStatusBottomFragment robotErrorStatusBottomFragment = new RobotErrorStatusBottomFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_title", str);
            bundle.putParcelableArrayList("key_content", arrayList);
            robotErrorStatusBottomFragment.setArguments(bundle);
            robotErrorStatusBottomFragment.rd(aVar);
            robotErrorStatusBottomFragment.qd(aVar2);
            return robotErrorStatusBottomFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotErrorStatusBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/tab/RobotErrorStatusBottomFragment$b", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", "", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotErrorStatusListAdapter.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotErrorStatusListAdapter f48696b;

        b(RobotErrorStatusListAdapter robotErrorStatusListAdapter) {
            this.f48696b = robotErrorStatusListAdapter;
        }

        @Override // com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter.a
        public void a(int i11) {
            yf0.a aVar = RobotErrorStatusBottomFragment.this.backListener;
            if (aVar != null) {
                aVar.invoke();
            }
            RobotErrorStatusBottomFragment.this.dismissAllowingStateLoss();
            RobotErrorStatusListAdapter.a aVar2 = RobotErrorStatusBottomFragment.this.errorStatusAdapterListener;
            if (aVar2 != null) {
                aVar2.a(i11);
            }
        }

        @Override // com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter.a
        public void b(int i11) {
            RobotErrorStatusListAdapter.a aVar = RobotErrorStatusBottomFragment.this.errorStatusAdapterListener;
            if (aVar != null) {
                aVar.b(i11);
            }
            RobotErrorStatusBottomFragment.this.errorStatusList.remove(i11);
            this.f48696b.u(RobotErrorStatusBottomFragment.this.errorStatusList);
            if (RobotErrorStatusBottomFragment.this.errorStatusList.size() == 1) {
                yf0.a aVar2 = RobotErrorStatusBottomFragment.this.backListener;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                RobotErrorStatusBottomFragment.this.dismissAllowingStateLoss();
            }
        }
    }

    private final void kd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("key_title");
            if (string == null) {
                string = "";
            } else {
                kotlin.jvm.internal.j.g(string, "getString(KEY_TITLE) ?: \"\"");
            }
            this.title = string;
            ArrayList parcelableArrayList = arguments.getParcelableArrayList("key_content");
            if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                return;
            }
            this.errorStatusList.clear();
            this.errorStatusList.addAll(parcelableArrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(RobotErrorStatusBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.a<pf0.j> aVar = this$0.backListener;
        if (aVar != null) {
            aVar.invoke();
        }
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48694p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_error_status;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        kd();
        FragmentRobotErrorStatusBinding mBinding = getMBinding();
        mBinding.f34212c.setText(this.title);
        mBinding.f34210a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotErrorStatusBottomFragment.pd(this.f48875a, view);
            }
        });
        RecyclerView recyclerView = mBinding.f34211b;
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.j.g(context, "context");
        RobotErrorStatusListAdapter robotErrorStatusListAdapter = new RobotErrorStatusListAdapter(context);
        robotErrorStatusListAdapter.u(this.errorStatusList);
        robotErrorStatusListAdapter.t(new b(robotErrorStatusListAdapter));
        recyclerView.setAdapter(robotErrorStatusListAdapter);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void qd(yf0.a<pf0.j> aVar) {
        this.backListener = aVar;
    }

    public final void rd(RobotErrorStatusListAdapter.a aVar) {
        this.errorStatusAdapterListener = aVar;
    }

    public final void sd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        showSingle(fm2);
    }
}
