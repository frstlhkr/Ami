package r2;

import com.ami.assistant.delivery.ReminderCallActivity;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class s extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f11959h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ReminderCallActivity f11960i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ReminderCallActivity reminderCallActivity, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f11960i = reminderCallActivity;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((s) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new s(this.f11960i, interfaceC0829d);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0062  */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r10) {
        /*
            r9 = this;
            e3.a r0 = e3.a.f9717d
            int r1 = r9.f11959h
            r2 = 2
            r3 = 1
            com.ami.assistant.delivery.ReminderCallActivity r4 = r9.f11960i
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            P1.AbstractC0509w.c0(r10)
            goto L5e
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1a:
            P1.AbstractC0509w.c0(r10)
            goto L2d
        L1e:
            P1.AbstractC0509w.c0(r10)
            r9.f11959h = r3
            r5 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r10 = y3.AbstractC1785z.g(r5, r9)
            if (r10 != r0) goto L2d
            return r0
        L2d:
            int r10 = com.ami.assistant.delivery.ReminderCallActivity.f9039I
            boolean r10 = r4.x()
            if (r10 != 0) goto Ld3
            long r5 = r4.f9043F
            r10 = 1000000(0xf4240, float:1.401298E-39)
            long r7 = (long) r10
            long r5 = r5 % r7
            int r10 = (int) r5
            int r10 = r10 * 4
            int r10 = r10 + r2
            k1.w r1 = new k1.w
            r1.<init>(r4)
            android.app.NotificationManager r1 = r1.f10375b
            r3 = 0
            r1.cancel(r3, r10)
            n2.c r10 = O3.b.H(r4)
            p2.l r10 = r10.a()
            long r5 = r4.f9043F
            r9.f11959h = r2
            java.lang.Object r10 = r10.b(r5, r9)
            if (r10 != r0) goto L5e
            return r0
        L5e:
            p2.e r10 = (p2.e) r10
            if (r10 == 0) goto Ld0
            java.lang.String r0 = "context"
            n3.i.f(r0, r4)
            k1.i r0 = new k1.i
            java.lang.String r1 = "reminders_v1"
            r0.<init>(r4, r1)
            android.app.Notification r1 = r0.f10353q
            r2 = 2131165340(0x7f07009c, float:1.7944894E38)
            r1.icon = r2
            r1 = 2131689546(0x7f0f004a, float:1.900811E38)
            java.lang.String r1 = r4.getString(r1)
            java.lang.CharSequence r1 = k1.i.c(r1)
            r0.f10344e = r1
            java.lang.String r1 = r10.f11531b
            java.lang.CharSequence r1 = k1.i.c(r1)
            r0.f10345f = r1
            r1 = 16
            r0.d(r1)
            long r1 = r10.f11530a
            int r10 = r2.C1304c.h(r1)
            java.lang.String r3 = "reminders"
            android.app.PendingIntent r10 = r2.C1304c.f(r4, r10, r3)
            r0.g = r10
            r10 = 2131689502(0x7f0f001e, float:1.9008021E38)
            java.lang.String r10 = r4.getString(r10)
            androidx.lifecycle.S r3 = com.ami.assistant.alarm.ReminderActionReceiver.f9010a
            java.lang.String r3 = "com.ami.assistant.action.DONE"
            r5 = 0
            android.app.PendingIntent r3 = androidx.lifecycle.S.i(r4, r3, r1, r5)
            r0.a(r10, r3)
            r10 = 2131689507(0x7f0f0023, float:1.9008031E38)
            java.lang.String r10 = r4.getString(r10)
            java.lang.String r3 = "com.ami.assistant.action.SNOOZE"
            android.app.PendingIntent r3 = androidx.lifecycle.S.i(r4, r3, r1, r5)
            r0.a(r10, r3)
            android.app.Notification r10 = r0.b()
            java.lang.String r0 = "build(...)"
            n3.i.e(r0, r10)
            int r0 = r2.C1304c.h(r1)
            r2.C1304c.g(r4, r0, r10)
        Ld0:
            r4.finish()
        Ld3:
            Z2.y r10 = Z2.y.f7513a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.s.q(java.lang.Object):java.lang.Object");
    }
}
