package v2;

import P.AbstractC0431p4;
import P.Z1;
import S.C0576q;
import m3.InterfaceC1088e;

/* renamed from: v2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1488f implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f13169e;

    public /* synthetic */ C1488f(r0 r0Var, int i4) {
        this.f13168d = i4;
        this.f13169e = r0Var;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f13168d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    Z1.a(this.f13169e.f13245c, null, null, 0L, c0576q, 48, 12);
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    AbstractC0431p4.b(u0.c.M(this.f13169e.f13244b, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
