package com.tplink.iot.view.iotplug.energymonitor.dialog;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.thing.params.ThingHistoryDataReportParams;
import com.tplink.iot.cloud.bean.thing.result.ThingHistoryDataReportResult;
import com.tplink.iot.databinding.FragmentEnergyExportAllDataBinding;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import df0.g;
import g80.t;

/* JADX INFO: loaded from: classes5.dex */
public class EnergyExportDataSheetDialog extends BaseBottomSheetDialog<FragmentEnergyExportAllDataBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlugEnergyMonitorViewModel f51496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f51497b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f51498c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f51499d = 0.0f;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            EnergyExportDataSheetDialog.this.Zc();
        }
    }

    private ThingHistoryDataReportParams Yc() {
        ThingHistoryDataReportParams thingHistoryDataReportParams = new ThingHistoryDataReportParams();
        thingHistoryDataReportParams.setEmailAddress(((FragmentEnergyExportAllDataBinding) this.mBinding).f32795b.getText().toString());
        thingHistoryDataReportParams.setLang(t.d());
        return thingHistoryDataReportParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc() {
        Rect rect = new Rect();
        ((FragmentEnergyExportAllDataBinding) this.mBinding).getRoot().getWindowVisibleDisplayFrame(rect);
        float f11 = this.f51499d;
        if (f11 != 0.0f) {
            if (rect.bottom == this.f51497b) {
                ((FragmentEnergyExportAllDataBinding) this.mBinding).f32794a.setTranslationY(0.0f);
                return;
            } else {
                ((FragmentEnergyExportAllDataBinding) this.mBinding).f32794a.setTranslationY(0.0f - f11);
                return;
            }
        }
        float f12 = this.f51497b;
        if (f12 == 0.0f) {
            this.f51497b = rect.bottom;
            return;
        }
        int i11 = rect.bottom;
        if (f12 == i11 || this.f51498c != 0.0f) {
            return;
        }
        float f13 = i11;
        this.f51498c = f13;
        if (f12 < f13) {
            this.f51499d = f13;
            this.f51498c = f12;
            this.f51497b = f13;
        }
        float fAbs = Math.abs(this.f51497b - this.f51498c);
        this.f51499d = fAbs;
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32794a.setTranslationY(0.0f - fAbs);
    }

    private void cd() {
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32795b.setText(z70.a.a());
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32794a.setEnabled(sd());
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32795b.f(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(io.reactivex.disposables.b bVar) throws Exception {
        f0.y(requireActivity(), getString(R.string.common_waiting));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(ThingHistoryDataReportResult thingHistoryDataReportResult) throws Exception {
        if (thingHistoryDataReportResult.getCode() != 0) {
            f0.A(requireActivity(), R.string.common_operation_failed);
            return;
        }
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32798e.setVisibility(8);
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32797d.setVisibility(0);
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32794a.setText(R.string.common_ok);
        f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(Throwable th2) throws Exception {
        f0.A(requireActivity(), R.string.common_operation_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(View view) {
        if (((FragmentEnergyExportAllDataBinding) this.mBinding).f32797d.getVisibility() == 0) {
            dismiss();
        } else {
            this.f51496a.R(Yc()).R0(jf0.a.c()).H(new g() { // from class: sv.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f89453a.jd((io.reactivex.disposables.b) obj);
                }
            }).o0(bf0.a.a()).N0(new g() { // from class: sv.d
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f89454a.kd((ThingHistoryDataReportResult) obj);
                }
            }, new g() { // from class: sv.e
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f89455a.pd((Throwable) obj);
                }
            });
        }
    }

    public static EnergyExportDataSheetDialog rd(String str) {
        EnergyExportDataSheetDialog energyExportDataSheetDialog = new EnergyExportDataSheetDialog();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        energyExportDataSheetDialog.setArguments(bundle);
        return energyExportDataSheetDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sd() {
        return ac0.b.c(((FragmentEnergyExportAllDataBinding) this.mBinding).f32795b.getText().toString().trim());
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.fragment_energy_export_all_data;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    @NonNull
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topSpacedPixels(wb0.a.a(requireContext(), 44.0f)).cancelable(false).skipCollapsed(true).fullscreen(false).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    @SuppressLint({"CheckResult"})
    public void initView() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string != null) {
            this.f51496a = (PlugEnergyMonitorViewModel) new ViewModelProvider(this, new IoTViewModelFactory(requireActivity(), string)).get(PlugEnergyMonitorViewModel.class);
        }
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32796c.setOnClickListener(new View.OnClickListener() { // from class: sv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f89451a.gd(view);
            }
        });
        cd();
        ((FragmentEnergyExportAllDataBinding) this.mBinding).f32794a.setOnClickListener(new View.OnClickListener() { // from class: sv.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f89452a.qd(view);
            }
        });
        ((FragmentEnergyExportAllDataBinding) this.mBinding).getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((FragmentEnergyExportAllDataBinding) ((BaseBottomSheetDialog) EnergyExportDataSheetDialog.this).mBinding).f32794a.setEnabled(EnergyExportDataSheetDialog.this.sd());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
