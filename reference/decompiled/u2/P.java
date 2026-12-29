package u2;

import java.time.LocalTime;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final LocalTime f12684a;

    /* renamed from: b, reason: collision with root package name */
    public final LocalTime f12685b;

    /* renamed from: c, reason: collision with root package name */
    public final LocalTime f12686c;

    /* renamed from: d, reason: collision with root package name */
    public final LocalTime f12687d;

    public P(LocalTime localTime, LocalTime localTime2, LocalTime localTime3, LocalTime localTime4) {
        this.f12684a = localTime;
        this.f12685b = localTime2;
        this.f12686c = localTime3;
        this.f12687d = localTime4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p4 = (P) obj;
        return n3.i.a(this.f12684a, p4.f12684a) && n3.i.a(this.f12685b, p4.f12685b) && n3.i.a(this.f12686c, p4.f12686c) && n3.i.a(this.f12687d, p4.f12687d);
    }

    public final int hashCode() {
        LocalTime localTime = this.f12684a;
        int hashCode = (localTime == null ? 0 : localTime.hashCode()) * 31;
        LocalTime localTime2 = this.f12685b;
        int hashCode2 = (hashCode + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        LocalTime localTime3 = this.f12686c;
        int hashCode3 = (hashCode2 + (localTime3 == null ? 0 : localTime3.hashCode())) * 31;
        LocalTime localTime4 = this.f12687d;
        return hashCode3 + (localTime4 != null ? localTime4.hashCode() : 0);
    }

    public final String toString() {
        return "PeriodDefaults(morning=" + this.f12684a + ", afternoon=" + this.f12685b + ", evening=" + this.f12686c + ", night=" + this.f12687d + ")";
    }
}
