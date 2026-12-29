package w2;

import P.AbstractC0382h3;
import S.C0568m;
import S.C0576q;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;

/* renamed from: w2.Y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1584Y implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f13744e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1084a f13745f;
    public final /* synthetic */ S.Z g;

    public C1584Y(v2.q0 q0Var, long j2, InterfaceC1084a interfaceC1084a, S.Z z4) {
        this.f13743d = q0Var;
        this.f13744e = j2;
        this.f13745f = interfaceC1084a;
        this.g = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            c0576q.X(562713836);
            v2.q0 q0Var = this.f13743d;
            boolean h4 = c0576q.h(q0Var) | c0576q.e(this.f13744e) | c0576q.f(this.f13745f);
            Object M = c0576q.M();
            if (h4 || M == C0568m.f6589a) {
                M = new r2.j(q0Var, this.f13744e, this.f13745f, this.g, 1);
                c0576q.h0(M);
            }
            c0576q.q(false);
            AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, AbstractC1598g.f13964H, c0576q, 805306368, 510);
        }
        return Z2.y.f7513a;
    }
}
