package com.tplink.iot.robot.onboarding.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.robot.common.RobotDeviceModel;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libcommonapi.repository.QuickSetupCloudRepository;
import com.tplink.libtapoiotapi.repository.ble.TapoIoTBleRepository;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.InheritInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.LoginAccountParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.UserNameParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessScanInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessScanInfoResult;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSetupRepository;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import io.netty.util.internal.StringUtil;
import io.reactivex.subjects.PublishSubject;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotSetupViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u009e\u00022\u00020\u0001:\u0001NB\u0013\u0012\b\u0010\u009b\u0002\u001a\u00030\u009a\u0002¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\tH\u0002J\b\u0010\u0019\u001a\u00020\tH\u0002J\b\u0010\u001a\u001a\u00020\tH\u0002J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020!H\u0002J\u001c\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0#0\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J$\u0010'\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0012\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0#0%H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020!0\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020!0\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0010\u0010,\u001a\u00020!2\u0006\u0010+\u001a\u00020*H\u0002J\n\u0010-\u001a\u0004\u0018\u00010\u000bH\u0002J\u000e\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0014J\u000e\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020\u000bJ\u000e\u00103\u001a\u00020\t2\u0006\u00102\u001a\u00020\u000bJ\u0006\u00104\u001a\u00020\tJ\u0006\u00105\u001a\u00020\tJ\u0006\u00106\u001a\u00020\tJ\u0006\u00107\u001a\u00020\tJ\u0006\u00108\u001a\u00020\tJ\u0006\u00109\u001a\u00020\tJ\u0006\u0010:\u001a\u00020\tJ\u0006\u0010;\u001a\u00020\tJ\u000e\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020<J\u0006\u0010?\u001a\u00020\tJ\u0006\u0010@\u001a\u00020\tJ\u0006\u0010A\u001a\u00020!J\u0006\u0010B\u001a\u00020!J\u0010\u0010C\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\b\u0010D\u001a\u00020\tH\u0014J\u0006\u0010E\u001a\u00020\tJ\u0006\u0010F\u001a\u00020\tJ\u0006\u0010G\u001a\u00020\tJ\u0006\u0010H\u001a\u00020\tJ\u0006\u0010I\u001a\u00020\u000bJ\b\u0010J\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010K\u001a\u00020!R\u001f\u0010R\u001a\n M*\u0004\u0018\u00010L0L8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010b\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0017\u0010h\u001a\u00020c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0017\u0010n\u001a\u00020i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010t\u001a\u00020o8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0017\u0010z\u001a\u00020u8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010{8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u0091\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00140\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R*\u0010\u0094\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00140\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u008e\u0001\u001a\u0006\b\u0093\u0001\u0010\u0090\u0001R*\u0010\u0097\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020!0\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u008e\u0001\u001a\u0006\b\u0096\u0001\u0010\u0090\u0001R*\u0010\u009a\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020!0\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u008e\u0001\u001a\u0006\b\u0099\u0001\u0010\u0090\u0001R*\u0010\u009d\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00140\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u008e\u0001\u001a\u0006\b\u009c\u0001\u0010\u0090\u0001R*\u0010 \u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00140\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u008e\u0001\u001a\u0006\b\u009f\u0001\u0010\u0090\u0001R*\u0010£\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000b0\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u008e\u0001\u001a\u0006\b¢\u0001\u0010\u0090\u0001R*\u0010¦\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020!0\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u008e\u0001\u001a\u0006\b¥\u0001\u0010\u0090\u0001R+\u0010«\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¨\u00010§\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010\u008e\u0001\u001a\u0006\bª\u0001\u0010\u0090\u0001R*\u0010®\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020!0\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u008e\u0001\u001a\u0006\b\u00ad\u0001\u0010\u0090\u0001R+\u0010µ\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R+\u0010¼\u0001\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R+\u0010À\u0001\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010·\u0001\u001a\u0006\b¾\u0001\u0010¹\u0001\"\u0006\b¿\u0001\u0010»\u0001R)\u0010Æ\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010½\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R)\u0010Ê\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010½\u0001\u001a\u0006\bÈ\u0001\u0010Ã\u0001\"\u0006\bÉ\u0001\u0010Å\u0001R+\u0010Ñ\u0001\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R#\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020<0Ò\u00018\u0006¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u001d\u0010Ý\u0001\u001a\u00030Ø\u00018\u0006¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001R\u001d\u0010à\u0001\u001a\u00030Ø\u00018\u0006¢\u0006\u0010\n\u0006\bÞ\u0001\u0010Ú\u0001\u001a\u0006\bß\u0001\u0010Ü\u0001R+\u0010æ\u0001\u001a\u0011\u0012\f\u0012\n M*\u0004\u0018\u00010\u000b0\u000b0á\u00018\u0006¢\u0006\u0010\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R+\u0010é\u0001\u001a\u0011\u0012\f\u0012\n M*\u0004\u0018\u00010\u000b0\u000b0á\u00018\u0006¢\u0006\u0010\n\u0006\bç\u0001\u0010ã\u0001\u001a\u0006\bè\u0001\u0010å\u0001R*\u0010ë\u0001\u001a\u0011\u0012\f\u0012\n M*\u0004\u0018\u00010\u000b0\u000b0á\u00018\u0006¢\u0006\u000f\n\u0005\b\r\u0010ã\u0001\u001a\u0006\bê\u0001\u0010å\u0001R\u001d\u0010í\u0001\u001a\u00030Ø\u00018\u0006¢\u0006\u0010\n\u0006\bª\u0001\u0010Ú\u0001\u001a\u0006\bì\u0001\u0010Ü\u0001R+\u0010ï\u0001\u001a\u0011\u0012\f\u0012\n M*\u0004\u0018\u00010\u000b0\u000b0á\u00018\u0006¢\u0006\u0010\n\u0006\bè\u0001\u0010ã\u0001\u001a\u0006\bî\u0001\u0010å\u0001R+\u0010ò\u0001\u001a\u0011\u0012\f\u0012\n M*\u0004\u0018\u00010\u000b0\u000b0á\u00018\u0006¢\u0006\u0010\n\u0006\bð\u0001\u0010ã\u0001\u001a\u0006\bñ\u0001\u0010å\u0001R+\u0010ô\u0001\u001a\u0011\u0012\f\u0012\n M*\u0004\u0018\u00010\u000b0\u000b0á\u00018\u0006¢\u0006\u0010\n\u0006\bä\u0001\u0010ã\u0001\u001a\u0006\bó\u0001\u0010å\u0001R\u001d\u0010ö\u0001\u001a\u00030Ø\u00018\u0006¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ú\u0001\u001a\u0006\bõ\u0001\u0010Ü\u0001R*\u0010ü\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b?\u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001\"\u0006\bú\u0001\u0010û\u0001R*\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b5\u0010÷\u0001\u001a\u0006\bý\u0001\u0010ù\u0001\"\u0006\bþ\u0001\u0010û\u0001R*\u0010\u0086\u0002\u001a\u00030\u0080\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002\"\u0006\b\u0084\u0002\u0010\u0085\u0002R)\u0010\u0088\u0002\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0002\u0010ç\u0001\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002R)\u0010\u008d\u0002\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0002\u0010ç\u0001\u001a\u0006\b\u008d\u0002\u0010\u0089\u0002\"\u0006\b\u008e\u0002\u0010\u008b\u0002R)\u0010\u0090\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020!0\u008c\u00010\u008b\u00018\u0006¢\u0006\u000f\n\u0005\b/\u0010\u008e\u0001\u001a\u0006\b\u008f\u0002\u0010\u0090\u0001R!\u0010\u0093\u0002\u001a\u000b\u0012\u0004\u0012\u00020!\u0018\u00010\u0091\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0012\u0010\u0092\u0002R\u001c\u0010\u0095\u0002\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0089\u0001R\u001c\u0010\u0097\u0002\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0089\u0001R\u001c\u0010\u0099\u0002\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0089\u0001¨\u0006\u009f\u0002"}, d2 = {"Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseViewModel;", "Lze0/q;", "Li80/b;", "O1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/QuickSetupInfoParams;", "i0", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/DeviceTimeParams;", "U0", "Lpf0/j;", "R1", "", "deviceBLEMac", "p0", "q2", "deviceIdMd5", "B0", "o0", "v2", "L1", "", "errorCode", "J1", "K1", "l0", "m0", "H0", "r2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "T1", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "N0", "", "I1", "Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;", "z0", "Lze0/r;", "emitter", "v0", "t0", "s0", "", "throwable", "C1", "W0", NotificationCompat.CATEGORY_EVENT, "p2", "errorStr", "W1", Device.DEVICE_MODEL, "Z1", "j0", "M1", "j1", "o1", "d2", "c1", "g2", "a2", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", ResetParams.WIFI, "r0", "y1", "n0", "A1", "G1", "S1", "onCleared", "F0", "k0", "K0", "h0", "Z0", "X0", "F1", "Lr10/d;", "kotlin.jvm.PlatformType", "a", "Lr10/d;", "g1", "()Lr10/d;", "mSP", "Lcom/tplink/iot/robot/common/RobotDeviceModel;", "b", "Lcom/tplink/iot/robot/common/RobotDeviceModel;", "T0", "()Lcom/tplink/iot/robot/common/RobotDeviceModel;", "setCurrentDeviceModel", "(Lcom/tplink/iot/robot/common/RobotDeviceModel;)V", "currentDeviceModel", "Lle0/b;", "c", "Lle0/b;", "getClientParams", "()Lle0/b;", "setClientParams", "(Lle0/b;)V", "clientParams", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "getMTPIoTClientManager", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "getMFamilyManagerRepository", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "mFamilyManagerRepository", "Lcom/tplink/libtapoiotapi/repository/ble/TapoIoTBleRepository;", "f", "Lcom/tplink/libtapoiotapi/repository/ble/TapoIoTBleRepository;", "getMTapoIoTBleRepository", "()Lcom/tplink/libtapoiotapi/repository/ble/TapoIoTBleRepository;", "mTapoIoTBleRepository", "Lcom/tplink/libcommonapi/repository/QuickSetupCloudRepository;", "g", "Lcom/tplink/libcommonapi/repository/QuickSetupCloudRepository;", "getMQuickSetupCloudRepository", "()Lcom/tplink/libcommonapi/repository/QuickSetupCloudRepository;", "mQuickSetupCloudRepository", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSetupRepository;", "i", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSetupRepository;", "getMRobotSetupRepository", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSetupRepository;", "n2", "(Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSetupRepository;)V", "mRobotSetupRepository", "Lio/reactivex/disposables/a;", "k", "Lio/reactivex/disposables/a;", "compositeDisposable", "Lio/reactivex/disposables/b;", "o", "Lio/reactivex/disposables/b;", "bleScanDisposable", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "p", "Landroidx/lifecycle/MutableLiveData;", "w1", "()Landroidx/lifecycle/MutableLiveData;", "toolbarEvent", "q", "I0", "bleSearchingDeviceEvent", "r", "m1", "qsComponentListEvent", "s", "r1", "scanApListEvent", "v", "u1", "setQsInfoEvent", "w", "getGetConnectStatusEvent", "getConnectStatusEvent", "x", "Q0", "connectErrorEvent", "y", "t1", "setQsExtraInfoEvent", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/InheritInfoResult;", "z", "b1", "getInheritInfoLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "s1", "setInheritInfoEvent", "B", "Li80/b;", "getTdpConnectResultV2", "()Li80/b;", "o2", "(Li80/b;)V", "tdpConnectResultV2", "H", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "getMRobotQsComponent", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "m2", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;)V", "mRobotQsComponent", "I", "getMRobotComponent", "l2", "mRobotComponent", "L", "getLongitude", "()I", "k2", "(I)V", "longitude", "M", "getLatitude", "j2", "latitude", "P", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "J0", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "V1", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;)V", "chooseWifi", "Landroidx/databinding/ObservableList;", "Q", "Landroidx/databinding/ObservableList;", "x1", "()Landroidx/databinding/ObservableList;", "wifiList", "Landroidx/databinding/ObservableBoolean;", ExifInterface.LONGITUDE_WEST, "Landroidx/databinding/ObservableBoolean;", "H1", "()Landroidx/databinding/ObservableBoolean;", "isWepSupported", "X", "D1", "isSavePwd", "Landroidx/databinding/ObservableField;", "Y", "Landroidx/databinding/ObservableField;", "v1", "()Landroidx/databinding/ObservableField;", "ssid", "Z", "i1", "password", "f1", "keyType", "B1", "isKeepInherit", "Y0", Device.DEVICE_NAME, "p1", "n1", "roomName", "V0", "deviceAvatar", "E1", "isSetFamilyRoom", "Ljava/lang/String;", "R0", "()Ljava/lang/String;", "X1", "(Ljava/lang/String;)V", "currentBleMac", "S0", "Y1", "currentDeviceId", "", "J", "h1", "()J", "setOnboardingStartTime", "(J)V", "onboardingStartTime", "b2", "isTDPFindFinish", "()Z", "setTDPFindFinish", "(Z)V", "i2", "isCloudFindFinish", "setCloudFindFinish", "a1", "findDeviceLiveData", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/subjects/PublishSubject;", "subject", "x2", "cloudDeviceEmitterDisposable", "y2", "cloudDeviceRepeatDisposable", "V2", "tdpDisposable", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "p3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSetupViewModel extends RobotSetupBaseViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> setInheritInfoEvent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private i80.b tdpConnectResultV2;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private RobotComponent mRobotQsComponent;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private RobotComponent mRobotComponent;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private int longitude;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private int latitude;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private String currentDeviceId;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private WirelessScanInfoBean chooseWifi;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final ObservableList<WirelessScanInfoBean> wifiList;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private long onboardingStartTime;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private io.reactivex.disposables.b tdpDisposable;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final ObservableBoolean isWepSupported;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final ObservableBoolean isSavePwd;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final ObservableField<String> ssid;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final ObservableField<String> password;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r10.d mSP;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RobotDeviceModel currentDeviceModel;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isKeepInherit;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private boolean isTDPFindFinish;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private le0.b clientParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager mTPIoTClientManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final FamilyManagerRepository mFamilyManagerRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TapoIoTBleRepository mTapoIoTBleRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final QuickSetupCloudRepository mQuickSetupCloudRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotSetupRepository mRobotSetupRepository;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> deviceName;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private boolean isCloudFindFinish;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b bleScanDisposable;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> toolbarEvent;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> keyType;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> roomName;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> findDeviceLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> bleSearchingDeviceEvent;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> qsComponentListEvent;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> scanApListEvent;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> setQsInfoEvent;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> deviceAvatar;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private PublishSubject<Boolean> subject;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> getConnectStatusEvent;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<String>> connectErrorEvent;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSetFamilyRoom;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b cloudDeviceEmitterDisposable;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> setQsExtraInfoEvent;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private String currentBleMac;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b cloudDeviceRepeatDisposable;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<InheritInfoResult>> getInheritInfoLiveData;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final String f47813v3 = "RobotSetup";

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final int f47803m4 = 20001;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private static final int f47804n4 = TDPDefine.TDP_SERVER_PORT;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private static final long f47805o4 = 120;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private static final long f47807p4 = 110;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private static final int f47808q4 = 543;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private static final int f47809r4 = 544;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private static final int f47810s4 = 545;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private static final int f47811t4 = 546;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private static final int f47812u4 = 547;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private static final int f47814v4 = 548;

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotSetupViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\u00020\t8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR \u0010\u000f\u001a\u00020\t8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\rR \u0010\u0012\u001a\u00020\t8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0015\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel$a;", "", "", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getTAG$annotations", "()V", "", "TOOLBAR_CANCEL", "I", "d", "()I", "getTOOLBAR_CANCEL$annotations", "TOOLBAR_BACK", "c", "getTOOLBAR_BACK$annotations", "CLOUD_DEVICE_LIST_FAIL", "a", "getCLOUD_DEVICE_LIST_FAIL$annotations", "ERR_CODE_COMMON_FAIL", "ERR_CODE_SUCCESS", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a() {
            return RobotSetupViewModel.f47814v4;
        }

        public final String b() {
            return RobotSetupViewModel.f47813v3;
        }

        public final int c() {
            return RobotSetupViewModel.f47804n4;
        }

        public final int d() {
            return RobotSetupViewModel.f47803m4;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotSetupViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.mSP = r10.d.H0();
        this.currentDeviceModel = RobotDeviceModel.ROBOT_RV10;
        s7.a aVarA = s7.b.a(u10.a.g(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(TPAppCloudContext…lientManager::class.java)");
        this.mTPIoTClientManager = (TPIoTClientManager) aVarA;
        s7.a aVarA2 = s7.b.a(u10.a.g(), FamilyManagerRepository.class);
        kotlin.jvm.internal.j.g(aVarA2, "create(TPAppCloudContext…erRepository::class.java)");
        this.mFamilyManagerRepository = (FamilyManagerRepository) aVarA2;
        s7.a aVarA3 = s7.b.a(u10.a.g(), TapoIoTBleRepository.class);
        kotlin.jvm.internal.j.g(aVarA3, "create(TPAppCloudContext…leRepository::class.java)");
        this.mTapoIoTBleRepository = (TapoIoTBleRepository) aVarA3;
        s7.a aVarA4 = s7.b.a(u10.a.g(), QuickSetupCloudRepository.class);
        kotlin.jvm.internal.j.g(aVarA4, "create(TPAppCloudContext…udRepository::class.java)");
        this.mQuickSetupCloudRepository = (QuickSetupCloudRepository) aVarA4;
        this.compositeDisposable = new io.reactivex.disposables.a();
        this.toolbarEvent = new MutableLiveData<>();
        this.bleSearchingDeviceEvent = new MutableLiveData<>();
        this.qsComponentListEvent = new MutableLiveData<>();
        this.scanApListEvent = new MutableLiveData<>();
        this.setQsInfoEvent = new MutableLiveData<>();
        this.getConnectStatusEvent = new MutableLiveData<>();
        this.connectErrorEvent = new MutableLiveData<>();
        this.setQsExtraInfoEvent = new MutableLiveData<>();
        this.getInheritInfoLiveData = new MutableLiveData<>();
        this.setInheritInfoEvent = new MutableLiveData<>();
        this.wifiList = new ObservableArrayList();
        this.isWepSupported = new ObservableBoolean(false);
        this.isSavePwd = new ObservableBoolean(true);
        this.ssid = new ObservableField<>("");
        this.password = new ObservableField<>("");
        this.keyType = new ObservableField<>("wpa2_psk");
        this.isKeepInherit = new ObservableBoolean(false);
        this.deviceName = new ObservableField<>("");
        this.roomName = new ObservableField<>("");
        this.deviceAvatar = new ObservableField<>("");
        this.isSetFamilyRoom = new ObservableBoolean(false);
        this.onboardingStartTime = System.currentTimeMillis();
        this.findDeviceLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(RobotSetupViewModel this$0, String deviceIdMd5, ze0.r emitter) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceIdMd5, "$deviceIdMd5");
        kotlin.jvm.internal.j.h(emitter, "emitter");
        this$0.v0(deviceIdMd5, emitter);
    }

    private final void B0(String str) {
        qb0.a.f(f47813v3, "start findDeviceByCloud deviceIdMd5=" + str);
        if (this.mRobotSetupRepository == null) {
            this.findDeviceLiveData.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        ze0.q<IoTDataWrapper<Boolean>> qVarZ0 = z0(str);
        ze0.q<IoTDataWrapper<Boolean>> qVarN = qVarZ0 != null ? qVarZ0.N(new df0.n() { // from class: com.tplink.iot.robot.onboarding.viewmodel.r
            @Override // df0.n
            public final boolean test(Object obj) {
                return RobotSetupViewModel.C0((IoTDataWrapper) obj);
            }
        }) : null;
        kotlin.jvm.internal.j.e(qVarN);
        ze0.q<IoTDataWrapper<Boolean>> qVarC1 = qVarN.c1(f47807p4, TimeUnit.SECONDS);
        final yf0.l<IoTDataWrapper<Boolean>, pf0.j> lVar = new yf0.l<IoTDataWrapper<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$findDeviceByCloud$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTDataWrapper<Boolean> ioTDataWrapper) {
                invoke2(ioTDataWrapper);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTDataWrapper<Boolean> ioTDataWrapper) {
                qb0.a.f(RobotSetupViewModel.INSTANCE.b(), "findDeviceByCloud doOnNext 2222");
                this.this$0.o0();
            }
        };
        ze0.q<IoTDataWrapper<Boolean>> qVarG = qVarC1.G(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.s
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.D0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$findDeviceByCloud$3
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
                RobotSetupViewModel.Companion companion = RobotSetupViewModel.INSTANCE;
                qb0.a.f(companion.b(), "findDeviceByCloud doOnError 1111:" + th2.getMessage());
                this.this$0.J1(companion.a());
            }
        };
        this.cloudDeviceEmitterDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.t
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.E0(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C0(IoTDataWrapper it) {
        kotlin.jvm.internal.j.h(it, "it");
        Object data = it.getData();
        kotlin.jvm.internal.j.g(data, "it.data");
        return ((Boolean) data).booleanValue();
    }

    private final boolean C1(Throwable throwable) {
        return (throwable instanceof ConnectException) || (throwable instanceof IoTTransportException) || (throwable instanceof TimeoutException) || (throwable instanceof InterruptedIOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void H0() {
        PublishSubject<Boolean> publishSubject = this.subject;
        if (publishSubject == null || publishSubject.t1()) {
            return;
        }
        publishSubject.onNext(Boolean.TRUE);
        publishSubject.onComplete();
        if (!this.isTDPFindFinish) {
            m0();
        }
        if (this.isCloudFindFinish) {
            return;
        }
        l0();
    }

    private final boolean I1() {
        return wb0.b.i(getApplication()) && wb0.b.h(getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J1(int i11) {
        this.isCloudFindFinish = true;
        K1(i11);
    }

    private final void K1(int i11) {
        PublishSubject<Boolean> publishSubject;
        if (!this.isTDPFindFinish || !this.isCloudFindFinish || (publishSubject = this.subject) == null || publishSubject.t1()) {
            return;
        }
        publishSubject.onNext(Boolean.FALSE);
        publishSubject.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L1() {
        this.isTDPFindFinish = true;
        K1(f47808q4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<RobotComponent> N0(final TPRobotDeviceContext deviceContext) {
        ze0.q<RobotComponent> qVarA0 = ((RobotSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(deviceContext, RobotSetupRepository.class)).getComponentNegotiation().R0(jf0.a.c()).o0(bf0.a.a()).A0(1L, new df0.n() { // from class: com.tplink.iot.robot.onboarding.viewmodel.i0
            @Override // df0.n
            public final boolean test(Object obj) {
                return RobotSetupViewModel.O0(this.f47869a, (Throwable) obj);
            }
        });
        final yf0.l<RobotComponent, pf0.j> lVar = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getComponentNegotiation$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent) {
                qb0.a.d(RobotSetupViewModel.INSTANCE.b(), "ComponentNegotiation=" + xc0.b.g(robotComponent));
                this.this$0.getMSP().P1(deviceContext.getDeviceIdMD5(), xc0.b.i(new w80.b(null, robotComponent.getComponentList())));
                if (deviceContext.getRobotDevice() != null) {
                    RobotBaseDeviceInfo robotBaseDeviceInfo = new RobotBaseDeviceInfo();
                    robotBaseDeviceInfo.setRobotComponent(robotComponent);
                    ALRobotDevice robotDevice = deviceContext.getRobotDevice();
                    if (robotDevice == null) {
                        return;
                    }
                    robotDevice.setRobotBaseDeviceInfo(robotBaseDeviceInfo);
                }
            }
        };
        ze0.q<RobotComponent> qVarG = qVarA0.G(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.k0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.P0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "private fun getComponent…   }\n            }\n\n    }");
        return qVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O0(RobotSetupViewModel this$0, Throwable it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        return this$0.C1(it);
    }

    private final ze0.q<i80.b> O1() {
        oe0.t tVar = new oe0.t("00008641-0000-1000-8000-00805f9b34fb");
        le0.b bVar = new le0.b(null, "00008641-0000-1000-8000-00805f9b34fb", "00008882-0000-1000-8000-00805f9b34fb", "00008883-0000-1000-8000-00805f9b34fb", 200);
        this.clientParams = bVar;
        ze0.q<i80.b> qVarO0 = this.mTapoIoTBleRepository.j(AppContext.f64084c, tVar, bVar).o0(bf0.a.a());
        final yf0.l<i80.b, pf0.j> lVar = new yf0.l<i80.b, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$scanBLEDeviceAndOpenBLEClient$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(i80.b bVar2) {
                invoke2(bVar2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(i80.b bVar2) {
                if (bVar2.d() && (bVar2.c() instanceof TPRobotDeviceContext)) {
                    this.this$0.X1(bVar2.a());
                    RobotSetupViewModel robotSetupViewModel = this.this$0;
                    TPBaseDeviceContext tPBaseDeviceContextC = bVar2.c();
                    kotlin.jvm.internal.j.f(tPBaseDeviceContextC, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext");
                    robotSetupViewModel.n2((RobotSetupRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d((TPRobotDeviceContext) tPBaseDeviceContextC, RobotSetupRepository.class));
                }
            }
        };
        ze0.q<i80.b> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.l0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.P1(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$scanBLEDeviceAndOpenBLEClient$2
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
                qb0.a.f(RobotSetupViewModel.INSTANCE.b(), "scanBLEDeviceAndOpenBLEClient--deviceMode=" + this.this$0.getCurrentDeviceModel() + "---error=" + th2.getMessage());
            }
        };
        ze0.q<i80.b> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.m0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.Q1(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "private fun scanBLEDevic…sage)\n            }\n    }");
        return qVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void R1() {
        ze0.a aVarCloseDeviceBLE;
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null || (aVarCloseDeviceBLE = robotSetupRepository.closeDeviceBLE()) == null) {
            return;
        }
        aVarCloseDeviceBLE.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<RobotComponent> T1(String deviceIdMd5) {
        ze0.q<i80.b> qVarO0 = this.mTPIoTClientManager.i3(AppContext.f64084c, 60, deviceIdMd5).o0(bf0.a.a());
        final yf0.l<i80.b, ze0.t<? extends RobotComponent>> lVar = new yf0.l<i80.b, ze0.t<? extends RobotComponent>>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$sendTDPBroadcast$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends RobotComponent> invoke(i80.b connectResult) {
                kotlin.jvm.internal.j.h(connectResult, "connectResult");
                if (!connectResult.d() || !(connectResult.c() instanceof TPRobotDeviceContext)) {
                    return ze0.q.h0(new RobotComponent(new ArrayList()));
                }
                RobotSetupViewModel robotSetupViewModel = this.this$0;
                TPBaseDeviceContext tPBaseDeviceContextC = connectResult.c();
                kotlin.jvm.internal.j.f(tPBaseDeviceContextC, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext");
                return robotSetupViewModel.N0((TPRobotDeviceContext) tPBaseDeviceContextC);
            }
        };
        ze0.q qVarP = qVarO0.P(new df0.l() { // from class: com.tplink.iot.robot.onboarding.viewmodel.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupViewModel.U1(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "private fun sendTDPBroad…t()))\n            }\n    }");
        return qVarP;
    }

    private final DeviceTimeParams U0() {
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        TimeZone timeZone = TimeZone.getDefault();
        DeviceTimeParams deviceTimeParams = new DeviceTimeParams(jCurrentTimeMillis, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
        if (com.tplink.iot.view.quicksetup.base.j.V(Integer.valueOf(this.longitude), Integer.valueOf(this.latitude))) {
            deviceTimeParams.setLongitude(Integer.valueOf(this.longitude));
            deviceTimeParams.setLatitude(Integer.valueOf(this.latitude));
        }
        return deviceTimeParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t U1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final String W0() {
        TPRobotDeviceContext ioTDeviceContext;
        ALRobotDevice ioTDevice;
        String str = this.currentDeviceId;
        if (str != null) {
            return str;
        }
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null || (ioTDeviceContext = robotSetupRepository.getIoTDeviceContext()) == null || (ioTDevice = ioTDeviceContext.getIoTDevice()) == null) {
            return null;
        }
        return ioTDevice.getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b2(RobotSetupViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setQsExtraInfoEvent.setValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final QuickSetupInfoParams i0() {
        String str;
        String cloudUserName;
        QuickSetupInfoParams quickSetupInfoParams = new QuickSetupInfoParams();
        quickSetupInfoParams.setWireless(new WirelessInfoParams(this.ssid.get(), this.password.get(), this.keyType.get()));
        quickSetupInfoParams.setTime(U0());
        LoginAccountParams loginAccountParams = new LoginAccountParams();
        String password = "";
        if (u10.a.g() == null || u10.a.g().e() == null) {
            str = "";
        } else {
            TCAccountBean tCAccountBeanE = u10.a.g().e();
            if (tCAccountBeanE == null || tCAccountBeanE.getCloudUserName() == null) {
                cloudUserName = "";
            } else {
                cloudUserName = tCAccountBeanE.getCloudUserName();
                kotlin.jvm.internal.j.g(cloudUserName, "accountBean.cloudUserName");
            }
            if (tCAccountBeanE != null && tCAccountBeanE.getPassword() != null) {
                password = tCAccountBeanE.getPassword();
                kotlin.jvm.internal.j.g(password, "accountBean.password");
            }
            str = password;
            password = cloudUserName;
        }
        loginAccountParams.setUsername(password);
        loginAccountParams.setPassword(str);
        quickSetupInfoParams.setAccount(loginAccountParams);
        return quickSetupInfoParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void l0() {
        io.reactivex.disposables.b bVar = this.cloudDeviceRepeatDisposable;
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.cloudDeviceEmitterDisposable;
        if (bVar2 == null || bVar2.isDisposed()) {
            return;
        }
        bVar2.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void m0() {
        io.reactivex.disposables.b bVar = this.cloudDeviceEmitterDisposable;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        bVar.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0() {
        this.isCloudFindFinish = true;
        H0();
    }

    private final void p0(String str) {
        ze0.q qVarQ = ze0.q.h0(Boolean.TRUE).q(3L, TimeUnit.SECONDS);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$delayCloseAppBLE$1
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
                this.this$0.n0();
            }
        };
        qVarQ.G(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.p0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.q0(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void q2() {
        this.mTapoIoTBleRepository.m();
    }

    private final void r2(final String str) {
        ze0.q qVarH0 = ze0.q.h0(Boolean.valueOf(I1()));
        final yf0.l<Boolean, ze0.t<? extends RobotComponent>> lVar = new yf0.l<Boolean, ze0.t<? extends RobotComponent>>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$tdpFindDevice$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends RobotComponent> invoke(Boolean isWiFiConnected) {
                kotlin.jvm.internal.j.h(isWiFiConnected, "isWiFiConnected");
                if (isWiFiConnected.booleanValue()) {
                    return this.this$0.T1(str);
                }
                ze0.q qVarH02 = ze0.q.h0(new RobotComponent(new ArrayList()));
                kotlin.jvm.internal.j.g(qVarH02, "{\n                    Ob…ist()))\n                }");
                return qVarH02;
            }
        };
        ze0.q qVarO0 = qVarH0.P(new df0.l() { // from class: com.tplink.iot.robot.onboarding.viewmodel.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupViewModel.s2(lVar, obj);
            }
        }).o0(bf0.a.a());
        final yf0.l<RobotComponent, pf0.j> lVar2 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$tdpFindDevice$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent) {
                if (!(!robotComponent.getComponentList().isEmpty())) {
                    this.this$0.L1();
                } else {
                    qb0.a.d(RobotSetupViewModel.INSTANCE.b(), "TDP find====");
                    this.this$0.v2();
                }
            }
        };
        df0.g gVar = new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.x
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.t2(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$tdpFindDevice$3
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
                this.this$0.v2();
            }
        };
        this.tdpDisposable = qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.z
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.u2(lVar3, obj);
            }
        });
    }

    private final ze0.q<Boolean> s0(String deviceIdMd5) {
        ze0.q<Boolean> qVarI = this.mQuickSetupCloudRepository.i(deviceIdMd5);
        kotlin.jvm.internal.j.g(qVarI, "mQuickSetupCloudReposito…ceByAllCloud(deviceIdMd5)");
        return qVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t s2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final ze0.q<Boolean> t0(final String deviceIdMd5) {
        ze0.q qVarP = ze0.q.f1(3L, TimeUnit.SECONDS).P(new df0.l() { // from class: com.tplink.iot.robot.onboarding.viewmodel.n0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotSetupViewModel.u0(this.f47879a, deviceIdMd5, ((Long) obj).longValue());
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "timer(3, TimeUnit.SECOND…viceIdMd5)\n            })");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t u0(RobotSetupViewModel this$0, String deviceIdMd5, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceIdMd5, "$deviceIdMd5");
        return this$0.s0(deviceIdMd5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void v0(String str, final ze0.r<IoTDataWrapper<Boolean>> rVar) {
        final IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(Boolean.TRUE, null);
        ze0.q<Boolean> qVarW0 = t0(str).w0(new df0.e() { // from class: com.tplink.iot.robot.onboarding.viewmodel.f0
            @Override // df0.e
            public final boolean a() {
                return RobotSetupViewModel.w0(ioTDataWrapper, rVar);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$findCloudDeviceByDeviceIdMd5Repeat$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(boolean z11) {
                ioTDataWrapper.setData(Boolean.valueOf(z11));
                rVar.onNext(ioTDataWrapper);
            }
        };
        ze0.q<Boolean> qVarG = qVarW0.G(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.g0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.x0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$findCloudDeviceByDeviceIdMd5Repeat$3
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
            public final void invoke2(Throwable error) {
                kotlin.jvm.internal.j.h(error, "error");
                rVar.onError(error);
            }
        };
        this.cloudDeviceRepeatDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.h0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.y0(lVar2, obj);
            }
        }).R0(jf0.a.c()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v2() {
        this.isTDPFindFinish = true;
        H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w0(IoTDataWrapper dataWrapper, ze0.r emitter) {
        kotlin.jvm.internal.j.h(dataWrapper, "$dataWrapper");
        kotlin.jvm.internal.j.h(emitter, "$emitter");
        Boolean stop = (Boolean) dataWrapper.getData();
        kotlin.jvm.internal.j.g(stop, "stop");
        if (stop.booleanValue()) {
            emitter.onComplete();
        }
        return stop.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.q<IoTDataWrapper<Boolean>> z0(final String deviceIdMd5) {
        ze0.q<IoTDataWrapper<Boolean>> qVarO = ze0.q.o(new ze0.s() { // from class: com.tplink.iot.robot.onboarding.viewmodel.e0
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) {
                RobotSetupViewModel.A0(this.f47860a, deviceIdMd5, rVar);
            }
        });
        kotlin.jvm.internal.j.g(qVarO, "create<IoTDataWrapper<Bo…dMd5, emitter)\n        })");
        return qVarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final boolean A1() {
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        return robotSetupRepository != null && robotSetupRepository.isBLETMPAvailable();
    }

    /* JADX INFO: renamed from: B1, reason: from getter */
    public final ObservableBoolean getIsKeepInherit() {
        return this.isKeepInherit;
    }

    /* JADX INFO: renamed from: D1, reason: from getter */
    public final ObservableBoolean getIsSavePwd() {
        return this.isSavePwd;
    }

    /* JADX INFO: renamed from: E1, reason: from getter */
    public final ObservableBoolean getIsSetFamilyRoom() {
        return this.isSetFamilyRoom;
    }

    public final void F0() {
        k0();
        String str = this.currentDeviceId;
        if (str == null || str.length() == 0) {
            this.findDeviceLiveData.postValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        String strH = ac0.a.h(this.currentDeviceId);
        kotlin.jvm.internal.j.g(strH, "getMD5String(currentDeviceId)");
        this.subject = PublishSubject.x1();
        BaseALIoTDevice baseALIoTDeviceS1 = this.mTPIoTClientManager.s1(strH);
        if (baseALIoTDeviceS1 instanceof ALRobotDevice) {
            ((ALRobotDevice) baseALIoTDeviceS1).setTDPDevice(null);
        }
        this.isTDPFindFinish = false;
        this.isCloudFindFinish = false;
        B0(strH);
        r2(strH);
        PublishSubject<Boolean> publishSubject = this.subject;
        kotlin.jvm.internal.j.e(publishSubject);
        ze0.q<Boolean> qVarT0 = publishSubject.c1(f47805o4, TimeUnit.SECONDS).t0(Boolean.FALSE);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$findDeviceByTDPAndCloud$1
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
                this.this$0.k0();
                this.this$0.a1().postValue(new p20.a<>(bool));
            }
        };
        qVarT0.G(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.n
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.G0(lVar, obj);
            }
        }).L0();
    }

    public final boolean F1() {
        return true;
    }

    public final boolean G1() {
        LiveData<RobotComponent> liveDataN2;
        RobotComponent value;
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null || (liveDataN2 = robotSetupRepository.n2()) == null || (value = liveDataN2.getValue()) == null) {
            return false;
        }
        return value.isSupportMapManagement();
    }

    /* JADX INFO: renamed from: H1, reason: from getter */
    public final ObservableBoolean getIsWepSupported() {
        return this.isWepSupported;
    }

    public final MutableLiveData<p20.a<Integer>> I0() {
        return this.bleSearchingDeviceEvent;
    }

    /* JADX INFO: renamed from: J0, reason: from getter */
    public final WirelessScanInfoBean getChooseWifi() {
        return this.chooseWifi;
    }

    public final void K0() {
        io.reactivex.disposables.b bVarN0;
        ze0.q<IoTDataWrapper<RobotComponent>> qVarH2;
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null) {
            return;
        }
        if (robotSetupRepository == null || (qVarH2 = robotSetupRepository.h2()) == null) {
            bVarN0 = null;
        } else {
            final yf0.l<IoTDataWrapper<RobotComponent>, pf0.j> lVar = new yf0.l<IoTDataWrapper<RobotComponent>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getComponent$disposable$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(IoTDataWrapper<RobotComponent> ioTDataWrapper) {
                    invoke2(ioTDataWrapper);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(IoTDataWrapper<RobotComponent> ioTDataWrapper) {
                    this.this$0.l2(ioTDataWrapper.getData());
                }
            };
            df0.g<? super IoTDataWrapper<RobotComponent>> gVar = new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.j0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.L0(lVar, obj);
                }
            };
            final RobotSetupViewModel$getComponent$disposable$2 robotSetupViewModel$getComponent$disposable$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getComponent$disposable$2
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    Log.e(RobotSetupViewModel.INSTANCE.b(), "getComponent: ", th2);
                }
            };
            bVarN0 = qVarH2.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.o0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.M0(robotSetupViewModel$getComponent$disposable$2, obj);
                }
            });
        }
        if (bVarN0 != null) {
            this.compositeDisposable.c(bVarN0);
        }
    }

    public final void M1() {
        ze0.q<i80.b> qVarO1 = O1();
        final yf0.l<i80.b, pf0.j> lVar = new yf0.l<i80.b, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$scanBLEDevice$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(i80.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(i80.b bVar) {
                if (bVar.b() == 0) {
                    this.this$0.o2(bVar);
                }
                this.this$0.I0().setValue(new p20.a<>(Integer.valueOf(bVar.b())));
            }
        };
        this.bleScanDisposable = qVarO1.M0(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.d0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.N1(lVar, obj);
            }
        });
    }

    public final MutableLiveData<p20.a<String>> Q0() {
        return this.connectErrorEvent;
    }

    /* JADX INFO: renamed from: R0, reason: from getter */
    public final String getCurrentBleMac() {
        return this.currentBleMac;
    }

    /* JADX INFO: renamed from: S0, reason: from getter */
    public final String getCurrentDeviceId() {
        return this.currentDeviceId;
    }

    public final void S1(String str) {
        q2();
        R1();
        if (str != null) {
            p0(str);
        }
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final RobotDeviceModel getCurrentDeviceModel() {
        return this.currentDeviceModel;
    }

    public final ObservableField<String> V0() {
        return this.deviceAvatar;
    }

    public final void V1(WirelessScanInfoBean wirelessScanInfoBean) {
        this.chooseWifi = wirelessScanInfoBean;
    }

    public final void W1(String errorStr) {
        kotlin.jvm.internal.j.h(errorStr, "errorStr");
        this.connectErrorEvent.setValue(new p20.a<>(errorStr));
    }

    public final String X0() {
        TPRobotDeviceContext ioTDeviceContext;
        ALRobotDevice ioTDevice;
        String str = this.currentDeviceId;
        if (str == null || str.length() == 0) {
            return "";
        }
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null || (ioTDeviceContext = robotSetupRepository.getIoTDeviceContext()) == null || (ioTDevice = ioTDeviceContext.getIoTDevice()) == null) {
            return null;
        }
        return ioTDevice.getDeviceIdMD5();
    }

    public final void X1(String str) {
        this.currentBleMac = str;
    }

    public final ObservableField<String> Y0() {
        return this.deviceName;
    }

    public final void Y1(String str) {
        this.currentDeviceId = str;
    }

    public final String Z0() {
        String deviceType = EnumDeviceType.ROBOVAC.getDeviceType();
        kotlin.jvm.internal.j.g(deviceType, "ROBOVAC.deviceType");
        return deviceType;
    }

    public final void Z1(String deviceModel) {
        kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
        this.currentDeviceModel = RobotDeviceModel.INSTANCE.a(deviceModel);
    }

    public final MutableLiveData<p20.a<Boolean>> a1() {
        return this.findDeviceLiveData;
    }

    public final void a2() {
        ze0.a aVarX2;
        if (this.mRobotSetupRepository == null) {
            this.setQsExtraInfoEvent.setValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        io.reactivex.disposables.b bVarE = null;
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = new QuickSetupDeviceInfoBean(this.deviceName.get(), null);
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository != null && (aVarX2 = robotSetupRepository.x2(quickSetupDeviceInfoBean)) != null) {
            df0.a aVar = new df0.a() { // from class: com.tplink.iot.robot.onboarding.viewmodel.p
                @Override // df0.a
                public final void run() {
                    RobotSetupViewModel.b2(this.f47883a);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$setDeviceQsExtraInfo$disposable$2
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
                    this.this$0.t1().setValue(new p20.a<>(Boolean.FALSE));
                }
            };
            bVarE = aVarX2.E(aVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.q
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.c2(lVar, obj);
                }
            });
        }
        if (bVarE != null) {
            this.compositeDisposable.c(bVarE);
        }
    }

    public final MutableLiveData<zy.n<InheritInfoResult>> b1() {
        return this.getInheritInfoLiveData;
    }

    public final void c1() {
        String cloudUserName;
        ze0.q<InheritInfoResult> qVarL2;
        TCAccountBean tCAccountBeanE;
        io.reactivex.disposables.b bVarN0 = null;
        if (this.mRobotSetupRepository == null) {
            this.getInheritInfoLiveData.setValue(new zy.n<>(1, null));
            return;
        }
        if (u10.a.g() == null || u10.a.g().e() == null || (tCAccountBeanE = u10.a.g().e()) == null || tCAccountBeanE.getCloudUserName() == null) {
            cloudUserName = "";
        } else {
            cloudUserName = tCAccountBeanE.getCloudUserName();
            kotlin.jvm.internal.j.g(cloudUserName, "accountBean.cloudUserName");
        }
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository != null && (qVarL2 = robotSetupRepository.l2(new UserNameParams(cloudUserName))) != null) {
            final yf0.l<InheritInfoResult, pf0.j> lVar = new yf0.l<InheritInfoResult, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getInheritInfo$disposable$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(InheritInfoResult inheritInfoResult) {
                    invoke2(inheritInfoResult);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(InheritInfoResult inheritInfoResult) {
                    this.this$0.b1().setValue(new zy.n<>(0, inheritInfoResult));
                }
            };
            df0.g<? super InheritInfoResult> gVar = new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.u
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.d1(lVar, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getInheritInfo$disposable$2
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
                    this.this$0.b1().setValue(new zy.n<>(1, null));
                }
            };
            bVarN0 = qVarL2.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.v
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.e1(lVar2, obj);
                }
            });
        }
        if (bVarN0 != null) {
            this.compositeDisposable.c(bVarN0);
        }
    }

    public final void d2() {
        io.reactivex.disposables.b bVarN0;
        ze0.q<QuickSetupInfoResult> qVarY2;
        if (this.mRobotSetupRepository == null) {
            this.setQsInfoEvent.setValue(new p20.a<>(-1));
            qb0.a.f(f47813v3, "setDeviceQsInfo repository is null");
            return;
        }
        QuickSetupInfoParams quickSetupInfoParamsI0 = i0();
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null || (qVarY2 = robotSetupRepository.y2(quickSetupInfoParamsI0)) == null) {
            bVarN0 = null;
        } else {
            final yf0.l<QuickSetupInfoResult, pf0.j> lVar = new yf0.l<QuickSetupInfoResult, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$setDeviceQsInfo$disposable$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(QuickSetupInfoResult quickSetupInfoResult) {
                    invoke2(quickSetupInfoResult);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(QuickSetupInfoResult quickSetupInfoResult) {
                    this.this$0.Y1(quickSetupInfoResult.getDeviceId());
                    this.this$0.u1().setValue(new p20.a<>(0));
                }
            };
            df0.g<? super QuickSetupInfoResult> gVar = new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.s0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.f2(lVar, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$setDeviceQsInfo$disposable$2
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
                    int errorCode = th2 instanceof RobotException ? ((RobotException) th2).getErrorCode() : -1;
                    qb0.a.f(RobotSetupViewModel.INSTANCE.b(), "setDeviceQsInfo error=" + th2.getMessage() + "code=" + errorCode);
                    this.this$0.u1().setValue(new p20.a<>(Integer.valueOf(errorCode)));
                }
            };
            bVarN0 = qVarY2.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.t0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.e2(lVar2, obj);
                }
            });
        }
        if (bVarN0 != null) {
            this.compositeDisposable.c(bVarN0);
        }
    }

    public final ObservableField<String> f1() {
        return this.keyType;
    }

    /* JADX INFO: renamed from: g1, reason: from getter */
    public final r10.d getMSP() {
        return this.mSP;
    }

    public final void g2() {
        io.reactivex.disposables.b bVarN0;
        ze0.q<Boolean> qVarW2;
        InheritInfoParams inheritInfoParams = new InheritInfoParams(this.isKeepInherit.get());
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null) {
            this.setInheritInfoEvent.setValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        if (robotSetupRepository == null || (qVarW2 = robotSetupRepository.w2(inheritInfoParams)) == null) {
            bVarN0 = null;
        } else {
            final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$setInheritInfo$disposable$1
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
                    this.this$0.s1().setValue(new p20.a<>(Boolean.TRUE));
                }
            };
            df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.u0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.h2(lVar, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$setInheritInfo$disposable$2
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
                    this.this$0.s1().setValue(new p20.a<>(Boolean.FALSE));
                }
            };
            bVarN0 = qVarW2.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.o
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.i2(lVar2, obj);
                }
            });
        }
        if (bVarN0 != null) {
            this.compositeDisposable.c(bVarN0);
        }
    }

    public final void h0() {
        String strW0 = W0();
        qb0.a.q("HomeSort", "addCameraToCurrentFamilyCommonSortList deviceId: " + strW0);
        if (TextUtils.isEmpty(strW0)) {
            return;
        }
        this.mFamilyManagerRepository.U0(kotlin.collections.q.d(strW0));
    }

    /* JADX INFO: renamed from: h1, reason: from getter */
    public final long getOnboardingStartTime() {
        return this.onboardingStartTime;
    }

    public final ObservableField<String> i1() {
        return this.password;
    }

    public final void j0() {
        io.reactivex.disposables.b bVar = this.bleScanDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.bleSearchingDeviceEvent.setValue(new p20.a<>(0, true));
    }

    public final void j1() {
        io.reactivex.disposables.b bVarN0;
        ze0.q<RobotComponent> qVarM2;
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null) {
            this.qsComponentListEvent.setValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        if (robotSetupRepository == null || (qVarM2 = robotSetupRepository.m2()) == null) {
            bVarN0 = null;
        } else {
            final yf0.l<RobotComponent, pf0.j> lVar = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getQsComponentList$disposable$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                    invoke2(robotComponent);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(RobotComponent robotComponent) {
                    this.this$0.m2(robotComponent);
                    this.this$0.m1().setValue(new p20.a<>(Boolean.TRUE));
                }
            };
            df0.g<? super RobotComponent> gVar = new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.a0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.k1(lVar, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getQsComponentList$disposable$2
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
                    this.this$0.m1().setValue(new p20.a<>(Boolean.FALSE));
                }
            };
            bVarN0 = qVarM2.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.b0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.l1(lVar2, obj);
                }
            });
        }
        if (bVarN0 != null) {
            this.compositeDisposable.c(bVarN0);
        }
    }

    public final void j2(int i11) {
        this.latitude = i11;
    }

    public final void k0() {
        m0();
        l0();
    }

    public final void k2(int i11) {
        this.longitude = i11;
    }

    public final void l2(RobotComponent robotComponent) {
        this.mRobotComponent = robotComponent;
    }

    public final MutableLiveData<p20.a<Boolean>> m1() {
        return this.qsComponentListEvent;
    }

    public final void m2(RobotComponent robotComponent) {
        this.mRobotQsComponent = robotComponent;
    }

    public final void n0() {
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository != null) {
            robotSetupRepository.g2();
        }
    }

    public final ObservableField<String> n1() {
        return this.roomName;
    }

    public final void n2(RobotSetupRepository robotSetupRepository) {
        this.mRobotSetupRepository = robotSetupRepository;
    }

    public final void o1() {
        io.reactivex.disposables.b bVarN0;
        ze0.q<WirelessScanInfoResult> qVarO2;
        RobotSetupRepository robotSetupRepository = this.mRobotSetupRepository;
        if (robotSetupRepository == null) {
            this.scanApListEvent.setValue(new p20.a<>(Boolean.FALSE));
            return;
        }
        if (robotSetupRepository == null || (qVarO2 = robotSetupRepository.o2(new WirelessScanInfoParams(0))) == null) {
            bVarN0 = null;
        } else {
            final yf0.l<WirelessScanInfoResult, pf0.j> lVar = new yf0.l<WirelessScanInfoResult, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getScanAPList$disposable$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(WirelessScanInfoResult wirelessScanInfoResult) {
                    invoke2(wirelessScanInfoResult);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(WirelessScanInfoResult wirelessScanInfoResult) {
                    this.this$0.x1().clear();
                    List<WirelessScanInfoBean> apList = wirelessScanInfoResult.getApList();
                    if (apList != null) {
                        this.this$0.x1().addAll(apList);
                    }
                    this.this$0.getIsWepSupported().set(wirelessScanInfoResult.getWepSupported());
                    this.this$0.r1().setValue(new p20.a<>(Boolean.TRUE));
                }
            };
            df0.g<? super WirelessScanInfoResult> gVar = new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.q0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.p1(lVar, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$getScanAPList$disposable$2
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
                    this.this$0.r1().setValue(new p20.a<>(Boolean.FALSE));
                }
            };
            bVarN0 = qVarO2.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.r0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotSetupViewModel.q1(lVar2, obj);
                }
            });
        }
        if (bVarN0 != null) {
            this.compositeDisposable.c(bVarN0);
        }
    }

    public final void o2(i80.b bVar) {
        this.tdpConnectResultV2 = bVar;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }

    public final void p2(int i11) {
        this.toolbarEvent.setValue(new p20.a<>(Integer.valueOf(i11)));
    }

    public final void r0(WirelessScanInfoBean wifi) {
        kotlin.jvm.internal.j.h(wifi, "wifi");
        this.ssid.set(!TextUtils.isEmpty(wifi.getSsid()) ? wifi.getSsid() : "");
        String strC = g80.m.c(wifi.getSsid());
        if (kotlin.jvm.internal.j.c(wifi.getKeyType(), "none") && !TextUtils.isEmpty(strC)) {
            g80.m.d(new WirelessInfoParams(this.ssid.get(), "", ""));
            strC = "";
        }
        if (TextUtils.isEmpty(strC)) {
            this.isSavePwd.set(false);
            this.password.set("");
        } else {
            this.isSavePwd.set(true);
            this.password.set(strC);
        }
    }

    public final MutableLiveData<p20.a<Boolean>> r1() {
        return this.scanApListEvent;
    }

    public final MutableLiveData<p20.a<Boolean>> s1() {
        return this.setInheritInfoEvent;
    }

    public final MutableLiveData<p20.a<Boolean>> t1() {
        return this.setQsExtraInfoEvent;
    }

    public final MutableLiveData<p20.a<Integer>> u1() {
        return this.setQsInfoEvent;
    }

    public final ObservableField<String> v1() {
        return this.ssid;
    }

    public final MutableLiveData<p20.a<Integer>> w1() {
        return this.toolbarEvent;
    }

    public final ObservableList<WirelessScanInfoBean> x1() {
        return this.wifiList;
    }

    public final void y1() {
        io.reactivex.disposables.a aVar = this.compositeDisposable;
        ze0.q<DeviceLocationInfo> qVarG = m00.c.h().g(5000L);
        final yf0.l<DeviceLocationInfo, pf0.j> lVar = new yf0.l<DeviceLocationInfo, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel$initLongitudeLatitude$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DeviceLocationInfo deviceLocationInfo) {
                invoke2(deviceLocationInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceLocationInfo deviceLocationInfo) {
                if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                    return;
                }
                qb0.a.d("RobotOnBoarding", "location=[" + deviceLocationInfo.getLongitude() + StringUtil.COMMA + deviceLocationInfo.getLatitude() + ']');
                RobotSetupViewModel robotSetupViewModel = this.this$0;
                Integer latitude = deviceLocationInfo.getLatitude();
                kotlin.jvm.internal.j.g(latitude, "deviceLocationInfo.latitude");
                robotSetupViewModel.j2(latitude.intValue());
                RobotSetupViewModel robotSetupViewModel2 = this.this$0;
                Integer longitude = deviceLocationInfo.getLongitude();
                kotlin.jvm.internal.j.g(longitude, "deviceLocationInfo.longitude");
                robotSetupViewModel2.k2(longitude.intValue());
            }
        };
        aVar.c(qVarG.G(new df0.g() { // from class: com.tplink.iot.robot.onboarding.viewmodel.y
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSetupViewModel.z1(lVar, obj);
            }
        }).L0());
    }
}
