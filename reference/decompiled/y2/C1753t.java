package y2;

import A.AbstractC0016j;
import P1.AbstractC0509w;
import com.ami.assistant.AmiApp;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import k3.AbstractC1008i;
import org.vosk.Model;
import t2.EnumC1367c;

/* renamed from: y2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1753t {

    /* renamed from: a, reason: collision with root package name */
    public final AmiApp f14689a;

    /* renamed from: b, reason: collision with root package name */
    public final File f14690b;

    /* renamed from: c, reason: collision with root package name */
    public Z2.i f14691c;

    public C1753t(AmiApp amiApp) {
        this.f14689a = amiApp;
        this.f14690b = new File(amiApp.getFilesDir(), "vosk");
    }

    public static final void a(C1753t c1753t, EnumC1367c enumC1367c, InputStream inputStream) {
        int i4;
        File file = new File(c1753t.f14690b, enumC1367c.f12255d.concat(".staging"));
        AbstractC1008i.W(file);
        file.mkdirs();
        String k = AbstractC0016j.k(file.getCanonicalPath(), File.separator);
        ZipInputStream zipInputStream = new ZipInputStream(inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192));
        try {
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                File file2 = new File(file, nextEntry.getName());
                String canonicalPath = file2.getCanonicalPath();
                n3.i.e("getCanonicalPath(...)", canonicalPath);
                if (!v3.u.P(canonicalPath, k)) {
                    throw new IOException("Invalid zip entry " + nextEntry.getName());
                }
                if (nextEntry.isDirectory()) {
                    file2.mkdirs();
                } else {
                    File parentFile = file2.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        O3.l.t(zipInputStream, fileOutputStream);
                        AbstractC0509w.n(fileOutputStream, null);
                    } finally {
                    }
                }
            }
            AbstractC0509w.n(zipInputStream, null);
            if (!new File(file, "am").isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    while (i4 < length) {
                        File file3 = listFiles[i4];
                        i4 = (new File(file3, "am").isDirectory() || new File(file3, "conf").isDirectory()) ? 0 : i4 + 1;
                    }
                }
                AbstractC1008i.W(file);
                throw new IOException("This zip is not a Vosk model");
            }
            c1753t.h();
            AbstractC1008i.W(c1753t.d(enumC1367c));
            if (!file.renameTo(c1753t.d(enumC1367c))) {
                throw new IOException("Could not install model");
            }
        } finally {
        }
    }

    public static final boolean g(File file) {
        return new File(file, "am").isDirectory() || new File(file, "conf").isDirectory() || new File(file, "final.mdl").isFile();
    }

    public final String b(EnumC1367c enumC1367c) {
        n3.i.f("lang", enumC1367c);
        File f4 = f(enumC1367c);
        if (f4 != null) {
            return f4.equals(d(enumC1367c)) ? enumC1367c.f12255d : f4.getName();
        }
        return null;
    }

    public final boolean c(EnumC1367c enumC1367c) {
        n3.i.f("lang", enumC1367c);
        return f(enumC1367c) != null;
    }

    public final File d(EnumC1367c enumC1367c) {
        return new File(this.f14690b, enumC1367c.f12255d);
    }

    public final synchronized Model e(EnumC1367c enumC1367c) {
        n3.i.f("lang", enumC1367c);
        Z2.i iVar = this.f14691c;
        if (iVar != null && iVar.f7492d == enumC1367c) {
            return (Model) iVar.f7493e;
        }
        File f4 = f(enumC1367c);
        if (f4 == null) {
            return null;
        }
        h();
        Model model = new Model(f4.getAbsolutePath());
        this.f14691c = new Z2.i(enumC1367c, model);
        return model;
    }

    public final File f(EnumC1367c enumC1367c) {
        n3.i.f("lang", enumC1367c);
        File d4 = d(enumC1367c);
        if (!d4.isDirectory()) {
            return null;
        }
        if (g(d4)) {
            return d4;
        }
        File[] listFiles = d4.listFiles();
        if (listFiles == null) {
            return null;
        }
        for (File file : listFiles) {
            if (file.isDirectory() && g(file)) {
                return file;
            }
        }
        return null;
    }

    public final synchronized void h() {
        Model model;
        try {
            Z2.i iVar = this.f14691c;
            if (iVar != null && (model = (Model) iVar.f7493e) != null) {
                try {
                    model.close();
                } catch (Throwable th) {
                    AbstractC0509w.t(th);
                }
            }
            this.f14691c = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
