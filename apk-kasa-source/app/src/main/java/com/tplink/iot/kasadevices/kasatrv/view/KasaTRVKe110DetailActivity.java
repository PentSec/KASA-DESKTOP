package com.tplink.iot.kasadevices.kasatrv.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AlignmentSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.WorkRequest;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.TPMaterialDialog;
import com.tplink.iot.databinding.ActivityKasaKe110DetailBinding;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.devices.sensor.view.TempHmdtReplaceBatteryFragment;
import com.tplink.iot.devices.trv.view.TRVSetChildProtectionActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.view.bind.KasaKE110BindTRVBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityLineChartView;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.BindTRVDevicesDialogFragment;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.BoostDurationDialogFragment;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.BoostHeatingGuideDialogFragment;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.HoldOnDurationDialogFragment;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel;
import com.tplink.iot.kasadevices.kasatrv.widget.CountDownProgressBar;
import com.tplink.iot.kasadevices.onboarding.subg.view.KasaSubGOnBoardingActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.iot.widget.trv.TempCircleSlidePicker;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoostBeanKt;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoostGetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoundTRVInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.HoldOnGetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.LocalPast24hTempAndHumidityData;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TRVCacheTemp;
import com.tplinkra.iot.devices.DeviceRegistry;
import es.ScheduleRule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 \u0086\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u0087\u0002B\t¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0014J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0014J\b\u0010\u000f\u001a\u00020\tH\u0014J\b\u0010\u0010\u001a\u00020\tH\u0016J\u0012\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\u0018\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0016J\b\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\b\u0010\u001f\u001a\u00020\tH\u0016J$\u0010$\u001a\u00020\t2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0002J\b\u0010%\u001a\u00020\tH\u0002J\b\u0010&\u001a\u00020\tH\u0002J\u0010\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020!H\u0002J\b\u0010+\u001a\u00020!H\u0002J\u0010\u0010-\u001a\u00020!2\u0006\u0010,\u001a\u00020!H\u0002J\b\u0010.\u001a\u00020\tH\u0002J.\u00103\u001a\u0002022\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010/\u001a\u00020\u00172\b\b\u0002\u00100\u001a\u00020\u00172\b\b\u0002\u00101\u001a\u00020\u0017H\u0002J\u0010\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0007H\u0002J\u0010\u00107\u001a\u00020\t2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0010\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\u0017H\u0002J\u0010\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020:H\u0002J\u0016\u0010@\u001a\u00020\t2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=H\u0002J\u0010\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020AH\u0002J\u0017\u0010F\u001a\u00020\u0017*\u0004\u0018\u00010'2\u0006\u0010E\u001a\u00020DH\u0082\u0004J\u0010\u0010G\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010H\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010I\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010J\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010K\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010L\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u001e\u0010O\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0=H\u0002J\u0018\u0010Q\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\u0006\u0010P\u001a\u00020\u0017H\u0002J\u0010\u0010R\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u0017H\u0002J\u0010\u0010S\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010T\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010U\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\b\u0010V\u001a\u00020\tH\u0002J\u0010\u0010X\u001a\u00020W2\u0006\u0010(\u001a\u00020'H\u0002J9\u0010Y\u001a\b\u0012\u0004\u0012\u00020M0=2\u0006\u0010(\u001a\u00020'2\u0006\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ,\u0010]\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00070[2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0=H\u0002J/\u0010^\u001a\u00020\t2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00070[2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0=H\u0082@ø\u0001\u0000¢\u0006\u0004\b^\u0010_J1\u0010b\u001a\u0004\u0018\u00010\t2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00070`2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0=H\u0082@ø\u0001\u0000¢\u0006\u0004\bb\u0010cJ)\u0010f\u001a\u00020\t2\u0006\u0010d\u001a\u00020\u00072\f\u0010e\u001a\b\u0012\u0004\u0012\u00020M0=H\u0082@ø\u0001\u0000¢\u0006\u0004\bf\u0010gJ1\u0010j\u001a\u00020\t2\u0006\u0010h\u001a\u00020\u00072\f\u0010i\u001a\b\u0012\u0004\u0012\u00020M0=2\u0006\u0010d\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\bj\u0010kJ?\u0010m\u001a\u00020\t2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00070[2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0=2\u000e\b\u0002\u0010l\u001a\b\u0012\u0004\u0012\u00020M0=H\u0082@ø\u0001\u0000¢\u0006\u0004\bm\u0010nJ\b\u0010o\u001a\u00020\tH\u0002J\b\u0010p\u001a\u00020\tH\u0002J\u0010\u0010r\u001a\u00020\t2\u0006\u0010q\u001a\u00020\u0017H\u0002J\u0010\u0010t\u001a\u00020\t2\u0006\u0010s\u001a\u00020\u0011H\u0002J%\u0010w\u001a\u00020\t2\b\u0010u\u001a\u0004\u0018\u00010M2\u0006\u0010v\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\bw\u0010xJ\b\u0010y\u001a\u00020\tH\u0002J\b\u0010z\u001a\u00020\tH\u0002J7\u0010\u0080\u0001\u001a\u00020\t2\u0006\u0010{\u001a\u00020\u00072\u0006\u0010|\u001a\u00020\u00072\u0006\u0010}\u001a\u00020\u00072\u0006\u0010~\u001a\u00020\u00072\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0002JJ\u0010\u0086\u0001\u001a\u00020\t2\u0007\u0010\u0081\u0001\u001a\u00020\u00072\u0006\u0010|\u001a\u00020\u00072\u0007\u0010\u0082\u0001\u001a\u00020W2\u0007\u0010\u0083\u0001\u001a\u00020\u00072\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\t0 2\r\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0002J\u001b\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0081\u0001\u001a\u00020\u00072\u0007\u0010\u0087\u0001\u001a\u00020\u0007H\u0002J\u0018\u0010\u008a\u0001\u001a\u00020\t2\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0002J$\u0010\u008b\u0001\u001a\u00020\t2\u0007\u0010\u0082\u0001\u001a\u00020W2\u0010\b\u0002\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010 H\u0002J:\u0010\u008c\u0001\u001a\u00020\t2\u0006\u0010}\u001a\u00020W2\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00072\u0011\b\u0002\u0010\u0085\u0001\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010 H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\t2\u0006\u0010u\u001a\u00020MH\u0002J\u0012\u0010\u0090\u0001\u001a\u00020\t2\u0007\u0010\u008f\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u0091\u0001\u001a\u00020\tH\u0002J\u0011\u0010\u0092\u0001\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0019\u0010\u0093\u0001\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\u0006\u0010P\u001a\u00020\u0017H\u0002J\u0011\u0010\u0094\u0001\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002J\u0012\u0010\u0096\u0001\u001a\u00020\u00072\u0007\u0010\u0095\u0001\u001a\u00020\u0015H\u0002J#\u0010\u0099\u0001\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\u0007\u0010\u0097\u0001\u001a\u00020\u00072\u0007\u0010\u0098\u0001\u001a\u00020\u0007H\u0002J#\u0010\u009a\u0001\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\u0007\u0010\u0097\u0001\u001a\u00020\u00072\u0007\u0010\u0098\u0001\u001a\u00020\u0007H\u0002J%\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u009b\u0001\u001a\u00020W2\u0007\u0010\u009c\u0001\u001a\u00020W2\u0007\u0010\u009d\u0001\u001a\u00020\u0007H\u0002J\u0013\u0010 \u0001\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002J\t\u0010¡\u0001\u001a\u00020\tH\u0002J\t\u0010¢\u0001\u001a\u00020\tH\u0002J\t\u0010£\u0001\u001a\u00020\tH\u0002J\u001e\u0010§\u0001\u001a\u00020\t2\u0013\u0010¦\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010¥\u0001\u0018\u00010¤\u0001H\u0002J\u0012\u0010©\u0001\u001a\u00020\t2\u0007\u0010¨\u0001\u001a\u00020\u0017H\u0002J\u001b\u0010¬\u0001\u001a\u00020\t2\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010ª\u0001H\u0002J\t\u0010\u00ad\u0001\u001a\u00020\tH\u0002J\t\u0010®\u0001\u001a\u00020\tH\u0002J\u0012\u0010°\u0001\u001a\u00020\t2\u0007\u0010¯\u0001\u001a\u00020\u0007H\u0002J\t\u0010±\u0001\u001a\u00020\tH\u0002J\t\u0010²\u0001\u001a\u00020\tH\u0002J\t\u0010³\u0001\u001a\u00020\tH\u0002J\t\u0010´\u0001\u001a\u00020\tH\u0002J\t\u0010µ\u0001\u001a\u00020\tH\u0002J\u0011\u0010¶\u0001\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0011\u0010·\u0001\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\n\u0010¹\u0001\u001a\u00030¸\u0001H\u0002J\u0014\u0010½\u0001\u001a\u00030¼\u00012\b\u0010»\u0001\u001a\u00030º\u0001H\u0002J\t\u0010¾\u0001\u001a\u00020\tH\u0002J\t\u0010¿\u0001\u001a\u00020\tH\u0002J\t\u0010À\u0001\u001a\u00020\tH\u0002J\u0012\u0010Â\u0001\u001a\u00020\t2\u0007\u0010Á\u0001\u001a\u00020\u0017H\u0002J\u0013\u0010Å\u0001\u001a\u00020\t2\b\u0010Ä\u0001\u001a\u00030Ã\u0001H\u0002R!\u0010Ë\u0001\u001a\u00030Æ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u001b\u0010Î\u0001\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001a\u0010Ò\u0001\u001a\u00030Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001c\u0010Ü\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ù\u0001R \u0010à\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070Ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R'\u0010å\u0001\u001a\t\u0012\u0005\u0012\u00030á\u00010=8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bâ\u0001\u0010È\u0001\u001a\u0006\bã\u0001\u0010ä\u0001R\u001c\u0010l\u001a\b\u0012\u0004\u0012\u00020W0[8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0019\u0010ê\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u0019\u0010ì\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010é\u0001R\u0019\u0010î\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010é\u0001R\u0019\u0010ð\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010é\u0001R\u0018\u0010ò\u0001\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0012\u0010ñ\u0001R\u0018\u0010ö\u0001\u001a\u00030ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001b\u0010ù\u0001\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001b\u0010ü\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0019\u0010þ\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010é\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010é\u0001R\u0018\u0010\u0081\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010é\u0001R\u0019\u0010\u0083\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010é\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0088\u0002"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110DetailActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaKe110DetailBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/widget/trv/TempCircleSlidePicker$a;", "Lcom/tplink/iot/kasadevices/kasatrv/widget/CountDownProgressBar$b;", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BindTRVDevicesDialogFragment$b;", "", "getLayoutId", "Lpf0/j;", "initData", "subscribeToViewModel", "onResume", "loadData", "onRestart", "onPause", "initView", "Landroid/view/View;", "v", "onClick", "setupDataBinding", "", "temp", "", "lastFromUser", "Q3", "na", "B", "I0", "r0", "o6", "gb", "Lkotlin/Function0;", "", "delayTimeProvider", "onComplete", "ij", "hj", "gj", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "trvDevice", "jj", "Ti", "Ui", "lastControlTime", "Ri", "kj", "needLatest", "needTemp", "needSummerMode", "Lkotlinx/coroutines/o1;", "Ej", "count", "vj", "holdOn", "Kk", "boostOn", "Ik", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoostGetBean;", "boostInfo", "ok", "", "Les/j;", "scheduleRules", "Sk", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/HoldOnGetBean;", "holdOnInfo", "Jk", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "enumState", "Jj", "dl", "Hj", "Dj", "Cj", "rj", "xj", "Les/l;", "subDevicesStateList", "Qi", PreviewAudio.AUDIO_ENABLE, "Zj", "Vj", "Hk", "Mk", "Vk", "Kj", "", "mj", "Rj", "(Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;ZZZLkotlin/coroutines/c;)Ljava/lang/Object;", "", "tipsList", "Si", "Gj", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "unworkableTypeSet", "Ij", "(Ljava/util/Set;Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "unworkableDeviceCount", "list", "wj", "(ILjava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "unworkableType", "subDeviceList", "Bj", "(ILjava/util/List;ILkotlin/coroutines/c;)Ljava/lang/Object;", "summerModeSubDeviceList", "yj", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Fk", "Ek", "isLockTempAndHumidityTips", "Tj", "visibleView", "Zk", "entry", "subDeviceSize", "Aj", "(Les/l;ILkotlin/coroutines/c;)Ljava/lang/Object;", "Wi", "dj", "iconRes", "iconColor", FirebaseAnalytics.Param.CONTENT, "buttonText", "buttonAction", "Yi", "cardBackgroundColor", "contentText", "button2Text", "button1Action", "button2Action", "aj", "iconTintColor", "Vi", "detailAction", "ak", "Nk", "al", "(Ljava/lang/String;Ljava/lang/Integer;Lyf0/a;)V", "Nj", "errorType", "Oj", "Pj", "Gk", "Rk", "Uk", "exceptionValue", "nj", "tempColor", "humidityColor", "Tk", "el", Constants.ScionAnalytics.PARAM_LABEL, "value", "valueColor", "Landroid/text/SpannableString;", "lj", "Xk", "Yk", "Sj", "ik", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Qj", "cloudConnected", "Lk", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "uj", "Lj", "hk", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Wj", "Uj", "Pi", "nk", "fk", "qk", "Yj", "jk", "Landroid/text/SpannableStringBuilder;", "Oi", "", HitTask.PushType.MESSAGE, "Landroid/widget/TextView;", "fj", "qj", "gk", "Ki", "needToUpgrade", "tj", "", "throwable", "sj", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "b", "Lpf0/f;", "oj", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "mViewModel", "c", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "mTRVDevice", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "d", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "e", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "Landroid/animation/ValueAnimator;", "f", "Landroid/animation/ValueAnimator;", "boostCountdown", "g", "holdOnCountdown", "Landroidx/lifecycle/Observer;", "i", "Landroidx/lifecycle/Observer;", "holdOnCountdownObserver", "Landroid/view/ViewGroup;", "k", "pj", "()Ljava/util/List;", "tipsViewList", "o", "Ljava/util/List;", "p", "Z", "tempControlTipsIsShowing", "q", "tempControlTipsShown", "r", "subDeviceSummerModeShowing", "s", "subDeviceSummerModeShown", "Ljava/lang/String;", "mParentDeviceIdMd5", "Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "w", "Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "mLoseControlDialogController", "x", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoostGetBean;", "oldBoostInfo", "y", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/HoldOnGetBean;", "oldHoldOnInfo", "z", "isFirstEnterActivity", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "oldEnableTempControl", "showTempHumidityAlertTips", "H", "lockTempAndHumidityTips", "<init>", "()V", "L", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVKe110DetailActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaKe110DetailBinding> implements View.OnClickListener, TempCircleSlidePicker.a, CountDownProgressBar.b, BindTRVDevicesDialogFragment.b {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private IoTSubDevice mTRVDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ValueAnimator boostCountdown;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ValueAnimator holdOnCountdown;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Observer<Integer> holdOnCountdownObserver;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private volatile boolean tempControlTipsIsShowing;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean tempControlTipsShown;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private volatile boolean subDeviceSummerModeShowing;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean subDeviceSummerModeShown;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private BoostGetBean oldBoostInfo;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private HoldOnGetBean oldHoldOnInfo;
    public Map<Integer, View> I = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<KasaTrvKe110ViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final KasaTrvKe110ViewModel invoke() {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = this.this$0;
            return (KasaTrvKe110ViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVKe110DetailActivity, new IoTViewModelFactory(kasaTRVKe110DetailActivity, kasaTRVKe110DetailActivity.getMDeviceIdMD5())).get(KasaTrvKe110ViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f tipsViewList = kotlin.b.b(new yf0.a<List<? extends ViewGroup>>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$tipsViewList$2
        {
            super(0);
        }

        @Override // yf0.a
        public final List<? extends ViewGroup> invoke() {
            CardView cardView = KasaTRVKe110DetailActivity.ai(this.this$0).f27369m4;
            kotlin.jvm.internal.j.g(cardView, "mBinding.lowBatteryTips");
            CardView cardView2 = KasaTRVKe110DetailActivity.ai(this.this$0).f27359d5;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.windowOpenDetectTips");
            CardView cardView3 = KasaTRVKe110DetailActivity.ai(this.this$0).f27372o4;
            kotlin.jvm.internal.j.g(cardView3, "mBinding.oneButtonTipsCard");
            CardView cardView4 = KasaTRVKe110DetailActivity.ai(this.this$0).W4;
            kotlin.jvm.internal.j.g(cardView4, "mBinding.twoButtonTipsCard");
            ConstraintLayout constraintLayout = KasaTRVKe110DetailActivity.ai(this.this$0).X4;
            kotlin.jvm.internal.j.g(constraintLayout, "mBinding.twoButtonTipsCardSummer");
            ConstraintLayout constraintLayout2 = KasaTRVKe110DetailActivity.ai(this.this$0).f27378p4;
            kotlin.jvm.internal.j.g(constraintLayout2, "mBinding.oneButtonTipsCardSummer");
            return kotlin.collections.r.l(cardView, cardView2, cardView3, cardView4, constraintLayout, constraintLayout2);
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<String> summerModeSubDeviceList = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String mParentDeviceIdMd5 = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LoseControlDialogController mLoseControlDialogController = new LoseControlDialogController();

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private volatile boolean isFirstEnterActivity = true;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean oldEnableTempControl = true;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean showTempHumidityAlertTips = true;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean lockTempAndHumidityTips = true;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110DetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) KasaTRVKe110DetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$onClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$onClick$1", f = "KasaTRVKe110DetailActivity.kt", l = {1739}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
        int label;

        AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return KasaTRVKe110DetailActivity.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            try {
                if (i11 == 0) {
                    pf0.g.b(obj);
                    KasaTRVKe110DetailActivity.ai(KasaTRVKe110DetailActivity.this).f27389v2.setVisibility(0);
                    KasaTRVKe110DetailActivity.ai(KasaTRVKe110DetailActivity.this).f27376p2.f37129b.setVisibility(8);
                    KasaTrvKe110ViewModel kasaTrvKe110ViewModelOj = KasaTRVKe110DetailActivity.this.oj();
                    this.label = 1;
                    if (kasaTrvKe110ViewModelOj.z2(this) == objD) {
                        return objD;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pf0.g.b(obj);
                }
            } catch (Exception unused) {
                KasaTRVKe110DetailActivity.ai(KasaTRVKe110DetailActivity.this).f27389v2.setVisibility(8);
                KasaTRVKe110DetailActivity.ai(KasaTRVKe110DetailActivity.this).f27376p2.f37129b.setVisibility(0);
            }
            return pf0.j.f86523a;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$subscribeToViewModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class C08931 extends FunctionReferenceImpl implements yf0.l<zy.n<CloudConnectStateResult>, pf0.j> {
        C08931(Object obj) {
            super(1, obj, KasaTRVKe110DetailActivity.class, "parseCloudConnectStateResult", "parseCloudConnectStateResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudConnectStateResult> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<CloudConnectStateResult> nVar) {
            ((KasaTRVKe110DetailActivity) this.receiver).Qj(nVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, KasaTRVKe110DetailActivity.class, "handleCloudConnectSuccessEvent", "handleCloudConnectSuccessEvent(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((KasaTRVKe110DetailActivity) this.receiver).uj(aVar);
        }
    }

    private final Object Aj(es.l lVar, int i11, kotlin.coroutines.c<? super pf0.j> cVar) {
        if (lVar == null) {
            return pf0.j.f86523a;
        }
        Object objG = kotlinx.coroutines.j.g(kotlinx.coroutines.v0.c(), new KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2(i11, this, lVar, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ak(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Bj(int i11, List<es.l> list, int i12, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(kotlinx.coroutines.v0.c(), new KasaTRVKe110DetailActivity$handleOnlyOneUnworkableType$2(i11, this, i12, list, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Bk(KasaTRVKe110DetailActivity this$0, Integer it) {
        String strI;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TextViewPlus textViewPlus = ((ActivityKasaKe110DetailBinding) this$0.getMBinding()).A4;
        if (it != null && 59940 == it.intValue()) {
            strI = this$0.getString(R.string.hold_on_sustained);
        } else {
            kotlin.jvm.internal.j.g(it, "it");
            strI = es.n.i(it.intValue());
        }
        textViewPlus.setText(strI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Cj(IoTSubDevice ioTSubDevice) {
        es.c.f75379a.a(getMDeviceIdMD5());
        if (this.subDeviceSummerModeShowing) {
            this.subDeviceSummerModeShown = true;
            this.subDeviceSummerModeShowing = false;
        }
        Ej(ioTSubDevice, false, this.tempControlTipsIsShowing, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ck(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dj(IoTSubDevice ioTSubDevice) {
        es.c.f75379a.b(getMDeviceIdMD5());
        if (this.tempControlTipsIsShowing) {
            this.tempControlTipsShown = true;
            this.tempControlTipsIsShowing = false;
        }
        Ej(ioTSubDevice, false, false, this.subDeviceSummerModeShowing);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final kotlinx.coroutines.o1 Ej(IoTSubDevice trvDevice, boolean needLatest, boolean needTemp, boolean needSummerMode) {
        return kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), kotlinx.coroutines.v0.a(), null, new KasaTRVKe110DetailActivity$handleTips$1(this, trvDevice, needLatest, needTemp, needSummerMode, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ek() {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaTRVKe110DetailActivity$syncSubDeviceTemperature$1(this, null), 3, null);
    }

    static /* synthetic */ kotlinx.coroutines.o1 Fj(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, IoTSubDevice ioTSubDevice, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        if ((i11 & 8) != 0) {
            z13 = true;
        }
        return kasaTRVKe110DetailActivity.Ej(ioTSubDevice, z11, z12, z13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fk() {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaTRVKe110DetailActivity$turnOffSubDeviceSummerMode$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Gj(List<Integer> list, List<es.l> list2, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object next;
        List<es.l> list3 = list2;
        int i11 = 0;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((es.l) it.next()).g() && (i11 = i11 + 1) < 0) {
                    kotlin.collections.r.q();
                }
            }
        }
        if (i11 == 0) {
            Object objZj = zj(this, list, list2, null, cVar, 4, null);
            return objZj == kotlin.coroutines.intrinsics.b.d() ? objZj : pf0.j.f86523a;
        }
        if (list.isEmpty() && i11 == 1) {
            Iterator<T> it2 = list3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (((es.l) next).g()) {
                    break;
                }
            }
            Object objAj = Aj((es.l) next, list2.size(), cVar);
            return objAj == kotlin.coroutines.intrinsics.b.d() ? objAj : pf0.j.f86523a;
        }
        Set<Integer> setA = es.f.a(list2);
        if (!setA.isEmpty()) {
            return Ij(setA, list2, cVar);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (((es.l) obj).getIsSummerMode()) {
                arrayList.add(obj);
            }
        }
        Object objYj = yj(list, list2, arrayList, cVar);
        return objYj == kotlin.coroutines.intrinsics.b.d() ? objYj : pf0.j.f86523a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Gk(IoTSubDevice ioTSubDevice) {
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27358d.setImageResource(tr.a.s(ioTSubDevice) ? R.drawable.trv_device_detail_on : R.drawable.trv_device_detail_off);
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27356c.setBackgroundColor(getColor(tr.a.s(ioTSubDevice) ? R.color.black_transparent : R.color.black_15));
    }

    private final void Hj(IoTSubDevice ioTSubDevice) {
        if (this.isFirstEnterActivity) {
            this.isFirstEnterActivity = false;
        } else {
            IoTSubDevice ioTSubDevice2 = oj().get_appLocalDeviceInfo();
            boolean z11 = ioTSubDevice.getTargetTemp() != ioTSubDevice2.getTargetTemp();
            boolean z12 = ioTSubDevice.isFrostProtectionOn() != ioTSubDevice2.isFrostProtectionOn();
            EnumTRVState enumTRVState = EnumTRVState.SHUTDOWN;
            boolean z13 = Jj(ioTSubDevice, enumTRVState) != Jj(ioTSubDevice2, enumTRVState);
            if ((z11 || z12) && !z13) {
                Dj(ioTSubDevice);
            } else if (z13 && !z11 && !z12) {
                Cj(ioTSubDevice);
            } else if (z13 && (z11 || z12)) {
                rj(ioTSubDevice);
            } else {
                xj(ioTSubDevice);
            }
        }
        oj().W2(ioTSubDevice);
    }

    private final void Hk(IoTSubDevice ioTSubDevice) {
        if (this.isFirstEnterActivity) {
            return;
        }
        if (oj().J1() != ioTSubDevice.getBoost()) {
            oj().a2();
        }
        if (kotlin.jvm.internal.j.c(oj().x2().getValue(), Boolean.TRUE)) {
            if (oj().L1() == ioTSubDevice.getHoldOn() && oj().get_appLocalDeviceInfo().getTargetTemp() == ioTSubDevice.getTargetTemp() && oj().get_appLocalDeviceInfo().isFrostProtectionOn() == ioTSubDevice.isFrostProtectionOn()) {
                return;
            }
            List<ScheduleRule> value = oj().t2().getValue();
            if (value != null) {
                Sk(value);
            }
            oj().b2();
        }
    }

    private final Object Ij(Set<Integer> set, List<es.l> list, kotlin.coroutines.c<? super pf0.j> cVar) {
        return kotlinx.coroutines.j.g(kotlinx.coroutines.v0.c(), new KasaTRVKe110DetailActivity$handleUnworkableType$2(list, this, set, null), cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ik(boolean z11) {
        ActivityKasaKe110DetailBinding activityKasaKe110DetailBinding = (ActivityKasaKe110DetailBinding) getMBinding();
        activityKasaKe110DetailBinding.f27393w4.setVisibility(z11 ? 8 : 0);
        activityKasaKe110DetailBinding.f27365i.setVisibility(z11 ? 8 : 0);
        activityKasaKe110DetailBinding.f27387v.setVisibility(z11 ? 0 : 8);
        activityKasaKe110DetailBinding.f27379q.setVisibility(z11 ? 0 : 8);
        activityKasaKe110DetailBinding.f27352b.setVisibility(z11 ? 0 : 8);
        activityKasaKe110DetailBinding.f27392w.setCardBackgroundColor(com.tplink.libbaseui.base.utils.q.a(z11 ? R.color.color_FFEBD9 : R.color.white));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Jj(IoTSubDevice ioTSubDevice, EnumTRVState enumTRVState) {
        List<EnumTRVState> trvStates;
        if (ioTSubDevice == null || (trvStates = ioTSubDevice.getTrvStates()) == null) {
            return false;
        }
        return trvStates.contains(enumTRVState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Jk(HoldOnGetBean holdOnGetBean) {
        if (!holdOnGetBean.getEnable()) {
            Kk(false);
            ValueAnimator valueAnimator = this.holdOnCountdown;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                return;
            }
            return;
        }
        HoldOnGetBean holdOnGetBean2 = this.oldHoldOnInfo;
        if (holdOnGetBean2 != null) {
            if (kotlin.jvm.internal.j.c(holdOnGetBean2, holdOnGetBean)) {
                return;
            }
            if (holdOnGetBean2.getEnable() == holdOnGetBean.getEnable() && holdOnGetBean2.getHoldOnTime() == holdOnGetBean.getHoldOnTime() && kotlin.collections.r.l(999, 0).contains(Integer.valueOf(holdOnGetBean2.getHoldOnTime()))) {
                return;
            }
        }
        int holdOnTime = holdOnGetBean.getHoldOnTime();
        if (holdOnTime != 0) {
            Observer<Integer> observer = null;
            if (holdOnTime != 999) {
                TextViewPlus textViewPlus = ((ActivityKasaKe110DetailBinding) getMBinding()).B4;
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String string = getResources().getString(R.string.until_to_time_str);
                kotlin.jvm.internal.j.g(string, "resources.getString(R.string.until_to_time_str)");
                String str = String.format(string, Arrays.copyOf(new Object[]{es.n.f(holdOnGetBean.getHoldOnEndTime() * ((long) 1000), null, 2, null)}, 1));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                textViewPlus.setText(str);
                Wj(BoostBeanKt.getDurationFromEndTime(holdOnGetBean.getHoldOnEndTime()));
            } else {
                ValueAnimator valueAnimator2 = this.holdOnCountdown;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ((ActivityKasaKe110DetailBinding) getMBinding()).B4.setText(getResources().getString(R.string.until_smart_control_resumes));
                LiveData<Integer> liveDataJ2 = oj().j2();
                Observer<Integer> observer2 = this.holdOnCountdownObserver;
                if (observer2 == null) {
                    kotlin.jvm.internal.j.y("holdOnCountdownObserver");
                } else {
                    observer = observer2;
                }
                liveDataJ2.removeObserver(observer);
                ((ActivityKasaKe110DetailBinding) getMBinding()).A4.setText(getResources().getString(R.string.hold_on_sustained));
            }
        } else {
            ((ActivityKasaKe110DetailBinding) getMBinding()).B4.setText(getResources().getString(R.string.until_the_next_smart_control_time_block));
            Wj(oj().e2());
        }
        Kk(true);
    }

    private final void Ki() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        ze0.q<Boolean> qVarD1 = oj().D1(false, DeviceLoadInfo.LoadType.IOT);
        final yf0.l<Boolean, ze0.t<? extends Boolean>> lVar = new yf0.l<Boolean, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$addNewSubDevice$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ ze0.t<? extends Boolean> invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }

            public final ze0.t<? extends Boolean> invoke(boolean z11) {
                return z11 ? ze0.q.L(new HubReachMaxLoadException()) : this.this$0.oj().F1();
            }
        };
        ze0.q qVarO0 = qVarD1.P(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c1
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaTRVKe110DetailActivity.Li(lVar, obj);
            }
        }).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$addNewSubDevice$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(boolean z11) {
                com.tplink.libbaseui.base.utils.f0.j();
                this.this$0.tj(z11);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d1
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVKe110DetailActivity.Mi(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$addNewSubDevice$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                com.tplink.libbaseui.base.utils.f0.j();
                this.this$0.sj(throwable);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e1
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVKe110DetailActivity.Ni(lVar3, obj);
            }
        }).L0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Kj() {
        CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27391v4;
        kotlin.jvm.internal.j.g(cardView, "mBinding.tempHumidityAlertTips");
        cardView.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Kk(boolean z11) {
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27383s.setVisibility(z11 ? 0 : 8);
        ((ActivityKasaKe110DetailBinding) getMBinding()).M4.setVisibility(z11 ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Li(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final void Lj() {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaTRVKe110DetailActivity$loadReportData$1(this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Lk(boolean z11) {
        if (!z11) {
            CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27371o;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(oj().j0() ? 0 : 8);
        } else if (kotlin.jvm.internal.j.c(oj().q0().getValue(), Boolean.TRUE)) {
            CardView cardView2 = ((ActivityKasaKe110DetailBinding) getMBinding()).f27371o;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(oj().k0() ? 0 : 8);
        } else {
            CardView cardView3 = ((ActivityKasaKe110DetailBinding) getMBinding()).f27371o;
            kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
            cardView3.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void Mj(Context context, String str) {
        INSTANCE.a(context, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Mk(IoTSubDevice ioTSubDevice) {
        Zj(ioTSubDevice, this.oldEnableTempControl);
        Uk(ioTSubDevice);
        Vk(ioTSubDevice);
        Gk(ioTSubDevice);
        if (ioTSubDevice.isFrostProtectionOn()) {
            Ik(false);
        } else {
            Ik(oj().J1());
        }
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27393w4.setFrostProtectionState(ioTSubDevice.isFrostProtectionOn());
        Xk(ioTSubDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ni(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nj(es.l lVar) {
        if (lVar.getIsOffline()) {
            qj();
            return;
        }
        KasaTRVDetailNewActivity.Companion aVar = KasaTRVDetailNewActivity.INSTANCE;
        String strH = ac0.a.h(lVar.getDeviceId());
        kotlin.jvm.internal.j.g(strH, "getMD5String(entry.deviceId)");
        aVar.a(this, strH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Nk(String str, final yf0.a<pf0.j> aVar) {
        if (oj().J2()) {
            ((ActivityKasaKe110DetailBinding) getMBinding()).f27380q4.setText(str);
            if (aVar != null) {
                ((ActivityKasaKe110DetailBinding) getMBinding()).f27370n4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        KasaTRVKe110DetailActivity.Pk(aVar, view);
                    }
                });
            }
            ConstraintLayout constraintLayout = ((ActivityKasaKe110DetailBinding) getMBinding()).f27378p4;
            kotlin.jvm.internal.j.g(constraintLayout, "mBinding.oneButtonTipsCardSummer");
            Zk(constraintLayout);
            return;
        }
        ((ActivityKasaKe110DetailBinding) getMBinding()).X.setText(str);
        if (aVar != null) {
            ((ActivityKasaKe110DetailBinding) getMBinding()).W.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVKe110DetailActivity.Qk(aVar, view);
                }
            });
        }
        CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27372o4;
        kotlin.jvm.internal.j.g(cardView, "mBinding.oneButtonTipsCard");
        Zk(cardView);
    }

    private final SpannableStringBuilder Oi() {
        SpannableStringBuilder message = new SpannableStringBuilder(getString(R.string.temp_pick_summer_mode_dialog_message)).append((CharSequence) "\n");
        Iterator<T> it = this.summerModeSubDeviceList.iterator();
        while (it.hasNext()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(((String) it.next()) + '\n');
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER), 0, spannableStringBuilder.length(), 33);
            message.append((CharSequence) spannableStringBuilder);
        }
        kotlin.jvm.internal.j.g(message, "message");
        return message;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oj(int i11) {
        KasaTRVTroubleShootingActivity.INSTANCE.a(this, getMDeviceIdMD5(), i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void Ok(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, String str, yf0.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar = null;
        }
        kasaTRVKe110DetailActivity.Nk(str, aVar);
    }

    private final void Pi() {
        if (this.mTRVDevice != null) {
            oj().Y2(!r0.isFrostProtectionOn()).C();
        }
    }

    private final void Pj() {
        TempHmdtReplaceBatteryFragment tempHmdtReplaceBatteryFragmentA = TempHmdtReplaceBatteryFragment.INSTANCE.a(SubDeviceModel.SENSOR_T315.value());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        tempHmdtReplaceBatteryFragmentA.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pk(yf0.a it, View view) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Qi(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r4, java.util.List<es.l> r5) {
        /*
            r3 = this;
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L38
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r0 = r5 instanceof java.util.Collection
            r2 = 0
            if (r0 == 0) goto L1d
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1d
        L1b:
            r5 = r1
            goto L34
        L1d:
            java.util.Iterator r5 = r5.iterator()
        L21:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r5.next()
            es.l r0 = (es.l) r0
            boolean r0 = r0.j()
            if (r0 != 0) goto L21
            r5 = r2
        L34:
            if (r5 != 0) goto L37
            goto L38
        L37:
            r1 = r2
        L38:
            boolean r5 = r3.oldEnableTempControl
            if (r1 == r5) goto L41
            r3.oldEnableTempControl = r1
            r3.Zj(r4, r1)
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.Qi(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice, java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Qj(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        Lk(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qk(yf0.a it, View view) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.invoke();
    }

    private final long Ri(long lastControlTime) {
        String value = oj().M1().getValue();
        int i11 = value != null ? Integer.parseInt(value) : 0;
        long jMin = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        if (i11 > 0) {
            jMin = Math.min(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, ((long) i11) * 5000);
        }
        return Math.max(jMin - (System.currentTimeMillis() - lastControlTime), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Rj(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r22, boolean r23, boolean r24, boolean r25, kotlin.coroutines.c<? super java.util.List<es.l>> r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.Rj(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice, boolean, boolean, boolean, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Rk(IoTSubDevice ioTSubDevice, boolean z11) {
        boolean zS = tr.a.s(ioTSubDevice);
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27401y4.setVisibility((zS && z11) ? 0 : 8);
        ((ActivityKasaKe110DetailBinding) getMBinding()).Z.setEnabled(z11);
        int targetTemp = ioTSubDevice.getBoost() ? 30 : ioTSubDevice.getTargetTemp();
        ActivityKasaKe110DetailBinding activityKasaKe110DetailBinding = (ActivityKasaKe110DetailBinding) getMBinding();
        if (!z11) {
            activityKasaKe110DetailBinding.f27360e.setVisibility(8);
            activityKasaKe110DetailBinding.Z.setVisibility(0);
            activityKasaKe110DetailBinding.Z.setImageResource(R.drawable.ic_kasa_ke110_power_disable);
            return;
        }
        if (zS && targetTemp >= ioTSubDevice.getCurrentTemp()) {
            activityKasaKe110DetailBinding.Z.setVisibility(8);
            activityKasaKe110DetailBinding.f27360e.setVisibility(0);
            activityKasaKe110DetailBinding.f27401y4.setText(getString(ioTSubDevice.getBoost() ? R.string.ke110_boosting : R.string.trv_heating));
        } else if (!zS || targetTemp >= ioTSubDevice.getCurrentTemp()) {
            activityKasaKe110DetailBinding.f27360e.setVisibility(8);
            activityKasaKe110DetailBinding.Z.setVisibility(0);
            activityKasaKe110DetailBinding.Z.setImageResource(R.drawable.ic_kasa_ke110_power_off);
        } else {
            activityKasaKe110DetailBinding.f27360e.setVisibility(8);
            activityKasaKe110DetailBinding.Z.setVisibility(0);
            activityKasaKe110DetailBinding.Z.setImageResource(R.drawable.ic_kasa_ke110_pause_heating);
            activityKasaKe110DetailBinding.f27401y4.setText(getString(R.string.trv_heating_paused));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Si(IoTSubDevice ioTSubDevice, List<Integer> list, List<es.l> list2) {
        int i11;
        int i12;
        boolean z11 = false;
        if (Jj(ioTSubDevice, EnumTRVState.LOW_BATTERY)) {
            list.add(0);
        }
        if (Jj(ioTSubDevice, EnumTRVState.WINDOW_OPEN)) {
            qb0.a.b("ke110 debug: getUserShowWindowTip: " + r10.d.H0().E0(getMDeviceIdMD5()));
            Boolean boolE0 = r10.d.H0().E0(getMDeviceIdMD5());
            kotlin.jvm.internal.j.g(boolE0, "instance().getUserShowWindowTip(mDeviceIdMD5)");
            if (boolE0.booleanValue()) {
                list.add(3);
            }
        } else {
            r10.d.H0().r(getMDeviceIdMD5(), Boolean.TRUE);
        }
        if (oj().J2()) {
            List<es.l> list3 = list2;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                i12 = 0;
            } else {
                Iterator<T> it = list3.iterator();
                i12 = 0;
                while (it.hasNext()) {
                    if (((es.l) it.next()).getIsSummerMode() && (i12 = i12 + 1) < 0) {
                        kotlin.collections.r.q();
                    }
                }
            }
            if (i12 == 1) {
                list.add(6);
                return;
            }
            if (2 <= i12 && i12 <= Integer.MAX_VALUE) {
                z11 = true;
            }
            if (z11) {
                list.add(7);
                return;
            }
            return;
        }
        List<es.l> list4 = list2;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            i11 = 0;
        } else {
            i11 = 0;
            for (es.l lVar : list4) {
                if ((lVar.f() && !lVar.getIsSummerMode()) && (i11 = i11 + 1) < 0) {
                    kotlin.collections.r.q();
                }
            }
        }
        if (i11 == 1) {
            list.add(1);
        } else {
            if (2 <= i11 && i11 <= Integer.MAX_VALUE) {
                z11 = true;
            }
            if (z11) {
                list.add(2);
            }
        }
        this.summerModeSubDeviceList.clear();
        for (es.l lVar2 : list4) {
            if (lVar2.getIsSummerMode()) {
                this.summerModeSubDeviceList.add(lVar2.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Sj() {
        CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27371o;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            ik();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Sk(List<ScheduleRule> list) {
        String str;
        if (list.isEmpty()) {
            oj().E3(false);
            return;
        }
        ScheduleRule scheduleRuleD = es.k.d(list, oj().getDeviceRegion());
        ScheduleRule scheduleRuleE = scheduleRuleD != null ? es.k.e(list, scheduleRuleD) : null;
        if (scheduleRuleE == null) {
            oj().E3(false);
            return;
        }
        String strG = es.k.g(scheduleRuleE.getTime(), oj().getDeviceRegion());
        TextViewPlus textViewPlus = ((ActivityKasaKe110DetailBinding) getMBinding()).M4;
        if (scheduleRuleE.getFrostProtectionOn()) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string = getString(R.string.will_change_to_off_at_time);
            kotlin.jvm.internal.j.g(string, "getString(R.string.will_change_to_off_at_time)");
            str = String.format(string, Arrays.copyOf(new Object[]{strG}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
        } else {
            kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
            String string2 = getString(R.string.will_change_to_temp_at_time);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.will_change_to_temp_at_time)");
            str = String.format(string2, Arrays.copyOf(new Object[]{tr.a.d(scheduleRuleE.getTargetTemp(), this.mTempUnit), strG}, 2));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
        }
        textViewPlus.setText(str);
        oj().E3(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Ti() {
        return Ri(es.c.f75379a.c(getMDeviceIdMD5()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Tj(boolean z11) {
        this.lockTempAndHumidityTips = z11;
        Iterator<T> it = pj().iterator();
        while (it.hasNext()) {
            ((ViewGroup) it.next()).setVisibility(8);
        }
        IoTSubDevice ioTSubDevice = this.mTRVDevice;
        if (ioTSubDevice != null) {
            Vk(ioTSubDevice);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Tk(IoTSubDevice ioTSubDevice, int i11, int i12) {
        TextViewPlus textViewPlus = ((ActivityKasaKe110DetailBinding) getMBinding()).T4;
        textViewPlus.setText(String.valueOf(ioTSubDevice.getCurrentTemp()));
        textViewPlus.setTextColor(i11);
        TextViewPlus textViewPlus2 = ((ActivityKasaKe110DetailBinding) getMBinding()).S4;
        textViewPlus2.setText(this.mTempUnit.getUnitText());
        textViewPlus2.setTextColor(i11);
        TextViewPlus textViewPlus3 = ((ActivityKasaKe110DetailBinding) getMBinding()).F4;
        textViewPlus3.setText(String.valueOf(ioTSubDevice.getCurrentHumidity()));
        textViewPlus3.setTextColor(i12);
        ((ActivityKasaKe110DetailBinding) getMBinding()).E4.setTextColor(i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Ui() {
        return Ri(es.c.f75379a.d(getMDeviceIdMD5()));
    }

    private final void Uj() {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaTRVKe110DetailActivity$resumeSmartControl$1(this, null), 3, null);
    }

    private final void Uk(IoTSubDevice ioTSubDevice) {
        int iNj = nj(ioTSubDevice.getCurrentTempException());
        int iNj2 = nj(ioTSubDevice.getCurrentHumidityException());
        EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
        kotlin.jvm.internal.j.g(enumTempUnit, "trvDevice.enumTempUnit");
        this.mTempUnit = enumTempUnit;
        if (oj().J2()) {
            Tk(ioTSubDevice, iNj, iNj2);
        } else {
            el(ioTSubDevice, iNj, iNj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Vi(int i11, int i12) {
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27372o4.setCardBackgroundColor(com.tplink.libbaseui.base.utils.q.a(i11));
        ((ActivityKasaKe110DetailBinding) getMBinding()).W4.setCardBackgroundColor(com.tplink.libbaseui.base.utils.q.a(i11));
        ImageViewCompat.setImageTintList(((ActivityKasaKe110DetailBinding) getMBinding()).Y, ColorStateList.valueOf(com.tplink.libbaseui.base.utils.q.a(i12)));
        ImageViewCompat.setImageTintList(((ActivityKasaKe110DetailBinding) getMBinding()).f27354b2, ColorStateList.valueOf(com.tplink.libbaseui.base.utils.q.a(i12)));
        ((ActivityKasaKe110DetailBinding) getMBinding()).Z4.setImageResource(R.drawable.ic_kasa_ke110_abnormal_tips);
        ImageViewCompat.setImageTintList(((ActivityKasaKe110DetailBinding) getMBinding()).Z4, ColorStateList.valueOf(com.tplink.libbaseui.base.utils.q.a(i12)));
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27382r4.setImageResource(R.drawable.ic_kasa_ke110_abnormal_tips);
        ImageViewCompat.setImageTintList(((ActivityKasaKe110DetailBinding) getMBinding()).f27382r4, ColorStateList.valueOf(com.tplink.libbaseui.base.utils.q.a(i12)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Vj(boolean z11) {
        CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27365i;
        cardView.setAlpha(z11 ? 1.0f : 0.5f);
        cardView.setEnabled(z11);
        CardView cardView2 = ((ActivityKasaKe110DetailBinding) getMBinding()).f27379q;
        cardView2.setAlpha(z11 ? 1.0f : 0.5f);
        cardView2.setEnabled(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Vk(IoTSubDevice ioTSubDevice) {
        boolean z11;
        if (this.lockTempAndHumidityTips) {
            return;
        }
        if (!oj().t3()) {
            Kj();
            return;
        }
        List<ViewGroup> listPj = pj();
        if ((listPj instanceof Collection) && listPj.isEmpty()) {
            z11 = false;
        } else {
            Iterator<T> it = listPj.iterator();
            while (it.hasNext()) {
                if (((ViewGroup) it.next()).getVisibility() == 0) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        if (z11) {
            Kj();
            return;
        }
        if ((ioTSubDevice.getCurrentTempException() == 0.0f) && ioTSubDevice.getCurrentHumidityException() == 0) {
            Kj();
            return;
        }
        if (this.showTempHumidityAlertTips) {
            ActivityKasaKe110DetailBinding activityKasaKe110DetailBinding = (ActivityKasaKe110DetailBinding) getMBinding();
            CardView tempHumidityAlertTips = activityKasaKe110DetailBinding.f27391v4;
            kotlin.jvm.internal.j.g(tempHumidityAlertTips, "tempHumidityAlertTips");
            tempHumidityAlertTips.setVisibility(0);
            activityKasaKe110DetailBinding.P4.setText(mj(ioTSubDevice));
            activityKasaKe110DetailBinding.f27388v1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVKe110DetailActivity.Wk(this.f43868a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wi() {
        if (!oj().J2()) {
            CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27369m4;
            cardView.setCardBackgroundColor(com.tplink.libbaseui.base.utils.q.a(R.color.color_FAECD1));
            kotlin.jvm.internal.j.g(cardView, "this");
            Zk(cardView);
            return;
        }
        Integer value = oj().c0().getValue();
        if (value != null) {
            ((ActivityKasaKe110DetailBinding) getMBinding()).f27382r4.setImageResource(value.intValue());
        }
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27380q4.setText(getString(R.string.low_battery_please_replace));
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27370n4.setText(getString(R.string.trv_how_to_replace_battery));
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27370n4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.Xi(this.f44000a, view);
            }
        });
        View view = ((ActivityKasaKe110DetailBinding) getMBinding()).f27378p4;
        kotlin.jvm.internal.j.g(view, "mBinding.oneButtonTipsCardSummer");
        Zk(view);
    }

    private final void Wj(int i11) {
        LiveData<Integer> liveDataJ2 = oj().j2();
        Observer<Integer> observer = this.holdOnCountdownObserver;
        if (observer == null) {
            kotlin.jvm.internal.j.y("holdOnCountdownObserver");
            observer = null;
        }
        liveDataJ2.observe(this, observer);
        if (i11 <= 0) {
            return;
        }
        ValueAnimator valueAnimator = this.holdOnCountdown;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, 0);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                KasaTRVKe110DetailActivity.Xj(this.f44127a, valueAnimator2);
            }
        });
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(((long) i11) * 1000);
        valueAnimatorOfInt.start();
        this.holdOnCountdown = valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wk(KasaTRVKe110DetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.showTempHumidityAlertTips = false;
        this$0.Kj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xi(KasaTRVKe110DetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Pj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xj(KasaTRVKe110DetailActivity this$0, ValueAnimator valueAnimator) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        this$0.oj().F3(iIntValue);
        if (iIntValue == 0) {
            this$0.Uj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Xk(IoTSubDevice ioTSubDevice) {
        if (ioTSubDevice == null) {
            Yk();
        }
        if (ioTSubDevice != null) {
            FrostProtectionBean value = oj().h2().getValue();
            float minTemp = value != null ? value.getMinTemp() : ioTSubDevice.getMinControlTemp();
            ((ActivityKasaKe110DetailBinding) getMBinding()).f27393w4.setTemp(ioTSubDevice.getTargetTemp(), ioTSubDevice.getCurrentTemp(), minTemp, ioTSubDevice.getMaxControlTemp());
            r10.d.H0().p(getMDeviceIdMD5(), xc0.b.g(new TRVCacheTemp(ioTSubDevice.getCurrentTemp(), ioTSubDevice.getTargetTemp(), minTemp, ioTSubDevice.getMaxControlTemp())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Yi(int i11, int i12, int i13, int i14, final yf0.a<pf0.j> aVar) {
        ConstraintLayout constraintLayout = ((ActivityKasaKe110DetailBinding) getMBinding()).f27378p4;
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27382r4.setImageResource(i11);
        ImageViewCompat.setImageTintList(((ActivityKasaKe110DetailBinding) getMBinding()).f27382r4, ColorStateList.valueOf(com.tplink.libbaseui.base.utils.q.a(i12)));
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27380q4.setText(getString(i13));
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27370n4.setText(getString(i14));
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27370n4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.Zi(aVar, view);
            }
        });
        kotlin.jvm.internal.j.g(constraintLayout, "this");
        Zk(constraintLayout);
    }

    private final void Yj(float f11) {
        if (!this.summerModeSubDeviceList.isEmpty()) {
            jk(f11);
        } else {
            oj().Z2(ag0.c.b(f11), this.mTempUnit).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Yk() {
        TRVCacheTemp tRVCacheTemp;
        String strC0 = r10.d.H0().C0(getMDeviceIdMD5());
        if (strC0 == null || (tRVCacheTemp = (TRVCacheTemp) xc0.b.d(strC0, TRVCacheTemp.class)) == null) {
            return;
        }
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27393w4.setTemp(tRVCacheTemp.getTargetTemp(), tRVCacheTemp.getCurrentTemp(), tRVCacheTemp.getMinControlTemp(), tRVCacheTemp.getMaxControlTemp());
        qb0.a.b("refresh TRV control picker by cache, " + xc0.b.g(tRVCacheTemp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zi(yf0.a buttonAction, View view) {
        kotlin.jvm.internal.j.h(buttonAction, "$buttonAction");
        buttonAction.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Zj(IoTSubDevice ioTSubDevice, boolean z11) {
        Rk(ioTSubDevice, z11);
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27393w4.setTempPickerEnabled(z11);
        Vj(z11);
    }

    private final void Zk(View view) {
        for (ViewGroup viewGroup : pj()) {
            viewGroup.setVisibility(kotlin.jvm.internal.j.c(viewGroup, view) ? 0 : 8);
        }
        IoTSubDevice ioTSubDevice = this.mTRVDevice;
        if (ioTSubDevice != null) {
            Vk(ioTSubDevice);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityKasaKe110DetailBinding ai(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity) {
        return (ActivityKasaKe110DetailBinding) kasaTRVKe110DetailActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void aj(int i11, int i12, String str, int i13, final yf0.a<pf0.j> aVar, final yf0.a<pf0.j> aVar2) {
        CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).W4;
        cardView.setCardBackgroundColor(com.tplink.libbaseui.base.utils.q.a(i11));
        ImageViewCompat.setImageTintList(((ActivityKasaKe110DetailBinding) getMBinding()).f27354b2, ColorStateList.valueOf(com.tplink.libbaseui.base.utils.q.a(i12)));
        ((ActivityKasaKe110DetailBinding) getMBinding()).V1.setText(str);
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27399y1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.bj(aVar, view);
            }
        });
        ((ActivityKasaKe110DetailBinding) getMBinding()).M1.setText(getString(i13));
        ((ActivityKasaKe110DetailBinding) getMBinding()).M1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.cj(aVar2, view);
            }
        });
        kotlin.jvm.internal.j.g(cardView, "this");
        Zk(cardView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ak(final yf0.a<pf0.j> aVar) {
        ((ActivityKasaKe110DetailBinding) getMBinding()).W.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.bk(aVar, view);
            }
        });
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27399y1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.ck(aVar, view);
            }
        });
        TextViewPlus textViewPlus = ((ActivityKasaKe110DetailBinding) getMBinding()).f27370n4;
        textViewPlus.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.dk(aVar, view);
            }
        });
        textViewPlus.setText(getString(R.string.button_detail));
        TextViewPlus textViewPlus2 = ((ActivityKasaKe110DetailBinding) getMBinding()).U4;
        textViewPlus2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.ek(aVar, view);
            }
        });
        textViewPlus2.setText(getString(R.string.button_detail));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void al(String content, Integer button2Text, final yf0.a<pf0.j> button2Action) {
        if (oj().J2()) {
            ((ActivityKasaKe110DetailBinding) getMBinding()).Y4.setText(content);
            if (button2Text != null) {
                ((ActivityKasaKe110DetailBinding) getMBinding()).V4.setText(getString(button2Text.intValue()));
            }
            if (button2Action != null) {
                ((ActivityKasaKe110DetailBinding) getMBinding()).V4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        KasaTRVKe110DetailActivity.bl(button2Action, view);
                    }
                });
            }
            ConstraintLayout constraintLayout = ((ActivityKasaKe110DetailBinding) getMBinding()).X4;
            kotlin.jvm.internal.j.g(constraintLayout, "mBinding.twoButtonTipsCardSummer");
            Zk(constraintLayout);
            return;
        }
        ((ActivityKasaKe110DetailBinding) getMBinding()).V1.setText(content);
        if (button2Text != null) {
            ((ActivityKasaKe110DetailBinding) getMBinding()).M1.setText(getString(button2Text.intValue()));
        }
        if (button2Action != null) {
            ((ActivityKasaKe110DetailBinding) getMBinding()).M1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVKe110DetailActivity.cl(button2Action, view);
                }
            });
        }
        CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).W4;
        kotlin.jvm.internal.j.g(cardView, "mBinding.twoButtonTipsCard");
        Zk(cardView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bj(yf0.a button1Action, View view) {
        kotlin.jvm.internal.j.h(button1Action, "$button1Action");
        button1Action.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bk(yf0.a detailAction, View view) {
        kotlin.jvm.internal.j.h(detailAction, "$detailAction");
        detailAction.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bl(yf0.a it, View view) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cj(yf0.a button2Action, View view) {
        kotlin.jvm.internal.j.h(button2Action, "$button2Action");
        button2Action.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ck(yf0.a detailAction, View view) {
        kotlin.jvm.internal.j.h(detailAction, "$detailAction");
        detailAction.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cl(yf0.a it, View view) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dj() {
        final CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27359d5;
        kotlin.jvm.internal.j.g(cardView, "this");
        Zk(cardView);
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27367i2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.ej(this.f44010a, cardView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dk(yf0.a detailAction, View view) {
        kotlin.jvm.internal.j.h(detailAction, "$detailAction");
        detailAction.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dl(IoTSubDevice ioTSubDevice) {
        Mk(ioTSubDevice);
        Hk(ioTSubDevice);
        Hj(ioTSubDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ej(KasaTRVKe110DetailActivity this$0, CardView this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        r10.d.H0().r(this$0.getMDeviceIdMD5(), Boolean.FALSE);
        this_run.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ek(yf0.a detailAction, View view) {
        kotlin.jvm.internal.j.h(detailAction, "$detailAction");
        detailAction.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void el(IoTSubDevice ioTSubDevice, int i11, int i12) {
        TextViewPlus textViewPlus = ((ActivityKasaKe110DetailBinding) getMBinding()).Q4;
        String string = getString(R.string.trv_report_current_temp);
        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_report_current_temp)");
        textViewPlus.setText(lj(string, tr.a.c(ioTSubDevice.getCurrentTemp(), ioTSubDevice.getTempUnit()), i11));
        TextViewPlus textViewPlus2 = ((ActivityKasaKe110DetailBinding) getMBinding()).C4;
        String string2 = getString(R.string.humidity);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.humidity)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ioTSubDevice.getCurrentHumidity());
        sb2.append('%');
        textViewPlus2.setText(lj(string2, sb2.toString(), i12));
    }

    private final TextView fj(CharSequence message) {
        TextView textView = new TextView(this);
        textView.setText(message);
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.common_tplink_dark_gray));
        textView.setTextSize(17.0f);
        TextViewCompat.setTextAppearance(textView, 2132017446);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fk() {
        if (w10.c.T()) {
            return;
        }
        w10.c.i0();
        if (System.currentTimeMillis() - w10.c.s() >= 86400000) {
            BoostHeatingGuideDialogFragment boostHeatingGuideDialogFragmentA = BoostHeatingGuideDialogFragment.INSTANCE.a();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            boostHeatingGuideDialogFragmentA.showSingle(supportFragmentManager);
        }
    }

    private final void gj() {
        ij(new yf0.a<Long>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$doDelaySummerModeTips$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Long invoke() {
                return Long.valueOf(this.this$0.Ti());
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$doDelaySummerModeTips$2
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                IoTSubDevice ioTSubDevice = this.this$0.mTRVDevice;
                if (ioTSubDevice != null) {
                    KasaTRVKe110DetailActivity.Fj(this.this$0, ioTSubDevice, false, false, false, 14, null);
                }
            }
        });
    }

    private final void gk() {
        BindTRVDevicesDialogFragment bindTRVDevicesDialogFragmentA = BindTRVDevicesDialogFragment.INSTANCE.a(getMDeviceIdMD5(), this.mParentDeviceIdMd5);
        bindTRVDevicesDialogFragmentA.show(getSupportFragmentManager(), BindTRVDevicesDialogFragment.f43789k);
        bindTRVDevicesDialogFragmentA.cd(this);
    }

    private final void hj() {
        ij(new yf0.a<Long>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$doDelayTempTips$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Long invoke() {
                return Long.valueOf(this.this$0.Ui());
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$doDelayTempTips$2
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                IoTSubDevice ioTSubDevice = this.this$0.mTRVDevice;
                if (ioTSubDevice != null) {
                    KasaTRVKe110DetailActivity.Fj(this.this$0, ioTSubDevice, false, false, false, 14, null);
                }
            }
        });
    }

    private final void hk() {
        if (w10.c.d()) {
            return;
        }
        BoostHeatingGuideDialogFragment boostHeatingGuideDialogFragmentA = BoostHeatingGuideDialogFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        boostHeatingGuideDialogFragmentA.showSingle(supportFragmentManager);
        w10.c.G0(System.currentTimeMillis());
    }

    private final void ij(yf0.a<Long> aVar, yf0.a<pf0.j> aVar2) {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), kotlinx.coroutines.v0.a(), null, new KasaTRVKe110DetailActivity$doDelayTips$1(aVar, aVar2, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ik() {
        boolean zP0 = oj().p0();
        ImageView imageView = ((ActivityKasaKe110DetailBinding) getMBinding()).I;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 ? 0 : 8);
        if (zP0 && oj().j0()) {
            oj().G();
            return;
        }
        CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27371o;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        cardView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jj(IoTSubDevice ioTSubDevice) {
        this.subDeviceSummerModeShown = false;
        this.tempControlTipsShown = false;
        long jUi = Ui();
        long jTi = Ti();
        if (jUi == 0 && jTi == 0) {
            if (oj().getMThingBaseRepository().isHttpTMPAvailable()) {
                Ej(ioTSubDevice, false, this.tempControlTipsIsShowing, this.subDeviceSummerModeShowing);
                kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), kotlinx.coroutines.v0.a(), null, new KasaTRVKe110DetailActivity$doFirstHandleTips$1(this, ioTSubDevice, null), 2, null);
            } else {
                Fj(this, ioTSubDevice, false, false, false, 14, null);
            }
        } else if (jUi != 0 && jTi != 0) {
            Ej(ioTSubDevice, false, this.tempControlTipsIsShowing, this.subDeviceSummerModeShowing);
        }
        if (jUi != 0) {
            hj();
        }
        if (jTi != 0) {
            gj();
        }
    }

    private final void jk(final float f11) {
        TextView textViewFj = fj(Oi());
        TPMaterialDialog.Builder builder = new TPMaterialDialog.Builder(this);
        builder.setCancelable(true);
        builder.c(false);
        builder.setView(textViewFj);
        builder.i(R.string.action_no, 0, new TPMaterialDialog.c() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p0
            @Override // com.tplink.iot.Utils.TPMaterialDialog.c
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.kk(this.f43979a, f11, view);
            }
        });
        builder.k(R.string.action_yes, 0, new TPMaterialDialog.c() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a1
            @Override // com.tplink.iot.Utils.TPMaterialDialog.c
            public final void onClick(View view) {
                KasaTRVKe110DetailActivity.lk(this.f43525a, f11, view);
            }
        });
        TPMaterialDialog tPMaterialDialogCreate = builder.create();
        kotlin.jvm.internal.j.g(tPMaterialDialogCreate, "Builder(this).apply {\n  …     }\n        }.create()");
        tPMaterialDialogCreate.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                KasaTRVKe110DetailActivity.mk(this.f43939a, dialogInterface);
            }
        });
        tPMaterialDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void kj() {
        if (tr.a.r(this.mTRVDevice)) {
            return;
        }
        CardView cardView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27359d5;
        kotlin.jvm.internal.j.g(cardView, "mBinding.windowOpenDetectTips");
        if (cardView.getVisibility() == 0) {
            CardView cardView2 = ((ActivityKasaKe110DetailBinding) getMBinding()).f27359d5;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.windowOpenDetectTips");
            cardView2.setVisibility(8);
            r10.d.H0().r(getMDeviceIdMD5(), Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kk(KasaTRVKe110DetailActivity this$0, float f11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.oj().Z2(ag0.c.b(f11), this$0.mTempUnit).C();
    }

    private final SpannableString lj(String label, String value, int valueColor) {
        String str = label + " \u200b" + value;
        SpannableString spannableString = new SpannableString(str);
        int iQ = StringsKt__StringsKt.Q(str, value, 0, false, 6, null);
        spannableString.setSpan(new ForegroundColorSpan(valueColor), iQ, str.length(), 33);
        spannableString.setSpan(new StyleSpan(1), iQ, str.length(), 33);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lk(KasaTRVKe110DetailActivity this$0, float f11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new KasaTRVKe110DetailActivity$showSubDeviceSummerDialog$dialog$1$2$1(this$0, f11, null), 3, null);
    }

    private final String mj(IoTSubDevice trvDevice) {
        if (!(trvDevice.getCurrentTempException() == 0.0f) && trvDevice.getCurrentHumidityException() != 0) {
            String string = getString(R.string.trv_temp_and_humidity_abnormal);
            kotlin.jvm.internal.j.g(string, "getString(R.string.trv_temp_and_humidity_abnormal)");
            return string;
        }
        if (trvDevice.getCurrentTempException() == 0.0f) {
            String string2 = getString(R.string.trv_humidity_abnormal);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_humidity_abnormal)");
            return string2;
        }
        String string3 = getString(R.string.trv_temp_abnormal);
        kotlin.jvm.internal.j.g(string3, "getString(R.string.trv_temp_abnormal)");
        return string3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mk(KasaTRVKe110DetailActivity this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Xk(this$0.mTRVDevice);
    }

    private final int nj(float exceptionValue) {
        if (oj().t3()) {
            if (!(exceptionValue == 0.0f)) {
                return getColor(R.color.color_FF5156);
            }
        }
        return getColor(R.color.color_252525);
    }

    private final void nk() {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaTRVKe110DetailActivity$startBoost$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KasaTrvKe110ViewModel oj() {
        return (KasaTrvKe110ViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ok(BoostGetBean boostGetBean) {
        if (!boostGetBean.getEnable()) {
            ValueAnimator valueAnimator = this.boostCountdown;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            Ik(false);
            return;
        }
        BoostGetBean boostGetBean2 = this.oldBoostInfo;
        if (boostGetBean2 != null && boostGetBean2.getBoostEndTime() == boostGetBean.getBoostEndTime() && boostGetBean2.getBoostTime() == boostGetBean.getBoostTime()) {
            return;
        }
        ValueAnimator valueAnimator2 = this.boostCountdown;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        int durationFromEndTime = BoostBeanKt.getDurationFromEndTime(boostGetBean.getBoostEndTime());
        CountDownProgressBar countDownProgressBar = ((ActivityKasaKe110DetailBinding) getMBinding()).f27387v;
        int boostTime = boostGetBean.getBoostTime();
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.until_to_time_str);
        kotlin.jvm.internal.j.g(string, "getString(R.string.until_to_time_str)");
        String str = String.format(string, Arrays.copyOf(new Object[]{es.n.f(boostGetBean.getBoostEndTime() * ((long) 1000), null, 2, null)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        countDownProgressBar.i(boostTime, durationFromEndTime, str);
        if (durationFromEndTime <= 0) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(durationFromEndTime, 0);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                KasaTRVKe110DetailActivity.pk(this.f43950a, valueAnimator3);
            }
        });
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(((long) durationFromEndTime) * 1000);
        valueAnimatorOfInt.start();
        this.boostCountdown = valueAnimatorOfInt;
        Ik(true);
    }

    private final List<ViewGroup> pj() {
        return (List) this.tipsViewList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void pk(KasaTRVKe110DetailActivity this$0, ValueAnimator valueAnimator) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        this$0.oj().B3(iIntValue);
        ((ActivityKasaKe110DetailBinding) this$0.getMBinding()).f27387v.j(iIntValue, String.valueOf(this$0.oj().N1().getValue()));
        if (iIntValue == 0) {
            this$0.qk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qj() {
        BoundTRVInfo value = oj().T1().getValue();
        List<String> boundDeviceList = value != null ? value.getBoundDeviceList() : null;
        if (boundDeviceList == null || boundDeviceList.isEmpty()) {
            gk();
        } else {
            KasaKE110BindTRVBaseActivity.INSTANCE.a(this, getMDeviceIdMD5(), false);
        }
    }

    private final void qk() {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaTRVKe110DetailActivity$stopBoost$1(this, null), 3, null);
    }

    private final void rj(IoTSubDevice ioTSubDevice) {
        es.c cVar = es.c.f75379a;
        cVar.b(getMDeviceIdMD5());
        cVar.a(getMDeviceIdMD5());
        if (this.subDeviceSummerModeShowing) {
            this.subDeviceSummerModeShown = true;
            this.subDeviceSummerModeShowing = false;
        }
        if (this.tempControlTipsIsShowing) {
            this.tempControlTipsShown = true;
            this.tempControlTipsIsShowing = false;
        }
        Ej(ioTSubDevice, false, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sj(Throwable th2) {
        if (th2 instanceof HubReachMaxLoadException) {
            com.tplink.iot.Utils.iot.v.m(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.A(this, R.string.common_operation_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tj(boolean z11) {
        if (z11) {
            KasaIoTFirmwareUpdateActivity.Kh(this, this.mParentDeviceIdMd5, true);
            return;
        }
        String str = this.mParentDeviceIdMd5;
        SubGOnboardingEntry subGOnboardingEntry = SubGOnboardingEntry.BIND_NEW_TRV;
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        KasaSubGOnBoardingActivity.Dh(this, str, DeviceRegistry.Energy.KE100, subGOnboardingEntry, baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uj(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        Lk(boolA.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vj(int i11) {
        if (i11 >= 3) {
            LoseControlDialogController.i(this.mLoseControlDialogController, this, this.mBaseALIoTDevice, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object wj(int i11, List<es.l> list, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(kotlinx.coroutines.v0.c(), new KasaTRVKe110DetailActivity$handleMultipleUnworkableType$2(this, i11, list, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void xj(IoTSubDevice ioTSubDevice) {
        Ej(ioTSubDevice, false, this.tempControlTipsIsShowing, this.subDeviceSummerModeShowing);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final Object yj(List<Integer> list, List<es.l> list2, List<es.l> list3, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(kotlinx.coroutines.v0.c(), new KasaTRVKe110DetailActivity$handleNoUnworkableType$2(list, this, list3, list2, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object zj(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, List list, List list2, List list3, kotlin.coroutines.c cVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            list3 = kotlin.collections.r.i();
        }
        return kasaTRVKe110DetailActivity.yj(list, list2, list3, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zk(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a, com.tplink.iot.kasadevices.kasatrv.widget.CountDownProgressBar.b
    public void B() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        boolean z11 = false;
        if (baseALIoTDevice != null && !baseALIoTDevice.isUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(TRVSetChildProtectionActivity.class, getMDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.widget.CountDownProgressBar.b
    public void I0() {
        BoostDurationDialogFragment boostDurationDialogFragmentA = BoostDurationDialogFragment.INSTANCE.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        boostDurationDialogFragmentA.showSingle(supportFragmentManager);
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void Q3(float f11, boolean z11) {
        if (z11) {
            Yj(f11);
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.I.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.I;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.dialog.BindTRVDevicesDialogFragment.b
    public void gb() {
        KasaKE110BindTRVBaseActivity.INSTANCE.a(this, getMDeviceIdMD5(), true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_ke110_detail;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        BaseALIoTDevice mParentDevice = oj().getMParentDevice();
        String deviceIdMD5 = mParentDevice != null ? mParentDevice.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        this.mParentDeviceIdMd5 = deviceIdMD5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, ((ActivityKasaKe110DetailBinding) getMBinding()).f27390v3);
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27393w4.setTempChangeListener(this);
        TimeZone it = com.tplink.libbaseui.base.utils.z.d(oj().getDeviceRegion());
        TempHumidityLineChartView tempHumidityLineChartView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27386u4;
        kotlin.jvm.internal.j.g(it, "it");
        tempHumidityLineChartView.o(it);
        ((ActivityKasaKe110DetailBinding) getMBinding()).B.o(it);
        PAGView pAGView = ((ActivityKasaKe110DetailBinding) getMBinding()).f27384s4;
        pAGView.setComposition(PAGFile.Load(pAGView.getContext().getAssets(), "kasa/trv/ke110_power_is_heating.pag"));
        pAGView.setRepeatCount(0);
        pAGView.play();
        ((ActivityKasaKe110DetailBinding) getMBinding()).f27387v.setOnCountdownCircleClickListener(this);
        ik();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        Lj();
        oj().K2();
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void na(float f11, boolean z11) {
        if (z11) {
            Yj(f11);
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.dialog.BindTRVDevicesDialogFragment.b
    public void o6() {
        Ki();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.back_iv) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_how_to_replace) {
            Pj();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            gotoActivityByDeviceIdMD5(KasaTRVSettingsActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_boost) {
            nk();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_stop_boost) {
            qk();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_power) {
            Pi();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_power_heating) {
            Pi();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_edit_hold_on_time) {
            HoldOnDurationDialogFragment holdOnDurationDialogFragmentA = HoldOnDurationDialogFragment.INSTANCE.a();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            holdOnDurationDialogFragmentA.showSingle(supportFragmentManager);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_resume_smart_control) {
            Uj();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.card_smart_control) {
            gotoActivityByDeviceIdMD5(KasaTRVSmartControlScheduleActivity.class, getMDeviceIdMD5());
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.card_bind_device) || (numValueOf != null && numValueOf.intValue() == R.id.card_connected_device_summer)) {
            qj();
            return;
        }
        int id2 = ((ActivityKasaKe110DetailBinding) getMBinding()).f27376p2.f37128a.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.view_all_report) {
            gotoActivityByDeviceIdMD5(KasaTRVKe110HistoryDataActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_show_target_temp) {
            ((ActivityKasaKe110DetailBinding) getMBinding()).f27386u4.L();
            ((ActivityKasaKe110DetailBinding) getMBinding()).f27403z4.setVisibility(0);
            ((ActivityKasaKe110DetailBinding) getMBinding()).L4.setVisibility(8);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_hide_target_temp) {
            ((ActivityKasaKe110DetailBinding) getMBinding()).f27386u4.E();
            ((ActivityKasaKe110DetailBinding) getMBinding()).L4.setVisibility(0);
            ((ActivityKasaKe110DetailBinding) getMBinding()).f27403z4.setVisibility(8);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.fl_summer_mode_tips) {
            KasaTRVSetShutdownModeActivity.INSTANCE.a(this, getMDeviceIdMD5(), true);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.card_local_only && oj().p0()) {
            CloudConnectGetStateActivity.qh(this, getMDeviceIdMD5());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        oj().A0();
        oj().R2();
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.isFirstEnterActivity = true;
        oj().K2();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        oj().y0();
        hk();
        Sj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaKe110DetailBinding activityKasaKe110DetailBinding = (ActivityKasaKe110DetailBinding) getMBinding();
        activityKasaKe110DetailBinding.setVariable(35, oj());
        activityKasaKe110DetailBinding.setVariable(BR.onClickListener, this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = oj().N();
        final C08931 c08931 = new C08931(this);
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.rk(c08931, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = oj().O();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.subscribeToViewModel$lambda$1(anonymousClass2, obj);
            }
        });
        LiveData<BaseALIoTDevice> liveDataM = oj().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                KasaTRVKe110DetailActivity.this.mBaseALIoTDevice = baseALIoTDevice;
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.xk(lVar, obj);
            }
        });
        LiveData<ChildProtectionBean> liveDataV1 = oj().V1();
        final yf0.l<ChildProtectionBean, pf0.j> lVar2 = new yf0.l<ChildProtectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ChildProtectionBean childProtectionBean) {
                invoke2(childProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ChildProtectionBean childProtectionBean) {
                KasaTRVKe110DetailActivity.ai(KasaTRVKe110DetailActivity.this).f27393w4.setChildProtectionEnabled(childProtectionBean != null ? childProtectionBean.getEnable() : false);
                KasaTRVKe110DetailActivity.ai(KasaTRVKe110DetailActivity.this).f27387v.setChildProtectionEnabled(childProtectionBean != null ? childProtectionBean.getEnable() : false);
            }
        };
        liveDataV1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.yk(lVar2, obj);
            }
        });
        LiveData<IoTSubDevice> liveDataF2 = oj().F2();
        final yf0.l<IoTSubDevice, pf0.j> lVar3 = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                invoke2(ioTSubDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTSubDevice ioTSubDevice) {
                KasaTRVKe110DetailActivity.this.mTRVDevice = ioTSubDevice;
                if (ioTSubDevice == null) {
                    KasaTRVKe110DetailActivity.this.Yk();
                }
                if (ioTSubDevice != null) {
                    KasaTRVKe110DetailActivity.this.dl(ioTSubDevice);
                }
                qb0.a.q("TRV", "ke110 debug: TRV Brief Info: " + g80.l.n(ioTSubDevice));
            }
        };
        liveDataF2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.zk(lVar3, obj);
            }
        });
        MutableLiveData<HoldOnGetBean> mutableLiveDataK2 = oj().k2();
        final yf0.l<HoldOnGetBean, pf0.j> lVar4 = new yf0.l<HoldOnGetBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(HoldOnGetBean holdOnGetBean) {
                invoke2(holdOnGetBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HoldOnGetBean it) {
                KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = KasaTRVKe110DetailActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVKe110DetailActivity.Jk(it);
                KasaTRVKe110DetailActivity.this.oldHoldOnInfo = it;
                KasaTRVKe110DetailActivity.this.oj().V2(it.getEnable());
            }
        };
        mutableLiveDataK2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.subscribeToViewModel$lambda$5(lVar4, obj);
            }
        });
        LiveData<List<ScheduleRule>> liveDataT2 = oj().t2();
        final yf0.l<List<? extends ScheduleRule>, pf0.j> lVar5 = new yf0.l<List<? extends ScheduleRule>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ScheduleRule> list) {
                invoke2((List<ScheduleRule>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ScheduleRule> it) {
                KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = KasaTRVKe110DetailActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVKe110DetailActivity.Sk(it);
            }
        };
        liveDataT2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.Ak(lVar5, obj);
            }
        });
        this.holdOnCountdownObserver = new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.Bk(this.f44095a, (Integer) obj);
            }
        };
        MutableLiveData<BoostGetBean> mutableLiveDataO1 = oj().O1();
        final yf0.l<BoostGetBean, pf0.j> lVar6 = new yf0.l<BoostGetBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BoostGetBean boostGetBean) {
                invoke2(boostGetBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BoostGetBean it) {
                KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = KasaTRVKe110DetailActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVKe110DetailActivity.ok(it);
                KasaTRVKe110DetailActivity.this.oldBoostInfo = it;
                KasaTRVKe110DetailActivity.this.oj().T2(it.getEnable());
            }
        };
        mutableLiveDataO1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.Ck(lVar6, obj);
            }
        });
        MutableLiveData<LocalPast24hTempAndHumidityData> mutableLiveDataI2 = oj().i2();
        final yf0.l<LocalPast24hTempAndHumidityData, pf0.j> lVar7 = new yf0.l<LocalPast24hTempAndHumidityData, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.10
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LocalPast24hTempAndHumidityData localPast24hTempAndHumidityData) {
                invoke2(localPast24hTempAndHumidityData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LocalPast24hTempAndHumidityData it) {
                TempHumidityLineChartView tempHumidityLineChartView = KasaTRVKe110DetailActivity.ai(KasaTRVKe110DetailActivity.this).f27386u4;
                kotlin.jvm.internal.j.g(it, "it");
                tempHumidityLineChartView.T(it);
                KasaTRVKe110DetailActivity.ai(KasaTRVKe110DetailActivity.this).B.S(it);
            }
        };
        mutableLiveDataI2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.Dk(lVar7, obj);
            }
        });
        LiveData<Integer> liveDataW1 = oj().W1();
        final yf0.l<Integer, pf0.j> lVar8 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.11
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
                if (num != null) {
                    KasaTRVKe110DetailActivity.this.vj(num.intValue());
                }
            }
        };
        liveDataW1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.sk(lVar8, obj);
            }
        });
        LiveData<Boolean> liveDataG2 = oj().g2();
        final yf0.l<Boolean, pf0.j> lVar9 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.12
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool.booleanValue()) {
                    qb0.a.b("ke110 debug: firstTriggerHandleTipsLiveData update valid");
                    IoTSubDevice ioTSubDevice = KasaTRVKe110DetailActivity.this.mTRVDevice;
                    if (ioTSubDevice != null) {
                        KasaTRVKe110DetailActivity.this.jj(ioTSubDevice);
                    }
                }
            }
        };
        liveDataG2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.tk(lVar9, obj);
            }
        });
        LiveData<Boolean> liveDataH1 = oj().H1();
        final yf0.l<Boolean, pf0.j> lVar10 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.13
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                KasaTRVKe110DetailActivity.this.kj();
                if (bool.booleanValue()) {
                    KasaTRVKe110DetailActivity.this.oj().b2();
                }
            }
        };
        liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.uk(lVar10, obj);
            }
        });
        LiveData<Boolean> liveDataI1 = oj().I1();
        final yf0.l<Boolean, pf0.j> lVar11 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.14

            /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$subscribeToViewModel$14$1, reason: invalid class name */
            /* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$subscribeToViewModel$14$1", f = "KasaTRVKe110DetailActivity.kt", l = {}, m = "invokeSuspend")
            static final class AnonymousClass1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
                int label;
                final /* synthetic */ KasaTRVKe110DetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
                    super(2, cVar);
                    this.this$0 = kasaTRVKe110DetailActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
                    return new AnonymousClass1(this.this$0, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    kotlin.coroutines.intrinsics.b.d();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pf0.g.b(obj);
                    qb0.a.b("ke110 debug: appControlTemp update delay valid");
                    es.c.f75379a.b(this.this$0.getMDeviceIdMD5());
                    return pf0.j.f86523a;
                }

                @Override // yf0.p
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
                    return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(KasaTRVKe110DetailActivity.this), kotlinx.coroutines.v0.a(), null, new AnonymousClass1(KasaTRVKe110DetailActivity.this, null), 2, null);
            }
        };
        liveDataI1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.vk(lVar11, obj);
            }
        });
        LiveData<ShutdownInfoBean> liveDataV2 = oj().v2();
        final yf0.l<ShutdownInfoBean, pf0.j> lVar12 = new yf0.l<ShutdownInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity.subscribeToViewModel.15
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ShutdownInfoBean shutdownInfoBean) {
                invoke2(shutdownInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ShutdownInfoBean shutdownInfoBean) {
                if (shutdownInfoBean != null) {
                    boolean enable = shutdownInfoBean.getEnable();
                    KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = KasaTRVKe110DetailActivity.this;
                    IoTSubDevice ioTSubDevice = kasaTRVKe110DetailActivity.oj().get_appLocalDeviceInfo();
                    EnumTRVState enumTRVState = EnumTRVState.SHUTDOWN;
                    if (enable != kasaTRVKe110DetailActivity.Jj(ioTSubDevice, enumTRVState)) {
                        kasaTRVKe110DetailActivity.oj().I3(enable ? kotlin.collections.q.d(enumTRVState) : kotlin.collections.r.i());
                    }
                }
            }
        };
        liveDataV2.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110DetailActivity.wk(lVar12, obj);
            }
        });
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void r0() {
    }
}
