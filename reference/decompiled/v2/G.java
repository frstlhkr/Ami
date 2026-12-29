package v2;

import S.C0550d;
import S.C0576q;
import m3.InterfaceC1088e;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13097e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13098f;

    public /* synthetic */ G(Object obj, int i4, int i5) {
        this.f13096d = i5;
        this.f13098f = obj;
        this.f13097e = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        int i4 = this.f13096d;
        C0576q c0576q = (C0576q) obj;
        ((Integer) obj2).intValue();
        switch (i4) {
            case 0:
                r2.F.k((String) this.f13098f, c0576q, C0550d.Y(this.f13097e | 1));
                break;
            default:
                r2.F.f((q0) this.f13098f, c0576q, C0550d.Y(this.f13097e | 1));
                break;
        }
        return Z2.y.f7513a;
    }
}
