package v2;

import m3.InterfaceC1084a;
import u2.C1442x;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1507z f13242e;

    public /* synthetic */ r(C1507z c1507z, int i4) {
        this.f13241d = i4;
        this.f13242e = c1507z;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f13241d) {
            case 0:
                return this.f13242e.f13265c;
            default:
                C1507z c1507z = this.f13242e;
                c1507z.h();
                C1442x c1442x = C1442x.f12810a;
                C.v vVar = c1507z.f13266d;
                vVar.f772f = c1442x;
                vVar.f768b = 0;
                a3.v vVar2 = a3.v.f7629d;
                B3.a0 a0Var = c1507z.k;
                a0Var.getClass();
                a0Var.l(null, vVar2);
                c1507z.f13275p.j(null);
                return Z2.y.f7513a;
        }
    }
}
