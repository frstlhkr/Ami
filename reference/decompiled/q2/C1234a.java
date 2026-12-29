package q2;

import C.u;
import L3.AbstractC0329c;
import L3.C0328b;
import L3.EnumC0327a;
import L3.h;
import L3.j;
import L3.q;
import M3.b;
import P1.AbstractC0509w;
import T2.e;
import Z2.l;
import a3.AbstractC0646o;
import a3.C0642k;
import com.ami.assistant.data.backup.BackupFile;
import com.ami.assistant.data.backup.BackupReminder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import n3.i;

/* renamed from: q2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1234a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1234a f11637a = new C1234a();

    /* renamed from: b, reason: collision with root package name */
    public static final q f11638b;

    static {
        C0328b c0328b = AbstractC0329c.f3459d;
        i.f("from", c0328b);
        h hVar = new h();
        j jVar = c0328b.f3460a;
        hVar.f3469a = jVar.f3483a;
        hVar.f3470b = jVar.f3488f;
        hVar.f3471c = jVar.f3484b;
        hVar.f3472d = jVar.f3485c;
        hVar.f3473e = jVar.f3487e;
        String str = jVar.g;
        hVar.f3474f = str;
        hVar.g = jVar.f3489h;
        String str2 = jVar.f3491j;
        hVar.f3475h = str2;
        EnumC0327a enumC0327a = jVar.f3495p;
        hVar.f3476i = enumC0327a;
        hVar.f3477j = jVar.l;
        hVar.k = jVar.f3492m;
        hVar.l = jVar.f3493n;
        hVar.f3478m = jVar.f3494o;
        hVar.f3479n = jVar.k;
        hVar.f3480o = jVar.f3486d;
        boolean z4 = jVar.f3490i;
        hVar.f3481p = z4;
        hVar.f3482q = c0328b.f3461b;
        hVar.f3473e = true;
        hVar.f3471c = true;
        hVar.f3469a = true;
        if (z4) {
            if (!i.a(str2, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (enumC0327a != EnumC0327a.f3457e) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (hVar.f3473e) {
            if (!i.a(str, "    ")) {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (charAt != ' ' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!i.a(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        j jVar2 = new j(hVar.f3469a, hVar.f3471c, hVar.f3472d, hVar.f3480o, hVar.f3473e, hVar.f3470b, hVar.f3474f, hVar.g, hVar.f3481p, hVar.f3475h, hVar.f3479n, hVar.f3477j, hVar.k, hVar.l, hVar.f3478m, hVar.f3476i);
        e eVar = hVar.f3482q;
        i.f("module", eVar);
        f11638b = new q(jVar2, eVar);
    }

    public static ArrayList a(long j2, String str) {
        Object t4;
        i.f("text", str);
        try {
            t4 = (BackupFile) f11638b.a(str, BackupFile.Companion.serializer());
        } catch (Throwable th) {
            t4 = AbstractC0509w.t(th);
        }
        Throwable a4 = l.a(t4);
        if (a4 != null) {
            throw new IllegalArgumentException("Not a valid Ami backup file", a4);
        }
        BackupFile backupFile = (BackupFile) t4;
        if (!i.a(backupFile.f9022a, "Ami")) {
            throw new IllegalArgumentException("Not an Ami backup file");
        }
        List list = backupFile.f9025d;
        ArrayList arrayList = new ArrayList(AbstractC0646o.i0(list, 10));
        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
            BackupReminder backupReminder = (BackupReminder) it.next();
            arrayList.add(new p2.e(backupReminder.f9026a, backupReminder.f9027b, backupReminder.f9028c, backupReminder.f9029d, backupReminder.f9030e, backupReminder.f9031f, backupReminder.g, backupReminder.f9032h, backupReminder.f9033i, backupReminder.f9034j, backupReminder.k, backupReminder.l, backupReminder.f9035m, backupReminder.f9036n, j2, backupReminder.f9037o, 983041));
        }
        return arrayList;
    }

    public static String b(List list, long j2) {
        char[] cArr;
        i.f("reminders", list);
        q qVar = f11638b;
        ArrayList arrayList = new ArrayList(AbstractC0646o.i0(list, 10));
        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
            p2.e eVar = (p2.e) it.next();
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new BackupReminder(eVar.f11531b, eVar.f11532c, eVar.f11533d, eVar.f11534e, eVar.f11535f, eVar.g, eVar.f11536h, eVar.f11537i, eVar.f11538j, eVar.k, eVar.l, eVar.f11539m, eVar.f11540n, eVar.f11541o, eVar.f11547u));
            arrayList = arrayList2;
            qVar = qVar;
        }
        q qVar2 = qVar;
        BackupFile backupFile = new BackupFile(j2, arrayList);
        qVar2.getClass();
        KSerializer serializer = BackupFile.Companion.serializer();
        i.f("serializer", serializer);
        u uVar = new u(2);
        b bVar = b.f3582f;
        synchronized (bVar) {
            C0642k c0642k = (C0642k) bVar.f3584e;
            cArr = null;
            char[] cArr2 = (char[]) (c0642k.isEmpty() ? null : c0642k.removeLast());
            if (cArr2 != null) {
                bVar.f3583d -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        uVar.f766f = cArr;
        try {
            M3.l.g(qVar2, uVar, serializer, backupFile);
            return uVar.toString();
        } finally {
            uVar.f();
        }
    }
}
