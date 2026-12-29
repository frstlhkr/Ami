package w2;

import P.P4;
import P.R4;
import S.C0576q;
import m3.InterfaceC1088e;

/* renamed from: w2.X, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1583X implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ R4 f13735e;

    public /* synthetic */ C1583X(R4 r4, int i4) {
        this.f13734d = i4;
        this.f13735e = r4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f13734d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    P4.g(this.f13735e, null, null, 0, c0576q, 0);
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    P4.g(this.f13735e, null, null, 0, c0576q2, 0);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
