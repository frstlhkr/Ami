package w2;

import P.AbstractC0431p4;
import P.Z1;
import S.C0576q;
import m3.InterfaceC1088e;
import t2.EnumC1365a;

/* renamed from: w2.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1593d0 implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnumC1365a f13876e;

    public /* synthetic */ C1593d0(EnumC1365a enumC1365a, int i4) {
        this.f13875d = i4;
        this.f13876e = enumC1365a;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f13875d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    AbstractC0431p4.b(r2.F.v(this.f13876e, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    AbstractC0431p4.b(r2.F.t(this.f13876e, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else {
                    Z1.a(r2.F.u(this.f13876e), null, null, 0L, c0576q3, 48, 12);
                }
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q4.D()) {
                    c0576q4.R();
                } else {
                    AbstractC0431p4.b(r2.F.v(this.f13876e, c0576q4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q4, 0, 0, 131070);
                }
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q5.D()) {
                    c0576q5.R();
                } else {
                    AbstractC0431p4.b(r2.F.t(this.f13876e, c0576q5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q5, 0, 0, 131070);
                }
                break;
            case 5:
                C0576q c0576q6 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q6.D()) {
                    c0576q6.R();
                } else {
                    AbstractC0431p4.b(r2.F.v(this.f13876e, c0576q6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q6, 0, 0, 131070);
                }
                break;
            default:
                C0576q c0576q7 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q7.D()) {
                    c0576q7.R();
                } else {
                    Z1.a(r2.F.u(this.f13876e), null, androidx.compose.foundation.layout.c.m(e0.n.f9545a, 18), 0L, c0576q7, 432, 8);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
