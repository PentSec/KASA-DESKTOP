package com.tplink.hellotp.features.onboarding.wireinguide.camera;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class NoSdCardBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f20005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f20006b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f20007c = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NoSdCardBottomSheet.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NoSdCardBottomSheet.this.f20005a.hc();
            NoSdCardBottomSheet.this.dismiss();
        }
    }

    public interface c {
        void hc();
    }

    public static NoSdCardBottomSheet Lc() {
        return new NoSdCardBottomSheet();
    }

    public void Pc(c cVar) {
        this.f20005a = cVar;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @SuppressLint({"RestrictedApi"})
    public void setupDialog(Dialog dialog, int i11) {
        super.setupDialog(dialog, i11);
        View viewInflate = View.inflate(getContext(), j.bottom_sheet_no_sd_card, null);
        viewInflate.findViewById(i.button_secondary).setOnClickListener(this.f20007c);
        dialog.setContentView(viewInflate);
    }
}
