package u2;

import t2.EnumC1365a;
import t2.EnumC1367c;

/* renamed from: u2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1435p {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f12788a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1367c f12789b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1365a f12790c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12791d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12792e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f12793f;
    public final P g;

    public C1435p(EnumC1367c enumC1367c, EnumC1367c enumC1367c2, EnumC1365a enumC1365a, boolean z4, boolean z5, boolean z6, P p4) {
        n3.i.f("preferredLang", enumC1367c);
        n3.i.f("defaultDelivery", enumC1365a);
        n3.i.f("periodDefaults", p4);
        this.f12788a = enumC1367c;
        this.f12789b = enumC1367c2;
        this.f12790c = enumC1365a;
        this.f12791d = z4;
        this.f12792e = z5;
        this.f12793f = z6;
        this.g = p4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1435p)) {
            return false;
        }
        C1435p c1435p = (C1435p) obj;
        return this.f12788a == c1435p.f12788a && this.f12789b == c1435p.f12789b && this.f12790c == c1435p.f12790c && this.f12791d == c1435p.f12791d && this.f12792e == c1435p.f12792e && this.f12793f == c1435p.f12793f && n3.i.a(this.g, c1435p.g);
    }

    public final int hashCode() {
        int hashCode = this.f12788a.hashCode() * 31;
        EnumC1367c enumC1367c = this.f12789b;
        return this.g.hashCode() + f.e.d(f.e.d(f.e.d((this.f12790c.hashCode() + ((hashCode + (enumC1367c == null ? 0 : enumC1367c.hashCode())) * 31)) * 31, 31, this.f12791d), 31, this.f12792e), 31, this.f12793f);
    }

    public final String toString() {
        return "ConversationConfig(preferredLang=" + this.f12788a + ", responseLang=" + this.f12789b + ", defaultDelivery=" + this.f12790c + ", askDeliveryEachTime=" + this.f12791d + ", spokenConfirmations=" + this.f12792e + ", alwaysConfirm=" + this.f12793f + ", periodDefaults=" + this.g + ")";
    }
}
