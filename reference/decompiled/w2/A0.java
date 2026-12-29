package w2;

import A.AbstractC0008e;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import m3.InterfaceC1086c;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final /* synthetic */ class A0 implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13535e;

    public /* synthetic */ A0(v2.q0 q0Var, int i4) {
        this.f13534d = i4;
        this.f13535e = q0Var;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        switch (this.f13534d) {
            case 0:
                this.f13535e.g(new C0(5, ((Boolean) obj).booleanValue()));
                break;
            case 1:
                this.f13535e.g(new C0(1, ((Boolean) obj).booleanValue()));
                break;
            case 2:
                this.f13535e.g(new C0(7, ((Boolean) obj).booleanValue()));
                break;
            case 3:
                this.f13535e.g(new u2.Q(((Integer) obj).intValue(), 1));
                break;
            case 4:
                this.f13535e.g(new C0(12, ((Boolean) obj).booleanValue()));
                break;
            case 5:
                this.f13535e.g(new C0(6, ((Boolean) obj).booleanValue()));
                break;
            case 6:
                this.f13535e.g(new C0(9, ((Boolean) obj).booleanValue()));
                break;
            case 7:
                String str = (String) obj;
                n3.i.f("t", str);
                this.f13535e.g(new r2.B(str, 7));
                break;
            case 8:
                String str2 = (String) obj;
                n3.i.f("t", str2);
                this.f13535e.g(new r2.B(str2, 6));
                break;
            case 9:
                String str3 = (String) obj;
                n3.i.f("t", str3);
                this.f13535e.g(new r2.B(str3, 5));
                break;
            case 10:
                String str4 = (String) obj;
                n3.i.f("t", str4);
                this.f13535e.g(new r2.B(str4, 4));
                break;
            case Platform.NETBSD /* 11 */:
                this.f13535e.g(new C0(4, ((Boolean) obj).booleanValue()));
                break;
            case 12:
                this.f13535e.g(new C0(8, ((Boolean) obj).booleanValue()));
                break;
            case 13:
                p2.s sVar = (p2.s) obj;
                n3.i.f("m", sVar);
                this.f13535e.g(new I3.g(6, sVar));
                break;
            case 14:
                this.f13535e.g(new C0(3, ((Boolean) obj).booleanValue()));
                break;
            case AbstractC0008e.g /* 15 */:
                this.f13535e.g(new C0(2, ((Boolean) obj).booleanValue()));
                break;
            case DLLCallback.DLL_FPTRS /* 16 */:
                this.f13535e.g(new C0(11, ((Boolean) obj).booleanValue()));
                break;
            case 17:
                this.f13535e.g(new C0(10, ((Boolean) obj).booleanValue()));
                break;
            case 18:
                String str5 = (String) obj;
                n3.i.f("v", str5);
                this.f13535e.g(new r2.B(str5, 8));
                break;
            case 19:
                final EnumC1367c enumC1367c = (EnumC1367c) obj;
                n3.i.f("v", enumC1367c);
                final int i4 = 1;
                this.f13535e.g(new InterfaceC1086c() { // from class: w2.B0
                    @Override // m3.InterfaceC1086c
                    public final Object j(Object obj2) {
                        p2.b bVar = (p2.b) obj2;
                        switch (i4) {
                            case 0:
                                n3.i.f("it", bVar);
                                return p2.b.b(bVar, null, null, enumC1367c, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -5, 15);
                            default:
                                n3.i.f("it", bVar);
                                return p2.b.b(bVar, null, enumC1367c, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -3, 15);
                        }
                    }
                });
                break;
            case 20:
                final EnumC1367c enumC1367c2 = (EnumC1367c) obj;
                final int i5 = 0;
                this.f13535e.g(new InterfaceC1086c() { // from class: w2.B0
                    @Override // m3.InterfaceC1086c
                    public final Object j(Object obj2) {
                        p2.b bVar = (p2.b) obj2;
                        switch (i5) {
                            case 0:
                                n3.i.f("it", bVar);
                                return p2.b.b(bVar, null, null, enumC1367c2, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -5, 15);
                            default:
                                n3.i.f("it", bVar);
                                return p2.b.b(bVar, null, enumC1367c2, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -3, 15);
                        }
                    }
                });
                break;
            case 21:
                p2.d dVar = (p2.d) obj;
                n3.i.f("v", dVar);
                this.f13535e.g(new I3.g(5, dVar));
                break;
            case 22:
                final float floatValue = ((Float) obj).floatValue();
                final int i6 = 1;
                this.f13535e.g(new InterfaceC1086c() { // from class: w2.D0
                    @Override // m3.InterfaceC1086c
                    public final Object j(Object obj2) {
                        p2.b bVar = (p2.b) obj2;
                        switch (i6) {
                            case 0:
                                n3.i.f("it", bVar);
                                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, floatValue, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -8193, 15);
                            default:
                                n3.i.f("it", bVar);
                                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, floatValue, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -513, 15);
                        }
                    }
                });
                break;
            case 23:
                p2.r rVar = (p2.r) obj;
                n3.i.f("v", rVar);
                this.f13535e.g(new I3.g(7, rVar));
                break;
            case 24:
                final float floatValue2 = ((Float) obj).floatValue();
                final int i7 = 0;
                this.f13535e.g(new InterfaceC1086c() { // from class: w2.D0
                    @Override // m3.InterfaceC1086c
                    public final Object j(Object obj2) {
                        p2.b bVar = (p2.b) obj2;
                        switch (i7) {
                            case 0:
                                n3.i.f("it", bVar);
                                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, floatValue2, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -8193, 15);
                            default:
                                n3.i.f("it", bVar);
                                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, floatValue2, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -513, 15);
                        }
                    }
                });
                break;
            case 25:
                this.f13535e.g(new u2.Q(((Integer) obj).intValue(), 2));
                break;
            default:
                u2.Z z4 = (u2.Z) obj;
                n3.i.f("v", z4);
                this.f13535e.g(new I3.g(8, z4));
                break;
        }
        return Z2.y.f7513a;
    }
}
