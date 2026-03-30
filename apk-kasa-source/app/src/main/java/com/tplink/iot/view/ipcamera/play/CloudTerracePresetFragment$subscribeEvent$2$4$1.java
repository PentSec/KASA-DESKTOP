package com.tplink.iot.view.ipcamera.play;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.databinding.DialogMarkPositionConfirmBinding;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CloudTerracePresetFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Landroid/graphics/Bitmap;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class CloudTerracePresetFragment$subscribeEvent$2$4$1 extends Lambda implements yf0.l<Bitmap, pf0.j> {
    final /* synthetic */ CloudTerracePresetFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CloudTerracePresetFragment$subscribeEvent$2$4$1(CloudTerracePresetFragment cloudTerracePresetFragment) {
        super(1);
        this.this$0 = cloudTerracePresetFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(CloudTerracePresetFragment this$0, InputMethodManager imm, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(imm, "$imm");
        if (view.getId() == R.id.save_btn) {
            CloudTerracePresetViewModel cloudTerracePresetViewModel = this$0.presetVM;
            if (cloudTerracePresetViewModel == null) {
                kotlin.jvm.internal.j.y("presetVM");
                cloudTerracePresetViewModel = null;
            }
            cloudTerracePresetViewModel.O0();
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        Dialog dialog = this$0.markPositionDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(CloudTerracePresetFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this$0.presetVM;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        cloudTerracePresetViewModel.Z().setValue("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(CloudTerracePresetFragment this$0, InputMethodManager imm, DialogMarkPositionConfirmBinding this_apply, TextView textView, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(imm, "$imm");
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        if (i11 != 6) {
            return false;
        }
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this$0.presetVM;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        cloudTerracePresetViewModel.O0();
        imm.hideSoftInputFromWindow(this_apply.f30879i.getWindowToken(), 0);
        Dialog dialog = this$0.markPositionDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(CloudTerracePresetFragment this$0, InputMethodManager imm, DialogInterface dialogInterface) {
        Editable text;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(imm, "$imm");
        EditText editText = this$0.markPositionDialogEditText;
        if (editText != null && (text = editText.getText()) != null) {
            int length = text.length();
            EditText editText2 = this$0.markPositionDialogEditText;
            if (editText2 != null) {
                editText2.setSelection(length);
            }
        }
        imm.showSoftInput(this$0.markPositionDialogEditText, 1);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Bitmap bitmap) {
        invoke2(bitmap);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Bitmap bitmap) {
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this.this$0.presetVM;
        CloudTerracePresetViewModel cloudTerracePresetViewModel2 = null;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        cloudTerracePresetViewModel.Z0(bitmap);
        if (this.this$0.markPositionDialog == null) {
            LayoutInflater layoutInflater = this.this$0.inflater;
            if (layoutInflater == null) {
                kotlin.jvm.internal.j.y("inflater");
                layoutInflater = null;
            }
            ViewGroup viewGroup = this.this$0.container;
            if (viewGroup == null) {
                kotlin.jvm.internal.j.y("container");
                viewGroup = null;
            }
            View viewInflate = layoutInflater.inflate(R.layout.dialog_mark_position_confirm, viewGroup, false);
            CloudTerracePresetFragment cloudTerracePresetFragment = this.this$0;
            Context context = this.this$0.getContext();
            kotlin.jvm.internal.j.e(context);
            Dialog dialog = new Dialog(context);
            dialog.setCanceledOnTouchOutside(false);
            dialog.setContentView(viewInflate);
            cloudTerracePresetFragment.markPositionDialog = dialog;
            Context context2 = this.this$0.getContext();
            kotlin.jvm.internal.j.e(context2);
            Object systemService = context2.getSystemService("input_method");
            kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            final InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            final CloudTerracePresetFragment cloudTerracePresetFragment2 = this.this$0;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CloudTerracePresetFragment$subscribeEvent$2$4$1.e(cloudTerracePresetFragment2, inputMethodManager, view);
                }
            };
            final DialogMarkPositionConfirmBinding dialogMarkPositionConfirmBinding = (DialogMarkPositionConfirmBinding) DataBindingUtil.bind(viewInflate);
            if (dialogMarkPositionConfirmBinding != null) {
                final CloudTerracePresetFragment cloudTerracePresetFragment3 = this.this$0;
                dialogMarkPositionConfirmBinding.setLifecycleOwner(cloudTerracePresetFragment3);
                cloudTerracePresetFragment3.markPositionDialogEditText = dialogMarkPositionConfirmBinding.f30873b;
                cloudTerracePresetFragment3.markPositionDialogImage = dialogMarkPositionConfirmBinding.f30876e;
                CloudTerracePresetViewModel cloudTerracePresetViewModel3 = cloudTerracePresetFragment3.presetVM;
                if (cloudTerracePresetViewModel3 == null) {
                    kotlin.jvm.internal.j.y("presetVM");
                } else {
                    cloudTerracePresetViewModel2 = cloudTerracePresetViewModel3;
                }
                dialogMarkPositionConfirmBinding.d(cloudTerracePresetViewModel2.Z());
                dialogMarkPositionConfirmBinding.f30874c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.f0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CloudTerracePresetFragment$subscribeEvent$2$4$1.f(cloudTerracePresetFragment3, view);
                    }
                });
                dialogMarkPositionConfirmBinding.f30877f.setOnClickListener(onClickListener);
                dialogMarkPositionConfirmBinding.f30872a.setOnClickListener(onClickListener);
                dialogMarkPositionConfirmBinding.f30873b.addTextChangedListener(new a());
                dialogMarkPositionConfirmBinding.f30873b.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tplink.iot.view.ipcamera.play.g0
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                        return CloudTerracePresetFragment$subscribeEvent$2$4$1.g(cloudTerracePresetFragment3, inputMethodManager, dialogMarkPositionConfirmBinding, textView, i11, keyEvent);
                    }
                });
            }
            Dialog dialog2 = this.this$0.markPositionDialog;
            if (dialog2 != null) {
                final CloudTerracePresetFragment cloudTerracePresetFragment4 = this.this$0;
                dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.tplink.iot.view.ipcamera.play.h0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        CloudTerracePresetFragment$subscribeEvent$2$4$1.h(cloudTerracePresetFragment4, inputMethodManager, dialogInterface);
                    }
                });
            }
        }
        ImageView imageView = this.this$0.markPositionDialogImage;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        Dialog dialog3 = this.this$0.markPositionDialog;
        if (dialog3 != null) {
            dialog3.show();
        }
    }

    /* JADX INFO: compiled from: CloudTerracePresetFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J*\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J*\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/ipcamera/play/CloudTerracePresetFragment$subscribeEvent$2$4$1$a", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Lpf0/j;", "afterTextChanged", "", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            /*
                r0 = this;
                if (r1 == 0) goto L17
                java.lang.String r2 = r1.toString()
                if (r2 == 0) goto L17
                java.nio.charset.Charset r3 = kotlin.text.d.UTF_8
                byte[] r2 = r2.getBytes(r3)
                java.lang.String r3 = "this as java.lang.String).getBytes(charset)"
                kotlin.jvm.internal.j.g(r2, r3)
                if (r2 == 0) goto L17
                int r2 = r2.length
                goto L18
            L17:
                r2 = 0
            L18:
                r3 = 32
                if (r2 <= r3) goto L2b
                if (r1 == 0) goto L2b
                int r2 = r1.length()
                int r2 = r2 + (-1)
                int r3 = r1.length()
                kotlin.text.l.e0(r1, r2, r3)
            L2b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.play.CloudTerracePresetFragment$subscribeEvent$2$4$1.a.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
