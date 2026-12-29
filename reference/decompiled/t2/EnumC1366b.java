package t2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1366b {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1366b f12244d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1366b f12245e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1366b f12246f;
    public static final EnumC1366b g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC1366b f12247h;

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC1366b f12248i;

    /* renamed from: j, reason: collision with root package name */
    public static final EnumC1366b f12249j;
    public static final /* synthetic */ EnumC1366b[] k;

    static {
        EnumC1366b enumC1366b = new EnumC1366b("DELIVERED", 0);
        f12244d = enumC1366b;
        EnumC1366b enumC1366b2 = new EnumC1366b("DONE", 1);
        f12245e = enumC1366b2;
        EnumC1366b enumC1366b3 = new EnumC1366b("SNOOZED", 2);
        f12246f = enumC1366b3;
        EnumC1366b enumC1366b4 = new EnumC1366b("CANCELLED", 3);
        g = enumC1366b4;
        EnumC1366b enumC1366b5 = new EnumC1366b("MISSED", 4);
        f12247h = enumC1366b5;
        EnumC1366b enumC1366b6 = new EnumC1366b("DELETED", 5);
        f12248i = enumC1366b6;
        EnumC1366b enumC1366b7 = new EnumC1366b("RESCHEDULED", 6);
        f12249j = enumC1366b7;
        EnumC1366b[] enumC1366bArr = {enumC1366b, enumC1366b2, enumC1366b3, enumC1366b4, enumC1366b5, enumC1366b6, enumC1366b7};
        k = enumC1366bArr;
        AbstractC0509w.A(enumC1366bArr);
    }

    public static EnumC1366b valueOf(String str) {
        return (EnumC1366b) Enum.valueOf(EnumC1366b.class, str);
    }

    public static EnumC1366b[] values() {
        return (EnumC1366b[]) k.clone();
    }
}
