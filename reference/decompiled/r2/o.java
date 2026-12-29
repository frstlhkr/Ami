package r2;

import S.C0550d;
import S.C0576q;
import S.Z;
import a0.AbstractC0624f;
import com.ami.assistant.delivery.ReminderAlertActivity;
import com.sun.jna.Function;
import m3.InterfaceC1088e;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class o implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReminderAlertActivity f11950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1308g f11951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f11952f;
    public final /* synthetic */ String g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f11953h;

    public o(ReminderAlertActivity reminderAlertActivity, C1308g c1308g, long j2, String str, EnumC1367c enumC1367c) {
        this.f11950d = reminderAlertActivity;
        this.f11951e = c1308g;
        this.f11952f = j2;
        this.g = str;
        this.f11953h = enumC1367c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        p2.s sVar;
        C0576q c0576q = (C0576q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            Z u4 = C0550d.u(O3.b.H(this.f11950d).d().f11606b, null, null, c0576q, 48, 2);
            Z u5 = C0550d.u(this.f11951e, null, null, c0576q, 48, 2);
            p2.b bVar = (p2.b) u4.getValue();
            if (bVar == null || (sVar = bVar.f11519z) == null) {
                sVar = p2.s.f11612d;
            }
            x2.b.a(sVar, false, AbstractC0624f.b(1009545429, new n(this.f11950d, this.f11952f, u5, this.g, u4, this.f11953h, 1), c0576q), c0576q, Function.USE_VARARGS, 2);
        }
        return Z2.y.f7513a;
    }
}
