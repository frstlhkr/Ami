package u2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1424e {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1424e f12746d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1424e f12747e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1424e f12748f;
    public static final EnumC1424e g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC1424e f12749h;

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC1424e f12750i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ EnumC1424e[] f12751j;

    static {
        EnumC1424e enumC1424e = new EnumC1424e("AM_ASSUMED", 0);
        f12746d = enumC1424e;
        EnumC1424e enumC1424e2 = new EnumC1424e("PM_ASSUMED", 1);
        f12747e = enumC1424e2;
        EnumC1424e enumC1424e3 = new EnumC1424e("PERIOD_DEFAULT_TIME", 2);
        f12748f = enumC1424e3;
        EnumC1424e enumC1424e4 = new EnumC1424e("PAST_TIME_MOVED_TO_TOMORROW", 3);
        g = enumC1424e4;
        EnumC1424e enumC1424e5 = new EnumC1424e("MIDNIGHT_INTERPRETED", 4);
        f12749h = enumC1424e5;
        EnumC1424e enumC1424e6 = new EnumC1424e("NEXT_WEEKDAY_INTERPRETED", 5);
        f12750i = enumC1424e6;
        EnumC1424e[] enumC1424eArr = {enumC1424e, enumC1424e2, enumC1424e3, enumC1424e4, enumC1424e5, enumC1424e6};
        f12751j = enumC1424eArr;
        AbstractC0509w.A(enumC1424eArr);
    }

    public static EnumC1424e valueOf(String str) {
        return (EnumC1424e) Enum.valueOf(EnumC1424e.class, str);
    }

    public static EnumC1424e[] values() {
        return (EnumC1424e[]) f12751j.clone();
    }
}
