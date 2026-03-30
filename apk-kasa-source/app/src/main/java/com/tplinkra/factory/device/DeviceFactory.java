package com.tplinkra.factory.device;

import android.util.Log;
import com.tplinkra.common.logging.ConsoleLogger;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.Device;
import com.tplinkra.iot.config.Devices;
import com.tplinkra.iot.config.Factory;
import com.tplinkra.iot.config.SDKConfig;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.SmartDeviceRequestFactory;
import com.tplinkra.iot.devices.airconditioner.AirConditionerRequestFactory;
import com.tplinkra.iot.devices.camera.CameraRequestFactory;
import com.tplinkra.iot.devices.dimmable.DimmableRequestFactory;
import com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitchRequestFactory;
import com.tplinkra.iot.devices.hub.HubRequestFactory;
import com.tplinkra.iot.devices.light.LightRequestFactory;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsRequestFactory;
import com.tplinkra.iot.devices.lock.LockRequestFactory;
import com.tplinkra.iot.devices.meter.MeterRequestFactory;
import com.tplinkra.iot.devices.monitor.MonitorRequestFactory;
import com.tplinkra.iot.devices.pump.PumpRequestFactory;
import com.tplinkra.iot.devices.rangeextender.RangeExtenderRequestFactory;
import com.tplinkra.iot.devices.remotecontrol.RemoteControlRequestFactory;
import com.tplinkra.iot.devices.router.RouterRequestFactory;
import com.tplinkra.iot.devices.sensor.SensorRequestFactory;
import com.tplinkra.iot.devices.shade.ShadeRequestFactory;
import com.tplinkra.iot.devices.slot.SlotsRequestFactory;
import com.tplinkra.iot.devices.smartplug.SmartPlugRequestFactory;
import com.tplinkra.iot.devices.thermostat.ThermostatRequestFactory;
import com.tplinkra.iot.devices.windowcover.WindowCoverRequestFactory;
import com.tplinkra.iot.devices.zonecontroller.ZoneControllerRequestFactory;
import com.tplinkra.iot.discovery.DiscoveryRequestFactory;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.iot.messagebroker.MessageBrokerRequestFactory;
import com.tplinkra.iot.patches.PatchRequestFactory;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceFactory {
    private static final long DEFAULT_SUPPLIER_POLLING_INIITAL_DELAY_SECONDS = 600;
    private static final long DEFAULT_SUPPLIER_POLLING_PERIOD_SECONDS = 600;
    private static final String DEVICE_KEY = "%s";
    private static DeviceConfigSupplier SUPPLIER;
    private static final ConsoleLogger logger = ConsoleLogger.c("DeviceFactory");
    private static final SDKLogger sdkLogger = SDKLogger.v(DeviceFactory.class);
    private static Map<String, Set<String>> registeredDevicesTypes = new LinkedHashMap();
    private static Map<String, Constructor> deviceConstructors = new HashMap();
    private static Map<String, SmartDevice> devices = new HashMap();
    private static Set<String> devicesUsingTerminalID = new HashSet();
    private static boolean INITIALIZE_DEVICE_TYPES_FROM_SUPPLIER = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DeviceFactory.logger.f("Fetching device config updates ...");
                List<Device> list = DeviceFactory.SUPPLIER.get();
                int size = ((Configuration.getConfig().getFactory() == null || Configuration.getConfig().getFactory().getDevices() == null || Configuration.getConfig().getFactory().getDevices().getDevice() == null) ? new ArrayList<>() : Configuration.getConfig().getFactory().getDevices().getDevice()).size() - list.size();
                if (list.size() == 0) {
                    DeviceFactory.logger.f("Received device configs: " + list.size() + ", delta: " + size + ". Skip apply.");
                    return;
                }
                DeviceFactory.logger.f("Received device configs: " + list.size() + ", delta: " + size + ". Applying changes ...");
                Factory factory = Configuration.getConfig().getFactory();
                if (factory == null) {
                    factory = new Factory();
                    Configuration.getConfig().setFactory(factory);
                }
                Devices devices = factory.getDevices();
                if (devices == null) {
                    devices = new Devices();
                    factory.setDevices(devices);
                }
                devices.setDevice(list);
                if (DeviceFactory.INITIALIZE_DEVICE_TYPES_FROM_SUPPLIER) {
                    DeviceFactory.initDeviceTypes();
                }
                DeviceFactory.logger.f("Device config changes applied.");
            } catch (Exception e11) {
                DeviceFactory.logger.b("Unable to fetch device config updates: " + Utils.A(e11), e11);
            }
        }
    }

    static {
        initDeviceTypes();
        RequestFactory.setDeviceFactoryProvider(new DefaultDeviceFactoryProvider());
    }

    private static void addDeviceUsingTerminalID(String str, String str2) {
        String strPrepareDeviceType = prepareDeviceType(str, str2);
        if (TextUtils.a(strPrepareDeviceType)) {
            return;
        }
        devicesUsingTerminalID.add(strPrepareDeviceType);
    }

    private static void addToRegisteredDeviceTypes(String str, String str2) {
        Set<String> linkedHashSet = registeredDevicesTypes.get(str);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            registeredDevicesTypes.put(str, linkedHashSet);
        }
        linkedHashSet.add(str2);
    }

    public static boolean deviceUsesTerminalID(String str, String str2) {
        String strPrepareDeviceType = prepareDeviceType(str, str2);
        if (TextUtils.a(strPrepareDeviceType)) {
            return false;
        }
        return devicesUsingTerminalID.contains(strPrepareDeviceType);
    }

    public static void disableInitializeDeviceTypesFromSupplier() {
        INITIALIZE_DEVICE_TYPES_FROM_SUPPLIER = false;
    }

    public static List<DeviceContext> discoverDevices(IOTContext iOTContext) {
        return null;
    }

    public static boolean discoverUnknownDevices() {
        Factory factory = Configuration.getConfig().getFactory();
        if (factory == null) {
            return true;
        }
        return Utils.O(factory.a(), true);
    }

    public static void enableInitializeDeviceTypesFromSupplier() {
        INITIALIZE_DEVICE_TYPES_FROM_SUPPLIER = true;
    }

    public static Device getDeviceConfig(DeviceContext deviceContext) {
        String deviceModel = deviceContext.getDeviceModel();
        String model = deviceContext.getModel();
        String deviceType = deviceContext.getDeviceType();
        String hardwareVersion = deviceContext.getHardwareVersion();
        DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
        if (parentDeviceContext != null) {
            if (Utils.h0(deviceModel)) {
                deviceModel = parentDeviceContext.getDeviceModel();
            }
            if (Utils.h0(deviceType)) {
                deviceType = parentDeviceContext.getDeviceType();
            }
            if (Utils.h0(hardwareVersion)) {
                hardwareVersion = parentDeviceContext.getHardwareVersion();
            }
        }
        String strB = DiscoveryUtils.b(deviceType);
        if (Utils.h0(model)) {
            model = DiscoveryUtils.a(deviceModel, hardwareVersion);
        }
        return Configuration.getConfig().getFactory().getDevices().a(strB, model);
    }

    private static String getDevicesCacheKey(String str) {
        return String.format(DEVICE_KEY, prepareDeviceType(str, null));
    }

    public static String getModel(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String hardwareVersion = deviceContext.getHardwareVersion();
        String model = deviceContext.getModel();
        if (Utils.h0(model)) {
            model = deviceContext.getDeviceModel();
        }
        if (Utils.h0(model) && isClassAChildDevice(deviceContext) && deviceContext.getParentDeviceContext() != null) {
            model = Utils.M(deviceContext.getParentDeviceContext().getModel(), deviceContext.getParentDeviceContext().getDeviceModel());
            if (Utils.h0(hardwareVersion)) {
                hardwareVersion = deviceContext.getParentDeviceContext().getHardwareVersion();
            }
        }
        if (Utils.h0(model)) {
            return null;
        }
        return DiscoveryUtils.a(model, hardwareVersion);
    }

    public static String getModule(DeviceContext deviceContext) {
        Device deviceConfig = getDeviceConfig(deviceContext);
        if (deviceConfig == null) {
            return null;
        }
        return deviceConfig.getModule();
    }

    public static Set<String> getRegisteredDeviceTypes() {
        return registeredDevicesTypes.keySet();
    }

    public static Map<String, Set<String>> getRegisteredDeviceTypesAndModels() {
        return registeredDevicesTypes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initDeviceTypes() {
        try {
            SDKConfig config = Configuration.getConfig();
            if (config.getFactory() != null && config.getFactory().getDevices() != null && config.getFactory().getDevices().getDevice() != null) {
                for (Device device : config.getFactory().getDevices().getDevice()) {
                    String deviceType = device.getDeviceType();
                    String model = device.getModel();
                    registerDeviceType(deviceType, model, device.getImplementation());
                    if (Utils.O(device.getUseTerminalID(), false)) {
                        addDeviceUsingTerminalID(deviceType, model);
                    }
                }
            }
        } catch (Exception e11) {
            logger.b(e11.getMessage(), e11);
            throw new RuntimeException("Device Factory could not be initialized");
        }
    }

    public static void initializeFactories() {
        RequestFactory.d(new SmartDeviceRequestFactory());
        RequestFactory.d(new AirConditionerRequestFactory());
        RequestFactory.d(new DimmableRequestFactory());
        RequestFactory.d(new LightRequestFactory());
        RequestFactory.d(new LockRequestFactory());
        RequestFactory.d(new MeterRequestFactory());
        RequestFactory.d(new MonitorRequestFactory());
        RequestFactory.d(new PumpRequestFactory());
        RequestFactory.d(new RangeExtenderRequestFactory());
        RequestFactory.d(new RemoteControlRequestFactory());
        RequestFactory.d(new RouterRequestFactory());
        RequestFactory.d(new SensorRequestFactory());
        RequestFactory.d(new ShadeRequestFactory());
        RequestFactory.d(new SmartPlugRequestFactory());
        RequestFactory.d(new ThermostatRequestFactory());
        RequestFactory.d(new WindowCoverRequestFactory());
        RequestFactory.d(new ZoneControllerRequestFactory());
        RequestFactory.d(new PatchRequestFactory());
        RequestFactory.d(new MessageBrokerRequestFactory());
        RequestFactory.d(new CameraRequestFactory());
        RequestFactory.d(new DimmableSmartSwitchRequestFactory());
        RequestFactory.d(new SlotsRequestFactory());
        RequestFactory.d(new DiscoveryRequestFactory());
        RequestFactory.d(new HubRequestFactory());
        RequestFactory.d(new DimmableRequestFactory());
        RequestFactory.d(new DimmableSmartSwitchRequestFactory());
        RequestFactory.d(new DeviceLightingEffectsRequestFactory());
    }

    public static boolean isAvailable(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        String model = getModel(deviceContext);
        String strB = DiscoveryUtils.b(deviceContext.getDeviceType());
        if (Utils.f0(model, strB)) {
            return false;
        }
        if (isAvailable(strB, model)) {
            return true;
        }
        DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
        if (parentDeviceContext != null) {
            return isAvailable(parentDeviceContext);
        }
        return false;
    }

    public static boolean isChildDevice(DeviceContext deviceContext) {
        Device deviceConfig;
        if (deviceContext.getParentDeviceContext() == null || (deviceConfig = getDeviceConfig(deviceContext)) == null) {
            return false;
        }
        return Utils.O(deviceConfig.getChild(), false);
    }

    public static boolean isClassAChildDevice(DeviceContext deviceContext) {
        Device deviceConfig = getDeviceConfig(deviceContext);
        if (deviceConfig != null && DeviceRegistry.PARENT_CHILD_CLASS_A.equals(deviceConfig.getParentClassification())) {
            return Utils.O(deviceConfig.getChild(), false);
        }
        return false;
    }

    public static boolean isClassAParentDevice(DeviceContext deviceContext) {
        return isClassAParentDevice(getDeviceConfig(deviceContext));
    }

    public static boolean isClassAParentDiscoverable(DeviceContext deviceContext) {
        Device deviceConfig = getDeviceConfig(deviceContext);
        if (deviceConfig != null && isClassAParentDevice(deviceConfig)) {
            return Utils.O(deviceConfig.getParentDiscoverable(), true);
        }
        return false;
    }

    public static boolean isClassBChildDevice(DeviceContext deviceContext) {
        Device deviceConfig = getDeviceConfig(deviceContext);
        if (deviceConfig != null && DeviceRegistry.PARENT_CHILD_CLASS_B.equals(deviceConfig.getParentClassification())) {
            return Utils.O(deviceConfig.getChild(), false);
        }
        return false;
    }

    private static boolean isClassBParentDevice(Device device) {
        if (device != null && DeviceRegistry.PARENT_CHILD_CLASS_B.equals(device.getParentClassification())) {
            return Utils.O(device.getParent(), false);
        }
        return false;
    }

    public static boolean isClassBParentDiscoverable(DeviceContext deviceContext) {
        Device deviceConfig = getDeviceConfig(deviceContext);
        if (deviceConfig != null && isClassBParentDevice(deviceConfig)) {
            return Utils.O(deviceConfig.getParentDiscoverable(), true);
        }
        return false;
    }

    public static boolean isConfigAvailable(DeviceContext deviceContext) {
        return getDeviceConfig(deviceContext) != null;
    }

    public static String prepareDeviceType(String str, String str2) {
        if (Utils.h0(str)) {
            return null;
        }
        if (!Utils.h0(str2)) {
            str = str + "." + str2;
        }
        return str.trim().toLowerCase();
    }

    public static void registerDeviceType(String str, String str2, String str3) {
        addToRegisteredDeviceTypes(str, str2);
        String strPrepareDeviceType = prepareDeviceType(str, str2);
        if (deviceConstructors.get(strPrepareDeviceType) != null) {
            return;
        }
        try {
            deviceConstructors.put(strPrepareDeviceType, Class.forName(str3).getConstructor(MessageBroker.class));
            logger.f("Device Type " + strPrepareDeviceType + " registered with implementation " + str3);
        } catch (Exception unused) {
            logger.a(str3 + " not available in class path.");
        }
    }

    @Deprecated
    public static SmartDevice resolve(String str, String str2) throws UnknownDeviceException {
        return resolve(Utils.G(), str, str2);
    }

    public static void setConfigSupplier(DeviceConfigSupplier deviceConfigSupplier) {
        if (deviceConfigSupplier == null) {
            return;
        }
        if (SUPPLIER == null) {
            SUPPLIER = deviceConfigSupplier;
            ExecutorFactory.e("device-factory.device-config-scheduler", 1).scheduleAtFixedRate(new a(), Utils.L(Configuration.getConfig().getFactory().getDeviceConfigSupplierInitialDelaySeconds(), 600L), Utils.L(Configuration.getConfig().getFactory().getDeviceConfigSupplierPeriodSeconds(), 600L), TimeUnit.SECONDS);
            return;
        }
        logger.a("Supplier already configured: " + SUPPLIER.getClass().getCanonicalName());
    }

    @Deprecated
    public static SmartDevice resolve(String str, String str2, String str3) throws UnknownDeviceException {
        try {
            String strPrepareDeviceType = prepareDeviceType(str2, str3);
            if (strPrepareDeviceType == null) {
                throw new UnknownDeviceException("deviceType is required to resolve the device client and cannot be empty.");
            }
            SmartDevice smartDevice = devices.get(getDevicesCacheKey(strPrepareDeviceType));
            if (smartDevice != null) {
                return smartDevice;
            }
            Constructor constructor = deviceConstructors.get(strPrepareDeviceType);
            if (constructor == null && !Utils.h0(str3)) {
                return resolve(str2, (String) null);
            }
            if (constructor == null) {
                throw new UnknownDeviceException("Unable to resolve implementation.");
            }
            try {
                smartDevice = (SmartDevice) constructor.newInstance(MessageBrokerFactory.getDefaultMessageBroker());
            } catch (Exception e11) {
                sdkLogger.c(str, e11.getMessage(), e11);
            }
            if (smartDevice == null) {
                throw new UnknownDeviceException("Unable to resolve implementation.");
            }
            devices.put(getDevicesCacheKey(strPrepareDeviceType), smartDevice);
            return smartDevice;
        } catch (UnknownDeviceException unused) {
            throw new UnknownDeviceException("DeviceFactory: Could not find any registered implementation for DeviceType: " + str2 + ", Model: " + str3);
        }
    }

    public static String getModule(String str, String str2) {
        return ((AbstractSmartDevice) resolve(str, str2)).getModule();
    }

    private static boolean isClassAParentDevice(Device device) {
        if (device != null && DeviceRegistry.PARENT_CHILD_CLASS_A.equals(device.getParentClassification())) {
            return Utils.O(device.getParent(), false);
        }
        return false;
    }

    public static boolean isClassBParentDevice(DeviceContext deviceContext) {
        return isClassBParentDevice(getDeviceConfig(deviceContext));
    }

    private static boolean isAvailable(String str, String str2) {
        try {
            String strPrepareDeviceType = prepareDeviceType(str, str2);
            if (strPrepareDeviceType == null) {
                return false;
            }
            Constructor constructor = deviceConstructors.get(strPrepareDeviceType);
            if (constructor != null || Utils.h0(str2)) {
                return constructor != null;
            }
            return isAvailable(str, null);
        } catch (Exception e11) {
            logger.a(Utils.A(e11));
            return false;
        }
    }

    @Deprecated
    public static SmartDevice resolve(DeviceContext deviceContext) throws UnknownDeviceException {
        return resolve(new IOTRequest(), deviceContext);
    }

    public static SmartDevice resolve(IOTRequest iOTRequest, DeviceContext deviceContext) throws UnknownDeviceException {
        String model = getModel(deviceContext);
        Log.d("DeviceFactory", "model" + model);
        String strB = DiscoveryUtils.b(deviceContext.getDeviceType());
        Log.d("DeviceFactory", "deviceType" + strB);
        return resolve(iOTRequest.getRequestId(), strB, model);
    }
}
