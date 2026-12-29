package y2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: y2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1754u {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1754u f14692d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1754u f14693e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1754u f14694f;
    public static final EnumC1754u g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC1754u[] f14695h;

    static {
        EnumC1754u enumC1754u = new EnumC1754u("DONE", 0);
        f14692d = enumC1754u;
        EnumC1754u enumC1754u2 = new EnumC1754u("LANGUAGE_UNAVAILABLE", 1);
        f14693e = enumC1754u2;
        EnumC1754u enumC1754u3 = new EnumC1754u("ENGINE_ERROR", 2);
        f14694f = enumC1754u3;
        EnumC1754u enumC1754u4 = new EnumC1754u("INTERRUPTED", 3);
        g = enumC1754u4;
        EnumC1754u[] enumC1754uArr = {enumC1754u, enumC1754u2, enumC1754u3, enumC1754u4};
        f14695h = enumC1754uArr;
        AbstractC0509w.A(enumC1754uArr);
    }

    public static EnumC1754u valueOf(String str) {
        return (EnumC1754u) Enum.valueOf(EnumC1754u.class, str);
    }

    public static EnumC1754u[] values() {
        return (EnumC1754u[]) f14695h.clone();
    }
}
