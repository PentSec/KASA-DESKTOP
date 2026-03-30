package com.tplink.libtpnetwork.enumerate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumIoTAvatarType {
    PLUG("plug"),
    FAN("fan"),
    TABLE_LAMP("table_lamp"),
    CEILING_LAMP("ceiling_lamp"),
    TAPE_LIGHTS("tape_lights"),
    WALL_LAMP("wall_lamp"),
    SOUND("sound"),
    RADIO("radio"),
    HUMIDIFIER("humidifier"),
    KETTLE("kettle"),
    COFFEE_MAKER("coffee_maker"),
    JUICER("juicer"),
    EGG_BOILER("egg_boiler"),
    BREAD_MAKER("bread_maker"),
    HOUSE("house"),
    TABLE_LAMP_1("table_lamp_1"),
    TABLE_LAMP_2("table_lamp_2"),
    TABLE_LAMP_3("table_lamp_3"),
    TABLE_LAMP_4("table_lamp_4"),
    TABLE_LAMP_5("table_lamp_5"),
    FLOOR_LAMP_1("floor_lamp_1"),
    FLOOR_LAMP_2("floor_lamp_2"),
    FLOOR_LAMP_3("floor_lamp_3"),
    HANG_LAMP_1("hang_lamp_1");

    private static Map<String, EnumIoTAvatarType> typeMap = new HashMap();
    private String name;

    static {
        for (EnumIoTAvatarType enumIoTAvatarType : values()) {
            typeMap.put(enumIoTAvatarType.getName(), enumIoTAvatarType);
        }
    }

    EnumIoTAvatarType(String str) {
        this.name = str;
    }

    public static EnumIoTAvatarType fromString(String str) {
        return typeMap.get(str);
    }

    public static List<String> getCommonAvatarStringValues() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(FAN.getName());
        arrayList.add(TABLE_LAMP.getName());
        arrayList.add(CEILING_LAMP.getName());
        arrayList.add(TAPE_LIGHTS.getName());
        arrayList.add(WALL_LAMP.getName());
        arrayList.add(SOUND.getName());
        arrayList.add(RADIO.getName());
        arrayList.add(HUMIDIFIER.getName());
        arrayList.add(KETTLE.getName());
        arrayList.add(COFFEE_MAKER.getName());
        arrayList.add(JUICER.getName());
        arrayList.add(EGG_BOILER.getName());
        arrayList.add(BREAD_MAKER.getName());
        arrayList.add(HOUSE.getName());
        return arrayList;
    }

    public static List<EnumIoTAvatarType> getCommonPlugAvatarValues() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PLUG);
        arrayList.add(FAN);
        arrayList.add(TABLE_LAMP);
        arrayList.add(CEILING_LAMP);
        arrayList.add(TAPE_LIGHTS);
        arrayList.add(WALL_LAMP);
        arrayList.add(SOUND);
        arrayList.add(RADIO);
        arrayList.add(HUMIDIFIER);
        arrayList.add(KETTLE);
        arrayList.add(COFFEE_MAKER);
        arrayList.add(JUICER);
        arrayList.add(EGG_BOILER);
        arrayList.add(BREAD_MAKER);
        arrayList.add(HOUSE);
        return arrayList;
    }

    public static List<String> getP135AvatarValues() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PLUG.getName());
        arrayList.add(TABLE_LAMP_1.getName());
        arrayList.add(TABLE_LAMP_2.getName());
        arrayList.add(TABLE_LAMP_3.getName());
        arrayList.add(TABLE_LAMP_4.getName());
        arrayList.add(TABLE_LAMP_5.getName());
        arrayList.add(HANG_LAMP_1.getName());
        arrayList.add(FLOOR_LAMP_1.getName());
        arrayList.add(FLOOR_LAMP_2.getName());
        arrayList.add(FLOOR_LAMP_3.getName());
        return arrayList;
    }

    public String getName() {
        return this.name;
    }
}
