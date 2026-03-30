package com.tplink.hellotp.features.cvrsetting;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import u7.q;

/* JADX INFO: compiled from: SDCardStatusPrompter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0017\u001eB\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fR\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/SDCardStatusPrompter;", "", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "sdCardStatus", "Lcom/tplink/hellotp/features/cvrsetting/SDCardStatusPrompter$b;", "lister", "Landroid/content/Context;", "context", "Landroidx/appcompat/app/AlertDialog$Builder;", "d", "", "h", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "g", "c", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lpf0/j;", "i", "Landroid/content/res/Resources;", "a", "Landroid/content/res/Resources;", "getResource", "()Landroid/content/res/Resources;", "resource", "<init>", "(Landroid/content/res/Resources;)V", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SDCardStatusPrompter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12492c = SDCardStatusPrompter.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Resources resource;

    /* JADX INFO: compiled from: SDCardStatusPrompter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/SDCardStatusPrompter$b;", "", "Lpf0/j;", "Md", "K9", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void K9();

        void Md();
    }

    /* JADX INFO: compiled from: SDCardStatusPrompter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12494a;

        static {
            int[] iArr = new int[SDCardStatus.values().length];
            try {
                iArr[SDCardStatus.NO_SD_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDCardStatus.UNMOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SDCardStatus.CAPACITY_NOT_SUPPORTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SDCardStatus.NO_PARTITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SDCardStatus.MULTI_PARTITIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SDCardStatus.FORMAT_NOT_SUPPORTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SDCardStatus.READ_ONLY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SDCardStatus.INSUFFICIENT_SPACE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SDCardStatus.IO_ERROR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f12494a = iArr;
        }
    }

    public SDCardStatusPrompter(Resources resource) {
        j.h(resource, "resource");
        this.resource = resource;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String c(DeviceContext deviceContext) {
        String model = deviceContext != null ? deviceContext.getModel() : null;
        if (model == null) {
            String string = this.resource.getString(p.camera_cvr_format_capacity_not_support_detail, 8, 128);
            j.g(string, "resource.getString(R.str…t_support_detail, 8, 128)");
            return string;
        }
        switch (model.hashCode()) {
            case -2084307272:
                if (model.equals(DeviceRegistry.IPCamera.KC410S)) {
                    String string2 = this.resource.getString(p.camera_cvr_format_capacity_not_support_detail, 8, 256);
                    j.g(string2, "resource.getString(R.str…t_support_detail, 8, 256)");
                    return string2;
                }
                break;
            case -2084307241:
                if (model.equals(DeviceRegistry.IPCamera.KC411S)) {
                    String string3 = this.resource.getString(p.camera_cvr_format_capacity_not_support_detail, 8, 256);
                    j.g(string3, "resource.getString(R.str…t_support_detail, 8, 256)");
                    return string3;
                }
                break;
            case -188985994:
                if (model.equals(DeviceRegistry.IPCamera.KC420WS)) {
                    String string4 = this.resource.getString(p.camera_cvr_format_capacity_not_support_detail, 8, 256);
                    j.g(string4, "resource.getString(R.str…t_support_detail, 8, 256)");
                    return string4;
                }
                break;
            case 71311580:
                if (model.equals(DeviceRegistry.IPCamera.KC400)) {
                    String string5 = this.resource.getString(p.camera_cvr_format_capacity_not_support_detail, 8, 256);
                    j.g(string5, "resource.getString(R.str…t_support_detail, 8, 256)");
                    return string5;
                }
                break;
            case 71311581:
                if (model.equals(DeviceRegistry.IPCamera.KC401)) {
                    String string6 = this.resource.getString(p.camera_cvr_format_capacity_not_support_detail, 8, 256);
                    j.g(string6, "resource.getString(R.str…t_support_detail, 8, 256)");
                    return string6;
                }
                break;
        }
        String string7 = this.resource.getString(p.camera_cvr_format_capacity_not_support_detail, 8, 128);
        j.g(string7, "resource.getString(R.str…t_support_detail, 8, 128)");
        return string7;
    }

    private final AlertDialog.Builder d(SDCardStatus sdCardStatus, final b lister, Context context) {
        switch (c.f12494a[sdCardStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                final yf0.p<DialogInterface, Integer, pf0.j> pVar = new yf0.p<DialogInterface, Integer, pf0.j>() { // from class: com.tplink.hellotp.features.cvrsetting.SDCardStatusPrompter$getDialogBuilder$okListener$1
                    {
                        super(2);
                    }

                    @Override // yf0.p
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ pf0.j mo6invoke(DialogInterface dialogInterface, Integer num) {
                        invoke(dialogInterface, num.intValue());
                        return pf0.j.f86523a;
                    }

                    public final void invoke(DialogInterface dialog, int i11) {
                        j.h(dialog, "dialog");
                        dialog.dismiss();
                        lister.K9();
                    }
                };
                return AlertStyleDialogFragment.Wc(context, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        SDCardStatusPrompter.e(pVar, dialogInterface, i11);
                    }
                }, q.AppAlertDialog);
            case 6:
            case 7:
            case 8:
            case 9:
                AlertDialog.Builder builderPc = AlertStyleDialogFragment.Pc(context, q.AppAlertDialog);
                builderPc.setPositiveButton(this.resource.getString(p.button_format_card), new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.d
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        SDCardStatusPrompter.f(lister, dialogInterface, i11);
                    }
                });
                return builderPc;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(yf0.p tmp0, DialogInterface dialogInterface, int i11) {
        j.h(tmp0, "$tmp0");
        tmp0.mo6invoke(dialogInterface, Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(b lister, DialogInterface dialogInterface, int i11) {
        j.h(lister, "$lister");
        lister.Md();
    }

    private final String g(SDCardStatus sdCardStatus, DeviceContext deviceContext) {
        Integer numValueOf;
        if (sdCardStatus == SDCardStatus.CAPACITY_NOT_SUPPORTED) {
            return c(deviceContext);
        }
        switch (c.f12494a[sdCardStatus.ordinal()]) {
            case 1:
                numValueOf = Integer.valueOf(p.camera_cvr_format_no_SD_card_detail);
                break;
            case 2:
                numValueOf = Integer.valueOf(p.camera_cvr_format_unmount_detail);
                break;
            case 3:
            default:
                numValueOf = null;
                break;
            case 4:
                numValueOf = Integer.valueOf(p.camera_cvr_format_no_partition_detail);
                break;
            case 5:
                numValueOf = Integer.valueOf(p.camera_cvr_format_multi_partitions_detail);
                break;
            case 6:
                numValueOf = Integer.valueOf(p.camera_cvr_format_file_system_not_support_detail);
                break;
            case 7:
                numValueOf = Integer.valueOf(p.camera_cvr_format_read_only_detail);
                break;
            case 8:
                numValueOf = Integer.valueOf(p.camera_cvr_format_insufficient_space_detail);
                break;
            case 9:
                numValueOf = Integer.valueOf(p.camera_cvr_format_io_error_detail);
                break;
        }
        if (numValueOf == null) {
            return "";
        }
        String string = this.resource.getString(numValueOf.intValue());
        j.g(string, "resource.getString(it)");
        return string;
    }

    private final String h(SDCardStatus sdCardStatus) {
        Integer numValueOf;
        switch (c.f12494a[sdCardStatus.ordinal()]) {
            case 1:
                numValueOf = Integer.valueOf(p.camera_cvr_format_no_SD_card_title);
                break;
            case 2:
                numValueOf = Integer.valueOf(p.camera_cvr_format_unmount_title);
                break;
            case 3:
                numValueOf = Integer.valueOf(p.camera_cvr_format_capacity_not_support_title);
                break;
            case 4:
                numValueOf = Integer.valueOf(p.camera_cvr_format_no_partition_title);
                break;
            case 5:
                numValueOf = Integer.valueOf(p.camera_cvr_format_multi_partitions_title);
                break;
            case 6:
                numValueOf = Integer.valueOf(p.camera_cvr_format_file_system_not_support_title);
                break;
            case 7:
                numValueOf = Integer.valueOf(p.camera_cvr_format_read_only_title);
                break;
            case 8:
                numValueOf = Integer.valueOf(p.camera_cvr_format_insufficient_space_title);
                break;
            case 9:
                numValueOf = Integer.valueOf(p.camera_cvr_format_io_error_title);
                break;
            default:
                numValueOf = null;
                break;
        }
        if (numValueOf == null) {
            return "";
        }
        String string = this.resource.getString(numValueOf.intValue());
        j.g(string, "resource.getString(it)");
        return string;
    }

    public final void i(SDCardStatus sdCardStatus, FragmentManager fragmentManager, b lister, FragmentActivity activity, DeviceContext deviceContext) {
        AlertStyleDialogFragment alertStyleDialogFragmentGd;
        j.h(sdCardStatus, "sdCardStatus");
        j.h(fragmentManager, "fragmentManager");
        j.h(lister, "lister");
        j.h(activity, "activity");
        if (sdCardStatus == SDCardStatus.OK) {
            return;
        }
        String strH = h(sdCardStatus);
        String strG = g(sdCardStatus, deviceContext);
        AlertDialog.Builder builderD = d(sdCardStatus, lister, activity);
        if (builderD != null) {
            String str = f12492c;
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if ((fragmentFindFragmentByTag instanceof AlertStyleDialogFragment ? (AlertStyleDialogFragment) fragmentFindFragmentByTag : null) != null || (alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(strH, strG, builderD)) == null) {
                return;
            }
            alertStyleDialogFragmentGd.sd(activity, str);
        }
    }
}
