package w2;

import m3.InterfaceC1084a;
import y3.AbstractC1785z;

/* renamed from: w2.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1611m0 implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f14055e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p2.e f14056f;
    public final /* synthetic */ S.Z g;

    public /* synthetic */ C1611m0(int i4, S.Z z4, p2.e eVar, v2.q0 q0Var) {
        this.f14054d = i4;
        this.f14055e = q0Var;
        this.f14056f = eVar;
        this.g = z4;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f14054d) {
            case 0:
                r2.F.n(this.g, false);
                long j2 = this.f14056f.f11530a;
                v2.q0 q0Var = this.f14055e;
                AbstractC1785z.s(androidx.lifecycle.U.k(q0Var), null, null, new v2.d0(q0Var, j2, null), 3);
                break;
            case 1:
                r2.F.n(this.g, false);
                long j4 = this.f14056f.f11530a;
                v2.q0 q0Var2 = this.f14055e;
                AbstractC1785z.s(androidx.lifecycle.U.k(q0Var2), null, null, new v2.b0(q0Var2, j4, null), 3);
                break;
            default:
                this.g.setValue(Boolean.FALSE);
                long j5 = this.f14056f.f11530a;
                v2.q0 q0Var3 = this.f14055e;
                AbstractC1785z.s(androidx.lifecycle.U.k(q0Var3), null, null, new v2.e0(q0Var3, j5, null), 3);
                break;
        }
        return Z2.y.f7513a;
    }
}
