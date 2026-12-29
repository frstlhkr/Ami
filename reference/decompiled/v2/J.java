package v2;

import S.C0576q;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;

/* loaded from: classes.dex */
public final class J implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f13103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f13104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f13105f;

    public J(InterfaceC1086c interfaceC1086c, boolean z4, boolean z5) {
        this.f13103d = z4;
        this.f13104e = interfaceC1086c;
        this.f13105f = z5;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            androidx.compose.material3.a.a(this.f13103d, this.f13104e, null, null, this.f13105f, null, null, c0576q, 0);
        }
        return Z2.y.f7513a;
    }
}
