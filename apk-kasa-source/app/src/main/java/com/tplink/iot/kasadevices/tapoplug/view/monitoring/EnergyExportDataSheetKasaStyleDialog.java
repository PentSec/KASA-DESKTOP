package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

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
import com.tplink.iot.databinding.FragmentEnergyExportAllDataKasaStyleBinding;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class EnergyExportDataSheetKasaStyleDialog extends BaseBottomSheetDialog<FragmentEnergyExportAllDataKasaStyleBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlugEnergyMonitorViewModel f45231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f45232b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f45233c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f45234d = 0.0f;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            EnergyExportDataSheetKasaStyleDialog.this.Zc();
        }
    }

    private ThingHistoryDataReportParams Yc() {
        ThingHistoryDataReportParams thingHistoryDataReportParams = new ThingHistoryDataReportParams();
        thingHistoryDataReportParams.setEmailAddress(((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32806b.getText().toString());
        thingHistoryDataReportParams.setLang(g80.t.d());
        return thingHistoryDataReportParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc() {
        Rect rect = new Rect();
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).getRoot().getWindowVisibleDisplayFrame(rect);
        float f11 = this.f45234d;
        if (f11 != 0.0f) {
            if (rect.bottom == this.f45232b) {
                ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32805a.setTranslationY(0.0f);
                return;
            } else {
                ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32805a.setTranslationY(0.0f - f11);
                return;
            }
        }
        float f12 = this.f45232b;
        if (f12 == 0.0f) {
            this.f45232b = rect.bottom;
            return;
        }
        int i11 = rect.bottom;
        if (f12 == i11 || this.f45233c != 0.0f) {
            return;
        }
        float f13 = i11;
        this.f45233c = f13;
        if (f12 < f13) {
            this.f45234d = f13;
            this.f45233c = f12;
            this.f45232b = f13;
        }
        float fAbs = Math.abs(this.f45232b - this.f45233c);
        this.f45234d = fAbs;
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32805a.setTranslationY(0.0f - fAbs);
    }

    private void cd() {
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32806b.setText(z70.a.a());
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32805a.setEnabled(sd());
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32806b.f(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(io.reactivex.disposables.b bVar) throws Exception {
        com.tplink.libbaseui.base.utils.f0.y(requireActivity(), getString(R.string.common_waiting));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(ThingHistoryDataReportResult thingHistoryDataReportResult) throws Exception {
        if (thingHistoryDataReportResult.getCode() != 0) {
            com.tplink.libbaseui.base.utils.f0.A(requireActivity(), R.string.common_operation_failed);
            return;
        }
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32809e.setVisibility(8);
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32808d.setVisibility(0);
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32805a.setText(R.string.common_ok);
        com.tplink.libbaseui.base.utils.f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(Throwable th2) throws Exception {
        com.tplink.libbaseui.base.utils.f0.A(requireActivity(), R.string.common_operation_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(View view) {
        if (((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32808d.getVisibility() == 0) {
            dismiss();
        } else {
            this.f45231a.R(Yc()).R0(jf0.a.c()).H(new df0.g() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.d1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f45290a.jd((io.reactivex.disposables.b) obj);
                }
            }).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.e1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f45294a.kd((ThingHistoryDataReportResult) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.f1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f45297a.pd((Throwable) obj);
                }
            });
        }
    }

    public static EnergyExportDataSheetKasaStyleDialog rd(String str) {
        EnergyExportDataSheetKasaStyleDialog energyExportDataSheetKasaStyleDialog = new EnergyExportDataSheetKasaStyleDialog();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        energyExportDataSheetKasaStyleDialog.setArguments(bundle);
        return energyExportDataSheetKasaStyleDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sd() {
        return ac0.b.c(((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32806b.getText().toString().trim());
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.fragment_energy_export_all_data_kasa_style;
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
            this.f45231a = (PlugEnergyMonitorViewModel) new ViewModelProvider(this, new IoTViewModelFactory(requireActivity(), string)).get(PlugEnergyMonitorViewModel.class);
        }
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32806b.setLineEnable(Boolean.FALSE);
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32807c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f45283a.gd(view);
            }
        });
        cd();
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).f32805a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f45288a.qd(view);
            }
        });
        ((FragmentEnergyExportAllDataKasaStyleBinding) this.mBinding).getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((FragmentEnergyExportAllDataKasaStyleBinding) ((BaseBottomSheetDialog) EnergyExportDataSheetKasaStyleDialog.this).mBinding).f32805a.setEnabled(EnergyExportDataSheetKasaStyleDialog.this.sd());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
