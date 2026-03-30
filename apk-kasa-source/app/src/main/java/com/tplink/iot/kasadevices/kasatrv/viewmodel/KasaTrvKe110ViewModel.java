package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelKt;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.DeviceIdBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.DeviceIdListParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoostBeanKt;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoostGetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoostSetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.BoundTRVInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.HoldOnGetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.HoldOnSetBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.LocalPast24hTempAndHumidityData;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TempHumidityAlertMainSwitchBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.util.DeviceControlFailCounter;
import es.ScheduleRule;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.rx2.RxAwaitKt;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: KasaTrvKe110ViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u008c\u00022\u00020\u0001:\u0002\u008d\u0002B\u001d\u0012\b\u0010\u0087\u0002\u001a\u00030\u0086\u0002\u0012\b\u0010\u0089\u0002\u001a\u00030\u0088\u0002¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J\b\u0010\u0003\u001a\u00020\u0002H\u0002J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u0002H\u0002J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u0002H\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0006H\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0016\u0010!\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\b\u0010\"\u001a\u00020\u0002H\u0016J\u0006\u0010#\u001a\u00020\u0002J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020\u0002J\b\u0010'\u001a\u00020\u0002H\u0016J\u0016\u0010+\u001a\u00020$2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)J\u000e\u0010-\u001a\u00020$2\u0006\u0010,\u001a\u00020\u0006J\u000e\u0010/\u001a\u00020$2\u0006\u0010.\u001a\u00020\u0004J\u0006\u00100\u001a\u00020\u0006J\u000e\u00101\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u00103\u001a\u000202J\u000e\u00105\u001a\u00020\u00022\u0006\u00104\u001a\u000202J\u0014\u00108\u001a\u00020\u00022\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u001eJ\u000e\u00109\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010:\u001a\u00020\u0006J\u000e\u0010<\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u0006J\u000e\u0010>\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u000fJ\u0006\u0010?\u001a\u00020\u000fJ%\u0010A\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010@\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u0006\u0010C\u001a\u00020$J\u0013\u0010D\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u0006\u0010F\u001a\u00020\u0002J\u000e\u0010G\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u000fJ\u001b\u0010H\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\bH\u0010IJ\u0006\u0010J\u001a\u00020$J\u0006\u0010K\u001a\u00020\u0002J\u0006\u0010L\u001a\u00020\u000fJ\u0013\u0010M\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\bM\u0010EJ\u0006\u0010N\u001a\u00020\u0006J\u000e\u0010P\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u0006J\b\u0010Q\u001a\u0004\u0018\u00010\u0015J\u0006\u0010R\u001a\u00020\u000fJ\u0006\u0010S\u001a\u00020\u0006J\u0006\u0010T\u001a\u00020$J\f\u0010U\u001a\b\u0012\u0004\u0012\u0002020\u001eJ\u0019\u0010V\u001a\b\u0012\u0004\u0012\u0002020\u001eH\u0086@ø\u0001\u0000¢\u0006\u0004\bV\u0010EJ\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00060Z2\u0006\u0010W\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020XJ\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00060ZJ\f\u0010^\u001a\b\u0012\u0004\u0012\u00020]0ZJ\u0012\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0\u001e0_J\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000f0bJ\u0014\u0010d\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u000f0bJ\u000e\u0010g\u001a\u00020\u00022\u0006\u0010f\u001a\u00020\u001fJ\u0006\u0010h\u001a\u00020\u0006J\u0006\u0010i\u001a\u00020\u000fJ\u000e\u0010k\u001a\u00020\u00022\u0006\u0010j\u001a\u00020\u0006J\u000e\u0010m\u001a\u00020\u00022\u0006\u0010l\u001a\u00020\u000fJ\u000e\u0010o\u001a\u00020\u00022\u0006\u0010n\u001a\u00020\u000fR\u001b\u0010t\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u001b\u0010y\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010q\u001a\u0004\bw\u0010xR\u001f\u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020z8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u0017\u0010\u0082\u0001\u001a\u0002028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060_8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060z8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010|\u001a\u0005\b\u0087\u0001\u0010~R\u001e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R \u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060z8\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010|\u001a\u0005\b\u008e\u0001\u0010~R#\u0010\u0093\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u00010z8\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010|\u001a\u0005\b\u0092\u0001\u0010~R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R \u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0z8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010|\u001a\u0005\b\u0099\u0001\u0010~R#\u0010\u009e\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009b\u00010z8\u0006¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010|\u001a\u0005\b\u009d\u0001\u0010~R\u001c\u0010£\u0001\u001a\u00020\u00178\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\"\u0010¦\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010]0z8\u0006¢\u0006\u000e\n\u0005\b¤\u0001\u0010|\u001a\u0005\b¥\u0001\u0010~R \u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060z8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010|\u001a\u0005\b§\u0001\u0010~R*\u0010®\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bK\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R+\u0010²\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010©\u0001\u001a\u0006\b°\u0001\u0010«\u0001\"\u0006\b±\u0001\u0010\u00ad\u0001R'\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\br\u0010 \u0001\u001a\u0006\b³\u0001\u0010¢\u0001\"\u0006\b´\u0001\u0010µ\u0001R\u001d\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001d\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010·\u0001R\u001c\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010\u0084\u0001R\u0018\u0010½\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b1\u0010¼\u0001R\"\u0010¿\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u0089\u00018\u0006¢\u0006\u000f\n\u0005\b\u000e\u0010\u008b\u0001\u001a\u0006\b¤\u0001\u0010¾\u0001R\u001e\u0010Á\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010\u008b\u0001R \u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060z8\u0006¢\u0006\u000e\n\u0005\bÂ\u0001\u0010|\u001a\u0005\bÃ\u0001\u0010~R#\u0010É\u0001\u001a\t\u0012\u0005\u0012\u00030Å\u00010_8\u0006¢\u0006\u0010\n\u0006\bÆ\u0001\u0010\u0084\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R \u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060z8\u0006¢\u0006\u000e\n\u0005\bÊ\u0001\u0010|\u001a\u0005\bË\u0001\u0010~R\u001d\u0010Î\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170_8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010\u0084\u0001R \u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170z8\u0006¢\u0006\u000e\n\u0005\bÏ\u0001\u0010|\u001a\u0005\bÐ\u0001\u0010~R#\u0010Õ\u0001\u001a\t\u0012\u0005\u0012\u00030Ò\u00010_8\u0006¢\u0006\u0010\n\u0006\bÓ\u0001\u0010\u0084\u0001\u001a\u0006\bÔ\u0001\u0010È\u0001R\u001d\u0010×\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0_8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010\u0084\u0001R \u0010Ú\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0z8\u0006¢\u0006\u000e\n\u0005\bØ\u0001\u0010|\u001a\u0005\bÙ\u0001\u0010~R#\u0010Ý\u0001\u001a\t\u0012\u0005\u0012\u00030Û\u00010_8\u0006¢\u0006\u0010\n\u0006\bÜ\u0001\u0010\u0084\u0001\u001a\u0006\b¯\u0001\u0010È\u0001RA\u0010á\u0001\u001a-\u0012\u000f\u0012\r ß\u0001*\u0005\u0018\u00010Þ\u00010Þ\u0001 ß\u0001*\u0015\u0012\u000f\u0012\r ß\u0001*\u0005\u0018\u00010Þ\u00010Þ\u0001\u0018\u00010z0z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bà\u0001\u0010|R\u001f\u0010ä\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010â\u00010z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bã\u0001\u0010|R\u0019\u0010æ\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010¼\u0001R#\u0010é\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u0089\u00018\u0006¢\u0006\u0010\n\u0006\bç\u0001\u0010\u008b\u0001\u001a\u0006\bè\u0001\u0010¾\u0001R \u0010ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060z8\u0006¢\u0006\u000e\n\u0005\bê\u0001\u0010|\u001a\u0005\b¹\u0001\u0010~R\u001f\u0010î\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ì\u00010z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bí\u0001\u0010|R$\u0010ð\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001e0\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010\u008b\u0001R&\u0010ó\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001e0z8\u0006¢\u0006\u000e\n\u0005\bñ\u0001\u0010|\u001a\u0005\bò\u0001\u0010~R\u001d\u0010õ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060_8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010\u0084\u0001R \u0010ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060z8\u0006¢\u0006\u000e\n\u0005\bö\u0001\u0010|\u001a\u0005\b÷\u0001\u0010~R#\u0010û\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ù\u00010z8\u0006¢\u0006\u000e\n\u0005\bú\u0001\u0010|\u001a\u0005\b¶\u0001\u0010~R \u0010þ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060z8\u0006¢\u0006\u000e\n\u0005\bü\u0001\u0010|\u001a\u0005\bý\u0001\u0010~R$\u0010\u0082\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0018\u0010\u0085\u0002\u001a\u00030\u0083\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0084\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u008e\u0002"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTDetailBaseViewModel;", "Lpf0/j;", "D3", "Lcom/tplink/libtapoiotnetwork/bean/sub/params/SubDeviceInfoParams;", "deviceParams", "", "desiredHoldOn", "Lze0/f;", "A2", "(Lcom/tplink/libtapoiotnetwork/bean/sub/params/SubDeviceInfoParams;Ljava/lang/Boolean;)Lze0/f;", "holdOn", "H3", "(Ljava/lang/Boolean;)V", "p3", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "k3", "", "f2", "J3", "Les/j;", "X1", "", "deviceId", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "s2", "I2", "Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "l2", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevices", "Q2", "u0", "R2", "Lze0/a;", "L2", "K2", "x0", "temp", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "Z2", "on", "Y2", "params", "s3", "L1", "V2", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "K1", "trvDevice", "W2", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "trvStates", "I3", "U2", "J1", EnumTRVState.TRV_BOOST, "T2", "timeToEnd", "B3", "Y1", "isFirst", "h3", "(IZLkotlin/coroutines/c;)Ljava/lang/Object;", "r3", "n3", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "a2", "F3", "l3", "(ILkotlin/coroutines/c;)Ljava/lang/Object;", "q3", "b2", "Z1", "z2", "t3", "has", "E3", "q2", "e2", "J2", "x3", "y2", "m2", "useCache", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo$LoadType;", "loadType", "Lze0/q;", "D1", "F1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoundTRVInfo;", "P1", "Landroidx/lifecycle/MutableLiveData;", "Lnt/g;", "Q1", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "r2", "N2", "H2", "baseALIoTDevice", "y3", "C1", "U1", PreviewAudio.AUDIO_ENABLE, "X2", "holdOnDefaultTime", "G3", "boostDefaultTime", "C3", "P", "Lbg0/d;", "p2", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Lcom/tplink/libcommonapi/HomeRepository;", "Q", "n2", "()Lcom/tplink/libcommonapi/HomeRepository;", "mHomeRepository", "Landroidx/lifecycle/LiveData;", ExifInterface.LONGITUDE_WEST, "Landroidx/lifecycle/LiveData;", "F2", "()Landroidx/lifecycle/LiveData;", "trvDeviceLiveData", "X", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "_appLocalDeviceInfo", "Y", "Landroidx/lifecycle/MutableLiveData;", "_appChangedTempStatus", "Z", "H1", "appChangedTempStatus", "Landroidx/lifecycle/MediatorLiveData;", "p0", "Landroidx/lifecycle/MediatorLiveData;", "_appControlTemp", "b1", "I1", "appControlTemp", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "i1", ApplicationProtocolNames.HTTP_2, "frostProtectionLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/util/DeviceControlFailCounter;", "p1", "Lcom/tplink/libtpnetwork/IoTNetwork/util/DeviceControlFailCounter;", "mControlFailCounter", "v1", "W1", "controlFailCountLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ChildProtectionBean;", "x1", "V1", "childProtectionInfoLiveData", "y1", "Ljava/lang/String;", "d2", "()Ljava/lang/String;", "deviceRegion", "M1", "T1", "boundTRVDeviceListLiveData", "S1", "boundDevicesHiddenStatusLiveData", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getMBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "setMBaseALIoTDevice", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "i2", "o2", "setMParentDevice", "mParentDevice", "c2", "setDeviceId", "(Ljava/lang/String;)V", "v2", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mRemoveChildEvent", "x2", "mUnbindTrvEvent", "_deviceInfoRefreshDone", "I", "cachedBindTrvNum", "()Landroidx/lifecycle/MediatorLiveData;", "bindTrvNum", "v3", "_firstTriggerHandleTipsLiveData", "m4", "g2", "firstTriggerHandleTipsLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoostGetBean;", "n4", "O1", "()Landroidx/lifecycle/MutableLiveData;", "boostInfoLiveData", "o4", "getTrvBoostStatus", "trvBoostStatus", "p4", "_boostCountdownStr", "q4", "N1", "boostCountdownStr", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/HoldOnGetBean;", "r4", "k2", "holdOnInfoLiveData", "s4", "_holdOnCountdownRestTime", "t4", "j2", "holdOnCountdownRestTime", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/LocalPast24hTempAndHumidityData;", "u4", "historyDataEventLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TempHumidityAlertMainSwitchBean;", "kotlin.jvm.PlatformType", "v4", "_tempHumidityAlertMainSwitchLiveData", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "w4", "smartControlScheduleInfoLiveData", "x4", "cachedSmartControlImageRes", "y4", "w2", "smartControlImgRes", "z4", "smartControlOn", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "A4", "scheduleRulesLiveData", "B4", "_scheduleRuleListLivaData", "C4", "t2", "scheduleRuleListLivaData", "D4", "_hasNextDifferentSchedule", "E4", "u2", "showSmartControlScheduleInfo", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "F4", "shutdownInfoBean", "G4", "G2", "trvDeviceSummerModeStatus", "", "H4", "Ljava/util/Map;", "subDeviceRepositoryCache", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "()Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "mThingBaseRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "I4", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTrvKe110ViewModel extends IoTDetailBaseViewModel {

    /* JADX INFO: renamed from: A4, reason: from kotlin metadata */
    private final LiveData<SmartControlScheduleRules> scheduleRulesLiveData;

    /* JADX INFO: renamed from: B4, reason: from kotlin metadata */
    private final MediatorLiveData<List<ScheduleRule>> _scheduleRuleListLivaData;

    /* JADX INFO: renamed from: C4, reason: from kotlin metadata */
    private final LiveData<List<ScheduleRule>> scheduleRuleListLivaData;

    /* JADX INFO: renamed from: D4, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> _hasNextDifferentSchedule;

    /* JADX INFO: renamed from: E4, reason: from kotlin metadata */
    private final LiveData<Boolean> showSmartControlScheduleInfo;

    /* JADX INFO: renamed from: F4, reason: from kotlin metadata */
    private final LiveData<ShutdownInfoBean> shutdownInfoBean;

    /* JADX INFO: renamed from: G4, reason: from kotlin metadata */
    private final LiveData<Boolean> trvDeviceSummerModeStatus;

    /* JADX INFO: renamed from: H4, reason: from kotlin metadata */
    private final Map<String, TRVRepository> subDeviceRepositoryCache;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final LiveData<BoundTRVInfo> boundTRVDeviceListLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final bg0.d mTRVRepository;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final bg0.d mHomeRepository;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final LiveData<Boolean> boundDevicesHiddenStatusLiveData;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private int cachedBindTrvNum;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<IoTSubDevice> trvDeviceLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final IoTSubDevice _appLocalDeviceInfo;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> _appChangedTempStatus;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<Boolean> appChangedTempStatus;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> appControlTemp;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FrostProtectionBean> frostProtectionLiveData;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mParentDevice;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> firstTriggerHandleTipsLiveData;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<BoostGetBean> boostInfoLiveData;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> trvBoostStatus;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> _appControlTemp;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final DeviceControlFailCounter mControlFailCounter;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<String> bindTrvNum;

    /* JADX INFO: renamed from: p4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> _boostCountdownStr;

    /* JADX INFO: renamed from: q4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> boostCountdownStr;

    /* JADX INFO: renamed from: r4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<HoldOnGetBean> holdOnInfoLiveData;

    /* JADX INFO: renamed from: s4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> _holdOnCountdownRestTime;

    /* JADX INFO: renamed from: t4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> holdOnCountdownRestTime;

    /* JADX INFO: renamed from: u4, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<LocalPast24hTempAndHumidityData> historyDataEventLiveData;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> controlFailCountLiveData;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Integer> mRemoveChildEvent;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> _firstTriggerHandleTipsLiveData;

    /* JADX INFO: renamed from: v4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<TempHumidityAlertMainSwitchBean> _tempHumidityAlertMainSwitchLiveData;

    /* JADX INFO: renamed from: w4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartControlScheduleInfo> smartControlScheduleInfoLiveData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ChildProtectionBean> childProtectionInfoLiveData;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Integer> mUnbindTrvEvent;

    /* JADX INFO: renamed from: x4, reason: collision with root package name and from kotlin metadata */
    private int cachedSmartControlImageRes;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final String deviceRegion;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> _deviceInfoRefreshDone;

    /* JADX INFO: renamed from: y4, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Integer> smartControlImgRes;

    /* JADX INFO: renamed from: z4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> smartControlOn;
    static final /* synthetic */ fg0.j<Object>[] J4 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(KasaTrvKe110ViewModel.class, "mTRVRepository", "getMTRVRepository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(KasaTrvKe110ViewModel.class, "mHomeRepository", "getMHomeRepository()Lcom/tplink/libcommonapi/HomeRepository;", 0))};

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, HomeRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final HomeRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libcommonapi.HomeRepository, java.lang.Object, s7.a] */
        public b() {
            ?? A = s7.b.a(u10.a.g(), HomeRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(TPAppCloudC…text(), REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HomeRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/viewmodel/KasaTrvKe110ViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, TRVRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TRVRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.TRVRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, TRVRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TRVRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaTrvKe110ViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mTRVRepository = new c(iotDeviceContext);
        this.mHomeRepository = new b();
        LiveData<IoTSubDevice> map = Transformations.map(M(), new Function() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.z
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return KasaTrvKe110ViewModel.v3((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ce as? IoTSubDevice\n    }");
        this.trvDeviceLiveData = map;
        this._appLocalDeviceInfo = new IoTSubDevice();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._appChangedTempStatus = mutableLiveData;
        this.appChangedTempStatus = mutableLiveData;
        final MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$_appControlTemp$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                mediatorLiveData.postValue(Boolean.TRUE);
            }
        };
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.i1(lVar, obj);
            }
        });
        this._appControlTemp = mediatorLiveData;
        this.appControlTemp = mediatorLiveData;
        this.frostProtectionLiveData = p2().g7();
        DeviceControlFailCounter deviceControlFailCounter = new DeviceControlFailCounter();
        this.mControlFailCounter = deviceControlFailCounter;
        this.controlFailCountLiveData = deviceControlFailCounter.i();
        this.childProtectionInfoLiveData = p2().P6();
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        String deviceRegion = ioTDevice != null ? ioTDevice.getDeviceRegion() : null;
        this.deviceRegion = deviceRegion == null ? "" : deviceRegion;
        MutableLiveData<BoundTRVInfo> mutableLiveDataK6 = p2().K6();
        this.boundTRVDeviceListLiveData = mutableLiveDataK6;
        this.boundDevicesHiddenStatusLiveData = p2().G6();
        this.mBaseALIoTDevice = iotDeviceContext.getIoTDevice();
        this.deviceId = "";
        this.mRemoveChildEvent = new SingleLiveEvent<>();
        this.mUnbindTrvEvent = new SingleLiveEvent<>();
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData2.setValue(bool);
        this._deviceInfoRefreshDone = mutableLiveData2;
        this.cachedBindTrvNum = r10.d.H0().d(getMDeviceIdMD5() + "cached_bind_trv_num", 0);
        final MediatorLiveData<String> mediatorLiveData2 = new MediatorLiveData<>();
        mediatorLiveData2.setValue(String.valueOf(this.cachedBindTrvNum));
        final yf0.l<BoundTRVInfo, pf0.j> lVar2 = new yf0.l<BoundTRVInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$bindTrvNum$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BoundTRVInfo boundTRVInfo) {
                invoke2(boundTRVInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BoundTRVInfo boundTRVInfo) {
                if (boundTRVInfo != null) {
                    KasaTrvKe110ViewModel kasaTrvKe110ViewModel = this.this$0;
                    MediatorLiveData<String> mediatorLiveData3 = mediatorLiveData2;
                    List<String> boundDeviceList = boundTRVInfo.getBoundDeviceList();
                    int size = boundDeviceList != null ? boundDeviceList.size() : 0;
                    if (size != kasaTrvKe110ViewModel.cachedBindTrvNum) {
                        kasaTrvKe110ViewModel.cachedBindTrvNum = size;
                        mediatorLiveData3.setValue(String.valueOf(size));
                        kotlinx.coroutines.l.d(ViewModelKt.getViewModelScope(kasaTrvKe110ViewModel), v0.b(), null, new KasaTrvKe110ViewModel$bindTrvNum$1$1$1$1(kasaTrvKe110ViewModel, size, null), 2, null);
                    }
                }
            }
        };
        mediatorLiveData2.addSource(mutableLiveDataK6, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.B1(lVar2, obj);
            }
        });
        this.bindTrvNum = mediatorLiveData2;
        MediatorLiveData<Boolean> mediatorLiveData3 = new MediatorLiveData<>();
        mediatorLiveData3.setValue(bool);
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$_firstTriggerHandleTipsLiveData$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                invoke2(bool2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool2) {
                this.this$0.D3();
            }
        };
        mediatorLiveData3.addSource(mutableLiveData2, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.j1(lVar3, obj);
            }
        });
        final yf0.l<String, pf0.j> lVar4 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$_firstTriggerHandleTipsLiveData$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                qb0.a.b("ke110 debug: bindTrvNum update");
                this.this$0.D3();
            }
        };
        mediatorLiveData3.addSource(mediatorLiveData2, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.k1(lVar4, obj);
            }
        });
        this._firstTriggerHandleTipsLiveData = mediatorLiveData3;
        this.firstTriggerHandleTipsLiveData = mediatorLiveData3;
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice != null) {
            if (baseALIoTDevice.isSubDevice()) {
                this.mParentDevice = W().s1(baseALIoTDevice.getParentDeviceIDMD5());
            }
            String deviceId = baseALIoTDevice.getDeviceId();
            kotlin.jvm.internal.j.g(deviceId, "it.deviceId");
            this.deviceId = deviceId;
        }
        this.boostInfoLiveData = p2().F6();
        LiveData<Boolean> map2 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.e
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return KasaTrvKe110ViewModel.u3((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…ce)?.boost ?: false\n    }");
        this.trvBoostStatus = map2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this._boostCountdownStr = mutableLiveData3;
        this.boostCountdownStr = mutableLiveData3;
        MutableLiveData<HoldOnGetBean> mutableLiveDataK7 = p2().k7();
        this.holdOnInfoLiveData = mutableLiveDataK7;
        MutableLiveData<Integer> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(1800);
        this._holdOnCountdownRestTime = mutableLiveData4;
        this.holdOnCountdownRestTime = mutableLiveData4;
        this.historyDataEventLiveData = p2().w7();
        this._tempHumidityAlertMainSwitchLiveData = p2().S1();
        LiveData<SmartControlScheduleInfo> liveDataH8 = p2().h8();
        this.smartControlScheduleInfoLiveData = liveDataH8;
        this.cachedSmartControlImageRes = r10.d.H0().d(getMDeviceIdMD5() + "cached_smart_control_image_res", R.drawable.ic_light_smart);
        final MediatorLiveData<Integer> mediatorLiveData4 = new MediatorLiveData<>();
        mediatorLiveData4.setValue(Integer.valueOf(this.cachedSmartControlImageRes));
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar5 = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$smartControlImgRes$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                if (smartControlScheduleInfo != null) {
                    KasaTrvKe110ViewModel kasaTrvKe110ViewModel = this.this$0;
                    MediatorLiveData<Integer> mediatorLiveData5 = mediatorLiveData4;
                    int i11 = kotlin.jvm.internal.j.c(smartControlScheduleInfo.getEnable(), Boolean.TRUE) ? R.drawable.ic_kasa_ke110_smart_control_on : R.drawable.ic_light_smart;
                    if (i11 != kasaTrvKe110ViewModel.cachedSmartControlImageRes) {
                        kasaTrvKe110ViewModel.cachedSmartControlImageRes = i11;
                        mediatorLiveData5.setValue(Integer.valueOf(i11));
                        kotlinx.coroutines.l.d(ViewModelKt.getViewModelScope(kasaTrvKe110ViewModel), v0.b(), null, new KasaTrvKe110ViewModel$smartControlImgRes$1$1$1$1(kasaTrvKe110ViewModel, i11, null), 2, null);
                    }
                }
            }
        };
        mediatorLiveData4.addSource(liveDataH8, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.f3(lVar5, obj);
            }
        });
        this.smartControlImgRes = mediatorLiveData4;
        LiveData<Boolean> map3 = Transformations.map(liveDataH8, new Function() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.g
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return KasaTrvKe110ViewModel.g3((SmartControlScheduleInfo) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(smartControlSchedule….enable == true\n        }");
        this.smartControlOn = map3;
        LiveData<SmartControlScheduleRules> liveDataN7 = p2().N7();
        this.scheduleRulesLiveData = liveDataN7;
        final MediatorLiveData<List<ScheduleRule>> mediatorLiveData5 = new MediatorLiveData<>();
        kotlinx.coroutines.l.d(ViewModelKt.getViewModelScope(this), v0.a(), null, new KasaTrvKe110ViewModel$_scheduleRuleListLivaData$1$1(mediatorLiveData5, this, null), 2, null);
        final yf0.l<SmartControlScheduleRules, pf0.j> lVar6 = new yf0.l<SmartControlScheduleRules, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$_scheduleRuleListLivaData$1$2

            /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$_scheduleRuleListLivaData$1$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: KasaTrvKe110ViewModel.kt */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            @kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$_scheduleRuleListLivaData$1$2$1", f = "KasaTrvKe110ViewModel.kt", l = {}, m = "invokeSuspend")
            static final class AnonymousClass1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
                final /* synthetic */ SmartControlScheduleRules $scheduleRules;
                final /* synthetic */ MediatorLiveData<List<ScheduleRule>> $this_apply;
                int label;
                final /* synthetic */ KasaTrvKe110ViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(SmartControlScheduleRules smartControlScheduleRules, MediatorLiveData<List<ScheduleRule>> mediatorLiveData, KasaTrvKe110ViewModel kasaTrvKe110ViewModel, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
                    super(2, cVar);
                    this.$scheduleRules = smartControlScheduleRules;
                    this.$this_apply = mediatorLiveData;
                    this.this$0 = kasaTrvKe110ViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
                    return new AnonymousClass1(this.$scheduleRules, this.$this_apply, this.this$0, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    kotlin.coroutines.intrinsics.b.d();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pf0.g.b(obj);
                    List<ScheduleRule> listI = es.k.i(this.$scheduleRules);
                    this.$this_apply.postValue(listI);
                    es.k.p(listI, this.this$0.getMDeviceIdMD5());
                    return pf0.j.f86523a;
                }

                @Override // yf0.p
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
                    return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleRules smartControlScheduleRules) {
                invoke2(smartControlScheduleRules);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleRules smartControlScheduleRules) {
                if (smartControlScheduleRules != null) {
                    kotlinx.coroutines.l.d(ViewModelKt.getViewModelScope(this.this$0), v0.a(), null, new AnonymousClass1(smartControlScheduleRules, mediatorLiveData5, this.this$0, null), 2, null);
                }
            }
        };
        mediatorLiveData5.addSource(liveDataN7, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.l1(lVar6, obj);
            }
        });
        this._scheduleRuleListLivaData = mediatorLiveData5;
        this.scheduleRuleListLivaData = mediatorLiveData5;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(bool);
        this._hasNextDifferentSchedule = mutableLiveData5;
        MediatorLiveData mediatorLiveData6 = new MediatorLiveData();
        final yf0.l<Boolean, pf0.j> lVar7 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$showSmartControlScheduleInfo$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                invoke2(bool2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool2) {
                this.this$0.J3();
            }
        };
        mediatorLiveData6.addSource(map3, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.b3(lVar7, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar8 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$showSmartControlScheduleInfo$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                invoke2(bool2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool2) {
                this.this$0.J3();
            }
        };
        mediatorLiveData6.addSource(map2, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.c3(lVar8, obj);
            }
        });
        final yf0.l<HoldOnGetBean, pf0.j> lVar9 = new yf0.l<HoldOnGetBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$showSmartControlScheduleInfo$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(HoldOnGetBean holdOnGetBean) {
                invoke2(holdOnGetBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HoldOnGetBean holdOnGetBean) {
                this.this$0.J3();
            }
        };
        mediatorLiveData6.addSource(mutableLiveDataK7, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.d3(lVar9, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar10 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$showSmartControlScheduleInfo$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                invoke2(bool2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool2) {
                this.this$0.J3();
            }
        };
        mediatorLiveData6.addSource(mutableLiveData5, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.e3(lVar10, obj);
            }
        });
        this.showSmartControlScheduleInfo = mediatorLiveData6;
        this.shutdownInfoBean = p2().V7();
        LiveData<Boolean> map4 = Transformations.map(M(), new Function() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.d0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return KasaTrvKe110ViewModel.w3((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map4, "map(alIoTDeviceLiveData)….SHUTDOWN) ?: false\n    }");
        this.trvDeviceSummerModeStatus = map4;
        this.subDeviceRepositoryCache = new LinkedHashMap();
    }

    private final ze0.f A2(final SubDeviceInfoParams deviceParams, final Boolean desiredHoldOn) {
        final SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTargetTemp(Integer.valueOf(this._appLocalDeviceInfo.getTargetTemp()));
        subDeviceInfoParams.setFrostProtectionOn(Boolean.valueOf(this._appLocalDeviceInfo.isFrostProtectionOn()));
        subDeviceInfoParams.setBoost(Boolean.valueOf(this._appLocalDeviceInfo.getBoost()));
        return new ze0.f() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.a
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return KasaTrvKe110ViewModel.B2(this.f44231a, deviceParams, desiredHoldOn, subDeviceInfoParams, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e B2(final KasaTrvKe110ViewModel this$0, final SubDeviceInfoParams deviceParams, final Boolean bool, final SubDeviceInfoParams oldDeviceParams, ze0.a completable) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceParams, "$deviceParams");
        kotlin.jvm.internal.j.h(oldDeviceParams, "$oldDeviceParams");
        kotlin.jvm.internal.j.h(completable, "completable");
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$getTempControlCompletableTransformer$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.U2(deviceParams);
                this.this$0._appControlTemp.postValue(Boolean.TRUE);
                qb0.a.b("setTempControlOn doOnSubscribe");
            }
        };
        ze0.a aVarL = completable.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.p
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTrvKe110ViewModel.C2(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.q
            @Override // df0.a
            public final void run() {
                KasaTrvKe110ViewModel.D2(this.f44265a, bool, deviceParams, oldDeviceParams);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$getTempControlCompletableTransformer$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.U2(oldDeviceParams);
                qb0.a.b("setTempControlOn doOnError");
            }
        };
        return aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.r
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTrvKe110ViewModel.E2(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D2(KasaTrvKe110ViewModel this$0, Boolean bool, SubDeviceInfoParams deviceParams, SubDeviceInfoParams oldDeviceParams) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceParams, "$deviceParams");
        kotlin.jvm.internal.j.h(oldDeviceParams, "$oldDeviceParams");
        qb0.a.b("setTempControlOn doOnComplete");
        this$0.H3(bool);
        Boolean frostProtectionOn = deviceParams.getFrostProtectionOn();
        Boolean bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.j.c(frostProtectionOn, bool2) && kotlin.jvm.internal.j.c(oldDeviceParams.getBoost(), bool2)) {
            this$0.a2();
        }
        this$0._appChangedTempStatus.postValue(bool2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D3() {
        qb0.a.b("ke110 debug: firstTriggerHandleTipsLiveData update");
        MediatorLiveData<Boolean> mediatorLiveData = this._firstTriggerHandleTipsLiveData;
        Boolean value = this._deviceInfoRefreshDone.getValue();
        Boolean bool = Boolean.TRUE;
        mediatorLiveData.setValue(Boolean.valueOf(kotlin.jvm.internal.j.c(value, bool)));
        if (kotlin.jvm.internal.j.c(this._firstTriggerHandleTipsLiveData.getValue(), bool)) {
            this._firstTriggerHandleTipsLiveData.removeSource(this._deviceInfoRefreshDone);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean E1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean G1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final void H3(Boolean holdOn) {
        if (holdOn != null) {
            V2(holdOn.booleanValue());
            if (holdOn.booleanValue()) {
                k3(Z1());
            } else {
                p2().y9(new HoldOnGetBean(holdOn.booleanValue(), 0, 0L));
            }
        }
    }

    private final boolean I2() {
        BaseALIoTDevice baseALIoTDevice = this.mParentDevice;
        return baseALIoTDevice != null && baseALIoTDevice.isHub();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J3() {
        Boolean value = this.smartControlOn.getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        boolean zBooleanValue = value.booleanValue();
        Boolean value2 = this.trvBoostStatus.getValue();
        if (value2 == null) {
            value2 = Boolean.FALSE;
        }
        boolean zBooleanValue2 = value2.booleanValue();
        HoldOnGetBean value3 = this.holdOnInfoLiveData.getValue();
        boolean z11 = false;
        boolean enable = value3 != null ? value3.getEnable() : false;
        Boolean value4 = this._hasNextDifferentSchedule.getValue();
        if (value4 == null) {
            value4 = Boolean.FALSE;
        }
        boolean zBooleanValue3 = value4.booleanValue();
        if (zBooleanValue && !zBooleanValue2 && (enable || zBooleanValue3)) {
            z11 = true;
        }
        LiveData<Boolean> liveData = this.showSmartControlScheduleInfo;
        kotlin.jvm.internal.j.f(liveData, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<kotlin.Boolean>");
        ((MediatorLiveData) liveData).setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(KasaTrvKe110ViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0._deviceInfoRefreshDone.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(KasaTrvKe110ViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mRemoveChildEvent.postValue(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q2(List<? extends BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends BaseALIoTDevice> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new DeviceIdBean(it.next().getDeviceId()));
        }
        l2().Y2(new DeviceIdListParams(arrayList)).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List R1(BoundTRVInfo boundTRVInfo) {
        ArrayList arrayList = new ArrayList();
        if ((boundTRVInfo != null ? boundTRVInfo.getBoundDeviceList() : null) != null) {
            kotlin.jvm.internal.j.e(boundTRVInfo.getBoundDeviceList());
            if (!r1.isEmpty()) {
                List<String> boundDeviceList = boundTRVInfo.getBoundDeviceList();
                kotlin.jvm.internal.j.e(boundDeviceList);
                Iterator<String> it = boundDeviceList.iterator();
                while (it.hasNext()) {
                    BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
                    if (baseALIoTDeviceW0 != null) {
                        LocalDeviceBean localDeviceBean = new LocalDeviceBean(baseALIoTDeviceW0);
                        localDeviceBean.z(false);
                        arrayList.add(localDeviceBean);
                    }
                }
            }
        }
        com.tplink.iot.viewmodel.home.j.h(arrayList);
        return new ArrayList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ScheduleRule X1() {
        List<ScheduleRule> value = this._scheduleRuleListLivaData.getValue();
        if (value != null) {
            return es.k.d(value, this.deviceRegion);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final long f2(int duration) {
        if (duration == 0 || duration == 999) {
            return 0L;
        }
        return BoostBeanKt.getEndTimeFromDuration(duration * 60);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g3(SmartControlScheduleInfo smartControlScheduleInfo) {
        return Boolean.valueOf(smartControlScheduleInfo != null ? kotlin.jvm.internal.j.c(smartControlScheduleInfo.getEnable(), Boolean.TRUE) : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static /* synthetic */ Object i3(KasaTrvKe110ViewModel kasaTrvKe110ViewModel, int i11, boolean z11, kotlin.coroutines.c cVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        return kasaTrvKe110ViewModel.h3(i11, z11, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j3(int i11, KasaTrvKe110ViewModel this$0, boolean z11, SubDeviceInfoParams deviceParams) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceParams, "$deviceParams");
        this$0.p2().w9(new BoostGetBean(true, i11, BoostBeanKt.getEndTimeFromDuration(i11)));
        if (z11) {
            this$0.p2().y9(new HoldOnGetBean(false, -1, -1L));
            this$0._appChangedTempStatus.postValue(Boolean.FALSE);
        }
        this$0.U2(deviceParams);
        this$0.a2();
        this$0.p2().x9(deviceParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void k3(int i11) {
        p2().y9(new HoldOnGetBean(true, i11, f2(i11)));
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setHoldOn(Boolean.TRUE);
        p2().x9(subDeviceInfoParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final HubRepository l2() {
        BaseALIoTDevice baseALIoTDevice = this.mParentDevice;
        String deviceIdMD5 = baseALIoTDevice != null ? baseALIoTDevice.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, HubRepository.class);
        kotlin.jvm.internal.j.g(bVarH, "createThing(mParentDevic…ubRepository::class.java)");
        return (HubRepository) bVarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m3(KasaTrvKe110ViewModel this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.V2(true);
        this$0.k3(i11);
        this$0.b2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeRepository n2() {
        return (HomeRepository) this.mHomeRepository.getValue(this, J4[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(KasaTrvKe110ViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.p3();
        if (kotlin.jvm.internal.j.c(this$0.smartControlOn.getValue(), Boolean.TRUE)) {
            this$0.q3().C();
        } else {
            this$0.L2().C();
            this$0._appChangedTempStatus.postValue(Boolean.FALSE);
        }
    }

    private final TRVRepository p2() {
        return (TRVRepository) this.mTRVRepository.getValue(this, J4[0]);
    }

    private final void p3() {
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setBoost(Boolean.FALSE);
        T2(false);
        p2().x9(subDeviceInfoParams);
        p2().w9(new BoostGetBean(false, 0, 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVRepository s2(String deviceId) {
        Map<String, TRVRepository> map = this.subDeviceRepositoryCache;
        TRVRepository tRVRepository = map.get(deviceId);
        if (tRVRepository == null) {
            com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(ac0.a.h(deviceId), TRVRepository.class);
            kotlin.jvm.internal.j.g(bVarH, "createThing(deviceIdMD5,…RVRepository::class.java)");
            tRVRepository = (TRVRepository) bVarH;
            map.put(deviceId, tRVRepository);
        }
        return tRVRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean u3(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        return Boolean.valueOf(ioTSubDevice != null ? ioTSubDevice.getBoost() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice v3(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w3(BaseALIoTDevice baseALIoTDevice) {
        List<EnumTRVState> trvStates;
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        return Boolean.valueOf((ioTSubDevice == null || (trvStates = ioTSubDevice.getTrvStates()) == null) ? false : trvStates.contains(EnumTRVState.SHUTDOWN));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z3(KasaTrvKe110ViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mUnbindTrvEvent.postValue(1);
    }

    public final void B3(int i11) {
        this._boostCountdownStr.setValue(es.n.i(i11));
    }

    public final boolean C1() {
        List<BaseALIoTDevice> value = W().Q0().getValue();
        BoundTRVInfo value2 = this.boundTRVDeviceListLiveData.getValue();
        List<String> boundDeviceList = value2 != null ? value2.getBoundDeviceList() : null;
        List<BaseALIoTDevice> list = value;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (BaseALIoTDevice baseALIoTDevice : value) {
            String parentDeviceIDMD5 = baseALIoTDevice.getParentDeviceIDMD5();
            BaseALIoTDevice baseALIoTDevice2 = this.mParentDevice;
            if (TextUtils.equals(parentDeviceIDMD5, baseALIoTDevice2 != null ? baseALIoTDevice2.getDeviceIdMD5() : null) && es.g.e(baseALIoTDevice)) {
                List<String> list2 = boundDeviceList;
                if ((list2 == null || list2.isEmpty()) || !boundDeviceList.contains(baseALIoTDevice.getDeviceId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void C3(int i11) {
        p2().S8(i11).C();
    }

    public final ze0.q<Boolean> D1(boolean useCache, DeviceLoadInfo.LoadType loadType) {
        kotlin.jvm.internal.j.h(loadType, "loadType");
        final List<BaseALIoTDevice> value = W().Q0().getValue();
        if (!I2()) {
            ze0.q<Boolean> qVarH0 = ze0.q.h0(Boolean.TRUE);
            kotlin.jvm.internal.j.g(qVarH0, "just(true)");
            return qVarH0;
        }
        LoadInfoBean value2 = l2().j2().getValue();
        if (value2 != null && useCache) {
            ze0.q<Boolean> qVarH02 = ze0.q.h0(Boolean.valueOf(com.tplink.iot.Utils.iot.v.b(this.mParentDevice, value2, value)));
            kotlin.jvm.internal.j.g(qVarH02, "{\n                val re…st(reached)\n            }");
            return qVarH02;
        }
        ze0.q<LoadInfoBean> qVarH2 = l2().h2();
        final yf0.l<LoadInfoBean, Boolean> lVar = new yf0.l<LoadInfoBean, Boolean>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$checkIfReachedHubMaxSubDeviceCount$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(LoadInfoBean loadInfoBean) {
                kotlin.jvm.internal.j.h(loadInfoBean, "loadInfoBean");
                return Boolean.valueOf(com.tplink.iot.Utils.iot.v.b(this.this$0.getMParentDevice(), loadInfoBean, value));
            }
        };
        ze0.q qVarI0 = qVarH2.i0(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaTrvKe110ViewModel.E1(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun checkIfReachedHubMax…servable.just(true)\n    }");
        return qVarI0;
    }

    public final void E3(boolean z11) {
        this._hasNextDifferentSchedule.setValue(Boolean.valueOf(z11));
    }

    public final ze0.q<Boolean> F1() {
        if (!I2()) {
            ze0.q<Boolean> qVarH0 = ze0.q.h0(Boolean.FALSE);
            kotlin.jvm.internal.j.g(qVarH0, "{\n            Observable.just(false)\n        }");
            return qVarH0;
        }
        ze0.q<ThingFirmware> firmwareLatestInfo = l2().getFirmwareLatestInfo();
        final KasaTrvKe110ViewModel$checkNeedToUpgradeHub$1 kasaTrvKe110ViewModel$checkNeedToUpgradeHub$1 = new yf0.l<ThingFirmware, Boolean>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$checkNeedToUpgradeHub$1
            @Override // yf0.l
            public final Boolean invoke(ThingFirmware obj) {
                kotlin.jvm.internal.j.h(obj, "obj");
                return Boolean.valueOf(obj.isNeedToUpgrade());
            }
        };
        ze0.q<Boolean> qVarT0 = firmwareLatestInfo.i0(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaTrvKe110ViewModel.G1(kasaTrvKe110ViewModel$checkNeedToUpgradeHub$1, obj);
            }
        }).t0(Boolean.FALSE);
        kotlin.jvm.internal.j.g(qVarT0, "{\n            getHubRepo…turnItem(false)\n        }");
        return qVarT0;
    }

    public final LiveData<IoTSubDevice> F2() {
        return this.trvDeviceLiveData;
    }

    public final void F3(int i11) {
        this._holdOnCountdownRestTime.setValue(Integer.valueOf(i11));
    }

    public final LiveData<Boolean> G2() {
        return this.trvDeviceSummerModeStatus;
    }

    public final void G3(int i11) {
        p2().v9(i11).C();
    }

    public final LiveData<Boolean> H1() {
        return this.appChangedTempStatus;
    }

    public final SingleLiveEvent<Integer> H2() {
        return this.mUnbindTrvEvent;
    }

    public final LiveData<Boolean> I1() {
        return this.appControlTemp;
    }

    public final void I3(List<? extends EnumTRVState> trvStates) {
        kotlin.jvm.internal.j.h(trvStates, "trvStates");
        this._appLocalDeviceInfo.setTrvStates(trvStates);
    }

    public final boolean J1() {
        return this._appLocalDeviceInfo.getBoost();
    }

    public final boolean J2() {
        return kotlin.jvm.internal.j.c(this.trvDeviceSummerModeStatus.getValue(), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: K1, reason: from getter */
    public final IoTSubDevice get_appLocalDeviceInfo() {
        return this._appLocalDeviceInfo;
    }

    public final void K2() {
        p2().W7().L0();
        p2().d7().L0();
        p2().M6().L0();
        p2().H6().L0();
        p2().Q1().L0();
        b2();
        a2();
    }

    public final boolean L1() {
        return this._appLocalDeviceInfo.getHoldOn();
    }

    public final ze0.a L2() {
        ze0.a aVarB0 = p2().getDeviceRunningInfo().b0();
        kotlin.jvm.internal.j.g(aVarB0, "mTRVRepository.getDevice…ngInfo().ignoreElements()");
        return aVarB0;
    }

    public final MediatorLiveData<String> M1() {
        return this.bindTrvNum;
    }

    public final LiveData<String> N1() {
        return this.boostCountdownStr;
    }

    public final void N2(final List<? extends BaseALIoTDevice> baseALIoTDevices) {
        kotlin.jvm.internal.j.h(baseALIoTDevices, "baseALIoTDevices");
        ze0.q qVarH0 = ze0.q.h0(Boolean.TRUE);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$removeChildDeviceList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.mRemoveChildEvent.postValue(0);
                this.this$0.n2().p(baseALIoTDevices);
                this.this$0.Q2(baseALIoTDevices);
            }
        };
        qVarH0.H(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.v
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTrvKe110ViewModel.O2(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.x
            @Override // df0.a
            public final void run() {
                KasaTrvKe110ViewModel.P2(this.f44275a);
            }
        }).R0(jf0.a.c()).L0();
    }

    public final MutableLiveData<BoostGetBean> O1() {
        return this.boostInfoLiveData;
    }

    public final ze0.q<BoundTRVInfo> P1() {
        return p2().H6();
    }

    public final MutableLiveData<List<nt.g>> Q1() {
        LiveData map = Transformations.map(this.boundTRVDeviceListLiveData, new Function() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.n
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return KasaTrvKe110ViewModel.R1((BoundTRVInfo) obj);
            }
        });
        kotlin.jvm.internal.j.f(map, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.collections.List<com.tplink.iot.model.home.HomeBaseBean>>");
        return (MutableLiveData) map;
    }

    public final void R2() {
        this._deviceInfoRefreshDone.setValue(Boolean.FALSE);
        this._firstTriggerHandleTipsLiveData.removeSource(this._deviceInfoRefreshDone);
        MediatorLiveData<Boolean> mediatorLiveData = this._firstTriggerHandleTipsLiveData;
        MutableLiveData<Boolean> mutableLiveData = this._deviceInfoRefreshDone;
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$resetRefreshTriggerHandleTips$1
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
                this.this$0.D3();
            }
        };
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.S2(lVar, obj);
            }
        });
    }

    public final LiveData<Boolean> S1() {
        return this.boundDevicesHiddenStatusLiveData;
    }

    public final LiveData<BoundTRVInfo> T1() {
        return this.boundTRVDeviceListLiveData;
    }

    public final void T2(boolean z11) {
        this._appLocalDeviceInfo.setBoost(z11);
    }

    public final int U1() {
        List<String> boundDeviceList;
        BoundTRVInfo value = this.boundTRVDeviceListLiveData.getValue();
        if (value == null || (boundDeviceList = value.getBoundDeviceList()) == null) {
            return 0;
        }
        return boundDeviceList.size();
    }

    public final void U2(SubDeviceInfoParams deviceParams) {
        kotlin.jvm.internal.j.h(deviceParams, "deviceParams");
        Integer targetTemp = deviceParams.getTargetTemp();
        if (targetTemp != null) {
            this._appLocalDeviceInfo.setTargetTemp(targetTemp.intValue());
        }
        Boolean frostProtectionOn = deviceParams.getFrostProtectionOn();
        if (frostProtectionOn != null) {
            this._appLocalDeviceInfo.setFrostProtectionOn(frostProtectionOn.booleanValue());
        }
        Boolean boost = deviceParams.getBoost();
        if (boost != null) {
            this._appLocalDeviceInfo.setBoost(boost.booleanValue());
        }
        Boolean holdOn = deviceParams.getHoldOn();
        if (holdOn != null) {
            this._appLocalDeviceInfo.setHoldOn(holdOn.booleanValue());
        }
    }

    public final LiveData<ChildProtectionBean> V1() {
        return this.childProtectionInfoLiveData;
    }

    public final void V2(boolean z11) {
        this._appLocalDeviceInfo.setHoldOn(z11);
    }

    public final LiveData<Integer> W1() {
        return this.controlFailCountLiveData;
    }

    public final void W2(IoTSubDevice trvDevice) {
        kotlin.jvm.internal.j.h(trvDevice, "trvDevice");
        this._appLocalDeviceInfo.setTargetTemp(trvDevice.getTargetTemp());
        this._appLocalDeviceInfo.setFrostProtectionOn(trvDevice.isFrostProtectionOn());
        this._appLocalDeviceInfo.setTrvStates(trvDevice.getTrvStates());
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    /* JADX INFO: renamed from: X */
    public ThingBaseRepository getMThingBaseRepository() {
        return p2();
    }

    public final void X2(boolean z11) {
        p2().T8(z11).C();
    }

    public final int Y1() {
        Integer defaultBoostTime;
        IoTSubDevice value = this.trvDeviceLiveData.getValue();
        if (value != null && (defaultBoostTime = value.getDefaultBoostTime()) != null) {
            if (!(defaultBoostTime.intValue() != 0)) {
                defaultBoostTime = null;
            }
            if (defaultBoostTime != null) {
                return defaultBoostTime.intValue();
            }
        }
        return 1800;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ze0.a Y2(boolean r5) {
        /*
            r4 = this;
            com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams r0 = new com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams
            r0.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            r0.setFrostProtectionOn(r1)
            if (r5 == 0) goto L13
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setBoost(r1)
        L13:
            androidx.lifecycle.LiveData<java.lang.Boolean> r1 = r4.smartControlOn
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.j.c(r1, r2)
            if (r1 == 0) goto L5c
            es.j r1 = r4.X1()
            r2 = 0
            if (r1 == 0) goto L2d
            boolean r1 = r1.getFrostProtectionOn()
            goto L2e
        L2d:
            r1 = r2
        L2e:
            r3 = 1
            if (r5 == 0) goto L35
            if (r1 != 0) goto L57
        L33:
            r2 = r3
            goto L57
        L35:
            es.j r5 = r4.X1()
            if (r5 == 0) goto L40
            int r5 = r5.getTargetTemp()
            goto L41
        L40:
            r5 = r2
        L41:
            androidx.lifecycle.LiveData<com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice> r1 = r4.trvDeviceLiveData
            java.lang.Object r1 = r1.getValue()
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r1 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r1
            if (r1 == 0) goto L53
            int r1 = r1.getTargetTemp()
            if (r5 != r1) goto L53
            r5 = r3
            goto L54
        L53:
            r5 = r2
        L54:
            if (r5 != 0) goto L57
            goto L33
        L57:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
            goto L5d
        L5c:
            r5 = 0
        L5d:
            com.tplink.libtapoiotapi.repository.child.TRVRepository r1 = r4.p2()
            ze0.a r1 = r1.f9(r0)
            ze0.f r5 = r4.A2(r0, r5)
            ze0.a r5 = r1.f(r5)
            com.tplink.libtpnetwork.IoTNetwork.util.DeviceControlFailCounter r0 = r4.mControlFailCounter
            ze0.f r0 = r0.e()
            ze0.a r5 = r5.f(r0)
            java.lang.String r0 = "mTRVRepository.setDevice…CompletableTransformer())"
            kotlin.jvm.internal.j.g(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel.Y2(boolean):ze0.a");
    }

    public final int Z1() {
        IoTSubDevice value = this.trvDeviceLiveData.getValue();
        Integer defaultHoldOnTime = value != null ? value.getDefaultHoldOnTime() : null;
        if (defaultHoldOnTime == null) {
            return 0;
        }
        return defaultHoldOnTime.intValue();
    }

    public final ze0.a Z2(int temp, EnumTemperatureUnit unit) {
        Boolean boolValueOf;
        kotlin.jvm.internal.j.h(unit, "unit");
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setTargetTemp(Integer.valueOf(temp));
        subDeviceInfoParams.setTempUnit(unit.getValue());
        subDeviceInfoParams.setFrostProtectionOn(Boolean.FALSE);
        if (kotlin.jvm.internal.j.c(this.smartControlOn.getValue(), Boolean.TRUE)) {
            ScheduleRule scheduleRuleX1 = X1();
            boolean z11 = false;
            if (scheduleRuleX1 != null && temp == scheduleRuleX1.getTargetTemp()) {
                z11 = true;
            }
            boolValueOf = Boolean.valueOf(!z11);
        } else {
            boolValueOf = null;
        }
        ze0.a aVarF = p2().f9(subDeviceInfoParams).f(A2(subDeviceInfoParams, boolValueOf)).f(this.mControlFailCounter.e());
        kotlin.jvm.internal.j.g(aVarF, "mTRVRepository.setDevice…CompletableTransformer())");
        return aVarF;
    }

    public final void a2() {
        p2().C6().L0();
    }

    public final void b2() {
        if (kotlin.jvm.internal.j.c(this.smartControlOn.getValue(), Boolean.FALSE)) {
            return;
        }
        p2().h7().L0();
    }

    /* JADX INFO: renamed from: c2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: d2, reason: from getter */
    public final String getDeviceRegion() {
        return this.deviceRegion;
    }

    public final int e2() {
        ScheduleRule scheduleRuleQ2 = q2();
        int startMin = scheduleRuleQ2 != null ? scheduleRuleQ2.getStartMin() : 0;
        Calendar calendar = Calendar.getInstance(com.tplink.libbaseui.base.utils.z.d(this.deviceRegion));
        kotlin.jvm.internal.j.g(calendar, "calendar");
        return es.k.a(startMin, calendar);
    }

    public final LiveData<Boolean> g2() {
        return this.firstTriggerHandleTipsLiveData;
    }

    public final LiveData<FrostProtectionBean> h2() {
        return this.frostProtectionLiveData;
    }

    public final Object h3(final int i11, final boolean z11, kotlin.coroutines.c<? super pf0.j> cVar) {
        final SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        subDeviceInfoParams.setBoost(kotlin.coroutines.jvm.internal.a.a(true));
        subDeviceInfoParams.setFrostProtectionOn(kotlin.coroutines.jvm.internal.a.a(false));
        subDeviceInfoParams.setHoldOn(kotlin.coroutines.jvm.internal.a.a(false));
        subDeviceInfoParams.setTargetTemp(kotlin.coroutines.jvm.internal.a.b(30));
        ze0.a aVarL = p2().Q8(new BoostSetBean(true, kotlin.coroutines.jvm.internal.a.b(i11))).f(this.mControlFailCounter.e()).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.k
            @Override // df0.a
            public final void run() {
                KasaTrvKe110ViewModel.j3(i11, this, z11, subDeviceInfoParams);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "mTRVRepository.setBoostI…viceParams)\n            }");
        Object objA = RxAwaitKt.a(aVarL, cVar);
        return objA == kotlin.coroutines.intrinsics.b.d() ? objA : pf0.j.f86523a;
    }

    public final MutableLiveData<LocalPast24hTempAndHumidityData> i2() {
        return this.historyDataEventLiveData;
    }

    public final LiveData<Integer> j2() {
        return this.holdOnCountdownRestTime;
    }

    public final MutableLiveData<HoldOnGetBean> k2() {
        return this.holdOnInfoLiveData;
    }

    public final Object l3(final int i11, kotlin.coroutines.c<? super pf0.j> cVar) {
        ze0.a aVarL = p2().t9(new HoldOnSetBean(true, kotlin.coroutines.jvm.internal.a.b(i11))).f(this.mControlFailCounter.e()).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.y
            @Override // df0.a
            public final void run() {
                KasaTrvKe110ViewModel.m3(this.f44276a, i11);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "mTRVRepository.setHoldOn…oldOnInfo()\n            }");
        Object objA = RxAwaitKt.a(aVarL, cVar);
        return objA == kotlin.coroutines.intrinsics.b.d() ? objA : pf0.j.f86523a;
    }

    public final Object m2(kotlin.coroutines.c<? super List<? extends IoTSubDevice>> cVar) {
        return kotlinx.coroutines.j.g(v0.a(), new KasaTrvKe110ViewModel$getLatestSubDeviceInfo$2(this, null), cVar);
    }

    public final Object n3(kotlin.coroutines.c<? super pf0.j> cVar) {
        ze0.a aVarL = p2().Q8(new BoostSetBean(false, null, 2, null)).f(this.mControlFailCounter.e()).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.w
            @Override // df0.a
            public final void run() {
                KasaTrvKe110ViewModel.o3(this.f44274a);
            }
        });
        kotlin.jvm.internal.j.g(aVarL, "mTRVRepository.setBoostI…          }\n            }");
        Object objA = RxAwaitKt.a(aVarL, cVar);
        return objA == kotlin.coroutines.intrinsics.b.d() ? objA : pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: o2, reason: from getter */
    public final BaseALIoTDevice getMParentDevice() {
        return this.mParentDevice;
    }

    public final ScheduleRule q2() {
        return (ScheduleRule) kotlinx.coroutines.k.b(null, new KasaTrvKe110ViewModel$getNextSmartControlRule$1(this, null), 1, null);
    }

    public final ze0.a q3() {
        SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
        ScheduleRule scheduleRuleX1 = X1();
        boolean z11 = false;
        if (scheduleRuleX1 != null && scheduleRuleX1.getFrostProtectionOn()) {
            z11 = true;
        }
        if (z11) {
            subDeviceInfoParams.setFrostProtectionOn(Boolean.TRUE);
        } else {
            subDeviceInfoParams.setTargetTemp(scheduleRuleX1 != null ? Integer.valueOf(scheduleRuleX1.getTargetTemp()) : null);
            subDeviceInfoParams.setFrostProtectionOn(Boolean.FALSE);
        }
        ze0.a aVarF = p2().f9(subDeviceInfoParams).f(A2(subDeviceInfoParams, Boolean.FALSE)).f(this.mControlFailCounter.e());
        kotlin.jvm.internal.j.g(aVarF, "mTRVRepository.setDevice…CompletableTransformer())");
        return aVarF;
    }

    public final SingleLiveEvent<Integer> r2() {
        return this.mRemoveChildEvent;
    }

    public final ze0.a r3() {
        ze0.a aVarF = p2().Q8(new BoostSetBean(true, null, 2, null)).f(this.mControlFailCounter.e());
        kotlin.jvm.internal.j.g(aVarF, "mTRVRepository.setBoostI…CompletableTransformer())");
        return aVarF;
    }

    public final ze0.a s3(SubDeviceInfoParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.a aVarF = p2().f9(params).f(this.mControlFailCounter.e());
        kotlin.jvm.internal.j.g(aVarF, "mTRVRepository.setDevice…CompletableTransformer())");
        return aVarF;
    }

    public final LiveData<List<ScheduleRule>> t2() {
        return this.scheduleRuleListLivaData;
    }

    public final boolean t3() {
        if (getMThingBaseRepository().isHttpTMPAvailable()) {
            IoTSubDevice value = this.trvDeviceLiveData.getValue();
            if (value != null && value.getTempHumNotification()) {
                return true;
            }
        } else {
            TempHumidityAlertMainSwitchBean value2 = this._tempHumidityAlertMainSwitchLiveData.getValue();
            if (value2 != null && value2.getEnable()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void u0() {
        p2().getDeviceRunningInfo().I(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.o
            @Override // df0.a
            public final void run() {
                KasaTrvKe110ViewModel.M2(this.f44261a);
            }
        }).L0();
    }

    public final LiveData<Boolean> u2() {
        return this.showSmartControlScheduleInfo;
    }

    public final LiveData<ShutdownInfoBean> v2() {
        return this.shutdownInfoBean;
    }

    public final MediatorLiveData<Integer> w2() {
        return this.smartControlImgRes;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel
    public void x0() {
        MediatorLiveData<Boolean> mediatorLiveDataV = V();
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = p2().C1();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$setupSettingRedPointEvent$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware) {
                MediatorLiveData mediatorLiveDataV2 = this.this$0.V();
                boolean z11 = false;
                if (thingFirmware != null && thingFirmware.isNeedToUpgrade()) {
                    z11 = true;
                }
                mediatorLiveDataV2.postValue(Boolean.valueOf(z11));
            }
        };
        mediatorLiveDataV.addSource(mutableLiveDataC1, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTrvKe110ViewModel.a3(lVar, obj);
            }
        });
    }

    public final LiveData<Boolean> x2() {
        return this.smartControlOn;
    }

    public final ze0.a x3() {
        return p2().L9(new ShutdownInfoBean(false, null, null, null, null));
    }

    public final List<IoTSubDevice> y2() {
        List<String> boundDeviceList;
        BoundTRVInfo value = this.boundTRVDeviceListLiveData.getValue();
        if (value != null && (boundDeviceList = value.getBoundDeviceList()) != null) {
            List<BaseALIoTDevice> value2 = W().Q0().getValue();
            ArrayList arrayList = null;
            if (value2 != null) {
                ArrayList<BaseALIoTDevice> arrayList2 = new ArrayList();
                for (Object obj : value2) {
                    if (boundDeviceList.contains(((BaseALIoTDevice) obj).getDeviceId())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (BaseALIoTDevice baseALIoTDevice : arrayList2) {
                    Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
                    IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
                    if (ioTSubDevice == null) {
                        ioTSubDevice = null;
                    } else if (baseALIoTDevice.isOnline()) {
                        ioTSubDevice.setStatus(IoTSubDevice.STATUS_ONLINE);
                    }
                    if (ioTSubDevice != null) {
                        arrayList3.add(ioTSubDevice);
                    }
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        return kotlin.collections.r.i();
    }

    public final void y3(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "baseALIoTDevice.deviceIdMD5");
        ThingBaseRepository thingBaseRepositoryI = c30.b.i(deviceIdMD5);
        kotlin.jvm.internal.j.f(thingBaseRepositoryI, "null cannot be cast to non-null type com.tplink.libtapoiotapi.repository.child.TRVRepository");
        TemperatureCorrectionBean value = ((TRVRepository) thingBaseRepositoryI).u8().getValue();
        TemperatureCorrectionBean temperatureCorrectionBean = new TemperatureCorrectionBean(false, value != null ? value.getOffset() : 0, "", false);
        this.mUnbindTrvEvent.postValue(0);
        ze0.a aVarL = k80.a.f80693b.B(baseALIoTDevice, temperatureCorrectionBean).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.t
            @Override // df0.a
            public final void run() {
                KasaTrvKe110ViewModel.z3(this.f44271a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel$unbindTrvDevice$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.mUnbindTrvEvent.postValue(-1);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.u
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTrvKe110ViewModel.A3(lVar, obj);
            }
        }).C();
    }

    public final Object z2(kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objA = RxAwaitKt.a(p2().m8(), cVar);
        return objA == kotlin.coroutines.intrinsics.b.d() ? objA : pf0.j.f86523a;
    }
}
