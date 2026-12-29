package v2;

import S.C0550d;
import S.C0576q;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;

/* renamed from: v2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1483a implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f13141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13142f;
    public final /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Z2.e f13143h;

    public /* synthetic */ C1483a(q0 q0Var, Object obj, Z2.e eVar, int i4, int i5) {
        this.f13140d = i5;
        this.f13141e = q0Var;
        this.g = obj;
        this.f13143h = eVar;
        this.f13142f = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        int i4 = this.f13140d;
        C0576q c0576q = (C0576q) obj;
        ((Integer) obj2).intValue();
        switch (i4) {
            case 0:
                r2.p.b(this.f13141e, (String) this.g, (InterfaceC1084a) this.f13143h, c0576q, C0550d.Y(this.f13142f | 1));
                break;
            default:
                r2.p.f(this.f13141e, (InterfaceC1088e) this.g, (InterfaceC1086c) this.f13143h, c0576q, C0550d.Y(this.f13142f | 1));
                break;
        }
        return Z2.y.f7513a;
    }
}
