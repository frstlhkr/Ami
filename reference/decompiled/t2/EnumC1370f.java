package t2;

import P1.AbstractC0509w;
import androidx.lifecycle.S;
import g3.C0898a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1370f {

    /* renamed from: d, reason: collision with root package name */
    public static final S f12263d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1370f f12264e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1370f f12265f;
    public static final EnumC1370f g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC1370f f12266h;

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC1370f f12267i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ EnumC1370f[] f12268j;
    public static final /* synthetic */ C0898a k;

    static {
        EnumC1370f enumC1370f = new EnumC1370f("NONE", 0);
        f12264e = enumC1370f;
        EnumC1370f enumC1370f2 = new EnumC1370f("DAILY", 1);
        f12265f = enumC1370f2;
        EnumC1370f enumC1370f3 = new EnumC1370f("WEEKLY", 2);
        g = enumC1370f3;
        EnumC1370f enumC1370f4 = new EnumC1370f("MONTHLY", 3);
        f12266h = enumC1370f4;
        EnumC1370f enumC1370f5 = new EnumC1370f("YEARLY", 4);
        f12267i = enumC1370f5;
        EnumC1370f[] enumC1370fArr = {enumC1370f, enumC1370f2, enumC1370f3, enumC1370f4, enumC1370f5};
        f12268j = enumC1370fArr;
        k = AbstractC0509w.A(enumC1370fArr);
        f12263d = new S(20);
    }

    public static EnumC1370f valueOf(String str) {
        return (EnumC1370f) Enum.valueOf(EnumC1370f.class, str);
    }

    public static EnumC1370f[] values() {
        return (EnumC1370f[]) f12268j.clone();
    }
}
