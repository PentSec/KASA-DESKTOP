package com.tplink.iot.robot.widget;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.FragmentRobotAddWifiNetworkBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotNetworkBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0014\u0010\n\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bJ\b\u0010\f\u001a\u00020\u000bH\u0016J\u000e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotNetworkBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotAddWifiNetworkBinding;", "Lpf0/j;", "jd", "", "getLayoutId", "initView", "Lkotlin/Function0;", "onConfirmListener", "qd", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroidx/fragment/app/FragmentManager;", "fm", "rd", "", "g", "Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "i", FirebaseAnalytics.Param.CONTENT, "k", "confirm", "o", "Lyf0/a;", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotNetworkBottomFragment extends BaseBottomSheetFragment<FragmentRobotAddWifiNetworkBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> onConfirmListener;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f49072p = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String title = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String content = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String confirm = "";

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotNetworkBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotNetworkBottomFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotNetworkBottomFragment$a;", "", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, FirebaseAnalytics.Param.CONTENT, "confirm", "Lkotlin/Function0;", "Lpf0/j;", "onConfirmListener", "Lcom/tplink/iot/robot/widget/RobotNetworkBottomFragment;", "a", "KEY_CONFIRM", "Ljava/lang/String;", "KEY_CONTENT", "KEY_TITLE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RobotNetworkBottomFragment b(Companion companion, String str, String str2, String str3, yf0.a aVar, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                aVar = null;
            }
            return companion.a(str, str2, str3, aVar);
        }

        public final RobotNetworkBottomFragment a(String title, String content, String confirm, yf0.a<pf0.j> aVar) {
            kotlin.jvm.internal.j.h(title, "title");
            kotlin.jvm.internal.j.h(content, "content");
            kotlin.jvm.internal.j.h(confirm, "confirm");
            RobotNetworkBottomFragment robotNetworkBottomFragment = new RobotNetworkBottomFragment();
            robotNetworkBottomFragment.onConfirmListener = aVar;
            Bundle bundle = new Bundle();
            bundle.putString("key_title", title);
            bundle.putString("key_content", content);
            bundle.putString("key_ok", confirm);
            robotNetworkBottomFragment.setArguments(bundle);
            return robotNetworkBottomFragment;
        }

        private Companion() {
        }
    }

    private final void jd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("key_title");
            String str = "";
            if (string == null) {
                string = "";
            } else {
                kotlin.jvm.internal.j.g(string, "getString(KEY_TITLE) ?: \"\"");
            }
            this.title = string;
            String string2 = arguments.getString("key_content");
            if (string2 == null) {
                string2 = "";
            } else {
                kotlin.jvm.internal.j.g(string2, "getString(KEY_CONTENT) ?: \"\"");
            }
            this.content = string2;
            String string3 = arguments.getString("key_ok");
            if (string3 != null) {
                kotlin.jvm.internal.j.g(string3, "getString(KEY_CONFIRM) ?: \"\"");
                str = string3;
            }
            this.confirm = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(RobotNetworkBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.a<pf0.j> aVar = this$0.onConfirmListener;
        if (aVar != null) {
            aVar.invoke();
        }
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(RobotNetworkBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f49072p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_add_wifi_network;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(false).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        jd();
        FragmentRobotAddWifiNetworkBinding mBinding = getMBinding();
        mBinding.f33967e.setText(this.title);
        mBinding.f33965c.setText(this.content);
        mBinding.f33966d.setText(this.confirm);
        mBinding.f33966d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotNetworkBottomFragment.kd(this.f49235a, view);
            }
        });
        mBinding.f33963a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotNetworkBottomFragment.pd(this.f49236a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void qd(yf0.a<pf0.j> onConfirmListener) {
        kotlin.jvm.internal.j.h(onConfirmListener, "onConfirmListener");
        this.onConfirmListener = onConfirmListener;
    }

    public final void rd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        showSingle(fm2);
    }
}
