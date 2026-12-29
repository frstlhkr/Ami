package v2;

import S.C0550d;
import S.C0576q;
import java.util.List;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import r0.C1278e;
import r1.AbstractC1300a;

/* renamed from: v2.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1479C implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13079f;
    public final /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f13080h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f13081i;

    public /* synthetic */ C1479C(Object obj, Object obj2, Object obj3, Object obj4, int i4, int i5) {
        this.f13077d = i5;
        this.f13079f = obj;
        this.g = obj2;
        this.f13080h = obj3;
        this.f13081i = obj4;
        this.f13078e = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f13077d) {
            case 0:
                ((Integer) obj2).intValue();
                r2.F.g((String) this.f13079f, (String) this.g, (C1278e) this.f13080h, (InterfaceC1084a) this.f13081i, (C0576q) obj, C0550d.Y(this.f13078e | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                r2.F.d((List) this.f13079f, this.g, (InterfaceC1086c) this.f13080h, (e0.q) this.f13081i, (C0576q) obj, C0550d.Y(this.f13078e | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC1300a.f((String) this.f13079f, (String) this.g, (e0.q) this.f13080h, (InterfaceC1086c) this.f13081i, (C0576q) obj, C0550d.Y(this.f13078e | 1));
                break;
        }
        return Z2.y.f7513a;
    }
}
