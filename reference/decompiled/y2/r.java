package y2;

import A.AbstractC0016j;
import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;
import v2.C1492j;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class r extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f14683h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1753t f14684i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1751q f14685j;
    public final /* synthetic */ C1492j k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1753t c1753t, C1751q c1751q, C1492j c1492j, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14684i = c1753t;
        this.f14685j = c1751q;
        this.k = c1492j;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        rVar.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        r rVar = new r(this.f14684i, this.f14685j, this.k, interfaceC0829d);
        rVar.f14683h = obj;
        return rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        r rVar = this;
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        InterfaceC1783x interfaceC1783x = (InterfaceC1783x) rVar.f14683h;
        C1753t c1753t = rVar.f14684i;
        File cacheDir = c1753t.f14689a.getCacheDir();
        C1751q c1751q = rVar.f14685j;
        String str = c1751q.f14679b;
        File file = new File(cacheDir, str.concat(".zip"));
        URLConnection openConnection = new URL(AbstractC0016j.t("https://alphacephei.com/vosk/models/", str, ".zip")).openConnection();
        n3.i.d("null cannot be cast to non-null type java.net.HttpURLConnection", openConnection);
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setConnectTimeout(20000);
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setInstanceFollowRedirects(true);
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                throw new IOException("HTTP " + httpURLConnection.getResponseCode());
            }
            Long l = new Long(httpURLConnection.getContentLengthLong());
            long j2 = 0;
            if (l.longValue() <= 0) {
                l = null;
            }
            long longValue = l != null ? l.longValue() : c1751q.f14680c * 1048576;
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int read = inputStream.read(bArr);
                        C1492j c1492j = rVar.k;
                        if (read >= 0) {
                            AbstractC1785z.h(interfaceC1783x.r());
                            fileOutputStream.write(bArr, 0, read);
                            byte[] bArr2 = bArr;
                            j2 += read;
                            c1492j.j(new Float(AbstractC1300a.q(j2 / longValue, 0.0f, 0.95f)));
                            rVar = this;
                            bArr = bArr2;
                        } else {
                            AbstractC0509w.n(fileOutputStream, null);
                            AbstractC0509w.n(inputStream, null);
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                C1753t.a(c1753t, c1751q.f14678a, fileInputStream);
                                AbstractC0509w.n(fileInputStream, null);
                                c1492j.j(new Float(1.0f));
                                httpURLConnection.disconnect();
                                file.delete();
                                return Z2.y.f7513a;
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            file.delete();
            throw th;
        }
    }
}
