package y2;

import P1.AbstractC0509w;
import android.net.Uri;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.io.IOException;
import java.io.InputStream;
import m3.InterfaceC1088e;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* renamed from: y2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1752s extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1753t f14686h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Uri f14687i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f14688j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1752s(C1753t c1753t, Uri uri, EnumC1367c enumC1367c, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14686h = c1753t;
        this.f14687i = uri;
        this.f14688j = enumC1367c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1752s c1752s = (C1752s) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        c1752s.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1752s(this.f14686h, this.f14687i, this.f14688j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        C1753t c1753t = this.f14686h;
        InputStream openInputStream = c1753t.f14689a.getContentResolver().openInputStream(this.f14687i);
        if (openInputStream == null) {
            throw new IOException("Cannot open file");
        }
        try {
            C1753t.a(c1753t, this.f14688j, openInputStream);
            AbstractC0509w.n(openInputStream, null);
            return Z2.y.f7513a;
        } finally {
        }
    }
}
