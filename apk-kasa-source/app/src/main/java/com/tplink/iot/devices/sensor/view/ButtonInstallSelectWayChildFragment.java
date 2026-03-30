package com.tplink.iot.devices.sensor.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.databinding.FragmentSensorInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.devices.sensor.viewmodel.SensorInstallGuideSelectWayViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0010J\b\u0010\u0015\u001a\u00020\u0010H\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\"²\u0006\f\u0010!\u001a\u00020 8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/ButtonInstallSelectWayChildFragment;", "Lcom/tplink/iot/devicecommon/view/pager/BasePageFragment;", "Lcom/tplink/iot/databinding/FragmentSensorInstallGuideCommonBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "yd", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Landroidx/fragment/app/Fragment;", "fragment", "kd", "pd", "", "isAsChildFragment", "td", "isS200DOption", "ud", "onBackPressed", "i", "I", "selectedWay", "k", "Z", "o", "<init>", "()V", "q", "a", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorInstallGuideSelectWayViewModel;", "mViewModel", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ButtonInstallSelectWayChildFragment extends BasePageFragment<FragmentSensorInstallGuideCommonBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int selectedWay;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isAsChildFragment;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean isS200DOption;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f40843p = new LinkedHashMap();

    private static final SensorInstallGuideSelectWayViewModel qd(pf0.f<SensorInstallGuideSelectWayViewModel> fVar) {
        return fVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(int i11, pf0.f mViewModel$delegate, View view) {
        kotlin.jvm.internal.j.h(mViewModel$delegate, "$mViewModel$delegate");
        if (i11 == 1) {
            qd(mViewModel$delegate).s(1);
            qd(mViewModel$delegate).p().postValue(1);
        } else {
            if (i11 != 2) {
                return;
            }
            qd(mViewModel$delegate).s(2);
            qd(mViewModel$delegate).p().postValue(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void yd() {
        ((FragmentSensorInstallGuideCommonBinding) getMBinding()).f34703c.setVisibility(8);
        ((FragmentSensorInstallGuideCommonBinding) getMBinding()).f34702b.setVisibility(8);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f40843p.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sensor_install_guide_common;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        final pf0.f fVarCreateViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(SensorInstallGuideSelectWayViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devices.sensor.view.ButtonInstallSelectWayChildFragment$initView$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
                kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
                ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
                kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.devices.sensor.view.ButtonInstallSelectWayChildFragment$initView$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
                kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
                ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
                kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        ((FragmentSensorInstallGuideCommonBinding) getMBinding()).e(qd(fVarCreateViewModelLazy));
        for (final int i11 = 1; i11 < 3; i11++) {
            View viewInflate = View.inflate(getContext(), R.layout.fragment_sensor_install_guide_select_item_layout, null);
            final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_check_status);
            TextView textView = (TextView) viewInflate.findViewById(R.id.tv_title);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_content);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.iv_content);
            if (kotlin.text.t.C(qd(fVarCreateViewModelLazy).getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String(), "S200B", false, 2, null) && i11 == 1) {
                Context context = getContext();
                imageView.setBackground(context != null ? ContextCompat.getDrawable(context, R.drawable.ic_check_button_selected) : null);
                this.selectedWay = 1;
            }
            if (kotlin.text.t.C(qd(fVarCreateViewModelLazy).getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String(), "S200D", false, 2, null) && i11 == 2) {
                Context context2 = getContext();
                imageView.setBackground(context2 != null ? ContextCompat.getDrawable(context2, R.drawable.ic_check_button_selected) : null);
                this.selectedWay = 2;
            }
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ButtonInstallSelectWayChildFragment.rd(i11, fVarCreateViewModelLazy, view);
                }
            });
            MutableLiveData<Integer> mutableLiveDataP = qd(fVarCreateViewModelLazy).p();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.ButtonInstallSelectWayChildFragment.initView.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                    invoke2(num);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Integer num) {
                    if (num != null && num.intValue() == 1) {
                        int i12 = i11;
                        if (i12 == 1) {
                            ImageView imageView3 = imageView;
                            Context context3 = this.getContext();
                            imageView3.setBackground(context3 != null ? ContextCompat.getDrawable(context3, R.drawable.ic_check_button_selected) : null);
                            this.selectedWay = 1;
                            return;
                        }
                        if (i12 != 2) {
                            return;
                        }
                        ImageView imageView4 = imageView;
                        Context context4 = this.getContext();
                        imageView4.setBackground(context4 != null ? ContextCompat.getDrawable(context4, R.drawable.ic_radio_unchecked) : null);
                        return;
                    }
                    if (num != null && num.intValue() == 2) {
                        int i13 = i11;
                        if (i13 == 1) {
                            ImageView imageView5 = imageView;
                            Context context5 = this.getContext();
                            imageView5.setBackground(context5 != null ? ContextCompat.getDrawable(context5, R.drawable.ic_radio_unchecked) : null);
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            ImageView imageView6 = imageView;
                            Context context6 = this.getContext();
                            imageView6.setBackground(context6 != null ? ContextCompat.getDrawable(context6, R.drawable.ic_check_button_selected) : null);
                            this.selectedWay = 2;
                        }
                    }
                }
            };
            mutableLiveDataP.observe(fragmentActivityRequireActivity, new Observer() { // from class: com.tplink.iot.devices.sensor.view.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ButtonInstallSelectWayChildFragment.sd(lVar, obj);
                }
            });
            SensorInstallGuideSelectWayViewModel sensorInstallGuideSelectWayViewModelQd = qd(fVarCreateViewModelLazy);
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity2, "requireActivity()");
            textView.setText(sensorInstallGuideSelectWayViewModelQd.q(i11, fragmentActivityRequireActivity2));
            textView2.setVisibility(8);
            imageView2.setImageResource(qd(fVarCreateViewModelLazy).r(i11, qd(fVarCreateViewModelLazy).getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String()));
            ((FragmentSensorInstallGuideCommonBinding) getMBinding()).f34704d.addView(viewInflate);
        }
        ((FragmentSensorInstallGuideCommonBinding) getMBinding()).d(this);
        if (this.isAsChildFragment) {
            yd();
        }
        if (this.isS200DOption) {
            qd(fVarCreateViewModelLazy).p().postValue(2);
        }
    }

    public final void kd(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction customAnimations;
        FragmentTransaction fragmentTransactionReplace;
        FragmentTransaction fragmentTransactionAddToBackStack;
        kotlin.jvm.internal.j.h(fragment, "fragment");
        FragmentActivity activity = getActivity();
        FragmentManager supportFragmentManager = activity != null ? activity.getSupportFragmentManager() : null;
        if (supportFragmentManager == null || (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) == null || (customAnimations = fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right)) == null || (fragmentTransactionReplace = customAnimations.replace(R.id.fragment_container, fragment)) == null || (fragmentTransactionAddToBackStack = fragmentTransactionReplace.addToBackStack(null)) == null) {
            return;
        }
        fragmentTransactionAddToBackStack.commit();
    }

    @Override // com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FragmentActivity activity;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_primary) {
            if (numValueOf == null || numValueOf.intValue() != R.id.img_back || (activity = getActivity()) == null) {
                return;
            }
            activity.finish();
            return;
        }
        int i11 = this.selectedWay;
        if (i11 == 1) {
            kd(new ButtonInstallGuideFragment());
        } else if (i11 == 2) {
            kd(new ButtonS200DInstallGuideFragment());
        }
    }

    @Override // com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: renamed from: pd, reason: from getter */
    public final int getSelectedWay() {
        return this.selectedWay;
    }

    public final void td(boolean z11) {
        this.isAsChildFragment = z11;
    }

    public final void ud(boolean z11) {
        this.isS200DOption = z11;
    }
}
