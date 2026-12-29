package t2;

import Z2.p;
import a3.AbstractC0644m;
import a3.AbstractC0645n;
import g3.C0898a;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Set;
import n3.i;
import r1.AbstractC1300a;
import u.AbstractC1395i;

/* renamed from: t2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1369e {

    /* renamed from: e, reason: collision with root package name */
    public static final C1369e f12257e = new C1369e(null, 0, 0, 0, 15);

    /* renamed from: f, reason: collision with root package name */
    public static final int f12258f = AbstractC1300a.E(AbstractC0645n.f0(DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY));
    public static final int g = AbstractC1300a.E(AbstractC0645n.f0(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY));

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1370f f12259a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12260b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12261c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12262d;

    public C1369e(EnumC1370f enumC1370f, int i4, int i5, int i6) {
        i.f("type", enumC1370f);
        this.f12259a = enumC1370f;
        this.f12260b = i4;
        this.f12261c = i5;
        this.f12262d = i6;
    }

    public final Set a() {
        C0898a c0898a = AbstractC1368d.f12256a;
        ArrayList arrayList = new ArrayList();
        c0898a.getClass();
        p pVar = new p(4, c0898a);
        while (pVar.hasNext()) {
            Object next = pVar.next();
            DayOfWeek dayOfWeek = (DayOfWeek) next;
            i.f("day", dayOfWeek);
            if (((1 << (dayOfWeek.getValue() - 1)) & this.f12261c) != 0) {
                arrayList.add(next);
            }
        }
        return AbstractC0644m.M0(arrayList);
    }

    public final boolean b() {
        return this.f12259a != EnumC1370f.f12264e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1369e)) {
            return false;
        }
        C1369e c1369e = (C1369e) obj;
        return this.f12259a == c1369e.f12259a && this.f12260b == c1369e.f12260b && this.f12261c == c1369e.f12261c && this.f12262d == c1369e.f12262d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12262d) + AbstractC1395i.a(this.f12261c, AbstractC1395i.a(this.f12260b, this.f12259a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "RecurrenceRule(type=" + this.f12259a + ", interval=" + this.f12260b + ", daysOfWeekMask=" + this.f12261c + ", dayOfMonth=" + this.f12262d + ")";
    }

    public /* synthetic */ C1369e(EnumC1370f enumC1370f, int i4, int i5, int i6, int i7) {
        this((i7 & 1) != 0 ? EnumC1370f.f12264e : enumC1370f, (i7 & 2) != 0 ? 1 : i4, (i7 & 4) != 0 ? 0 : i5, (i7 & 8) != 0 ? 0 : i6);
    }
}
