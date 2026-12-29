package y2;

import P1.AbstractC0509w;
import android.content.Context;
import android.media.MediaRecorder;
import android.os.Build;
import java.io.File;
import java.util.UUID;
import w1.AbstractC1538c;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;
import y3.q0;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14589a;

    /* renamed from: b, reason: collision with root package name */
    public MediaRecorder f14590b;

    /* renamed from: c, reason: collision with root package name */
    public File f14591c;

    /* renamed from: d, reason: collision with root package name */
    public q0 f14592d;

    /* renamed from: e, reason: collision with root package name */
    public long f14593e;

    /* renamed from: f, reason: collision with root package name */
    public final B3.a0 f14594f;
    public final B3.a0 g;

    /* renamed from: h, reason: collision with root package name */
    public final B3.a0 f14595h;

    /* renamed from: i, reason: collision with root package name */
    public final B3.a0 f14596i;

    /* renamed from: j, reason: collision with root package name */
    public final B3.a0 f14597j;
    public final B3.a0 k;

    public M(Context context) {
        this.f14589a = context;
        B3.a0 c4 = B3.L.c(Float.valueOf(0.0f));
        this.f14594f = c4;
        this.g = c4;
        B3.a0 c5 = B3.L.c(0L);
        this.f14595h = c5;
        this.f14596i = c5;
        B3.a0 c6 = B3.L.c(Boolean.FALSE);
        this.f14597j = c6;
        this.k = c6;
    }

    public final void a() {
        q0 q0Var = this.f14592d;
        if (q0Var != null) {
            q0Var.a(null);
        }
        this.f14592d = null;
        MediaRecorder mediaRecorder = this.f14590b;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
            } catch (Throwable th) {
                AbstractC0509w.t(th);
            }
            try {
                mediaRecorder.release();
            } catch (Throwable th2) {
                AbstractC0509w.t(th2);
            }
        }
        this.f14590b = null;
        File file = this.f14591c;
        if (file != null) {
            file.delete();
        }
        this.f14591c = null;
        Float valueOf = Float.valueOf(0.0f);
        B3.a0 a0Var = this.f14594f;
        a0Var.getClass();
        a0Var.l(null, valueOf);
    }

    public final B3.a0 b() {
        return this.k;
    }

    public final B3.a0 c() {
        return this.f14596i;
    }

    public final B3.a0 d() {
        return this.g;
    }

    public final void e(InterfaceC1783x interfaceC1783x, boolean z4) {
        n3.i.f("scope", interfaceC1783x);
        a();
        Context context = this.f14589a;
        File file = new File(context.getFilesDir(), "memos");
        file.mkdirs();
        File file2 = new File(file, "memo-" + UUID.randomUUID() + ".m4a");
        MediaRecorder c4 = Build.VERSION.SDK_INT >= 31 ? AbstractC1538c.c(context) : new MediaRecorder();
        try {
            c4.setAudioSource(1);
            c4.setOutputFormat(2);
            c4.setAudioEncoder(3);
            c4.setAudioChannels(1);
            c4.setAudioSamplingRate(44100);
            c4.setAudioEncodingBitRate(96000);
            c4.setOutputFile(file2.getAbsolutePath());
            c4.prepare();
            c4.start();
            this.f14590b = c4;
            this.f14591c = file2;
            this.f14593e = System.currentTimeMillis();
            Boolean bool = Boolean.FALSE;
            B3.a0 a0Var = this.f14597j;
            a0Var.getClass();
            a0Var.l(null, bool);
            this.f14592d = AbstractC1785z.s(interfaceC1783x, null, null, new L(this, z4, null), 3);
        } catch (Exception e4) {
            try {
                c4.release();
            } catch (Throwable th) {
                AbstractC0509w.t(th);
            }
            file2.delete();
            throw e4;
        }
    }
}
