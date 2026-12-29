package u2;

import a3.C0630D;
import m3.InterfaceC1086c;
import t2.C1369e;
import t2.EnumC1370f;

/* renamed from: u2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1422c implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T2.m f12723e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n3.t f12724f;

    public /* synthetic */ C1422c(T2.m mVar, n3.t tVar, int i4) {
        this.f12722d = i4;
        this.f12723e = mVar;
        this.f12724f = tVar;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        n3.t tVar = this.f12724f;
        T2.m mVar = this.f12723e;
        int i4 = this.f12722d;
        v3.i iVar = (v3.i) obj;
        n3.i.f("it", iVar);
        switch (i4) {
            case 0:
                C1423d c1423d = C1423d.f12725a;
                mVar.k = C1423d.r((String) ((C0630D) iVar.a()).get(1));
                tVar.f11053d = new C1369e(EnumC1370f.f12265f, 0, 0, 0, 14);
                break;
            case 1:
                J j2 = J.f12651a;
                mVar.k = J.p((String) ((C0630D) iVar.a()).get(1));
                tVar.f11053d = new C1369e(EnumC1370f.f12265f, 0, 0, 0, 14);
                break;
            default:
                K k = K.f12663a;
                mVar.k = K.a((String) ((C0630D) iVar.a()).get(1));
                tVar.f11053d = new C1369e(EnumC1370f.f12265f, 0, 0, 0, 14);
                break;
        }
        return Boolean.TRUE;
    }
}
