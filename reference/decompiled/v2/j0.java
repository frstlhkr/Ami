package v2;

import P1.AbstractC0509w;
import android.net.Uri;
import com.ami.assistant.AmiApp;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class j0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Uri f13194h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Uri uri, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13194h = uri;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((j0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new j0(this.f13194h, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        AmiApp amiApp = AmiApp.f9008e;
        InputStream openInputStream = P1.x.z().getContentResolver().openInputStream(this.f13194h);
        n3.i.c(openInputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, openInputStream.available()));
            O3.l.t(openInputStream, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            n3.i.e("toByteArray(...)", byteArray);
            String str = new String(byteArray, v3.a.f13282a);
            AbstractC0509w.n(openInputStream, null);
            return str;
        } finally {
        }
    }
}
