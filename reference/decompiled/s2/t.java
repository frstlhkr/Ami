package s2;

import java.time.ZonedDateTime;

/* loaded from: classes.dex */
public final class t implements v {

    /* renamed from: a, reason: collision with root package name */
    public final ZonedDateTime f12088a;

    public t(ZonedDateTime zonedDateTime) {
        this.f12088a = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && n3.i.a(this.f12088a, ((t) obj).f12088a);
    }

    public final int hashCode() {
        return this.f12088a.hashCode();
    }

    public final String toString() {
        return "InPast(at=" + this.f12088a + ")";
    }
}
