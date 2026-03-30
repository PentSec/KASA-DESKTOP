package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.databinding.FragmentThsDownloadDataBinding;
import com.tplink.iot.devices.ths.view.THSDownloadDataFragment;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110HistoryDataViewModel;
import com.tplink.iot.widget.ths.THSCalendarView;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KE110DownloadDataFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u001b\u0010\f\u001a\u00020\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/KE110DownloadDataFragment;", "Lcom/tplink/iot/devices/ths/view/THSDownloadDataFragment;", "Lpf0/j;", "initView", "Lcom/tplink/iot/databinding/FragmentThsDownloadDataBinding;", "pe", "Cd", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "P", "Lpf0/f;", "xe", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "mViewModel", "<init>", "()V", ExifInterface.LONGITUDE_WEST, "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KE110DownloadDataFragment extends THSDownloadDataFragment {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> Q = new LinkedHashMap();

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(Ke110HistoryDataViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.KE110DownloadDataFragment$special$$inlined$activityViewModels$default$1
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
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.KE110DownloadDataFragment$special$$inlined$activityViewModels$default$2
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

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.dialog.KE110DownloadDataFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KE110DownloadDataFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/KE110DownloadDataFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/KE110DownloadDataFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final KE110DownloadDataFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            KE110DownloadDataFragment kE110DownloadDataFragment = new KE110DownloadDataFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            kE110DownloadDataFragment.setArguments(bundle);
            return kE110DownloadDataFragment;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.iot.devices.ths.view.THSDownloadDataFragment
    public void Cd() {
        Gd().v(td(), "temp-hmdt-heat");
    }

    @Override // com.tplink.iot.devices.ths.view.THSDownloadDataFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.Q.clear();
    }

    @Override // com.tplink.iot.devices.ths.view.THSDownloadDataFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        super.initView();
        getMBinding().B.setText(getString(R.string.export_data_success_tips));
        getMBinding().A.setText(getString(R.string.export_data_tips));
        THSCalendarView tHSCalendarView = getMBinding().f35874x;
        kotlin.jvm.internal.j.g(tHSCalendarView, "mBinding.startCalendarView");
        THSCalendarView.Range range = THSCalendarView.Range.ONE_YEAR;
        THSCalendarView.setCalendarRangeMode$default(tHSCalendarView, range, false, 2, null);
        THSCalendarView tHSCalendarView2 = getMBinding().f35862e;
        kotlin.jvm.internal.j.g(tHSCalendarView2, "mBinding.endCalendarView");
        THSCalendarView.setCalendarRangeMode$default(tHSCalendarView2, range, false, 2, null);
    }

    @Override // com.tplink.iot.devices.ths.view.THSDownloadDataFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.devices.ths.view.THSDownloadDataFragment
    public void pe(FragmentThsDownloadDataBinding fragmentThsDownloadDataBinding) {
        kotlin.jvm.internal.j.h(fragmentThsDownloadDataBinding, "<this>");
        THSCalendarView.Range mRange = fragmentThsDownloadDataBinding.f35874x.getMRange();
        THSCalendarView.Range range = THSCalendarView.Range.ONE_YEAR;
        if (mRange != range) {
            ne();
        }
        THSCalendarView startCalendarView = fragmentThsDownloadDataBinding.f35874x;
        kotlin.jvm.internal.j.g(startCalendarView, "startCalendarView");
        THSCalendarView.setCalendarRangeMode$default(startCalendarView, range, false, 2, null);
        THSCalendarView endCalendarView = fragmentThsDownloadDataBinding.f35862e;
        kotlin.jvm.internal.j.g(endCalendarView, "endCalendarView");
        THSCalendarView.setCalendarRangeMode$default(endCalendarView, range, false, 2, null);
    }

    @Override // com.tplink.iot.devices.ths.view.THSDownloadDataFragment
    /* JADX INFO: renamed from: xe, reason: merged with bridge method [inline-methods] */
    public Ke110HistoryDataViewModel Gd() {
        return (Ke110HistoryDataViewModel) this.mViewModel.getValue();
    }
}
