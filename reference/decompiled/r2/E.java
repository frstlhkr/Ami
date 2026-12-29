package r2;

import P.Z1;
import S.C0576q;
import m3.InterfaceC1088e;
import r0.C1278e;

/* loaded from: classes.dex */
public final class E implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1278e f11904e;

    public /* synthetic */ E(C1278e c1278e, int i4) {
        this.f11903d = i4;
        this.f11904e = c1278e;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f11903d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    Z1.a(this.f11904e, null, androidx.compose.foundation.layout.c.m(e0.n.f9545a, 36), 0L, c0576q, 432, 8);
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    Z1.a(this.f11904e, null, null, 0L, c0576q2, 48, 12);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
