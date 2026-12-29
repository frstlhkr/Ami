package r2;

import P1.AbstractC0509w;
import com.ami.assistant.delivery.ReminderAlertActivity;
import com.ami.assistant.delivery.SpeakService;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class m extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f11941h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ReminderAlertActivity f11942i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f11943j;
    public final /* synthetic */ String k;
    public final /* synthetic */ EnumC1367c l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ReminderAlertActivity reminderAlertActivity, long j2, String str, EnumC1367c enumC1367c, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f11942i = reminderAlertActivity;
        this.f11943j = j2;
        this.k = str;
        this.l = enumC1367c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((m) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new m(this.f11942i, this.f11943j, this.k, this.l, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        String str;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f11941h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            p2.l a4 = O3.b.H(this.f11942i).a();
            this.f11941h = 1;
            obj = a4.b(this.f11943j, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        p2.e eVar = (p2.e) obj;
        boolean z4 = SpeakService.g;
        AbstractC1300a.J(this.f11942i, this.f11943j, this.k, this.l, (eVar == null || (str = eVar.f11547u) == null || !eVar.d()) ? null : str);
        return Z2.y.f7513a;
    }
}
