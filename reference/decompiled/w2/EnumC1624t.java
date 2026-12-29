package w2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: w2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1624t {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1624t f14096d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1624t f14097e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1624t f14098f;
    public static final EnumC1624t g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC1624t f14099h;

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC1624t f14100i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ EnumC1624t[] f14101j;

    static {
        EnumC1624t enumC1624t = new EnumC1624t("ALL", 0);
        f14096d = enumC1624t;
        EnumC1624t enumC1624t2 = new EnumC1624t("TODAY", 1);
        f14097e = enumC1624t2;
        EnumC1624t enumC1624t3 = new EnumC1624t("RECURRING", 2);
        f14098f = enumC1624t3;
        EnumC1624t enumC1624t4 = new EnumC1624t("SPOKEN", 3);
        g = enumC1624t4;
        EnumC1624t enumC1624t5 = new EnumC1624t("CALL", 4);
        f14099h = enumC1624t5;
        EnumC1624t enumC1624t6 = new EnumC1624t("NOTIFICATION", 5);
        f14100i = enumC1624t6;
        EnumC1624t[] enumC1624tArr = {enumC1624t, enumC1624t2, enumC1624t3, enumC1624t4, enumC1624t5, enumC1624t6};
        f14101j = enumC1624tArr;
        AbstractC0509w.A(enumC1624tArr);
    }

    public static EnumC1624t valueOf(String str) {
        return (EnumC1624t) Enum.valueOf(EnumC1624t.class, str);
    }

    public static EnumC1624t[] values() {
        return (EnumC1624t[]) f14101j.clone();
    }
}
