package com.tplink.hellotp.features.devicesettings.camera.cvrsettings.encrypt;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SdcardEncryptionWarningBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f16320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f16321b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f16322c = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SdcardEncryptionWarningBottomSheet.this.f16320a != null) {
                SdcardEncryptionWarningBottomSheet.this.f16320a.o9();
            }
            SdcardEncryptionWarningBottomSheet.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SdcardEncryptionWarningBottomSheet.this.f16320a != null) {
                SdcardEncryptionWarningBottomSheet.this.f16320a.M9();
            }
            SdcardEncryptionWarningBottomSheet.this.dismiss();
        }
    }

    public interface c {
        void M9();

        void o9();
    }

    public static SdcardEncryptionWarningBottomSheet Lc() {
        return new SdcardEncryptionWarningBottomSheet();
    }

    public void Pc(c cVar) {
        this.f16320a = cVar;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @SuppressLint({"RestrictedApi"})
    public void setupDialog(Dialog dialog, int i11) {
        super.setupDialog(dialog, i11);
        View viewInflate = View.inflate(getContext(), j.bottom_sheet_sd_card_encrypt, null);
        viewInflate.findViewById(i.button_secondary).setOnClickListener(this.f16322c);
        viewInflate.findViewById(i.button_link_text).setOnClickListener(this.f16321b);
        dialog.setContentView(viewInflate);
    }
}
