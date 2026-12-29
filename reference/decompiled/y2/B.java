package y2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class B {

    /* renamed from: d, reason: collision with root package name */
    public static final B f14546d;

    /* renamed from: e, reason: collision with root package name */
    public static final B f14547e;

    /* renamed from: f, reason: collision with root package name */
    public static final B f14548f;
    public static final B g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ B[] f14549h;

    static {
        B b4 = new B("AVAILABLE", 0);
        f14546d = b4;
        B b5 = new B("MISSING_DATA", 1);
        f14547e = b5;
        B b6 = new B("NOT_SUPPORTED", 2);
        f14548f = b6;
        B b7 = new B("ENGINE_UNAVAILABLE", 3);
        g = b7;
        B[] bArr = {b4, b5, b6, b7};
        f14549h = bArr;
        AbstractC0509w.A(bArr);
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f14549h.clone();
    }
}
