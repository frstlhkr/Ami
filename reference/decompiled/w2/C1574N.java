package w2;

import S.C0550d;
import S.C0576q;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;

/* renamed from: w2.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1574N implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f13634f;
    public final /* synthetic */ int g;

    public /* synthetic */ C1574N(v2.q0 q0Var, InterfaceC1086c interfaceC1086c, int i4, int i5) {
        this.f13632d = i5;
        this.f13633e = q0Var;
        this.f13634f = interfaceC1086c;
        this.g = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        int i4 = this.f13632d;
        C0576q c0576q = (C0576q) obj;
        ((Integer) obj2).intValue();
        switch (i4) {
            case 0:
                r2.F.j(this.f13633e, this.f13634f, c0576q, C0550d.Y(this.g | 1));
                break;
            case 1:
                AbstractC1300a.e(this.f13633e, this.f13634f, c0576q, C0550d.Y(this.g | 1));
                break;
            default:
                AbstractC1300a.e(this.f13633e, this.f13634f, c0576q, C0550d.Y(this.g | 1));
                break;
        }
        return Z2.y.f7513a;
    }
}
