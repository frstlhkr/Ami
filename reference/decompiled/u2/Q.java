package u2;

import m3.InterfaceC1086c;

/* loaded from: classes.dex */
public final /* synthetic */ class Q implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12689e;

    public /* synthetic */ Q(int i4, int i5) {
        this.f12688d = i5;
        this.f12689e = i4;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        switch (this.f12688d) {
            case 0:
                String str = (String) obj;
                n3.i.f("it", str);
                return this.f12689e == 1 ? str.concat("s") : str;
            case 1:
                p2.b bVar = (p2.b) obj;
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, this.f12689e, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -4097, 15);
            default:
                p2.b bVar2 = (p2.b) obj;
                n3.i.f("it", bVar2);
                return p2.b.b(bVar2, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, this.f12689e, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -65537, 15);
        }
    }
}
