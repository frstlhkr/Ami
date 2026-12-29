package v2;

import S.C0550d;
import S.C0576q;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import t2.EnumC1367c;

/* renamed from: v2.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1482F implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1088e f13091e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13092f;
    public final /* synthetic */ int g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f13093h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f13094i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f13095j;

    public /* synthetic */ C1482F(Object obj, Object obj2, Object obj3, InterfaceC1088e interfaceC1088e, int i4, int i5, int i6) {
        this.f13090d = i6;
        this.f13093h = obj;
        this.f13094i = obj2;
        this.f13095j = obj3;
        this.f13091e = interfaceC1088e;
        this.f13092f = i4;
        this.g = i5;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f13090d) {
            case 0:
                ((Integer) obj2).getClass();
                int Y3 = C0550d.Y(this.f13092f | 1);
                S s4 = (S) this.f13095j;
                InterfaceC1088e interfaceC1088e = this.f13091e;
                r2.F.m((String) this.f13093h, (String) this.f13094i, s4, interfaceC1088e, (C0576q) obj, Y3, this.g);
                break;
            default:
                ((Integer) obj2).getClass();
                int Y4 = C0550d.Y(this.f13092f | 1);
                EnumC1367c enumC1367c = (EnumC1367c) this.f13094i;
                InterfaceC1088e interfaceC1088e2 = this.f13091e;
                r2.F.i((p2.e) this.f13093h, enumC1367c, (InterfaceC1084a) this.f13095j, interfaceC1088e2, (C0576q) obj, Y4, this.g);
                break;
        }
        return Z2.y.f7513a;
    }
}
