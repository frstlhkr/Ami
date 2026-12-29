package v2;

import P1.AbstractC0509w;
import android.net.Uri;
import com.ami.assistant.AmiApp;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.io.OutputStream;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class h0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Uri f13182h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f13183i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Uri uri, String str, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13182h = uri;
        this.f13183i = str;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        h0 h0Var = (h0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        h0Var.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new h0(this.f13182h, this.f13183i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        AmiApp amiApp = AmiApp.f9008e;
        OutputStream openOutputStream = P1.x.z().getContentResolver().openOutputStream(this.f13182h, "wt");
        n3.i.c(openOutputStream);
        try {
            byte[] bytes = this.f13183i.getBytes(v3.a.f13282a);
            n3.i.e("getBytes(...)", bytes);
            openOutputStream.write(bytes);
            AbstractC0509w.n(openOutputStream, null);
            return Z2.y.f7513a;
        } finally {
        }
    }
}
