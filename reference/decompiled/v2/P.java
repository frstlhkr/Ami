package v2;

/* loaded from: classes.dex */
public final class P implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final float f13120a;

    public P(float f4) {
        this.f13120a = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P) && Float.compare(this.f13120a, ((P) obj).f13120a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13120a);
    }

    public final String toString() {
        return "Running(progress=" + this.f13120a + ")";
    }
}
