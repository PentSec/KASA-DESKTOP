package com.tplink.iot.kasame.geofencing.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.LayoutGeofencingIntroducePageBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingIntroduceFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/GeofencingIntroduceFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", "Lcom/tplink/iot/databinding/LayoutGeofencingIntroducePageBinding;", "c", "Lcom/tplink/iot/databinding/LayoutGeofencingIntroducePageBinding;", "mBinding", "", "d", "I", "position", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingIntroduceFragment extends BaseFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private LayoutGeofencingIntroducePageBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int position;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f46074e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasame.geofencing.dialog.GeofencingIntroduceFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GeofencingIntroduceFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/dialog/GeofencingIntroduceFragment$a;", "", "", "position", "Lcom/tplink/iot/kasame/geofencing/dialog/GeofencingIntroduceFragment;", "a", "", "PAGE_POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final GeofencingIntroduceFragment a(int position) {
            GeofencingIntroduceFragment geofencingIntroduceFragment = new GeofencingIntroduceFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PAGE_POSITION", position);
            geofencingIntroduceFragment.setArguments(bundle);
            return geofencingIntroduceFragment;
        }

        private Companion() {
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f46074e.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, R.layout.layout_geofencing_introduce_page, container, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(inflater, R.layo…e_page, container, false)");
        LayoutGeofencingIntroducePageBinding layoutGeofencingIntroducePageBinding = (LayoutGeofencingIntroducePageBinding) viewDataBindingInflate;
        this.mBinding = layoutGeofencingIntroducePageBinding;
        if (layoutGeofencingIntroducePageBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutGeofencingIntroducePageBinding = null;
        }
        return layoutGeofencingIntroducePageBinding.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        int i11 = arguments != null ? arguments.getInt("PAGE_POSITION", 0) : 0;
        this.position = i11;
        LayoutGeofencingIntroducePageBinding layoutGeofencingIntroducePageBinding = null;
        if (i11 == 0) {
            LayoutGeofencingIntroducePageBinding layoutGeofencingIntroducePageBinding2 = this.mBinding;
            if (layoutGeofencingIntroducePageBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                layoutGeofencingIntroducePageBinding2 = null;
            }
            layoutGeofencingIntroducePageBinding2.f37185a.setImageResource(R.drawable.ic_geofencing_function);
            LayoutGeofencingIntroducePageBinding layoutGeofencingIntroducePageBinding3 = this.mBinding;
            if (layoutGeofencingIntroducePageBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                layoutGeofencingIntroducePageBinding3 = null;
            }
            layoutGeofencingIntroducePageBinding3.f37187c.setText(getString(R.string.welcome_to_use_geofencing));
            LayoutGeofencingIntroducePageBinding layoutGeofencingIntroducePageBinding4 = this.mBinding;
            if (layoutGeofencingIntroducePageBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                layoutGeofencingIntroducePageBinding = layoutGeofencingIntroducePageBinding4;
            }
            layoutGeofencingIntroducePageBinding.f37186b.setText(getString(R.string.welcome_to_use_geofencing_message));
            return;
        }
        LayoutGeofencingIntroducePageBinding layoutGeofencingIntroducePageBinding5 = this.mBinding;
        if (layoutGeofencingIntroducePageBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutGeofencingIntroducePageBinding5 = null;
        }
        layoutGeofencingIntroducePageBinding5.f37185a.setImageResource(R.drawable.ic_security);
        LayoutGeofencingIntroducePageBinding layoutGeofencingIntroducePageBinding6 = this.mBinding;
        if (layoutGeofencingIntroducePageBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutGeofencingIntroducePageBinding6 = null;
        }
        layoutGeofencingIntroducePageBinding6.f37187c.setText(getString(R.string.use_with_confidence));
        LayoutGeofencingIntroducePageBinding layoutGeofencingIntroducePageBinding7 = this.mBinding;
        if (layoutGeofencingIntroducePageBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            layoutGeofencingIntroducePageBinding = layoutGeofencingIntroducePageBinding7;
        }
        layoutGeofencingIntroducePageBinding.f37186b.setText(getString(R.string.use_with_confidence_message));
    }
}
