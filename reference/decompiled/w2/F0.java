package w2;

import P.AbstractC0382h3;
import S.C0568m;
import S.C0576q;
import android.content.Context;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import t2.EnumC1365a;

/* loaded from: classes.dex */
public final class F0 implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnumC1365a f13569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f13570f;
    public final /* synthetic */ p2.b g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f13571h;

    public F0(v2.q0 q0Var, EnumC1365a enumC1365a, String str, p2.b bVar, Context context) {
        this.f13568d = q0Var;
        this.f13569e = enumC1365a;
        this.f13570f = str;
        this.g = bVar;
        this.f13571h = context;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            c0576q.X(1780258525);
            v2.q0 q0Var = this.f13568d;
            boolean h4 = c0576q.h(q0Var) | c0576q.f(this.f13569e) | c0576q.f(this.f13570f);
            p2.b bVar = this.g;
            boolean f4 = h4 | c0576q.f(bVar) | c0576q.h(this.f13571h);
            Object M = c0576q.M();
            if (f4 || M == C0568m.f6589a) {
                M = new C1570J(q0Var, this.f13569e, this.f13570f, bVar, this.f13571h, 2);
                c0576q.h0(M);
            }
            c0576q.q(false);
            AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, AbstractC1600h.f14013r, c0576q, 805306368, 510);
        }
        return Z2.y.f7513a;
    }
}
