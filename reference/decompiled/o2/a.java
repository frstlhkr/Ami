package o2;

import P1.AbstractC0509w;
import Z2.y;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.util.Log;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import r2.C1304c;
import s2.EnumC1317a;
import s2.r;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class a extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f11444h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f11445i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f11446j;
    public final /* synthetic */ EnumC1317a k;
    public final /* synthetic */ long l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f11447m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, long j2, EnumC1317a enumC1317a, long j4, BroadcastReceiver.PendingResult pendingResult, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f11445i = context;
        this.f11446j = j2;
        this.k = enumC1317a;
        this.l = j4;
        this.f11447m = pendingResult;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((a) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new a(this.f11445i, this.f11446j, this.k, this.l, this.f11447m, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f11444h;
        Context context = this.f11445i;
        BroadcastReceiver.PendingResult pendingResult = this.f11447m;
        try {
            try {
            } catch (Exception e4) {
                Log.e("AmiAlarms", "Delivery failed for " + this.f11446j, e4);
            }
            if (i4 == 0) {
                AbstractC0509w.c0(obj);
                r b4 = O3.b.H(context).b();
                long j2 = this.f11446j;
                EnumC1317a enumC1317a = this.k;
                long j4 = this.l;
                this.f11444h = 1;
                obj = b4.m(j2, enumC1317a, j4, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0509w.c0(obj);
                    return y.f7513a;
                }
                AbstractC0509w.c0(obj);
            }
            s2.b bVar = (s2.b) obj;
            if (bVar != null) {
                C1304c c1304c = C1304c.f11920a;
                this.f11444h = 2;
                if (c1304c.b(context, bVar, this) == aVar) {
                    return aVar;
                }
            }
            return y.f7513a;
        } finally {
            pendingResult.finish();
        }
    }
}
