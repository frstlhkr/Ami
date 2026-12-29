package u2;

/* renamed from: u2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1440v implements InterfaceC1443y {

    /* renamed from: a, reason: collision with root package name */
    public final C1436q f12808a;

    public C1440v(C1436q c1436q) {
        this.f12808a = c1436q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1440v) && n3.i.a(this.f12808a, ((C1440v) obj).f12808a);
    }

    public final int hashCode() {
        return this.f12808a.hashCode();
    }

    public final String toString() {
        return "AwaitTask(p=" + this.f12808a + ")";
    }
}
