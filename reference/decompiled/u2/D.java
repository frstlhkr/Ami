package u2;

/* loaded from: classes.dex */
public final class D implements G {

    /* renamed from: a, reason: collision with root package name */
    public final long f12640a;

    public D(long j2) {
        this.f12640a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof D) && this.f12640a == ((D) obj).f12640a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12640a);
    }

    public final String toString() {
        return "Created(id=" + this.f12640a + ")";
    }
}
