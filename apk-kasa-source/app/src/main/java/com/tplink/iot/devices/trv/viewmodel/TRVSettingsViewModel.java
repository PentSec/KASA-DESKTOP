package com.tplink.iot.devices.trv.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.RemoveScaleInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TRVEarlyStartBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.params.TemperatureOffsetParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.params.TemperatureRangeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.params.TemperatureUnitParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.RemoveScaleStatusResult;
import com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: compiled from: TRVSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010ù\u0001\u001a\u00030ø\u0001\u0012\b\u0010û\u0001\u001a\u00030ú\u0001¢\u0006\u0006\bü\u0001\u0010ý\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u001b\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u001b\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u000e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\u0002J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u0002J\u0006\u0010\u001b\u001a\u00020\u0015J\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0017J\u0006\u0010\u001e\u001a\u00020\u0002J\u0006\u0010\u001f\u001a\u00020\u0015J\u000e\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 J\u000e\u0010#\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 J\u000e\u0010$\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013J\u001e\u0010&\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013J\u0016\u0010(\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010*\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0017J\u0006\u0010+\u001a\u00020\u0002J\u0006\u0010,\u001a\u00020\u0002J\u0006\u0010-\u001a\u00020\u0002J\u0006\u0010.\u001a\u00020\u0002J\u000e\u00101\u001a\u00020\u00152\u0006\u00100\u001a\u00020/J\u0006\u00102\u001a\u00020\u0002J\u0006\u00103\u001a\u00020\u0002J\u0006\u00104\u001a\u00020\u0002J\u0006\u00105\u001a\u00020\u0002J\u0006\u00106\u001a\u00020\u0002J\u0006\u00107\u001a\u00020\u0015J\u000e\u00108\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u00109\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017J\u0012\u0010;\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=0<H\u0016J\b\u0010?\u001a\u00020\u0002H\u0016J\b\u0010@\u001a\u00020\u0002H\u0016J\u0010\u0010A\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\bH\u0016R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR \u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010HR\u001f\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0<8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00170<8\u0006¢\u0006\f\n\u0004\b?\u0010L\u001a\u0004\bP\u0010NR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\b>\u0010L\u001a\u0004\bS\u0010NR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\bU\u0010L\u001a\u0004\bV\u0010NR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\bX\u0010L\u001a\u0004\bY\u0010NR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\b[\u0010L\u001a\u0004\b\\\u0010NR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\b^\u0010L\u001a\u0004\b_\u0010NR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\ba\u0010L\u001a\u0004\bb\u0010NR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\b-\u0010L\u001a\u0004\bd\u0010NR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\bf\u0010L\u001a\u0004\bg\u0010NR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00170<8\u0006¢\u0006\f\n\u0004\bi\u0010L\u001a\u0004\bj\u0010NR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020R0<8\u0006¢\u0006\f\n\u0004\bl\u0010L\u001a\u0004\bm\u0010NR\u0017\u0010t\u001a\u00020o8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0017\u0010w\u001a\u00020o8\u0006¢\u0006\f\n\u0004\bu\u0010q\u001a\u0004\bv\u0010sR\u0017\u0010z\u001a\u00020o8\u0006¢\u0006\f\n\u0004\bx\u0010q\u001a\u0004\by\u0010sR\u0017\u0010{\u001a\u00020o8\u0006¢\u0006\f\n\u0004\b_\u0010q\u001a\u0004\b{\u0010sR\u0017\u0010~\u001a\u00020o8\u0006¢\u0006\f\n\u0004\b|\u0010q\u001a\u0004\b}\u0010sR\u0019\u0010\u0080\u0001\u001a\u00020o8\u0006¢\u0006\r\n\u0004\b\u007f\u0010q\u001a\u0005\b\u0080\u0001\u0010sR\u001a\u0010\u0083\u0001\u001a\u00020o8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010q\u001a\u0005\b\u0082\u0001\u0010sR\u0019\u0010\u0085\u0001\u001a\u00020o8\u0006¢\u0006\r\n\u0004\bP\u0010q\u001a\u0005\b\u0084\u0001\u0010sR\u001a\u0010\u0088\u0001\u001a\u00020o8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010q\u001a\u0005\b\u0087\u0001\u0010sR\u0019\u0010\u0089\u0001\u001a\u00020o8\u0006¢\u0006\r\n\u0004\b+\u0010q\u001a\u0005\b\u0089\u0001\u0010sR\u001a\u0010\u008b\u0001\u001a\u00020o8\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010q\u001a\u0005\b\u008b\u0001\u0010sR\u001a\u0010\u008e\u0001\u001a\u00020o8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010q\u001a\u0005\b\u008d\u0001\u0010sR\u001a\u0010\u0091\u0001\u001a\u00020o8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010q\u001a\u0005\b\u0090\u0001\u0010sR\u001a\u0010\u0094\u0001\u001a\u00020o8\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010q\u001a\u0005\b\u0093\u0001\u0010sR\u001a\u0010\u0097\u0001\u001a\u00020o8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010q\u001a\u0005\b\u0096\u0001\u0010sR\u001a\u0010\u0099\u0001\u001a\u00020o8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010q\u001a\u0005\b\u0081\u0001\u0010sR\"\u0010\u009c\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009a\u00010<8\u0006¢\u0006\r\n\u0005\b\u009b\u0001\u0010L\u001a\u0004\bl\u0010NR\"\u0010\u009f\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009d\u00010<8\u0006¢\u0006\r\n\u0005\b\u009e\u0001\u0010L\u001a\u0004\bi\u0010NR#\u0010£\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010 \u00010<8\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010L\u001a\u0005\b¢\u0001\u0010NR#\u0010§\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¤\u00010<8\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010L\u001a\u0005\b¦\u0001\u0010NR\"\u0010ª\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¨\u00010<8\u0006¢\u0006\r\n\u0005\b©\u0001\u0010L\u001a\u0004\bx\u0010NR\"\u0010\u00ad\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0<8\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010L\u001a\u0005\b¬\u0001\u0010NR#\u0010±\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010®\u00010<8\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010L\u001a\u0005\b°\u0001\u0010NR#\u0010µ\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010²\u00010<8\u0006¢\u0006\u000e\n\u0005\b³\u0001\u0010L\u001a\u0005\b´\u0001\u0010NR#\u0010¹\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¶\u00010<8\u0006¢\u0006\u000e\n\u0005\b·\u0001\u0010L\u001a\u0005\b¸\u0001\u0010NR\"\u0010¼\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0<8\u0006¢\u0006\u000e\n\u0005\bº\u0001\u0010L\u001a\u0005\b»\u0001\u0010NR\"\u0010¿\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0<8\u0006¢\u0006\u000e\n\u0005\b½\u0001\u0010L\u001a\u0005\b¾\u0001\u0010NR \u0010Â\u0001\u001a\b\u0012\u0004\u0012\u00020\n0<8\u0006¢\u0006\u000e\n\u0005\bÀ\u0001\u0010L\u001a\u0005\bÁ\u0001\u0010NR)\u0010Æ\u0001\u001a\u0011\u0012\r\u0012\u000b Ã\u0001*\u0004\u0018\u00010\u00170\u00170<8\u0006¢\u0006\u000e\n\u0005\bÄ\u0001\u0010L\u001a\u0005\bÅ\u0001\u0010NR(\u0010È\u0001\u001a\u0011\u0012\r\u0012\u000b Ã\u0001*\u0004\u0018\u00010R0R0<8\u0006¢\u0006\r\n\u0005\bÇ\u0001\u0010L\u001a\u0004\bu\u0010NR\u001e\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020\n0É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001f\u0010Î\u0001\u001a\b\u0012\u0004\u0012\u00020\n0<8\u0006¢\u0006\r\n\u0005\bÍ\u0001\u0010L\u001a\u0004\bp\u0010NR \u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020\n0<8\u0006¢\u0006\u000e\n\u0005\bÏ\u0001\u0010L\u001a\u0005\bÐ\u0001\u0010NR)\u0010Ô\u0001\u001a\u0011\u0012\r\u0012\u000b Ã\u0001*\u0004\u0018\u00010R0R0<8\u0006¢\u0006\u000e\n\u0005\bÒ\u0001\u0010L\u001a\u0005\bÓ\u0001\u0010NR\u001e\u0010Ö\u0001\u001a\t\u0012\u0004\u0012\u00020\n0É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ë\u0001R \u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020\n0<8\u0006¢\u0006\u000e\n\u0005\b×\u0001\u0010L\u001a\u0005\bØ\u0001\u0010NR#\u0010Ý\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ú\u00010<8\u0006¢\u0006\u000e\n\u0005\bÛ\u0001\u0010L\u001a\u0005\bÜ\u0001\u0010NR'\u0010à\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010Þ\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010Ë\u0001R)\u0010ã\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010Þ\u00010<8\u0006¢\u0006\u000e\n\u0005\bá\u0001\u0010L\u001a\u0005\bâ\u0001\u0010NR'\u0010å\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010Þ\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010Ë\u0001R)\u0010è\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010Þ\u00010<8\u0006¢\u0006\u000e\n\u0005\bæ\u0001\u0010L\u001a\u0005\bç\u0001\u0010NR\u001d\u0010î\u0001\u001a\u00030é\u00018\u0006¢\u0006\u0010\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001R\u001c\u0010ò\u0001\u001a\u0005\u0018\u00010ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u001c\u0010ô\u0001\u001a\u0005\u0018\u00010ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010ñ\u0001R)\u0010÷\u0001\u001a\u0011\u0012\r\u0012\u000b Ã\u0001*\u0004\u0018\u00010\u00170\u00170<8\u0006¢\u0006\u000e\n\u0005\bõ\u0001\u0010L\u001a\u0005\bö\u0001\u0010N\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006þ\u0001"}, d2 = {"Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lpf0/j;", "u1", "o1", "Z1", "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "k1", "", "value", "Z2", "(ILkotlin/coroutines/c;)Ljava/lang/Object;", "a3", "X2", "Y2", "U1", "minTemp", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "tempUnit", "Lze0/a;", "H2", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "D2", "N1", "O1", "ledRotation", "J2", "C1", "D1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "nightModeInfo", "I2", "G2", "N2", "maxTemp", "M2", "offset", "L2", CurrentSmartMode.AUTO_MODE, "C2", "y2", "f1", "b1", "R1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "params", "K2", "I1", "P2", "c1", "a1", "r1", "s1", "E2", "F2", "baseALIoTDevice", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "P", "O", "n0", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "I", "Lbg0/d;", "B1", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Landroidx/lifecycle/MediatorLiveData;", "allDeviceListLiveData", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "M", "Landroidx/lifecycle/LiveData;", "Y1", "()Landroidx/lifecycle/LiveData;", "trvDeviceLiveData", "v2", "isTRVSettingItemDisabled", "", "w1", "frostProtectionTemperature", ExifInterface.LONGITUDE_WEST, "q1", "childProtectionOn", "X", "X1", "temperatureUnit", "Y", "W1", "temperatureRange", "Z", "V1", "temperatureOffset", "p0", "a2", "windowOpenDetectionOn", "T1", "shutdownOn", "i1", "Q1", "screenSettingOn", "p1", ApplicationProtocolNames.HTTP_2, "isKe110", "v1", "G1", "nightModeOn", "Landroidx/databinding/ObservableBoolean;", "x1", "Landroidx/databinding/ObservableBoolean;", "m2", "()Landroidx/databinding/ObservableBoolean;", "isSupportFrostProtection", "y1", "k2", "isSupportChildProtection", "M1", "t2", "isSupportTemperature", "isSupportTempControl", "b2", "u2", "isSupportWindowOpenDetect", "i2", "isSupportRemoveScale", "p2", "q2", "isSupportShutdownMode", "r2", "isSupportShutdownModeV2", "x2", "o2", "isSupportProgressCalibration", "isSupportScreenSetting", "V2", "isSupportNightMode", "p3", "s2", "isSupportTempCorrction", "v3", "n2", "isSupportHoldOnTemp", "m4", "j2", "isSupportBoostTemp", "n4", "l2", "isSupportComfortZone", "o4", "isSupportReportMode", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "p4", "frostProtectionInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ChildProtectionBean;", "q4", "childProtectionInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "r4", "getWindowOpenDetectionInfoLiveData", "windowOpenDetectionInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/RemoveScaleInfoBean;", "s4", "L1", "removeScaleInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/RemoveScaleStatusResult;", "t4", "removeScaleStatusLiveData", "u4", "S1", "shutdownInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/ProgressCalibrationInfoResult;", "v4", "J1", "progressCalibrationInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TRVEarlyStartBean;", "w4", "t1", "earlyStartLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ScreenSettingBean;", "x4", "P1", "screenSettingLiveData", "y4", "F1", "nightModeInfoLiveData", "z4", "E1", "nightModeInfoEditLiveData", "A4", "z1", "holdOnTimeDefaultSettingLiveData", "kotlin.jvm.PlatformType", "B4", "f2", "isHoldOnCustomTime", "C4", "holdOnTempInfoText", "Landroidx/lifecycle/MutableLiveData;", "D4", "Landroidx/lifecycle/MutableLiveData;", "_holdOnRealTimeSettingValue", "E4", "holdOnRealTimeSettingValue", "F4", "m1", "boostTimeDefaultSettingLiveData", "G4", "n1", "boostTimeInfoText", "H4", "_boostRealTimeSettingValue", "I4", "l1", "boostRealTimeSettingValue", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TemperatureCorrectionBean;", "J4", "getTemperatureCorrectionLiveData", "temperatureCorrectionLiveData", "Lp20/a;", "K4", "mRemoveScaleExecResultEvent", "L4", "K1", "removeScaleExecResultEvent", "M4", "mProgressCalibrationExecResultEvent", "N4", "H1", "progressCalibrationExecResultEvent", "Lsr/b;", "O4", "Lsr/b;", "A1", "()Lsr/b;", "lowBatteryFeatureHelper", "Lio/reactivex/disposables/b;", "P4", "Lio/reactivex/disposables/b;", "mCheckRemoveScaleDisposable", "Q4", "mCheckProgressCalibrationDisposable", "R4", "d2", "isBindToKE110", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSettingsViewModel extends IoTSettingsBaseViewModel {
    static final /* synthetic */ fg0.j<Object>[] S4 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVSettingsViewModel.class, "mTRVRepository", "getMTRVRepository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0))};

    /* JADX INFO: renamed from: A4, reason: from kotlin metadata */
    private final LiveData<Integer> holdOnTimeDefaultSettingLiveData;

    /* JADX INFO: renamed from: B4, reason: from kotlin metadata */
    private final LiveData<Boolean> isHoldOnCustomTime;

    /* JADX INFO: renamed from: C4, reason: from kotlin metadata */
    private final LiveData<String> holdOnTempInfoText;

    /* JADX INFO: renamed from: D4, reason: from kotlin metadata */
    private final MutableLiveData<Integer> _holdOnRealTimeSettingValue;

    /* JADX INFO: renamed from: E4, reason: from kotlin metadata */
    private final LiveData<Integer> holdOnRealTimeSettingValue;

    /* JADX INFO: renamed from: F4, reason: from kotlin metadata */
    private final LiveData<Integer> boostTimeDefaultSettingLiveData;

    /* JADX INFO: renamed from: G4, reason: from kotlin metadata */
    private final LiveData<String> boostTimeInfoText;

    /* JADX INFO: renamed from: H4, reason: from kotlin metadata */
    private final MutableLiveData<Integer> _boostRealTimeSettingValue;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d mTRVRepository;

    /* JADX INFO: renamed from: I4, reason: from kotlin metadata */
    private final LiveData<Integer> boostRealTimeSettingValue;

    /* JADX INFO: renamed from: J4, reason: from kotlin metadata */
    private final LiveData<TemperatureCorrectionBean> temperatureCorrectionLiveData;

    /* JADX INFO: renamed from: K4, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mRemoveScaleExecResultEvent;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final MediatorLiveData<List<BaseALIoTDevice>> allDeviceListLiveData;

    /* JADX INFO: renamed from: L4, reason: from kotlin metadata */
    private final LiveData<p20.a<Boolean>> removeScaleExecResultEvent;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<IoTSubDevice> trvDeviceLiveData;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final ObservableBoolean isSupportTemperature;

    /* JADX INFO: renamed from: M4, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mProgressCalibrationExecResultEvent;

    /* JADX INFO: renamed from: N4, reason: from kotlin metadata */
    private final LiveData<p20.a<Boolean>> progressCalibrationExecResultEvent;

    /* JADX INFO: renamed from: O4, reason: from kotlin metadata */
    private final sr.b lowBatteryFeatureHelper;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final LiveData<Boolean> isTRVSettingItemDisabled;

    /* JADX INFO: renamed from: P4, reason: from kotlin metadata */
    private io.reactivex.disposables.b mCheckRemoveScaleDisposable;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<String> frostProtectionTemperature;

    /* JADX INFO: renamed from: Q4, reason: from kotlin metadata */
    private io.reactivex.disposables.b mCheckProgressCalibrationDisposable;

    /* JADX INFO: renamed from: R4, reason: from kotlin metadata */
    private final LiveData<Boolean> isBindToKE110;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final ObservableBoolean isSupportTempControl;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final ObservableBoolean isSupportNightMode;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<String> childProtectionOn;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<String> temperatureUnit;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<String> temperatureRange;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<String> temperatureOffset;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> shutdownOn;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportWindowOpenDetect;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> screenSettingOn;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportRemoveScale;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportBoostTemp;

    /* JADX INFO: renamed from: n4, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportComfortZone;

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportReportMode;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> windowOpenDetectionOn;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isKe110;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportShutdownMode;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportTempCorrction;

    /* JADX INFO: renamed from: p4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FrostProtectionBean> frostProtectionInfoLiveData;

    /* JADX INFO: renamed from: q4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ChildProtectionBean> childProtectionInfoLiveData;

    /* JADX INFO: renamed from: r4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<WindowOpenDetectionBean> windowOpenDetectionInfoLiveData;

    /* JADX INFO: renamed from: s4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RemoveScaleInfoBean> removeScaleInfoLiveData;

    /* JADX INFO: renamed from: t4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RemoveScaleStatusResult> removeScaleStatusLiveData;

    /* JADX INFO: renamed from: u4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ShutdownInfoBean> shutdownInfoLiveData;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> nightModeOn;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportShutdownModeV2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportHoldOnTemp;

    /* JADX INFO: renamed from: v4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ProgressCalibrationInfoResult> progressCalibrationInfoLiveData;

    /* JADX INFO: renamed from: w4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<TRVEarlyStartBean> earlyStartLiveData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportFrostProtection;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportProgressCalibration;

    /* JADX INFO: renamed from: x4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<ScreenSettingBean> screenSettingLiveData;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportChildProtection;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportScreenSetting;

    /* JADX INFO: renamed from: y4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<NightModeInfo> nightModeInfoLiveData;

    /* JADX INFO: renamed from: z4, reason: collision with root package name and from kotlin metadata */
    private final LiveData<NightModeInfo> nightModeInfoEditLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, TRVRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TRVRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.TRVRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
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
    public TRVSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mTRVRepository = new a(iotDeviceContext);
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.allDeviceListLiveData = mediatorLiveData;
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = Y().Q0();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                TRVSettingsViewModel.this.allDeviceListLiveData.postValue(list);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.iot.devices.trv.viewmodel.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSettingsViewModel.U0(lVar, obj);
            }
        });
        LiveData<IoTSubDevice> map = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.m
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.W2((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ce as? IoTSubDevice\n    }");
        this.trvDeviceLiveData = map;
        LiveData<Boolean> map2 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.n
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.w2((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…eTypeDevice ?: true\n    }");
        this.isTRVSettingItemDisabled = map2;
        LiveData<String> map3 = Transformations.map(B1().g7(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.o
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.j1((FrostProtectionBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(mTRVRepository.frost…emp, it.tempUnit) }\n    }");
        this.frostProtectionTemperature = map3;
        LiveData<String> map4 = Transformations.map(B1().P6(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.p
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.i1(this.f41840a, (ChildProtectionBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map4, "map(mTRVRepository.child…lse -> \"\"\n        }\n    }");
        this.childProtectionOn = map4;
        LiveData<String> map5 = Transformations.map(map, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.q
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.V2((IoTSubDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map5, "map(trvDeviceLiveData) {…getUnitText() ?: \"\"\n    }");
        this.temperatureUnit = map5;
        LiveData<String> map6 = Transformations.map(map, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.r
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.U2((IoTSubDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map6, "map(trvDeviceLiveData) {…)}\"\n        } ?: \"\"\n    }");
        this.temperatureRange = map6;
        LiveData<String> map7 = Transformations.map(map, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.t
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.T2((IoTSubDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map7, "map(trvDeviceLiveData) {…  }\n        } ?: \"\"\n    }");
        this.temperatureOffset = map7;
        LiveData<String> map8 = Transformations.map(B1().H8(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.u
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.b3(this.f41845a, (WindowOpenDetectionBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map8, "map(mTRVRepository.windo…lse -> \"\"\n        }\n    }");
        this.windowOpenDetectionOn = map8;
        LiveData<String> map9 = Transformations.map(B1().V7(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.v
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.O2(this.f41847a, (ShutdownInfoBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map9, "map(mTRVRepository.shutd…lse -> \"\"\n        }\n    }");
        this.shutdownOn = map9;
        LiveData<String> map10 = Transformations.map(B1().R7(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.e0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.B2(this.f41831a, (ScreenSettingBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map10, "map(mTRVRepository.scree…lse -> \"\"\n        }\n    }");
        this.screenSettingOn = map10;
        LiveData<Boolean> map11 = Transformations.map(J(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.f0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.i2((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map11, "map(alIoTDeviceLiveData)…ceUtils.isKE110(it)\n    }");
        this.isKe110 = map11;
        LiveData<String> map12 = Transformations.map(B1().r7(), new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.g0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.x2(this.f41833a, (NightModeInfo) obj);
            }
        });
        kotlin.jvm.internal.j.g(map12, "map(mTRVRepository.night…lse -> \"\"\n        }\n    }");
        this.nightModeOn = map12;
        this.isSupportFrostProtection = new ObservableBoolean(false);
        this.isSupportChildProtection = new ObservableBoolean(false);
        this.isSupportTemperature = new ObservableBoolean(false);
        this.isSupportTempControl = new ObservableBoolean(false);
        this.isSupportWindowOpenDetect = new ObservableBoolean(false);
        this.isSupportRemoveScale = new ObservableBoolean(false);
        this.isSupportShutdownMode = new ObservableBoolean(false);
        this.isSupportShutdownModeV2 = new ObservableBoolean(false);
        this.isSupportProgressCalibration = new ObservableBoolean(false);
        this.isSupportScreenSetting = new ObservableBoolean(false);
        this.isSupportNightMode = new ObservableBoolean(false);
        this.isSupportTempCorrction = new ObservableBoolean(false);
        this.isSupportHoldOnTemp = new ObservableBoolean(false);
        this.isSupportBoostTemp = new ObservableBoolean(false);
        this.isSupportComfortZone = new ObservableBoolean(false);
        this.isSupportReportMode = new ObservableBoolean(false);
        this.frostProtectionInfoLiveData = B1().g7();
        this.childProtectionInfoLiveData = B1().P6();
        this.windowOpenDetectionInfoLiveData = B1().H8();
        this.removeScaleInfoLiveData = B1().D7();
        this.removeScaleStatusLiveData = B1().I7();
        this.shutdownInfoLiveData = B1().V7();
        this.progressCalibrationInfoLiveData = B1().C7();
        this.earlyStartLiveData = B1().c7();
        this.screenSettingLiveData = B1().R7();
        this.nightModeInfoLiveData = B1().r7();
        this.nightModeInfoEditLiveData = B1().q7();
        LiveData<Integer> map13 = Transformations.map(map, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.h0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.c2((IoTSubDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map13, "map(trvDeviceLiveData) {…O_NEXT_SCHEDULE\n        }");
        this.holdOnTimeDefaultSettingLiveData = map13;
        LiveData<Boolean> map14 = Transformations.map(map13, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.i0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.g2((Integer) obj);
            }
        });
        kotlin.jvm.internal.j.g(map14, "map(holdOnTimeDefaultSet…ON_TO_NEXT_SCHEDULE\n    }");
        this.isHoldOnCustomTime = map14;
        LiveData<String> map15 = Transformations.map(map13, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.i
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.b2((Integer) obj);
            }
        });
        kotlin.jvm.internal.j.g(map15, "map(holdOnTimeDefaultSet…        }\n        }\n    }");
        this.holdOnTempInfoText = map15;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        Integer value = map13.getValue();
        mutableLiveData.setValue(value == null ? 30 : value);
        this._holdOnRealTimeSettingValue = mutableLiveData;
        this.holdOnRealTimeSettingValue = mutableLiveData;
        LiveData<Integer> map16 = Transformations.map(map, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.j
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.Y0((IoTSubDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map16, "map(trvDeviceLiveData) {… DEFAULT_BOOST_TIME\n    }");
        this.boostTimeDefaultSettingLiveData = map16;
        LiveData<String> map17 = Transformations.map(map16, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.k
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.Z0((Integer) obj);
            }
        });
        kotlin.jvm.internal.j.g(map17, "map(boostTimeDefaultSett…rationString(value)\n    }");
        this.boostTimeInfoText = map17;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        Integer value2 = map16.getValue();
        mutableLiveData2.setValue(value2 == null ? 1800 : value2);
        this._boostRealTimeSettingValue = mutableLiveData2;
        this.boostRealTimeSettingValue = mutableLiveData2;
        LiveData<TemperatureCorrectionBean> liveDataU8 = B1().u8();
        this.temperatureCorrectionLiveData = liveDataU8;
        MutableLiveData<p20.a<Boolean>> mutableLiveData3 = new MutableLiveData<>();
        this.mRemoveScaleExecResultEvent = mutableLiveData3;
        this.removeScaleExecResultEvent = mutableLiveData3;
        MutableLiveData<p20.a<Boolean>> mutableLiveData4 = new MutableLiveData<>();
        this.mProgressCalibrationExecResultEvent = mutableLiveData4;
        this.progressCalibrationExecResultEvent = mutableLiveData4;
        this.lowBatteryFeatureHelper = new sr.b(B1(), J());
        LiveData<Boolean> map18 = Transformations.map(liveDataU8, new Function() { // from class: com.tplink.iot.devices.trv.viewmodel.l
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSettingsViewModel.e2(this.f41835a, (TemperatureCorrectionBean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map18, "map(temperatureCorrectio….isKE110(iotDevice)\n    }");
        this.isBindToKE110 = map18;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TRVRepository B1() {
        return (TRVRepository) this.mTRVRepository.getValue(this, S4[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String B2(TRVSettingsViewModel this$0, ScreenSettingBean screenSettingBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Boolean ledRotation = screenSettingBean != null ? screenSettingBean.getLedRotation() : null;
        return kotlin.jvm.internal.j.c(ledRotation, Boolean.TRUE) ? this$0.getApplication().getString(R.string.trv_install_horizontal) : kotlin.jvm.internal.j.c(ledRotation, Boolean.FALSE) ? this$0.getApplication().getString(R.string.trv_install_vertical) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String O2(TRVSettingsViewModel this$0, ShutdownInfoBean shutdownInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Boolean boolValueOf = shutdownInfoBean != null ? Boolean.valueOf(shutdownInfoBean.getEnable()) : null;
        return kotlin.jvm.internal.j.c(boolValueOf, Boolean.TRUE) ? this$0.getApplication().getString(R.string.common_on) : kotlin.jvm.internal.j.c(boolValueOf, Boolean.FALSE) ? this$0.getApplication().getString(R.string.common_off) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(final TRVSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.q("TRV", "startProgressCalibration onComplete");
        ze0.a.J(2L, TimeUnit.SECONDS).l(new df0.a() { // from class: com.tplink.iot.devices.trv.viewmodel.a0
            @Override // df0.a
            public final void run() {
                TRVSettingsViewModel.R2(this.f41824a);
            }
        }).C();
        this$0.mProgressCalibrationExecResultEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(TRVSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.q("TRV", "checkProgressCalibrationStatus");
        this$0.c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String T2(IoTSubDevice ioTSubDevice) {
        if (ioTSubDevice != null) {
            String strE = tr.a.e(ioTSubDevice.getTempOffset(), ioTSubDevice.getTempUnit());
            if (ioTSubDevice.getTempOffset() > 0) {
                strE = '+' + strE;
            }
            if (strE != null) {
                return strE;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String U2(IoTSubDevice ioTSubDevice) {
        if (ioTSubDevice != null) {
            String str = tr.a.e(ioTSubDevice.getMinControlTemp(), ioTSubDevice.getTempUnit()) + " - " + tr.a.e(ioTSubDevice.getMaxControlTemp(), ioTSubDevice.getTempUnit());
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String V2(IoTSubDevice ioTSubDevice) {
        EnumTemperatureUnit enumTempUnit;
        String unitText;
        return (ioTSubDevice == null || (enumTempUnit = ioTSubDevice.getEnumTempUnit()) == null || (unitText = enumTempUnit.getUnitText()) == null) ? "" : unitText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice W2(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Integer Y0(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r1) {
        /*
            if (r1 == 0) goto L1c
            java.lang.Integer r1 = r1.getDefaultBoostTime()
            if (r1 == 0) goto L1c
            int r0 = r1.intValue()
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            if (r1 == 0) goto L1c
            int r1 = r1.intValue()
            goto L1e
        L1c:
            r1 = 1800(0x708, float:2.522E-42)
        L1e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel.Y0(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice):java.lang.Integer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Z0(Integer value) {
        kotlin.jvm.internal.j.g(value, "value");
        return es.n.h(value.intValue());
    }

    private final void Z1() {
        B1().E8().C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b2(Integer num) {
        if (num != null && num.intValue() == 999) {
            return com.tplink.libbaseui.base.utils.q.b(R.string.hold_on_to_manually_resume);
        }
        if (num != null && num.intValue() == 0) {
            return com.tplink.libbaseui.base.utils.q.b(R.string.until_the_next_smart_control_time_block);
        }
        return num + com.tplink.libbaseui.base.utils.q.b(R.string.unit_minutes2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b3(TRVSettingsViewModel this$0, WindowOpenDetectionBean windowOpenDetectionBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Boolean enable = windowOpenDetectionBean != null ? windowOpenDetectionBean.getEnable() : null;
        return kotlin.jvm.internal.j.c(enable, Boolean.TRUE) ? this$0.getApplication().getString(R.string.common_on) : kotlin.jvm.internal.j.c(enable, Boolean.FALSE) ? this$0.getApplication().getString(R.string.common_off) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer c2(IoTSubDevice ioTSubDevice) {
        Integer defaultHoldOnTime = ioTSubDevice != null ? ioTSubDevice.getDefaultHoldOnTime() : null;
        return Integer.valueOf(defaultHoldOnTime == null ? 0 : defaultHoldOnTime.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e1(IoTDataWrapper stop) {
        kotlin.jvm.internal.j.h(stop, "$stop");
        Object data = stop.getData();
        kotlin.jvm.internal.j.g(data, "stop.data");
        return ((Boolean) data).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e2(TRVSettingsViewModel this$0, TemperatureCorrectionBean temperatureCorrectionBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (temperatureCorrectionBean == null || !temperatureCorrectionBean.getUsingOtherTempSensor()) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(es.g.c(this$0.Y().s1(ac0.a.h(temperatureCorrectionBean.getTempSensorID()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g2(Integer num) {
        return Boolean.valueOf((num == null || num.intValue() != 999) && (num == null || num.intValue() != 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h1(IoTDataWrapper stop) {
        kotlin.jvm.internal.j.h(stop, "$stop");
        Object data = stop.getData();
        kotlin.jvm.internal.j.g(data, "stop.data");
        return ((Boolean) data).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i1(TRVSettingsViewModel this$0, ChildProtectionBean childProtectionBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Boolean boolValueOf = childProtectionBean != null ? Boolean.valueOf(childProtectionBean.getEnable()) : null;
        return kotlin.jvm.internal.j.c(boolValueOf, Boolean.TRUE) ? this$0.getApplication().getString(R.string.common_on) : kotlin.jvm.internal.j.c(boolValueOf, Boolean.FALSE) ? this$0.getApplication().getString(R.string.common_off) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean i2(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(es.g.c(baseALIoTDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j1(FrostProtectionBean frostProtectionBean) {
        if (frostProtectionBean != null) {
            return tr.a.e(frostProtectionBean.getMinTemp(), frostProtectionBean.getTempUnit());
        }
        return null;
    }

    private final void o1() {
        B1().M6().L0();
    }

    private final void u1() {
        B1().d7().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w2(BaseALIoTDevice baseALIoTDevice) {
        return Boolean.valueOf(baseALIoTDevice != null ? baseALIoTDevice.isUserRoleTypeDevice() : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String x2(TRVSettingsViewModel this$0, NightModeInfo nightModeInfo) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Boolean enable = nightModeInfo != null ? nightModeInfo.getEnable() : null;
        return kotlin.jvm.internal.j.c(enable, Boolean.TRUE) ? this$0.getApplication().getString(R.string.common_on) : kotlin.jvm.internal.j.c(enable, Boolean.FALSE) ? this$0.getApplication().getString(R.string.common_off) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z2(TRVSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f1();
        this$0.mRemoveScaleExecResultEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: renamed from: A1, reason: from getter */
    public final sr.b getLowBatteryFeatureHelper() {
        return this.lowBatteryFeatureHelper;
    }

    public final void C1() {
        B1().n7().L0();
    }

    public final void C2(boolean z11) {
        B1().D9(new RemoveScaleInfoBean(z11)).C();
    }

    public final ze0.a D1() {
        ze0.a aVarB0 = B1().n7().b0();
        kotlin.jvm.internal.j.g(aVarB0, "mTRVRepository.getNightModeInfo().ignoreElements()");
        return aVarB0;
    }

    public final void D2(boolean z11) {
        B1().X8(new ChildProtectionBean(z11)).C();
    }

    public final LiveData<NightModeInfo> E1() {
        return this.nightModeInfoEditLiveData;
    }

    public final void E2(boolean z11) {
        B1().g9(new TRVEarlyStartBean(z11)).C();
    }

    public final LiveData<NightModeInfo> F1() {
        return this.nightModeInfoLiveData;
    }

    public final ze0.a F2(boolean enabled) {
        return B1().k9(new TRVEarlyStartBean(enabled));
    }

    public final LiveData<String> G1() {
        return this.nightModeOn;
    }

    public final void G2(NightModeInfo nightModeInfo) {
        kotlin.jvm.internal.j.h(nightModeInfo, "nightModeInfo");
        B1().o9(nightModeInfo);
    }

    public final LiveData<p20.a<Boolean>> H1() {
        return this.progressCalibrationExecResultEvent;
    }

    public final ze0.a H2(int minTemp, EnumTemperatureUnit tempUnit) {
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        return B1().p9(new FrostProtectionBean(minTemp, tempUnit.getValue()));
    }

    public final void I1() {
        B1().x7().L0();
    }

    public final ze0.a I2(NightModeInfo nightModeInfo) {
        kotlin.jvm.internal.j.h(nightModeInfo, "nightModeInfo");
        return B1().z9(nightModeInfo);
    }

    public final LiveData<ProgressCalibrationInfoResult> J1() {
        return this.progressCalibrationInfoLiveData;
    }

    public final ze0.a J2(boolean ledRotation) {
        return B1().H9(new ScreenSettingBean(Boolean.valueOf(ledRotation)));
    }

    public final LiveData<p20.a<Boolean>> K1() {
        return this.removeScaleExecResultEvent;
    }

    public final ze0.a K2(ShutdownInfoBean params) {
        kotlin.jvm.internal.j.h(params, "params");
        return B1().L9(params);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        String deviceIcon = baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null;
        boolean z11 = false;
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoRemodelKasaEnergy()) {
            z11 = true;
        }
        return z11 ? es.g.a(EnumKasaTRVAvatarType.INSTANCE.a(deviceIcon), baseALIoTDevice.getDeviceModel(), true) : tr.a.j(EnumSubGCommonAvatarType.INSTANCE.a(deviceIcon));
    }

    public final LiveData<RemoveScaleInfoBean> L1() {
        return this.removeScaleInfoLiveData;
    }

    public final ze0.a L2(int offset, EnumTemperatureUnit tempUnit) {
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        return B1().ga(new TemperatureOffsetParams(offset, tempUnit.getValue()));
    }

    public final LiveData<RemoveScaleStatusResult> M1() {
        return this.removeScaleStatusLiveData;
    }

    public final ze0.a M2(int minTemp, int maxTemp, EnumTemperatureUnit tempUnit) {
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        return B1().ja(new TemperatureRangeParams(minTemp, maxTemp, tempUnit.getValue()));
    }

    public final void N1() {
        B1().O7().L0();
    }

    public final ze0.a N2(EnumTemperatureUnit tempUnit) {
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        return B1().ma(new TemperatureUnitParams(tempUnit.getValue()));
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        B1().getDeviceRunningInfoWithRealTimeInfo().L0();
    }

    public final ze0.a O1() {
        ze0.a aVarB0 = B1().O7().b0();
        kotlin.jvm.internal.j.g(aVarB0, "mTRVRepository.getScreen…ngInfo().ignoreElements()");
        return aVarB0;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        B1().getFirmwareLatestInfo().L0();
    }

    public final LiveData<ScreenSettingBean> P1() {
        return this.screenSettingLiveData;
    }

    public final void P2() {
        ze0.a aVarL = B1().ua().l(new df0.a() { // from class: com.tplink.iot.devices.trv.viewmodel.y
            @Override // df0.a
            public final void run() {
                TRVSettingsViewModel.Q2(this.f41852a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel$startProgressCalibration$2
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
                this.this$0.mProgressCalibrationExecResultEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.trv.viewmodel.z
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSettingsViewModel.S2(lVar, obj);
            }
        }).C();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        MutableLiveData<ThingFirmware> mutableLiveDataC1 = B1().C1();
        kotlin.jvm.internal.j.g(mutableLiveDataC1, "mTRVRepository.firmwareLatestInfoData");
        return mutableLiveDataC1;
    }

    public final LiveData<String> Q1() {
        return this.screenSettingOn;
    }

    public final void R1() {
        B1().S7().L0();
    }

    public final LiveData<ShutdownInfoBean> S1() {
        return this.shutdownInfoLiveData;
    }

    public final LiveData<String> T1() {
        return this.shutdownOn;
    }

    public final void U1() {
        if (this.isSupportFrostProtection.get()) {
            u1();
        }
        if (this.isSupportChildProtection.get()) {
            o1();
        }
        if (this.isSupportWindowOpenDetect.get()) {
            Z1();
        }
        if (this.isSupportShutdownMode.get() || this.isSupportShutdownModeV2.get()) {
            R1();
        }
        if (this.isSupportProgressCalibration.get()) {
            I1();
        }
        if (this.isSupportScreenSetting.get()) {
            N1();
        }
        if (this.isSupportNightMode.get()) {
            C1();
        }
    }

    public final LiveData<String> V1() {
        return this.temperatureOffset;
    }

    public final LiveData<String> W1() {
        return this.temperatureRange;
    }

    public final LiveData<String> X1() {
        return this.temperatureUnit;
    }

    public final Object X2(int i11, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objA = RxAwaitKt.a(B1().S8(i11), cVar);
        return objA == kotlin.coroutines.intrinsics.b.d() ? objA : pf0.j.f86523a;
    }

    public final LiveData<IoTSubDevice> Y1() {
        return this.trvDeviceLiveData;
    }

    public final void Y2(int i11) {
        this._boostRealTimeSettingValue.setValue(Integer.valueOf(i11));
    }

    public final Object Z2(int i11, kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objA = RxAwaitKt.a(B1().v9(i11), cVar);
        return objA == kotlin.coroutines.intrinsics.b.d() ? objA : pf0.j.f86523a;
    }

    public final void a1() {
        io.reactivex.disposables.b bVar;
        io.reactivex.disposables.b bVar2 = this.mCheckProgressCalibrationDisposable;
        boolean z11 = false;
        if (bVar2 != null && !bVar2.isDisposed()) {
            z11 = true;
        }
        if (!z11 || (bVar = this.mCheckProgressCalibrationDisposable) == null) {
            return;
        }
        bVar.dispose();
    }

    public final LiveData<String> a2() {
        return this.windowOpenDetectionOn;
    }

    public final void a3(int i11) {
        this._holdOnRealTimeSettingValue.setValue(Integer.valueOf(i11));
    }

    public final void b1() {
        io.reactivex.disposables.b bVar;
        io.reactivex.disposables.b bVar2 = this.mCheckRemoveScaleDisposable;
        boolean z11 = false;
        if (bVar2 != null && !bVar2.isDisposed()) {
            z11 = true;
        }
        if (!z11 || (bVar = this.mCheckRemoveScaleDisposable) == null) {
            return;
        }
        bVar.dispose();
    }

    public final void c1() {
        final IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(Boolean.FALSE);
        ze0.q<ProgressCalibrationInfoResult> qVarX7 = B1().x7();
        final yf0.l<ProgressCalibrationInfoResult, pf0.j> lVar = new yf0.l<ProgressCalibrationInfoResult, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel$checkProgressCalibrationStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ProgressCalibrationInfoResult progressCalibrationInfoResult) {
                invoke2(progressCalibrationInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ProgressCalibrationInfoResult progressCalibrationInfoResult) {
                IoTDataWrapper<Boolean> ioTDataWrapper2 = ioTDataWrapper;
                boolean z11 = false;
                if (progressCalibrationInfoResult != null && progressCalibrationInfoResult.getStatus() == 1) {
                    z11 = true;
                }
                ioTDataWrapper2.setData(Boolean.valueOf(!z11));
            }
        };
        this.mCheckProgressCalibrationDisposable = qVarX7.G(new df0.g() { // from class: com.tplink.iot.devices.trv.viewmodel.b0
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSettingsViewModel.d1(lVar, obj);
            }
        }).q(3L, TimeUnit.SECONDS).w0(new df0.e() { // from class: com.tplink.iot.devices.trv.viewmodel.c0
            @Override // df0.e
            public final boolean a() {
                return TRVSettingsViewModel.e1(ioTDataWrapper);
            }
        }).L0();
    }

    public final LiveData<Boolean> d2() {
        return this.isBindToKE110;
    }

    public final void f1() {
        final IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(Boolean.FALSE);
        ze0.q<RemoveScaleStatusResult> qVarE7 = B1().E7();
        final yf0.l<RemoveScaleStatusResult, pf0.j> lVar = new yf0.l<RemoveScaleStatusResult, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel$checkRemoveScaleStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RemoveScaleStatusResult removeScaleStatusResult) {
                invoke2(removeScaleStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RemoveScaleStatusResult removeScaleStatusResult) {
                IoTDataWrapper<Boolean> ioTDataWrapper2 = ioTDataWrapper;
                boolean z11 = false;
                if (removeScaleStatusResult != null && removeScaleStatusResult.getStatus() == 1) {
                    z11 = true;
                }
                ioTDataWrapper2.setData(Boolean.valueOf(!z11));
            }
        };
        this.mCheckRemoveScaleDisposable = qVarE7.G(new df0.g() { // from class: com.tplink.iot.devices.trv.viewmodel.h
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSettingsViewModel.g1(lVar, obj);
            }
        }).q(5L, TimeUnit.SECONDS).w0(new df0.e() { // from class: com.tplink.iot.devices.trv.viewmodel.s
            @Override // df0.e
            public final boolean a() {
                return TRVSettingsViewModel.h1(ioTDataWrapper);
            }
        }).L0();
    }

    public final LiveData<Boolean> f2() {
        return this.isHoldOnCustomTime;
    }

    public final LiveData<Boolean> h2() {
        return this.isKe110;
    }

    /* JADX INFO: renamed from: j2, reason: from getter */
    public final ObservableBoolean getIsSupportBoostTemp() {
        return this.isSupportBoostTemp;
    }

    public final MediatorLiveData<List<BaseALIoTDevice>> k1() {
        return this.allDeviceListLiveData;
    }

    /* JADX INFO: renamed from: k2, reason: from getter */
    public final ObservableBoolean getIsSupportChildProtection() {
        return this.isSupportChildProtection;
    }

    public final LiveData<Integer> l1() {
        return this.boostRealTimeSettingValue;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    public final ObservableBoolean getIsSupportComfortZone() {
        return this.isSupportComfortZone;
    }

    public final LiveData<Integer> m1() {
        return this.boostTimeDefaultSettingLiveData;
    }

    /* JADX INFO: renamed from: m2, reason: from getter */
    public final ObservableBoolean getIsSupportFrostProtection() {
        return this.isSupportFrostProtection;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        this.isSupportFrostProtection.set(so.b.a(baseALIoTDevice, EnumIoTComponent.FROST_PROTECTION));
        this.isSupportChildProtection.set(so.b.a(baseALIoTDevice, EnumIoTComponent.CHILD_PROTECTION));
        this.isSupportTemperature.set(so.b.a(baseALIoTDevice, EnumIoTComponent.TEMPERATURE));
        this.isSupportTempControl.set(so.b.a(baseALIoTDevice, EnumIoTComponent.TEMP_CONTROL));
        ObservableBoolean observableBoolean = this.isSupportWindowOpenDetect;
        EnumIoTComponent enumIoTComponent = EnumIoTComponent.WINDOW_OPEN_DETECT;
        observableBoolean.set(so.b.a(baseALIoTDevice, enumIoTComponent));
        this.isSupportWindowOpenDetect.set(so.a.a(baseALIoTDevice.getDeviceIdMD5(), enumIoTComponent) >= 2);
        this.isSupportRemoveScale.set(so.b.a(baseALIoTDevice, EnumIoTComponent.REMOVE_SCALE));
        ObservableBoolean observableBoolean2 = this.isSupportShutdownMode;
        EnumIoTComponent enumIoTComponent2 = EnumIoTComponent.SHUTDOWN_MODE;
        observableBoolean2.set(so.b.a(baseALIoTDevice, enumIoTComponent2));
        this.isSupportShutdownModeV2.set(so.a.a(baseALIoTDevice.getDeviceIdMD5(), enumIoTComponent2) >= 2);
        this.isSupportProgressCalibration.set(so.b.a(baseALIoTDevice, EnumIoTComponent.PROGRESS_CALIBRATION));
        this.isSupportScreenSetting.set(so.b.a(baseALIoTDevice, EnumIoTComponent.SCREEN_SETTING));
        this.isSupportNightMode.set(so.b.a(baseALIoTDevice, EnumIoTComponent.NIGHT_MODE));
        this.isSupportTempCorrction.set(so.b.a(baseALIoTDevice, EnumIoTComponent.TEMPERATURE_CORRECTION));
        this.isSupportBoostTemp.set(so.b.a(baseALIoTDevice, EnumIoTComponent.BOOST_MODE));
        this.isSupportHoldOnTemp.set(so.b.a(baseALIoTDevice, EnumIoTComponent.HOLDON_MODE));
        this.isSupportComfortZone.set(so.b.a(baseALIoTDevice, EnumIoTComponent.COMFORT_TEMPERATURE) && so.b.a(baseALIoTDevice, EnumIoTComponent.COMFORT_HUMIDITY));
        this.isSupportReportMode.set(so.b.a(baseALIoTDevice, EnumIoTComponent.REPORT_MODE));
    }

    public final LiveData<String> n1() {
        return this.boostTimeInfoText;
    }

    /* JADX INFO: renamed from: n2, reason: from getter */
    public final ObservableBoolean getIsSupportHoldOnTemp() {
        return this.isSupportHoldOnTemp;
    }

    /* JADX INFO: renamed from: o2, reason: from getter */
    public final ObservableBoolean getIsSupportProgressCalibration() {
        return this.isSupportProgressCalibration;
    }

    public final LiveData<ChildProtectionBean> p1() {
        return this.childProtectionInfoLiveData;
    }

    /* JADX INFO: renamed from: p2, reason: from getter */
    public final ObservableBoolean getIsSupportReportMode() {
        return this.isSupportReportMode;
    }

    public final LiveData<String> q1() {
        return this.childProtectionOn;
    }

    /* JADX INFO: renamed from: q2, reason: from getter */
    public final ObservableBoolean getIsSupportShutdownMode() {
        return this.isSupportShutdownMode;
    }

    public final void r1() {
        B1().W6().L0();
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public final ObservableBoolean getIsSupportShutdownModeV2() {
        return this.isSupportShutdownModeV2;
    }

    public final ze0.a s1() {
        return B1().Z6();
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final ObservableBoolean getIsSupportTempCorrction() {
        return this.isSupportTempCorrction;
    }

    public final LiveData<TRVEarlyStartBean> t1() {
        return this.earlyStartLiveData;
    }

    /* JADX INFO: renamed from: t2, reason: from getter */
    public final ObservableBoolean getIsSupportTemperature() {
        return this.isSupportTemperature;
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public final ObservableBoolean getIsSupportWindowOpenDetect() {
        return this.isSupportWindowOpenDetect;
    }

    public final LiveData<FrostProtectionBean> v1() {
        return this.frostProtectionInfoLiveData;
    }

    public final LiveData<Boolean> v2() {
        return this.isTRVSettingItemDisabled;
    }

    public final LiveData<String> w1() {
        return this.frostProtectionTemperature;
    }

    public final LiveData<Integer> x1() {
        return this.holdOnRealTimeSettingValue;
    }

    public final LiveData<String> y1() {
        return this.holdOnTempInfoText;
    }

    public final void y2() {
        ze0.a aVarL = B1().I8().l(new df0.a() { // from class: com.tplink.iot.devices.trv.viewmodel.w
            @Override // df0.a
            public final void run() {
                TRVSettingsViewModel.z2(this.f41849a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel$removeScaleImmediately$2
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
                this.this$0.mRemoveScaleExecResultEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.trv.viewmodel.x
            @Override // df0.g
            public final void accept(Object obj) {
                TRVSettingsViewModel.A2(lVar, obj);
            }
        }).C();
    }

    public final LiveData<Integer> z1() {
        return this.holdOnTimeDefaultSettingLiveData;
    }
}
