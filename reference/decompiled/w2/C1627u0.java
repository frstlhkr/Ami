package w2;

import m3.InterfaceC1084a;
import y3.AbstractC1785z;

/* renamed from: w2.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1627u0 implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f14106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2.e f14107e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.Z f14108f;

    public C1627u0(v2.q0 q0Var, p2.e eVar, S.Z z4) {
        this.f14106d = q0Var;
        this.f14107e = eVar;
        this.f14108f = z4;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        long j2 = this.f14107e.f11530a;
        p2.b bVar = (p2.b) this.f14108f.getValue();
        int i4 = bVar != null ? bVar.f11506m : 10;
        v2.q0 q0Var = this.f14106d;
        AbstractC1785z.s(androidx.lifecycle.U.k(q0Var), null, null, new v2.n0(q0Var, j2, i4, null), 3);
        return Z2.y.f7513a;
    }
}
