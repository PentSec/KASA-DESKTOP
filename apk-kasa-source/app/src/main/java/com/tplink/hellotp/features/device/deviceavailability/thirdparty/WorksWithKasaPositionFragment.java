package com.tplink.hellotp.features.device.deviceavailability.thirdparty;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment;
import com.tplink.hellotp.features.device.deviceavailability.thirdparty.WorksWithKasaPositionFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: WorksWithKasaPositionFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/thirdparty/WorksWithKasaPositionFragment;", "Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddNewDeviceFragment;", "", "re", "()Ljava/lang/Boolean;", "", "Vc", "", "Ld", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onViewCreated", "<init>", "()V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WorksWithKasaPositionFragment extends AbstractAddNewDeviceFragment {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f14838x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f14839v = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.thirdparty.WorksWithKasaPositionFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorksWithKasaPositionFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/thirdparty/WorksWithKasaPositionFragment$a;", "", "Landroid/os/Bundle;", "args", "Lcom/tplink/hellotp/features/device/deviceavailability/thirdparty/WorksWithKasaPositionFragment;", "b", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "FROM_INTRODUCTION", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return WorksWithKasaPositionFragment.f14838x;
        }

        public final WorksWithKasaPositionFragment b(Bundle args) {
            j.h(args, "args");
            WorksWithKasaPositionFragment worksWithKasaPositionFragment = new WorksWithKasaPositionFragment();
            worksWithKasaPositionFragment.setArguments(args);
            return worksWithKasaPositionFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = WorksWithKasaPositionFragment.class.getSimpleName();
        j.g(simpleName, "WorksWithKasaPositionFra…nt::class.java.simpleName");
        f14838x = simpleName;
    }

    private final Boolean re() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return Boolean.valueOf(arguments.getBoolean("FROM_INTRODUCTION", false));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(WorksWithKasaPositionFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(Boolean bool, WorksWithKasaPositionFragment this$0, View view) {
        j.h(this$0, "this$0");
        if (j.c(bool, Boolean.TRUE)) {
            FragmentActivity activity = this$0.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        FragmentActivity activity2 = this$0.getActivity();
        if (activity2 != null) {
            activity2.onBackPressed();
        }
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment
    public int Ld() {
        return u7.j.fragment_works_with_kasa_position;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        String string = getString(p.device_settings_works_with_kasa);
        j.g(string, "getString(R.string.devic…settings_works_with_kasa)");
        return string;
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment
    public void _$_clearFindViewByIdCache() {
        this.f14839v.clear();
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddNewDeviceFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        final Boolean boolRe = re();
        ((TextViewPlus) view.findViewById(i.text_title)).setText(Vc());
        ((ImageView) view.findViewById(i.image_nav_back)).setOnClickListener(new View.OnClickListener() { // from class: qd.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WorksWithKasaPositionFragment.ve(this.f87098a, view2);
            }
        });
        ((TextView) view.findViewById(i.btn_got_it)).setOnClickListener(new View.OnClickListener() { // from class: qd.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WorksWithKasaPositionFragment.xe(boolRe, this, view2);
            }
        });
        ((TextView) view.findViewById(i.tv_position_content)).setText(j.c(boolRe, Boolean.FALSE) ? p.works_with_kasa_position_moved_tips : p.work_with_third_party_guide_tips);
    }
}
