package r2;

import P1.AbstractC0509w;
import android.content.Context;
import androidx.lifecycle.S;
import com.ami.assistant.alarm.ReminderActionReceiver;
import com.ami.assistant.delivery.ReminderCallActivity;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class q extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f11954h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ReminderCallActivity f11955i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f11956j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ReminderCallActivity reminderCallActivity, String str, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f11955i = reminderCallActivity;
        this.f11956j = str;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((q) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new q(this.f11955i, this.f11956j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f11954h;
        ReminderCallActivity reminderCallActivity = this.f11955i;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            S s4 = ReminderActionReceiver.f9010a;
            Context applicationContext = reminderCallActivity.getApplicationContext();
            n3.i.e("getApplicationContext(...)", applicationContext);
            long j2 = reminderCallActivity.f9043F;
            this.f11954h = 1;
            if (s4.j(applicationContext, this.f11956j, j2, 0, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        reminderCallActivity.finish();
        return Z2.y.f7513a;
    }
}
