package v2;

import P1.AbstractC0509w;
import android.content.Intent;
import com.ami.assistant.ui.MainActivity;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class T extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public MainActivity f13124h;

    /* renamed from: i, reason: collision with root package name */
    public int f13125i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ MainActivity f13126j;
    public final /* synthetic */ Intent k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(MainActivity mainActivity, Intent intent, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13126j = mainActivity;
        this.k = intent;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((T) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new T(this.f13126j, this.k, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        MainActivity mainActivity;
        MainActivity mainActivity2;
        String str;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13125i;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            boolean a4 = n3.i.a(this.k.getAction(), "com.ami.assistant.action.TALK");
            mainActivity = this.f13126j;
            if (!a4) {
                p2.p d4 = O3.b.H(mainActivity).d();
                this.f13124h = mainActivity;
                this.f13125i = 1;
                obj = B3.L.k(d4.f11606b, this);
                if (obj == aVar) {
                    return aVar;
                }
                mainActivity2 = mainActivity;
            }
            str = "assistant?auto=true";
            mainActivity2 = mainActivity;
            int i5 = MainActivity.f9049E;
            mainActivity2.f9051D.setValue(str);
            return Z2.y.f7513a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mainActivity2 = this.f13124h;
        AbstractC0509w.c0(obj);
        if (((p2.b) obj).f11493G) {
            str = "memo";
            int i52 = MainActivity.f9049E;
            mainActivity2.f9051D.setValue(str);
            return Z2.y.f7513a;
        }
        mainActivity = mainActivity2;
        str = "assistant?auto=true";
        mainActivity2 = mainActivity;
        int i522 = MainActivity.f9049E;
        mainActivity2.f9051D.setValue(str);
        return Z2.y.f7513a;
    }
}
