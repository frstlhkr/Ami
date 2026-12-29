package w2;

import P.AbstractC0382h3;
import S.C0568m;
import S.C0576q;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import y2.C1751q;

/* loaded from: classes.dex */
public final class N0 implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1751q f13636e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f13637f;
    public final /* synthetic */ S.Z g;

    public N0(v2.q0 q0Var, C1751q c1751q, String str, S.Z z4) {
        this.f13635d = q0Var;
        this.f13636e = c1751q;
        this.f13637f = str;
        this.g = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            c0576q.X(457787677);
            v2.q0 q0Var = this.f13635d;
            boolean h4 = c0576q.h(q0Var);
            C1751q c1751q = this.f13636e;
            boolean f4 = h4 | c0576q.f(c1751q);
            String str = this.f13637f;
            boolean f5 = f4 | c0576q.f(str);
            Object M = c0576q.M();
            if (f5 || M == C0568m.f6589a) {
                M = new C1634y(q0Var, c1751q, str, this.g);
                c0576q.h0(M);
            }
            c0576q.q(false);
            AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, AbstractC1600h.f14010o, c0576q, 805306368, 510);
        }
        return Z2.y.f7513a;
    }
}
