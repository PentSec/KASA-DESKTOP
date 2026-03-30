package com.tplink.hellotp.features.device.detail.camera.cvr;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.PeriodicWorkRequest;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.google.android.material.snackbar.Snackbar;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.CVREventListComponentView;
import com.tplink.hellotp.features.device.detail.camera.cvr.timeline.CVRTimelineView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.datepicker.HorizontalDatePicker;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.events.EventConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.joda.time.DateTime;
import xb.CVREvent;

/* JADX INFO: compiled from: KasaPlaybackFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 Å\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u00019B\t¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\u0012\u0010\u001b\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0014H\u0016J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0019H\u0016J\u0012\u0010\"\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010'\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0016J\u0012\u0010(\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\u0006\u0010)\u001a\u00020\u0012J\u0010\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020%H\u0016J\u0012\u0010.\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010/\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010,H\u0016J\u0010\u00102\u001a\u00020\u00122\u0006\u00101\u001a\u000200H\u0016J\u0016\u00106\u001a\u00020\u00122\f\u00105\u001a\b\u0012\u0004\u0012\u00020403H\u0016J\u0010\u00109\u001a\u00020\u00122\u0006\u00108\u001a\u000207H\u0016J\u0010\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020:H\u0016J\u0010\u0010>\u001a\u00020\u00122\u0006\u0010=\u001a\u00020%H\u0016J\b\u0010?\u001a\u00020\u0003H\u0016J\b\u0010@\u001a\u00020\u0012H\u0016J\u0006\u0010A\u001a\u00020\u0012J\b\u0010B\u001a\u00020\u0012H\u0016J\b\u0010C\u001a\u00020\u0012H\u0016J\u0010\u0010E\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\rH\u0016J\u0018\u0010F\u001a\u00020\u00122\u0006\u00101\u001a\u0002002\u0006\u0010-\u001a\u00020,H\u0016J\b\u0010G\u001a\u00020\u0012H\u0002J\u0012\u0010H\u001a\u00020\u00122\b\u0010D\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010I\u001a\u00020\u0012H\u0002J\b\u0010J\u001a\u00020\u0012H\u0002J\b\u0010K\u001a\u00020%H\u0002J\b\u0010L\u001a\u00020\u0012H\u0002J\u0010\u0010N\u001a\u00020\u00122\u0006\u0010M\u001a\u00020%H\u0002J\u0010\u0010P\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u0014H\u0002J\u0010\u0010Q\u001a\u00020%2\u0006\u0010O\u001a\u00020\u0014H\u0002J\u0010\u0010R\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,H\u0002J\b\u0010S\u001a\u00020\u0012H\u0002J\u0018\u0010V\u001a\u00020%2\u0006\u0010T\u001a\u00020,2\u0006\u0010U\u001a\u00020,H\u0002J\u0010\u0010X\u001a\u00020%2\u0006\u0010W\u001a\u00020 H\u0002J\b\u0010Y\u001a\u00020\u0012H\u0002J\u0012\u0010Z\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#H\u0002J\u0010\u0010[\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0002J\b\u0010\\\u001a\u00020\u0012H\u0002J\b\u0010]\u001a\u00020\u0012H\u0002J\u0012\u0010^\u001a\u00020%2\b\u0010W\u001a\u0004\u0018\u00010 H\u0002J\b\u0010_\u001a\u00020\u0012H\u0002J\u0010\u0010`\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u0014H\u0002J\b\u0010a\u001a\u00020\u0012H\u0002J\u0010\u0010d\u001a\u00020\u00142\u0006\u0010c\u001a\u00020bH\u0002J\u0010\u0010f\u001a\u00020\u00122\u0006\u0010e\u001a\u00020\u0014H\u0002J\b\u0010g\u001a\u00020\u0012H\u0002J\u0010\u0010j\u001a\u00020\u00122\u0006\u0010i\u001a\u00020hH\u0002J\b\u0010k\u001a\u00020\u0012H\u0002J\b\u0010l\u001a\u00020\u0012H\u0002J\b\u0010m\u001a\u00020%H\u0002J\b\u0010n\u001a\u00020\u0012H\u0002J\b\u0010o\u001a\u00020\u0012H\u0002J\b\u0010p\u001a\u00020\u0012H\u0002J\b\u0010q\u001a\u00020\u0012H\u0002R\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010{\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010~\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0097\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u008d\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u008d\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010«\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010}R\u001b\u0010®\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0018\u0010°\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010}R\u0019\u0010³\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0018\u0010µ\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b´\u0001\u0010}R#\u0010»\u0001\u001a\u0005\u0018\u00010¶\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R\u0017\u0010¾\u0001\u001a\u00030¼\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b}\u0010½\u0001R\u0018\u0010À\u0001\u001a\u00030¼\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010½\u0001R\u0018\u0010Â\u0001\u001a\u00030¼\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010½\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/KasaPlaybackFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/i0;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/h0;", "Lxb/b;", "Lji/q;", "Lcom/tplink/hellotp/ui/datepicker/HorizontalDatePicker$c;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/g;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/c;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", "", "selectedTime", "timeLineStartTime", "timeLineEndedTime", "b9", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "Y7", "eventStartTime", "c3", "e", "s8", "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "r1", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "", "hasDecodingStarted", "Yb", "B1", "Tg", "switchedToSoftwareDecoder", "f9", "Ljava/util/Date;", "date", "S1", "W1", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;", "recordInformation", "wg", "", "Lcom/tplink/hellotp/ui/datepicker/b;", "viewModels", "mf", "", NotificationCompat.CATEGORY_MESSAGE, "a", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRStatus;", "cvrStatus", "ig", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "b6", "Ke", "onStart", "ih", "onResume", "onPause", "outState", "onSaveInstanceState", "k9", "Le", "Ze", "jf", "nf", "Bf", "cg", "show", "gh", "timestamp", "lh", "Ff", "Lf", "ah", "dateOne", "dateTwo", "If", "mediaStreamResponse", "wf", "Fe", "bg", "tf", "Lg", "Xf", "Hg", "eh", "jh", "ag", "Lxb/a;", "latestCVREvent", "Ye", "startTime", "hh", "Sf", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "ng", "Wf", "Ig", "Pf", "dh", "sg", "dg", "kh", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamComponentView;", "k", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamComponentView;", "streamView", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/timeline/CVRTimelineView;", "o", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/timeline/CVRTimelineView;", "timeline", "p", "Z", "hasCVRStarted", "Lcom/tplink/hellotp/ui/datepicker/HorizontalDatePicker;", "q", "Lcom/tplink/hellotp/ui/datepicker/HorizontalDatePicker;", "datePicker", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "dateTextView", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout;", "s", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout;", "slidingLayout", "Landroid/widget/ImageView;", "v", "Landroid/widget/ImageView;", "slideHandler", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListComponentView;", "w", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListComponentView;", "cvrEventView", "x", "Ljava/lang/Long;", "currentFrameTime", "y", "Landroid/view/View;", "fullScreenButton", "Landroid/os/Handler;", "z", "Landroid/os/Handler;", "autoHideTimeLineHandler", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "closeButton", "B", "screenshotButton", "H", "Landroid/view/ViewGroup;", "screenshotLayout", "I", "ivScreenShot", "Lio/reactivex/disposables/b;", "L", "Lio/reactivex/disposables/b;", "screenshotDisposable", "M", "mediaRendered", "P", "Ljava/lang/Boolean;", "isCVREnabled", "Q", "hasCameraOffShown", ExifInterface.LONGITUDE_WEST, "J", "selectedTimeStamp", "X", "resumeFromLandscape", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/KasaPlaybackViewModel;", "Y", "Lpf0/f;", "ff", "()Lcom/tplink/hellotp/features/device/detail/camera/cvr/KasaPlaybackViewModel;", "viewModel", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnClickListener;", "fullScreenOnClickListener", "p0", "closeButtonClickListener", "b1", "screenshotClickListener", "<init>", "()V", "p1", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaPlaybackFragment extends AbstractMvpFragment<i0, h0> implements i0, xb.b, ji.q, HorizontalDatePicker.c, com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.g, com.tplink.hellotp.features.device.detail.camera.cvr.c {
    private static final String M1;
    private static final String V1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private static final String f12933b2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private static final String f12934i2;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static final String f12936v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final String f12937x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final String f12938y1;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private View closeButton;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ImageView screenshotButton;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ViewGroup screenshotLayout;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ImageView ivScreenShot;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private io.reactivex.disposables.b screenshotDisposable;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean mediaRendered;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private Boolean isCVREnabled;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private boolean hasCameraOffShown;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private long selectedTimeStamp;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private boolean resumeFromLandscape;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CVRStreamComponentView streamView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private CVRTimelineView timeline;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean hasCVRStarted;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private HorizontalDatePicker datePicker;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private TextView dateTextView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private SlidingUpPanelLayout slidingLayout;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private ImageView slideHandler;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private CVREventListComponentView cvrEventView;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Long currentFrameTime;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private View fullScreenButton;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Map<Integer, View> f12941i1 = new LinkedHashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final Handler autoHideTimeLineHandler = new Handler();

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final pf0.f viewModel = kotlin.b.b(new yf0.a<KasaPlaybackViewModel>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final KasaPlaybackViewModel invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return (KasaPlaybackViewModel) new ViewModelProvider(activity).get(KasaPlaybackViewModel.class);
            }
            return null;
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final View.OnClickListener fullScreenOnClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.s0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaPlaybackFragment.Ve(this.f13042a, view);
        }
    };

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener closeButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.t0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaPlaybackFragment.De(this.f13044a, view);
        }
    };

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener screenshotClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.u0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaPlaybackFragment.tg(this.f13095a, view);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaPlaybackFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/KasaPlaybackFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "timeStamp", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/KasaPlaybackFragment;", "a", "KET_RESUME_FROM_LANDSCAPE", "Ljava/lang/String;", "KEY_CVR_SAVED_INSTANCE", "", "MILLS_FIFTEEN_MINUTES", "J", "MILLS_TWELVE_HOURS", "kotlin.jvm.PlatformType", "TAG", "TAG_CAMERA_IS_BUSY", "TAG_DEVICE_IS_OFF", "TAG_DEVICE_IS_OFFLINE", "TAG_TIMEOUT_DIALOG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final KasaPlaybackFragment a(DeviceContext deviceContext, String timeStamp) {
            kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
            KasaPlaybackFragment kasaPlaybackFragment = new KasaPlaybackFragment();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            if (!TextUtils.a(timeStamp)) {
                bundle.putString("EXTRA_KEY_TIME_STAMP", timeStamp);
            }
            kasaPlaybackFragment.setArguments(bundle);
            return kasaPlaybackFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaPlaybackFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12954a;

        static {
            int[] iArr = new int[CameraCVRStatus.values().length];
            try {
                iArr[CameraCVRStatus.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraCVRStatus.OCCUPIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12954a = iArr;
        }
    }

    /* JADX INFO: compiled from: KasaPlaybackFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¨\u0006\f"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/KasaPlaybackFragment$c", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$d;", "Landroid/view/View;", "panel", "", "slideOffset", "Lpf0/j;", "onPanelSlide", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$PanelState;", "previousState", "newState", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SlidingUpPanelLayout.d {
        c() {
        }

        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.d
        public void a(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
            ImageView imageView;
            ImageView imageView2;
            kotlin.jvm.internal.j.h(panel, "panel");
            kotlin.jvm.internal.j.h(previousState, "previousState");
            kotlin.jvm.internal.j.h(newState, "newState");
            if (newState == SlidingUpPanelLayout.PanelState.EXPANDED && (imageView2 = KasaPlaybackFragment.this.slideHandler) != null) {
                imageView2.setImageResource(u7.h.ic_video_summary_date_picker_collapse);
            }
            if (newState == SlidingUpPanelLayout.PanelState.COLLAPSED && (imageView = KasaPlaybackFragment.this.slideHandler) != null) {
                imageView.setImageResource(u7.h.ic_video_summary_date_picker_expand);
            }
            SlidingUpPanelLayout slidingUpPanelLayout = KasaPlaybackFragment.this.slidingLayout;
            if (slidingUpPanelLayout != null) {
                slidingUpPanelLayout.requestLayout();
            }
        }

        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.d
        public void onPanelSlide(View panel, float f11) {
            kotlin.jvm.internal.j.h(panel, "panel");
        }
    }

    static {
        String simpleName = CameraCVRActivity.class.getSimpleName();
        f12936v1 = simpleName;
        f12937x1 = simpleName + "_TAG_DEVICE_IS_OFFLINE";
        f12938y1 = simpleName + "_TAG_DEVICE_IS_OFF";
        M1 = simpleName + "_TIMEOUT_DIALOG";
        V1 = simpleName + "_TAG_CAMERA_IS_BUSY";
        f12933b2 = simpleName + "_KEY_SAVE_INSTANCE_STATE_CVR_STARTED";
        f12934i2 = simpleName + "_KET_RESUME_FROM_LANDSCAPE";
    }

    private final boolean Bf() {
        return getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(KasaPlaybackFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.resumeFromLandscape = true;
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(1);
        }
        KasaPlaybackViewModel kasaPlaybackViewModelFf = this$0.ff();
        if (kasaPlaybackViewModelFf != null) {
            kasaPlaybackViewModelFf.p(false);
        }
    }

    private final void Fe() {
        SlidingUpPanelLayout slidingUpPanelLayout = this.slidingLayout;
        if (slidingUpPanelLayout == null) {
            return;
        }
        slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
    }

    private final boolean Ff(long timestamp) {
        CVRTimelineView cVRTimelineView = this.timeline;
        List<CVREvent> allRecordedEvents = cVRTimelineView != null ? cVRTimelineView.getAllRecordedEvents() : null;
        if (allRecordedEvents == null) {
            return false;
        }
        for (CVREvent cVREvent : allRecordedEvents) {
            if (cVREvent.getStartTime() <= timestamp && cVREvent.getEndTime() >= timestamp) {
                return true;
            }
        }
        return false;
    }

    private final boolean Hg(MediaStreamResponse mediaStreamResponse) {
        return ho.a.f77480a.f(mediaStreamResponse);
    }

    private final boolean If(Date dateOne, Date dateTwo) {
        return DateTime.now().withMillis(dateOne.getTime()).withTimeAtStartOfDay().getMillis() == DateTime.now().withMillis(dateTwo.getTime()).withTimeAtStartOfDay().getMillis();
    }

    private final void Ig() {
        Context context;
        FragmentManager supportFragmentManager;
        FragmentActivity activity = getActivity();
        if ((activity != null ? activity.getSupportFragmentManager() : null) == null) {
            return;
        }
        FragmentActivity activity2 = getActivity();
        Fragment fragmentFindFragmentByTag = (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag(V1);
        if ((fragmentFindFragmentByTag instanceof AlertStyleDialogFragment ? (AlertStyleDialogFragment) fragmentFindFragmentByTag : null) != null || (context = getContext()) == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context, u7.q.AppAlertDialog);
        builder.setPositiveButton(u7.p.common_ok, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.y0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                KasaPlaybackFragment.Jg(dialogInterface, i11);
            }
        });
        String string = getString(u7.p.camera_cvr_is_busy_title);
        kotlin.jvm.internal.j.g(string, "getString(R.string.camera_cvr_is_busy_title)");
        String string2 = getString(u7.p.camera_cvr_is_busy_text);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.camera_cvr_is_busy_text)");
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builder);
        boolean z11 = false;
        if (alertStyleDialogFragmentGd != null) {
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (this.f21519c) {
            if (alertStyleDialogFragmentGd != null && !alertStyleDialogFragmentGd.isVisible()) {
                z11 = true;
            }
            if (!z11 || alertStyleDialogFragmentGd == null) {
                return;
            }
            alertStyleDialogFragmentGd.sd(getActivity(), V1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jg(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    private final void Le() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("EXTRA_KEY_DEVICE_ID") : null;
            if (!android.text.TextUtils.isEmpty(string)) {
                this.deviceContext = t7.a.d(string);
            }
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("EXTRA_KEY_TIME_STAMP") : null;
            if (android.text.TextUtils.isEmpty(string2)) {
                return;
            }
            Long lValueOf = Long.valueOf(string2);
            kotlin.jvm.internal.j.g(lValueOf, "valueOf(timeStamp)");
            this.selectedTimeStamp = lValueOf.longValue();
            Long lValueOf2 = Long.valueOf(string2);
            kotlin.jvm.internal.j.g(lValueOf2, "valueOf(timeStamp)");
            b9(lValueOf2.longValue(), 0L, 0L);
        }
    }

    private final void Lf(Date date) {
        DeviceContext deviceContext;
        CVREventListComponentView cVREventListComponentView = this.cvrEventView;
        Date currentDate = cVREventListComponentView != null ? cVREventListComponentView.getCurrentDate() : null;
        if ((currentDate == null || !If(date, currentDate)) && (deviceContext = this.deviceContext) != null) {
            CVREventListComponentView cVREventListComponentView2 = this.cvrEventView;
            if (cVREventListComponentView2 != null) {
                cVREventListComponentView2.G(deviceContext, date, this.resumeFromLandscape);
            }
            this.resumeFromLandscape = false;
        }
    }

    private final void Lg() {
        FragmentManager supportFragmentManager;
        FragmentActivity activity = getActivity();
        Fragment fragmentFindFragmentByTag = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag(f12938y1);
        if ((fragmentFindFragmentByTag instanceof AlertStyleDialogFragment ? (AlertStyleDialogFragment) fragmentFindFragmentByTag : null) == null) {
            int i11 = u7.p.kc_detail_camera_off;
            Object[] objArr = new Object[1];
            DeviceContext deviceContext = this.deviceContext;
            objArr[0] = deviceContext != null ? deviceContext.getDeviceAlias() : null;
            String string = getString(i11, objArr);
            kotlin.jvm.internal.j.g(string, "getString(com.tplink.hel…viceContext?.deviceAlias)");
            String string2 = getString(u7.p.camera_cvr_power_off_error_msg);
            kotlin.jvm.internal.j.g(string2, "getString(com.tplink.hel…_cvr_power_off_error_msg)");
            AlertDialog.Builder builderUc = AlertStyleDialogFragment.Uc(getContext(), u7.q.AppAlertDialog);
            builderUc.setPositiveButton(u7.p.common_ok, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.w0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    KasaPlaybackFragment.Pg(this.f13101a, dialogInterface, i12);
                }
            });
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderUc);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            this.hasCameraOffShown = true;
            alertStyleDialogFragmentGd.sd(getActivity(), f12938y1);
        }
    }

    private final boolean Pf() {
        return !((jh.a) this.f21517a.h().get(jh.a.class)).c("CONTINUOUS_VIDEO_RECORDING").booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pg(KasaPlaybackFragment this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ag();
    }

    private final void Sf() {
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null) {
            cVRTimelineView.postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.x0
                @Override // java.lang.Runnable
                public final void run() {
                    KasaPlaybackFragment.Vf(this.f13103a);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ve(KasaPlaybackFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(0);
        }
        KasaPlaybackViewModel kasaPlaybackViewModelFf = this$0.ff();
        if (kasaPlaybackViewModelFf != null) {
            kasaPlaybackViewModelFf.p(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vf(KasaPlaybackFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext != null) {
            this$0.ng(deviceContext);
        }
    }

    private final void Wf() {
        ((CircularProgressView) _$_findCachedViewById(u7.i.progress_indicator)).setVisibility(8);
        Ig();
    }

    private final void Xf() {
        eh();
    }

    private final long Ye(CVREvent latestCVREvent) {
        Long l11 = this.currentFrameTime;
        if (l11 != null) {
            long jLongValue = l11.longValue();
            if (jLongValue != -1) {
                return jLongValue;
            }
        }
        return (this.selectedTimeStamp <= latestCVREvent.getStartTime() || this.selectedTimeStamp >= latestCVREvent.getEndTime()) ? latestCVREvent.getEndTime() - PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS > latestCVREvent.getStartTime() ? latestCVREvent.getEndTime() - PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS : latestCVREvent.getStartTime() : this.selectedTimeStamp;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void Ze(android.os.Bundle r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Ld
            java.lang.String r1 = com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment.f12933b2
            boolean r1 = r7.containsKey(r1)
            r2 = 1
            if (r1 != r2) goto Ld
            goto Le
        Ld:
            r2 = r0
        Le:
            if (r2 == 0) goto L3a
            java.lang.String r1 = com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment.f12933b2
            java.lang.String r1 = r7.getString(r1)
            java.lang.Class<com.tplink.hellotp.features.device.detail.camera.cvr.g0> r2 = com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivityState.class
            java.lang.Object r1 = com.tplinkra.common.utils.Utils.C(r1, r2)
            com.tplink.hellotp.features.device.detail.camera.cvr.g0 r1 = (com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivityState) r1
            if (r1 == 0) goto L3a
            long r2 = r1.getCurrentTime()
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L34
            long r2 = r1.getCurrentTime()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r6.currentFrameTime = r2
        L34:
            boolean r1 = r1.getHasCVRStarted()
            r6.hasCVRStarted = r1
        L3a:
            if (r7 == 0) goto L42
            java.lang.String r1 = com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment.f12934i2
            boolean r0 = r7.getBoolean(r1, r0)
        L42:
            r6.resumeFromLandscape = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment.Ze(android.os.Bundle):void");
    }

    private final void ag() {
        CVRStreamComponentView cVRStreamComponentView = this.streamView;
        if (cVRStreamComponentView != null) {
            cVRStreamComponentView.E();
        }
        ((CircularProgressView) _$_findCachedViewById(u7.i.progress_indicator)).setVisibility(8);
    }

    private final void ah() {
        String string = getString(u7.p.unable_to_connect_to_server_title);
        kotlin.jvm.internal.j.g(string, "getString(com.tplink.hel…_connect_to_server_title)");
        String string2 = getString(u7.p.error_server_connection_failed);
        kotlin.jvm.internal.j.g(string2, "getString(com.tplink.hel…server_connection_failed)");
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
        builderTc.setPositiveButton(u7.p.common_ok, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.o0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                KasaPlaybackFragment.ch(this.f13033a, dialogInterface, i11);
            }
        });
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
        alertStyleDialogFragmentGd.setCancelable(false);
        alertStyleDialogFragmentGd.sd(getActivity(), f12937x1);
    }

    private final void bg(MediaData mediaData) {
        Long currentFrameTimeMs;
        CVRStreamComponentView cVRStreamComponentView;
        if (mediaData == null || (currentFrameTimeMs = mediaData.getCurrentFrameTimeMs()) == null) {
            return;
        }
        long jLongValue = currentFrameTimeMs.longValue();
        this.currentFrameTime = Long.valueOf(jLongValue);
        CVRStreamComponentView cVRStreamComponentView2 = this.streamView;
        Boolean boolValueOf = cVRStreamComponentView2 != null ? Boolean.valueOf(cVRStreamComponentView2.a0()) : null;
        if (boolValueOf == null || !boolValueOf.booleanValue()) {
            CVRTimelineView cVRTimelineView = this.timeline;
            if (cVRTimelineView != null) {
                cVRTimelineView.setCurrentTime(jLongValue);
            }
            if ((kotlin.text.t.r("release", "debug", true) || kotlin.text.t.r("release", "dev", true)) && mediaData.getStreamType() == StreamType.VIDEO && (cVRStreamComponentView = this.streamView) != null) {
                cVRStreamComponentView.n0(mediaData);
            }
            CVREventListComponentView cVREventListComponentView = this.cvrEventView;
            if (cVREventListComponentView != null) {
                cVREventListComponentView.setCurrentPlayTime(jLongValue);
            }
        }
    }

    private final void cg() {
        Window window;
        FragmentActivity activity = getActivity();
        com.tplink.hellotp.util.a0.j((activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView());
        KasaPlaybackViewModel kasaPlaybackViewModelFf = ff();
        if (kasaPlaybackViewModelFf != null) {
            kasaPlaybackViewModelFf.p(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ch(KasaPlaybackFragment this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ag();
    }

    private final void dg() {
        if (Bf()) {
            this.autoHideTimeLineHandler.removeCallbacksAndMessages(null);
            this.autoHideTimeLineHandler.postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.v0
                @Override // java.lang.Runnable
                public final void run() {
                    KasaPlaybackFragment.lg(this.f13098a);
                }
            }, 1500L);
        }
    }

    private final void dh() {
    }

    private final void eh() {
        Context context;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        FragmentActivity activity = getActivity();
        if ((activity != null ? activity.getSupportFragmentManager() : null) == null) {
            return;
        }
        FragmentActivity activity2 = getActivity();
        Fragment fragmentFindFragmentByTag = (activity2 == null || (supportFragmentManager2 = activity2.getSupportFragmentManager()) == null) ? null : supportFragmentManager2.findFragmentByTag(M1);
        if ((fragmentFindFragmentByTag instanceof AlertStyleDialogFragment ? (AlertStyleDialogFragment) fragmentFindFragmentByTag : null) != null || (context = getContext()) == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context, u7.q.AppAlertDialog);
        builder.setPositiveButton(u7.p.button_continue_uppercase, new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.z0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                KasaPlaybackFragment.fh(this.f13106a, dialogInterface, i11);
            }
        });
        String string = getString(u7.p.kc_detail_timeout_msg);
        kotlin.jvm.internal.j.g(string, "getString(com.tplink.hel…ng.kc_detail_timeout_msg)");
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", string, builder);
        boolean z11 = false;
        if (alertStyleDialogFragmentGd != null) {
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (alertStyleDialogFragmentGd != null && !alertStyleDialogFragmentGd.isVisible()) {
            z11 = true;
        }
        if (z11) {
            if (alertStyleDialogFragmentGd != null) {
                alertStyleDialogFragmentGd.sd(getActivity(), M1);
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 == null || (supportFragmentManager = activity3.getSupportFragmentManager()) == null) {
                return;
            }
            supportFragmentManager.executePendingTransactions();
        }
    }

    private final KasaPlaybackViewModel ff() {
        return (KasaPlaybackViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fh(KasaPlaybackFragment this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Long l11 = this$0.currentFrameTime;
        if (l11 != null) {
            this$0.jh(l11.longValue());
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gh(boolean z11) {
        if (!z11) {
            ViewGroup viewGroup = this.screenshotLayout;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.screenshotLayout;
            if (viewGroup2 != null) {
                viewGroup2.clearAnimation();
                return;
            }
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.3f, 1.0f, 0.3f, 2, 0.0f, 2, 1.0f);
        scaleAnimation.setDuration(1000L);
        scaleAnimation.setFillAfter(true);
        ViewGroup viewGroup3 = this.screenshotLayout;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        ViewGroup viewGroup4 = this.screenshotLayout;
        if (viewGroup4 != null) {
            viewGroup4.startAnimation(scaleAnimation);
        }
    }

    private final void jf() {
        TextViewPlus textViewPlus;
        CVREventListComponentView cVREventListComponentView;
        CVRStreamComponentView cVRStreamComponentView;
        CVRTimelineView cVRTimelineView = (CVRTimelineView) _$_findCachedViewById(u7.i.cvr_timeline);
        this.timeline = cVRTimelineView;
        if (cVRTimelineView != null) {
            cVRTimelineView.setTimeSelectionListener(this);
        }
        CVRStreamComponentView cVRStreamComponentView2 = (CVRStreamComponentView) _$_findCachedViewById(u7.i.live_stream_component_view);
        this.streamView = cVRStreamComponentView2;
        if (cVRStreamComponentView2 != null) {
            cVRStreamComponentView2.setMediaRendererListener(this);
            cVRStreamComponentView2.setCvrStreamComponentViewListener(this);
        }
        if (this.hasCVRStarted && Bf() && (cVRStreamComponentView = this.streamView) != null) {
            cVRStreamComponentView.setBackgroundResource(u7.f.black);
        }
        CVREventListComponentView cVREventListComponentView2 = (CVREventListComponentView) _$_findCachedViewById(u7.i.cvr_clip_list);
        this.cvrEventView = cVREventListComponentView2;
        if (cVREventListComponentView2 != null) {
            cVREventListComponentView2.setEventCVREventListViewListener(this);
        }
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null && (cVREventListComponentView = this.cvrEventView) != null) {
            Lifecycle lifecycle = getLifecycle();
            kotlin.jvm.internal.j.g(lifecycle, "lifecycle");
            zd0.a aVarR = zd0.a.r();
            kotlin.jvm.internal.j.g(aVarR, "getAppConfig()");
            cVREventListComponentView.E(deviceContext, lifecycle, aVarR);
        }
        DeviceContext deviceContext2 = this.deviceContext;
        if (deviceContext2 != null && (textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.device_alias_view)) != null) {
            textViewPlus.setText(deviceContext2.getDeviceAlias());
        }
        nf();
        ImageView imageView = (ImageView) _$_findCachedViewById(u7.i.change_orientation_button);
        this.fullScreenButton = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this.fullScreenOnClickListener);
        }
        if (Bf()) {
            cg();
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(u7.i.close_button);
        this.closeButton = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.closeButtonClickListener);
        }
        DeviceContext deviceContext3 = this.deviceContext;
        if (deviceContext3 != null) {
            getPresenter().z3(deviceContext3);
        }
    }

    private final void jh(long j11) {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            CVRStreamComponentView cVRStreamComponentView = this.streamView;
            if (cVRStreamComponentView != null) {
                cVRStreamComponentView.e0(deviceContext, j11);
            }
            this.hasCVRStarted = true;
        }
    }

    private final void kh() {
        this.autoHideTimeLineHandler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lg(KasaPlaybackFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CVRTimelineView cVRTimelineView = this$0.timeline;
        boolean z11 = false;
        if (cVRTimelineView != null && cVRTimelineView.e()) {
            z11 = true;
        }
        if (!z11) {
            this$0.dg();
            return;
        }
        CVRTimelineView cVRTimelineView2 = this$0.timeline;
        if (cVRTimelineView2 == null) {
            return;
        }
        cVRTimelineView2.setVisibility(8);
    }

    private final void lh(long j11) {
        Date date = new Date(j11);
        TextView textView = this.dateTextView;
        if (textView != null) {
            textView.setText(jn.b.b(getResources(), date));
        }
        HorizontalDatePicker horizontalDatePicker = this.datePicker;
        if (horizontalDatePicker == null) {
            return;
        }
        horizontalDatePicker.setCurrentSelectDate(date);
    }

    private final void nf() {
        this.dateTextView = (TextViewPlus) _$_findCachedViewById(u7.i.date_picker_title_view);
        this.slidingLayout = (SlidingUpPanelLayout) _$_findCachedViewById(u7.i.sliding_layout);
        this.slideHandler = (ImageView) _$_findCachedViewById(u7.i.control_handle);
        HorizontalDatePicker horizontalDatePicker = (HorizontalDatePicker) _$_findCachedViewById(u7.i.view_date_picker);
        if (!(horizontalDatePicker instanceof HorizontalDatePicker)) {
            horizontalDatePicker = null;
        }
        this.datePicker = horizontalDatePicker;
        if (horizontalDatePicker != null) {
            horizontalDatePicker.setDatePickerSelectListener(this);
        }
        TextView textView = this.dateTextView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.a1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaPlaybackFragment.qf(this.f12961a, view);
                }
            });
        }
        SlidingUpPanelLayout slidingUpPanelLayout = this.slidingLayout;
        if (slidingUpPanelLayout != null) {
            slidingUpPanelLayout.o(new c());
        }
    }

    private final void ng(DeviceContext deviceContext) {
        pf0.j jVar;
        CVRTimelineView cVRTimelineView;
        Long l11 = this.currentFrameTime;
        if (l11 != null) {
            long jLongValue = l11.longValue();
            getPresenter().m0(deviceContext, jLongValue - 43200000, jLongValue + 43200000);
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            getPresenter().m0(deviceContext, jCurrentTimeMillis - ((long) 86400000), jCurrentTimeMillis);
        }
        CVRTimelineView cVRTimelineView2 = this.timeline;
        boolean z11 = false;
        if (cVRTimelineView2 != null && !cVRTimelineView2.x()) {
            z11 = true;
        }
        if (!z11 || (cVRTimelineView = this.timeline) == null) {
            return;
        }
        cVRTimelineView.setLoading(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qf(KasaPlaybackFragment this$0, View view) {
        SlidingUpPanelLayout slidingUpPanelLayout;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SlidingUpPanelLayout slidingUpPanelLayout2 = this$0.slidingLayout;
        SlidingUpPanelLayout.PanelState panelState = slidingUpPanelLayout2 != null ? slidingUpPanelLayout2.getPanelState() : null;
        if (panelState != null) {
            SlidingUpPanelLayout.PanelState panelState2 = SlidingUpPanelLayout.PanelState.EXPANDED;
            if (panelState == panelState2) {
                SlidingUpPanelLayout slidingUpPanelLayout3 = this$0.slidingLayout;
                if (slidingUpPanelLayout3 == null) {
                    return;
                }
                slidingUpPanelLayout3.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                return;
            }
            if (panelState != SlidingUpPanelLayout.PanelState.COLLAPSED || (slidingUpPanelLayout = this$0.slidingLayout) == null) {
                return;
            }
            slidingUpPanelLayout.setPanelState(panelState2);
        }
    }

    private final void sg() {
        DeviceContext deviceContext;
        if (!this.hasCVRStarted || (deviceContext = this.deviceContext) == null) {
            return;
        }
        CVRStreamComponentView cVRStreamComponentView = this.streamView;
        if (cVRStreamComponentView != null) {
            cVRStreamComponentView.x(deviceContext);
        }
        Long l11 = this.currentFrameTime;
        if (l11 != null) {
            long jLongValue = l11.longValue();
            CVRTimelineView cVRTimelineView = this.timeline;
            if (cVRTimelineView != null) {
                cVRTimelineView.setCurrentTime(jLongValue);
            }
            lh(jLongValue);
            getPresenter().W7(deviceContext);
            Lf(new Date(jLongValue));
        }
    }

    private final boolean tf(MediaStreamResponse response) {
        return ho.a.f77480a.d(response);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tg(final KasaPlaybackFragment this$0, View view) {
        io.reactivex.disposables.b bVar;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.mediaRendered && this$0.streamView != null) {
            io.reactivex.disposables.b bVar2 = this$0.screenshotDisposable;
            if (bVar2 != null) {
                boolean z11 = false;
                if (bVar2 != null && !bVar2.isDisposed()) {
                    z11 = true;
                }
                if (z11 && (bVar = this$0.screenshotDisposable) != null) {
                    bVar.dispose();
                }
            }
            final String str = a80.d.k() + File.separator + System.currentTimeMillis() + ".jpg";
            ze0.q qVarR0 = ze0.q.h0(1).R0(jf0.a.c());
            final yf0.l<Integer, ze0.t<? extends Bitmap>> lVar = new yf0.l<Integer, ze0.t<? extends Bitmap>>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment$screenshotClickListener$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.t<? extends Bitmap> invoke(Integer num) throws IOException {
                    kotlin.jvm.internal.j.h(num, "<anonymous parameter 0>");
                    CVRStreamComponentView cVRStreamComponentView = this.this$0.streamView;
                    Bitmap currentBitmap = cVRStreamComponentView != null ? cVRStreamComponentView.getCurrentBitmap() : null;
                    if (currentBitmap != null) {
                        String str2 = str;
                        if (!android.text.TextUtils.isEmpty(str2)) {
                            File file = new File(str2);
                            if (file.exists()) {
                                file.delete();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            currentBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        }
                    }
                    return ze0.q.h0(currentBitmap);
                }
            };
            ze0.q qVarO0 = qVarR0.P(new df0.l() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.p0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return KasaPlaybackFragment.zg(lVar, obj);
                }
            }).o0(bf0.a.a());
            final yf0.l<Bitmap, ze0.t<? extends Long>> lVar2 = new yf0.l<Bitmap, ze0.t<? extends Long>>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment$screenshotClickListener$1$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.t<? extends Long> invoke(Bitmap bitmap) {
                    kotlin.jvm.internal.j.h(bitmap, "bitmap");
                    KasaPlaybackFragment kasaPlaybackFragment = this.this$0;
                    String str2 = str;
                    DeviceContext deviceContext = kasaPlaybackFragment.deviceContext;
                    if (deviceContext != null) {
                        a80.d.H(ac0.a.h(deviceContext.getDeviceId()), deviceContext.getDeviceName(), deviceContext.getModel(), String.valueOf(System.currentTimeMillis()), str2, -1);
                        TSnackbar.C(kasaPlaybackFragment, kasaPlaybackFragment.getString(u7.p.video_capture_saved), -1).O();
                        ImageView imageView = kasaPlaybackFragment.ivScreenShot;
                        if (imageView != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                        kasaPlaybackFragment.gh(true);
                    }
                    return ze0.q.f1(3L, TimeUnit.SECONDS).o0(jf0.a.c());
                }
            };
            ze0.q qVarO02 = qVarO0.P(new df0.l() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.q0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return KasaPlaybackFragment.vg(lVar2, obj);
                }
            }).o0(bf0.a.a());
            final yf0.l<Long, pf0.j> lVar3 = new yf0.l<Long, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment$screenshotClickListener$1$1$3
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                    invoke2(l11);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Long l11) {
                    this.this$0.gh(false);
                }
            };
            this$0.screenshotDisposable = qVarO02.M0(new df0.g() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.r0
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaPlaybackFragment.yg(lVar3, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t vg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final boolean wf(MediaStreamResponse mediaStreamResponse) {
        return ho.a.f77480a.e(mediaStreamResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t zg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    @Override // ji.q
    public void B1(MediaStreamResponse mediaStreamResponse) {
        if (mediaStreamResponse != null) {
            Tg();
            ((CircularProgressView) _$_findCachedViewById(u7.i.progress_indicator)).setVisibility(8);
            if (wf(mediaStreamResponse)) {
                ah();
            } else if (tf(mediaStreamResponse)) {
                Lg();
            }
            if (Hg(mediaStreamResponse)) {
                Xf();
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ke, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public h0 td() {
        s8.a interactor = (s8.a) this.f21517a.h().get(s8.a.class);
        com.tplink.hellotp.data.cvr.cvrstatus.a repository = (com.tplink.hellotp.data.cvr.cvrstatus.a) this.f21517a.h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class);
        zd0.a aVarR = zd0.a.r();
        kotlin.jvm.internal.j.g(aVarR, "getAppConfig()");
        kotlin.jvm.internal.j.g(interactor, "interactor");
        kotlin.jvm.internal.j.g(repository, "repository");
        return new CameraCVRPresenter(aVarR, interactor, repository);
    }

    @Override // com.tplink.hellotp.ui.datepicker.HorizontalDatePicker.c
    public void S1(Date date) {
        if (date != null) {
            Lf(date);
            TextView textView = this.dateTextView;
            if (textView == null) {
                return;
            }
            textView.setText(jn.b.b(getResources(), date));
        }
    }

    public final void Tg() {
        ImageView imageView = this.screenshotButton;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        CVRStreamComponentView cVRStreamComponentView = this.streamView;
        if (cVRStreamComponentView != null) {
            cVRStreamComponentView.E();
        }
        this.hasCVRStarted = false;
    }

    @Override // com.tplink.hellotp.ui.datepicker.HorizontalDatePicker.c
    public void W1(Date date) {
        String string = getString(u7.p.camera_cvr_no_events_on_this_day_text);
        kotlin.jvm.internal.j.g(string, "getString(com.tplink.hel…_events_on_this_day_text)");
        a(string);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.c
    public void Y7(MotionEvent motionEvent) {
        Fe();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    @Override // ji.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Yb(com.tplinkra.iot.devices.camera.impl.MediaData r3, boolean r4) {
        /*
            r2 = this;
            if (r3 == 0) goto L7
            com.tplinkra.iot.devices.camera.impl.StreamType r4 = r3.getStreamType()
            goto L8
        L7:
            r4 = 0
        L8:
            com.tplinkra.iot.devices.camera.impl.StreamType r0 = com.tplinkra.iot.devices.camera.impl.StreamType.VIDEO
            if (r4 == r0) goto Ld
            return
        Ld:
            r4 = 1
            r2.mediaRendered = r4
            android.widget.ImageView r0 = r2.screenshotButton
            r1 = 0
            if (r0 == 0) goto L21
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L1d
            r0 = r4
            goto L1e
        L1d:
            r0 = r1
        L1e:
            if (r0 != 0) goto L21
            goto L22
        L21:
            r4 = r1
        L22:
            if (r4 == 0) goto L2c
            android.widget.ImageView r4 = r2.screenshotButton
            if (r4 != 0) goto L29
            goto L2c
        L29:
            r4.setVisibility(r1)
        L2c:
            r2.bg(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.camera.cvr.KasaPlaybackFragment.Yb(com.tplinkra.iot.devices.camera.impl.MediaData, boolean):void");
    }

    public void _$_clearFindViewByIdCache() {
        this.f12941i1.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f12941i1;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public void a(String msg) {
        kotlin.jvm.internal.j.h(msg, "msg");
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null) {
            Snackbar.make(cVRTimelineView, msg, 0).show();
            cVRTimelineView.setLoading(false);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void b6(boolean z11) {
        this.isCVREnabled = Boolean.valueOf(z11);
        if (z11) {
            Tg();
            return;
        }
        String string = getString(u7.p.camera_cvr_is_not_enabled_msg);
        kotlin.jvm.internal.j.g(string, "getString(com.tplink.hel…a_cvr_is_not_enabled_msg)");
        a(string);
        ((CircularProgressView) _$_findCachedViewById(u7.i.progress_indicator)).setVisibility(8);
    }

    @Override // xb.b
    public void b9(long j11, long j12, long j13) {
        CVRTimelineView cVRTimelineView;
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            CVRTimelineView cVRTimelineView2 = this.timeline;
            if (cVRTimelineView2 != null) {
                cVRTimelineView2.setCurrentTime(j11);
            }
            CVRStreamComponentView cVRStreamComponentView = this.streamView;
            if (cVRStreamComponentView != null) {
                cVRStreamComponentView.e0(deviceContext, j11);
            }
            ((h0) this.f22611g).m0(deviceContext, j11 - 43200000, j11 + 43200000);
            if (!Ff(j11) && (cVRTimelineView = this.timeline) != null) {
                cVRTimelineView.setLoading(true);
            }
            Lf(new Date(j11));
            lh(j11);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.g
    public void c3(long j11) {
        CVRTimelineView cVRTimelineView;
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            CVRStreamComponentView cVRStreamComponentView = this.streamView;
            if (cVRStreamComponentView != null) {
                cVRStreamComponentView.e0(deviceContext, j11);
            }
            ((h0) this.f22611g).m0(deviceContext, j11 - 43200000, j11 + 43200000);
            if (Ff(j11) || (cVRTimelineView = this.timeline) == null) {
                return;
            }
            cVRTimelineView.setLoading(true);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void ig(CameraCVRStatus cvrStatus) {
        kotlin.jvm.internal.j.h(cvrStatus, "cvrStatus");
        Boolean bool = this.isCVREnabled;
        if (bool != null && kotlin.jvm.internal.j.c(bool, Boolean.FALSE)) {
            ((CircularProgressView) _$_findCachedViewById(u7.i.progress_indicator)).setVisibility(8);
            return;
        }
        int i11 = b.f12954a[cvrStatus.ordinal()];
        if (i11 == 1) {
            Sf();
        } else {
            if (i11 != 2) {
                return;
            }
            Wf();
        }
    }

    public final void ih() {
        sg();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            getPresenter().c8(deviceContext);
            if (this.hasCVRStarted) {
                return;
            }
            ((CircularProgressView) _$_findCachedViewById(u7.i.progress_indicator)).setVisibility(0);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void k9(j0 recordInformation, Date date) {
        kotlin.jvm.internal.j.h(recordInformation, "recordInformation");
        kotlin.jvm.internal.j.h(date, "date");
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void mf(List<? extends com.tplink.hellotp.ui.datepicker.b> viewModels) {
        kotlin.jvm.internal.j.h(viewModels, "viewModels");
        HorizontalDatePicker horizontalDatePicker = this.datePicker;
        if (horizontalDatePicker != null) {
            horizontalDatePicker.setViewModes(viewModels);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_account_management, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        io.reactivex.disposables.b bVar = this.screenshotDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        kh();
        FragmentActivity activity = getActivity();
        boolean z11 = false;
        if (activity != null && !activity.isChangingConfigurations()) {
            z11 = true;
        }
        if (z11) {
            Tg();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        dg();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.j.h(outState, "outState");
        boolean z11 = this.hasCVRStarted;
        Long l11 = this.currentFrameTime;
        outState.putString(f12933b2, Utils.A0(new CameraCVRActivityState(z11, l11 != null ? l11.longValue() : -1L)));
        outState.putBoolean(f12934i2, this.resumeFromLandscape);
        super.onSaveInstanceState(outState);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Pf()) {
            dh();
        } else {
            ih();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Le();
        Ze(bundle);
        jf();
    }

    @Override // ji.q
    public void r1(MediaStreamResponse mediaStreamResponse) {
        TextViewPlus textViewPlus;
        CVRStreamComponentView cVRStreamComponentView;
        if (Bf() && (cVRStreamComponentView = this.streamView) != null) {
            cVRStreamComponentView.setBackgroundResource(u7.f.black);
        }
        if (com.tplink.libbaseui.base.core.m.l()) {
            if ((mediaStreamResponse != null ? mediaStreamResponse.getStreamNatType() : null) != null) {
                String str = mediaStreamResponse.getStreamNatType() == StreamNetworkType.P2P ? "P2P" : mediaStreamResponse.getStreamNatType() == StreamNetworkType.LOCAL ? "Local" : mediaStreamResponse.getStreamNatType() == StreamNetworkType.UPNP ? "UPNP" : mediaStreamResponse.getStreamNatType() == StreamNetworkType.RELAY ? "Relay" : mediaStreamResponse.getStreamNatType() == StreamNetworkType.PROXY_LOCAL ? "Proxy" : "";
                DeviceContext deviceContext = this.deviceContext;
                if (deviceContext == null || (textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.device_alias_view)) == null) {
                    return;
                }
                textViewPlus.setText(deviceContext.getDeviceAlias() + '(' + str + ')');
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.g
    public void s8(MotionEvent e11) {
        kotlin.jvm.internal.j.h(e11, "e");
        Fe();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.i0
    public void wg(j0 recordInformation) {
        kotlin.jvm.internal.j.h(recordInformation, "recordInformation");
        CVRTimelineView cVRTimelineView = this.timeline;
        if (cVRTimelineView != null) {
            cVRTimelineView.setLoading(false);
        }
        List<CVREvent> listA = recordInformation.a();
        if (listA.isEmpty()) {
            return;
        }
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null && !this.hasCVRStarted && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            long jYe = Ye(listA.get(0));
            jh(jYe);
            CVRTimelineView cVRTimelineView2 = this.timeline;
            if (cVRTimelineView2 != null) {
                cVRTimelineView2.setCurrentTime(jYe);
            }
            lh(jYe);
            getPresenter().W7(deviceContext);
            Lf(new Date(jYe));
            hh(jYe);
        }
        CVRTimelineView cVRTimelineView3 = this.timeline;
        if (cVRTimelineView3 != null) {
            cVRTimelineView3.T(recordInformation);
        }
    }

    private final void hh(long j11) {
    }

    @Override // ji.q
    public void f9(boolean z11) {
    }
}
