package w2;

import S.C0550d;
import S.C0576q;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;
import r2.AbstractC1305d;

/* renamed from: w2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1606k implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f14042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1084a f14043f;
    public final /* synthetic */ int g;

    public /* synthetic */ C1606k(v2.q0 q0Var, InterfaceC1084a interfaceC1084a, int i4, int i5) {
        this.f14041d = i5;
        this.f14042e = q0Var;
        this.f14043f = interfaceC1084a;
        this.g = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        int i4 = this.f14041d;
        C0576q c0576q = (C0576q) obj;
        ((Integer) obj2).intValue();
        switch (i4) {
            case 0:
                AbstractC1305d.i(this.f14042e, this.f14043f, c0576q, C0550d.Y(this.g | 1));
                break;
            case 1:
                AbstractC1305d.k(this.f14042e, this.f14043f, c0576q, C0550d.Y(this.g | 1));
                break;
            case 2:
                AbstractC1300a.c(this.f14042e, this.f14043f, c0576q, C0550d.Y(this.g | 1));
                break;
            case 3:
                AbstractC1300a.d(this.f14042e, this.f14043f, c0576q, C0550d.Y(this.g | 1));
                break;
            case 4:
                AbstractC1300a.d(this.f14042e, this.f14043f, c0576q, C0550d.Y(this.g | 1));
                break;
            case 5:
                AbstractC1300a.c(this.f14042e, this.f14043f, c0576q, C0550d.Y(this.g | 1));
                break;
            case 6:
                AbstractC1305d.l(this.f14042e, this.f14043f, c0576q, C0550d.Y(this.g | 1));
                break;
            default:
                AbstractC1305d.l(this.f14042e, this.f14043f, c0576q, C0550d.Y(this.g | 1));
                break;
        }
        return Z2.y.f7513a;
    }
}
