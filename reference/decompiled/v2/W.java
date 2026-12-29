package v2;

import P1.AbstractC0509w;
import a3.AbstractC0631E;
import com.ami.assistant.ui.MainActivity;
import com.ami.assistant.voice.WakeWordService;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class W extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13131h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MainActivity f13132i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(MainActivity mainActivity, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13132i = mainActivity;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((W) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new W(this.f13132i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13131h;
        MainActivity mainActivity = this.f13132i;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            p2.p d4 = O3.b.H(mainActivity).d();
            this.f13131h = 1;
            obj = B3.L.k(d4.f11606b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        p2.b bVar = (p2.b) obj;
        boolean z4 = O3.b.s(mainActivity, "android.permission.RECORD_AUDIO") == 0;
        if (bVar.f11502f && z4 && O3.b.H(mainActivity).c().c(bVar.f11498b) && AbstractC0631E.j0(y2.T.f14615d, y2.T.f14620j).contains(WakeWordService.f9053i.getValue())) {
            r2.F.E(mainActivity);
        }
        return Z2.y.f7513a;
    }
}
