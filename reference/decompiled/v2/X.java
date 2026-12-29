package v2;

import com.ami.assistant.ui.MainActivity;
import m3.InterfaceC1084a;

/* loaded from: classes.dex */
public final class X extends n3.j implements InterfaceC1084a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MainActivity f13134f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(MainActivity mainActivity, int i4) {
        super(0);
        this.f13133e = i4;
        this.f13134f = mainActivity;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f13133e) {
            case 0:
                return this.f13134f.h();
            case 1:
                return this.f13134f.f();
            default:
                return this.f13134f.a();
        }
    }
}
