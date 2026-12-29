package v2;

import android.content.Context;
import java.io.File;
import m3.InterfaceC1084a;

/* loaded from: classes.dex */
public final /* synthetic */ class Z implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f13138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.Z f13139f;

    public /* synthetic */ Z(Context context, S.Z z4, int i4) {
        this.f13137d = i4;
        this.f13138e = context;
        this.f13139f = z4;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f13137d) {
            case 0:
                Context context = this.f13138e;
                n3.i.f("context", context);
                new File(context.getFilesDir(), "last_crash.txt").delete();
                new File(context.getFilesDir(), "last_error.txt").delete();
                this.f13139f.setValue(null);
                break;
            default:
                Context context2 = this.f13138e;
                n3.i.f("context", context2);
                new File(context2.getFilesDir(), "last_crash.txt").delete();
                new File(context2.getFilesDir(), "last_error.txt").delete();
                this.f13139f.setValue(null);
                break;
        }
        return Z2.y.f7513a;
    }
}
