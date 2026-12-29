package w2;

import Q.C0511b;
import S.C0551d0;
import android.content.Context;
import android.net.Uri;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import y3.AbstractC1785z;

/* renamed from: w2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1608l implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14048e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f14049f;
    public final /* synthetic */ Object g;

    public /* synthetic */ C1608l(Object obj, Object obj2, Object obj3, int i4) {
        this.f14047d = i4;
        this.f14048e = obj;
        this.f14049f = obj2;
        this.g = obj3;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        switch (this.f14047d) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    v2.q0 q0Var = (v2.q0) this.f14048e;
                    String str = (String) this.f14049f;
                    n3.i.f("ok", str);
                    String str2 = (String) this.g;
                    n3.i.f("fail", str2);
                    AbstractC1785z.s(androidx.lifecycle.U.k(q0Var), null, null, new v2.i0(q0Var, uri, str, str2, null), 3);
                }
                return Z2.y.f7513a;
            case 1:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    I3.g gVar = new I3.g(3, (Context) this.g);
                    v2.q0 q0Var2 = (v2.q0) this.f14048e;
                    String str3 = (String) this.f14049f;
                    n3.i.f("fail", str3);
                    AbstractC1785z.s(androidx.lifecycle.U.k(q0Var2), null, null, new v2.k0(q0Var2, uri2, gVar, str3, null), 3);
                }
                return Z2.y.f7513a;
            case 2:
                ((Integer) obj).getClass();
                ((v2.q0) this.f14048e).f((String) this.f14049f);
                C0551d0 c0551d0 = (C0551d0) this.g;
                c0551d0.h(c0551d0.g() + 1);
                return Z2.y.f7513a;
            case 3:
                if (((Boolean) obj).booleanValue()) {
                    if (((Boolean) ((S.Z) this.g).getValue()).booleanValue()) {
                        ((InterfaceC1086c) this.f14048e).j("memo");
                    } else {
                        ((InterfaceC1088e) this.f14049f).g(Boolean.TRUE, "");
                    }
                }
                return Z2.y.f7513a;
            default:
                n3.i.f("$this$DisposableEffect", (S.H) obj);
                return new C0511b((y2.M) this.f14048e, (S.Z) this.f14049f, (S.Z) this.g, 4);
        }
    }
}
