package com.tplink.iot.devices.featuredactions.view.base;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.databinding.FragmentAbstractFeaturedActionChooseBinding;
import com.tplink.iot.devices.featuredactions.adapter.FeaturedActionChooseAdapter;
import com.tplink.iot.devices.featuredactions.viewmodel.HubFeaturedActionViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import uo.w;
import xq.e;
import yq.FeaturedActionChooseItem;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: AbstractFeaturedActionChooseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001)B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017J\f\u0010\u0013\u001a\u00020\u000e*\u00020\u0012H\u0004J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000eH\u0004R\u001b\u0010\u0019\u001a\u00020\b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010&\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/base/AbstractFeaturedActionChooseFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAbstractFeaturedActionChooseBinding;", "Lxq/e;", "Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionChooseAdapter;", "sd", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "initView", "", "Lyq/b;", "jd", "item", "U7", "Lyq/e;", "gd", "rd", "i", "Lpf0/f;", "pd", "()Landroid/os/Bundle;", "mDeviceIdMD5Args", "Lcom/tplink/iot/devices/featuredactions/viewmodel/HubFeaturedActionViewModel;", "k", "qd", "()Lcom/tplink/iot/devices/featuredactions/viewmodel/HubFeaturedActionViewModel;", "mViewModel", "", "o", "Ljava/lang/String;", "mDeviceModel", "p", "kd", "()Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionChooseAdapter;", "mAdapter", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractFeaturedActionChooseFragment extends IoTMVVMBaseFragment<FragmentAbstractFeaturedActionChooseBinding> implements e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f39987q = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mDeviceIdMD5Args = kotlin.b.b(new yf0.a<Bundle>() { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment$mDeviceIdMD5Args$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Bundle invoke() {
            return IoTMVVMBaseFragment.INSTANCE.a(this.this$0.getMDeviceIdMD5());
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = kotlin.b.b(new yf0.a<HubFeaturedActionViewModel>() { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final HubFeaturedActionViewModel invoke() {
            AbstractFeaturedActionChooseFragment abstractFeaturedActionChooseFragment = this.this$0;
            return (HubFeaturedActionViewModel) ((AndroidViewModel) new ViewModelProvider(abstractFeaturedActionChooseFragment, new TPBaseDeviceViewModelFactory(abstractFeaturedActionChooseFragment, abstractFeaturedActionChooseFragment.getMDeviceIdMD5())).get(HubFeaturedActionViewModel.class));
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f mAdapter = kotlin.b.b(new yf0.a<FeaturedActionChooseAdapter>() { // from class: com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment$mAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final FeaturedActionChooseAdapter invoke() {
            Context contextRequireContext = this.this$0.requireContext();
            j.g(contextRequireContext, "requireContext()");
            return new FeaturedActionChooseAdapter(contextRequireContext);
        }
    });

    /* JADX INFO: compiled from: AbstractFeaturedActionChooseFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/base/AbstractFeaturedActionChooseFragment$a;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "getItemOffsets", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a extends RecyclerView.ItemDecoration {
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            j.h(outRect, "outRect");
            j.h(view, "view");
            j.h(parent, "parent");
            j.h(state, "state");
            int iA = com.tplink.iot.Utils.j.a(view.getContext(), 10.0f);
            int i11 = iA / 2;
            outRect.set(iA, i11, iA, i11);
        }
    }

    private final FeaturedActionChooseAdapter kd() {
        return (FeaturedActionChooseAdapter) this.mAdapter.getValue();
    }

    private final FeaturedActionChooseAdapter sd() {
        FeaturedActionChooseAdapter featuredActionChooseAdapterKd = kd();
        featuredActionChooseAdapterKd.p(this);
        featuredActionChooseAdapterKd.q(jd());
        return featuredActionChooseAdapterKd;
    }

    @CallSuper
    public void U7(FeaturedActionChooseItem item) {
        j.h(item, "item");
        rd(item);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39987q.clear();
    }

    protected final FeaturedActionChooseItem gd(FeaturedActionIntro featuredActionIntro) {
        j.h(featuredActionIntro, "<this>");
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        return featuredActionIntro.f(contextRequireContext);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_abstract_featured_action_choose;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            z.r(activity, ResourcesCompat.getColor(getResources(), R.color.color_F5F7FA, null));
        }
        RecyclerView recyclerView = getMBinding().f31064a;
        recyclerView.setAdapter(sd());
        recyclerView.addItemDecoration(new a());
    }

    public abstract List<FeaturedActionChooseItem> jd();

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("DeviceModel") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceModel = string;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    protected final Bundle pd() {
        return (Bundle) this.mDeviceIdMD5Args.getValue();
    }

    protected final HubFeaturedActionViewModel qd() {
        return (HubFeaturedActionViewModel) this.mViewModel.getValue();
    }

    protected final void rd(FeaturedActionChooseItem item) {
        j.h(item, "item");
        Integer templateTypeId = item.getTemplateTypeId();
        if (templateTypeId != null) {
            w.h(getMDeviceIdMD5(), y0.a(requireContext(), templateTypeId.intValue()));
        }
    }
}
