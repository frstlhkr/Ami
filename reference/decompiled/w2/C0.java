package w2;

import com.sun.jna.Platform;
import m3.InterfaceC1086c;

/* loaded from: classes.dex */
public final /* synthetic */ class C0 implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f13553e;

    public /* synthetic */ C0(int i4, boolean z4) {
        this.f13552d = i4;
        this.f13553e = z4;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        p2.b bVar = (p2.b) obj;
        switch (this.f13552d) {
            case 0:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, this.f13553e, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -33, 15);
            case 1:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, this.f13553e, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -2049, 15);
            case 2:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, this.f13553e, false, false, false, -1, 14);
            case 3:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, this.f13553e, -1, 7);
            case 4:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, this.f13553e, false, false, false, false, false, false, false, -268435457, 15);
            case 5:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, this.f13553e, false, false, false, false, false, false, -536870913, 15);
            case 6:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, this.f13553e, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -262145, 15);
            case 7:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, this.f13553e, false, false, -1, 13);
            case 8:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, this.f13553e, null, null, null, false, false, false, false, false, false, false, false, -16777217, 15);
            case 9:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, this.f13553e, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -524289, 15);
            case 10:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, this.f13553e, false, -1, 11);
            case Platform.NETBSD /* 11 */:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, this.f13553e, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -32769, 15);
            default:
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, this.f13553e, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -131073, 15);
        }
    }
}
