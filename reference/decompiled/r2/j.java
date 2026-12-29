package r2;

import S.Z;
import androidx.lifecycle.U;
import com.ami.assistant.delivery.ReminderAlertActivity;
import m3.InterfaceC1084a;
import t2.EnumC1367c;
import v2.e0;
import v2.q0;
import y3.AbstractC1785z;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11934d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f11935e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11936f;
    public final /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f11937h;

    public /* synthetic */ j(Object obj, long j2, Object obj2, Object obj3, int i4) {
        this.f11934d = i4;
        this.f11936f = obj;
        this.f11935e = j2;
        this.g = obj2;
        this.f11937h = obj3;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f11934d) {
            case 0:
                ReminderAlertActivity reminderAlertActivity = (ReminderAlertActivity) this.f11936f;
                AbstractC1785z.s(U.i(reminderAlertActivity), null, null, new m(reminderAlertActivity, this.f11935e, (String) this.g, (EnumC1367c) this.f11937h, null), 3);
                break;
            default:
                ((Z) this.f11937h).setValue(Boolean.FALSE);
                q0 q0Var = (q0) this.f11936f;
                AbstractC1785z.s(U.k(q0Var), null, null, new e0(q0Var, this.f11935e, null), 3);
                ((InterfaceC1084a) this.g).b();
                break;
        }
        return Z2.y.f7513a;
    }
}
