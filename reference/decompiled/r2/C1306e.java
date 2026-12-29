package r2;

import P1.AbstractC0509w;
import android.content.Context;
import androidx.lifecycle.S;
import com.ami.assistant.alarm.ReminderActionReceiver;
import com.ami.assistant.delivery.ReminderAlertActivity;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: r2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1306e extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f11921h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ReminderAlertActivity f11922i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f11923j;
    public final /* synthetic */ long k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306e(ReminderAlertActivity reminderAlertActivity, String str, long j2, int i4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f11922i = reminderAlertActivity;
        this.f11923j = str;
        this.k = j2;
        this.l = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1306e) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1306e(this.f11922i, this.f11923j, this.k, this.l, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f11921h;
        ReminderAlertActivity reminderAlertActivity = this.f11922i;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            S s4 = ReminderActionReceiver.f9010a;
            Context applicationContext = reminderAlertActivity.getApplicationContext();
            n3.i.e("getApplicationContext(...)", applicationContext);
            this.f11921h = 1;
            if (s4.j(applicationContext, this.f11923j, this.k, this.l, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        reminderAlertActivity.finish();
        return Z2.y.f7513a;
    }
}
