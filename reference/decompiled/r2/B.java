package r2;

import m3.InterfaceC1086c;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f11895e;

    public /* synthetic */ B(String str, int i4) {
        this.f11894d = i4;
        this.f11895e = str;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        switch (this.f11894d) {
            case 0:
                J0.k kVar = (J0.k) obj;
                n3.i.f("$this$semantics", kVar);
                J0.v.d(kVar, this.f11895e);
                return Z2.y.f7513a;
            case 1:
                J0.k kVar2 = (J0.k) obj;
                n3.i.f("$this$semantics", kVar2);
                J0.v.d(kVar2, this.f11895e);
                return Z2.y.f7513a;
            case 2:
                J0.k kVar3 = (J0.k) obj;
                n3.i.f("$this$semantics", kVar3);
                J0.v.d(kVar3, this.f11895e);
                return Z2.y.f7513a;
            case 3:
                p2.b bVar = (p2.b) obj;
                n3.i.f("s2", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, this.f11895e, false, false, false, false, false, false, false, false, -134217729, 15);
            case 4:
                p2.b bVar2 = (p2.b) obj;
                n3.i.f("it", bVar2);
                return p2.b.b(bVar2, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, this.f11895e, false, null, null, null, false, false, false, false, false, false, false, false, -8388609, 15);
            case 5:
                p2.b bVar3 = (p2.b) obj;
                n3.i.f("it", bVar3);
                return p2.b.b(bVar3, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, this.f11895e, null, false, null, null, null, false, false, false, false, false, false, false, false, -4194305, 15);
            case 6:
                p2.b bVar4 = (p2.b) obj;
                n3.i.f("it", bVar4);
                return p2.b.b(bVar4, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, this.f11895e, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -2097153, 15);
            case 7:
                p2.b bVar5 = (p2.b) obj;
                n3.i.f("it", bVar5);
                return p2.b.b(bVar5, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, this.f11895e, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -1048577, 15);
            default:
                p2.b bVar6 = (p2.b) obj;
                n3.i.f("it", bVar6);
                return p2.b.b(bVar6, this.f11895e, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -2, 15);
        }
    }
}
