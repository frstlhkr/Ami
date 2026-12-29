package w2;

import S.C0576q;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import m3.InterfaceC1086c;
import m3.InterfaceC1090g;
import t2.EnumC1367c;

/* renamed from: w2.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1629v0 extends n3.j implements InterfaceC1090g {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14114e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f14115f;
    public final /* synthetic */ ZonedDateTime g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f14116h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f14117i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.Z f14118j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1629v0(ArrayList arrayList, EnumC1367c enumC1367c, ZonedDateTime zonedDateTime, v2.q0 q0Var, InterfaceC1086c interfaceC1086c, S.Z z4) {
        super(4);
        this.f14114e = arrayList;
        this.f14115f = enumC1367c;
        this.g = zonedDateTime;
        this.f14116h = q0Var;
        this.f14117i = interfaceC1086c;
        this.f14118j = z4;
    }

    @Override // m3.InterfaceC1090g
    public final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        int i4;
        androidx.compose.foundation.lazy.a aVar = (androidx.compose.foundation.lazy.a) obj;
        int intValue = ((Number) obj2).intValue();
        C0576q c0576q = (C0576q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i4 = (c0576q.f(aVar) ? 4 : 2) | intValue2;
        } else {
            i4 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i4 |= c0576q.d(intValue) ? 32 : 16;
        }
        if ((i4 & 147) == 146 && c0576q.D()) {
            c0576q.R();
        } else {
            p2.e eVar = (p2.e) this.f14114e.get(intValue);
            c0576q.X(1170915752);
            n3.i.c(this.g);
            p2.b bVar = (p2.b) this.f14118j.getValue();
            r2.F.h(eVar, this.f14115f, this.g, bVar != null ? bVar.f11506m : 10, this.f14116h, this.f14117i, c0576q, 0);
            c0576q.q(false);
        }
        return Z2.y.f7513a;
    }
}
