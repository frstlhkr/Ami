package u2;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class X implements Y {

    /* renamed from: a, reason: collision with root package name */
    public final ZonedDateTime f12706a;

    /* renamed from: b, reason: collision with root package name */
    public final LocalTime f12707b;

    /* renamed from: c, reason: collision with root package name */
    public final LocalDate f12708c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12709d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f12710e;

    public X(ZonedDateTime zonedDateTime, LocalTime localTime, LocalDate localDate, boolean z4, ArrayList arrayList) {
        this.f12706a = zonedDateTime;
        this.f12707b = localTime;
        this.f12708c = localDate;
        this.f12709d = z4;
        this.f12710e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x4 = (X) obj;
        return this.f12706a.equals(x4.f12706a) && this.f12707b.equals(x4.f12707b) && this.f12708c.equals(x4.f12708c) && this.f12709d == x4.f12709d && this.f12710e.equals(x4.f12710e);
    }

    public final int hashCode() {
        return this.f12710e.hashCode() + f.e.d((this.f12708c.hashCode() + ((this.f12707b.hashCode() + (this.f12706a.hashCode() * 31)) * 31)) * 31, 31, this.f12709d);
    }

    public final String toString() {
        return "Resolved(at=" + this.f12706a + ", localTime=" + this.f12707b + ", anchorDate=" + this.f12708c + ", fixedInstant=" + this.f12709d + ", assumptions=" + this.f12710e + ")";
    }
}
