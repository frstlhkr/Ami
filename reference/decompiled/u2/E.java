package u2;

/* loaded from: classes.dex */
public final class E implements G {

    /* renamed from: a, reason: collision with root package name */
    public final long f12641a;

    public E(long j2) {
        this.f12641a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof E) && this.f12641a == ((E) obj).f12641a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12641a);
    }

    public final String toString() {
        return "Duplicate(existingId=" + this.f12641a + ")";
    }
}
