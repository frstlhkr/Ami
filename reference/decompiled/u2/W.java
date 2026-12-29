package u2;

/* loaded from: classes.dex */
public final class W implements Y {

    /* renamed from: a, reason: collision with root package name */
    public final H f12705a;

    public W(H h4) {
        this.f12705a = h4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof W) && this.f12705a == ((W) obj).f12705a;
    }

    public final int hashCode() {
        H h4 = this.f12705a;
        if (h4 == null) {
            return 0;
        }
        return h4.hashCode();
    }

    public final String toString() {
        return "NeedsTime(period=" + this.f12705a + ")";
    }
}
