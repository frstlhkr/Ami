package t2;

import P1.AbstractC0509w;
import androidx.lifecycle.S;
import g3.C0898a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1365a {

    /* renamed from: d, reason: collision with root package name */
    public static final S f12239d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1365a f12240e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1365a f12241f;
    public static final EnumC1365a g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC1365a[] f12242h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C0898a f12243i;

    static {
        EnumC1365a enumC1365a = new EnumC1365a("SPOKEN", 0);
        f12240e = enumC1365a;
        EnumC1365a enumC1365a2 = new EnumC1365a("CALL", 1);
        f12241f = enumC1365a2;
        EnumC1365a enumC1365a3 = new EnumC1365a("NOTIFICATION", 2);
        g = enumC1365a3;
        EnumC1365a[] enumC1365aArr = {enumC1365a, enumC1365a2, enumC1365a3};
        f12242h = enumC1365aArr;
        f12243i = AbstractC0509w.A(enumC1365aArr);
        f12239d = new S(18);
    }

    public static EnumC1365a valueOf(String str) {
        return (EnumC1365a) Enum.valueOf(EnumC1365a.class, str);
    }

    public static EnumC1365a[] values() {
        return (EnumC1365a[]) f12242h.clone();
    }
}
