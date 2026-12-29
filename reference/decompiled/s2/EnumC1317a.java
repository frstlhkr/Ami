package s2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: s2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1317a {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1317a f11994d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1317a f11995e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC1317a[] f11996f;

    static {
        EnumC1317a enumC1317a = new EnumC1317a("MAIN", 0);
        f11994d = enumC1317a;
        EnumC1317a enumC1317a2 = new EnumC1317a("SNOOZE", 1);
        f11995e = enumC1317a2;
        EnumC1317a[] enumC1317aArr = {enumC1317a, enumC1317a2};
        f11996f = enumC1317aArr;
        AbstractC0509w.A(enumC1317aArr);
    }

    public static EnumC1317a valueOf(String str) {
        return (EnumC1317a) Enum.valueOf(EnumC1317a.class, str);
    }

    public static EnumC1317a[] values() {
        return (EnumC1317a[]) f11996f.clone();
    }
}
