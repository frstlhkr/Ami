package u2;

/* renamed from: u2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1437s implements InterfaceC1443y {

    /* renamed from: a, reason: collision with root package name */
    public final C1436q f12802a;

    public C1437s(C1436q c1436q) {
        this.f12802a = c1436q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1437s) && n3.i.a(this.f12802a, ((C1437s) obj).f12802a);
    }

    public final int hashCode() {
        return this.f12802a.hashCode();
    }

    public final String toString() {
        return "AwaitDelivery(p=" + this.f12802a + ")";
    }
}
