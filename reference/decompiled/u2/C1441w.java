package u2;

/* renamed from: u2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1441w implements InterfaceC1443y {

    /* renamed from: a, reason: collision with root package name */
    public final C1436q f12809a;

    public C1441w(C1436q c1436q) {
        this.f12809a = c1436q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1441w) && n3.i.a(this.f12809a, ((C1441w) obj).f12809a);
    }

    public final int hashCode() {
        return this.f12809a.hashCode();
    }

    public final String toString() {
        return "AwaitTime(p=" + this.f12809a + ")";
    }
}
