package w2;

import m3.InterfaceC1084a;
import t2.EnumC1365a;

/* renamed from: w2.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1578S implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnumC1365a f13673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.Z f13674f;

    public /* synthetic */ C1578S(EnumC1365a enumC1365a, S.Z z4, int i4) {
        this.f13672d = i4;
        this.f13673e = enumC1365a;
        this.f13674f = z4;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f13672d) {
            case 0:
                this.f13674f.setValue(this.f13673e);
                break;
            case 1:
                this.f13674f.setValue(this.f13673e);
                break;
            default:
                this.f13674f.setValue(this.f13673e);
                break;
        }
        return Z2.y.f7513a;
    }
}
