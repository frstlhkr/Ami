package p2;

import android.database.Cursor;
import com.ami.assistant.data.AmiDatabase_Impl;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class i implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11555a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c2.r f11556b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f11557c;

    public /* synthetic */ i(l lVar, c2.r rVar, int i4) {
        this.f11555a = i4;
        this.f11557c = lVar;
        this.f11556b = rVar;
    }

    private final Object a() {
        c2.r rVar;
        Long valueOf;
        int i4;
        Long valueOf2;
        int i5;
        Long valueOf3;
        int i6;
        String string;
        AmiDatabase_Impl amiDatabase_Impl = (AmiDatabase_Impl) this.f11557c.f11561b;
        c2.r rVar2 = this.f11556b;
        Cursor l = amiDatabase_Impl.l(rVar2, null);
        try {
            int C4 = O3.l.C(l, "id");
            int C5 = O3.l.C(l, "text");
            int C6 = O3.l.C(l, "triggerAt");
            int C7 = O3.l.C(l, "localDate");
            int C8 = O3.l.C(l, "localTime");
            int C9 = O3.l.C(l, "zoneId");
            int C10 = O3.l.C(l, "fixedInstant");
            int C11 = O3.l.C(l, "recurrenceType");
            int C12 = O3.l.C(l, "recurrenceInterval");
            int C13 = O3.l.C(l, "daysOfWeekMask");
            int C14 = O3.l.C(l, "dayOfMonth");
            int C15 = O3.l.C(l, "deliveryMode");
            int C16 = O3.l.C(l, "status");
            int C17 = O3.l.C(l, "language");
            rVar = rVar2;
            try {
                int C18 = O3.l.C(l, "createdAt");
                int C19 = O3.l.C(l, "updatedAt");
                int C20 = O3.l.C(l, "completedAt");
                int C21 = O3.l.C(l, "lastFiredAt");
                int C22 = O3.l.C(l, "snoozeUntil");
                int C23 = O3.l.C(l, "snoozeCount");
                int C24 = O3.l.C(l, "audioPath");
                int i7 = C17;
                ArrayList arrayList = new ArrayList(l.getCount());
                while (l.moveToNext()) {
                    long j2 = l.getLong(C4);
                    String string2 = l.getString(C5);
                    long j4 = l.getLong(C6);
                    String string3 = l.getString(C7);
                    String string4 = l.getString(C8);
                    String string5 = l.getString(C9);
                    boolean z4 = l.getInt(C10) != 0;
                    String string6 = l.getString(C11);
                    int i8 = l.getInt(C12);
                    int i9 = l.getInt(C13);
                    int i10 = l.getInt(C14);
                    String string7 = l.getString(C15);
                    String string8 = l.getString(C16);
                    int i11 = i7;
                    String string9 = l.getString(i11);
                    int i12 = C4;
                    int i13 = C18;
                    long j5 = l.getLong(i13);
                    C18 = i13;
                    int i14 = C19;
                    long j6 = l.getLong(i14);
                    C19 = i14;
                    int i15 = C20;
                    if (l.isNull(i15)) {
                        C20 = i15;
                        i4 = C21;
                        valueOf = null;
                    } else {
                        valueOf = Long.valueOf(l.getLong(i15));
                        C20 = i15;
                        i4 = C21;
                    }
                    if (l.isNull(i4)) {
                        C21 = i4;
                        i5 = C22;
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(l.getLong(i4));
                        C21 = i4;
                        i5 = C22;
                    }
                    if (l.isNull(i5)) {
                        C22 = i5;
                        i6 = C23;
                        valueOf3 = null;
                    } else {
                        valueOf3 = Long.valueOf(l.getLong(i5));
                        C22 = i5;
                        i6 = C23;
                    }
                    int i16 = l.getInt(i6);
                    C23 = i6;
                    int i17 = C24;
                    if (l.isNull(i17)) {
                        C24 = i17;
                        string = null;
                    } else {
                        string = l.getString(i17);
                        C24 = i17;
                    }
                    arrayList.add(new e(j2, string2, j4, string3, string4, string5, z4, string6, i8, i9, i10, string7, string8, string9, j5, j6, valueOf, valueOf2, valueOf3, i16, string));
                    C4 = i12;
                    i7 = i11;
                }
                l.close();
                rVar.c();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                l.close();
                rVar.c();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = rVar2;
        }
    }

    private final Object b() {
        c2.r rVar;
        int C4;
        int C5;
        int C6;
        int C7;
        int C8;
        int C9;
        int C10;
        int C11;
        int C12;
        int C13;
        int C14;
        int C15;
        int C16;
        int C17;
        e eVar;
        Long valueOf;
        int i4;
        Long valueOf2;
        int i5;
        Long valueOf3;
        int i6;
        AmiDatabase_Impl amiDatabase_Impl = (AmiDatabase_Impl) this.f11557c.f11561b;
        c2.r rVar2 = this.f11556b;
        Cursor l = amiDatabase_Impl.l(rVar2, null);
        try {
            C4 = O3.l.C(l, "id");
            C5 = O3.l.C(l, "text");
            C6 = O3.l.C(l, "triggerAt");
            C7 = O3.l.C(l, "localDate");
            C8 = O3.l.C(l, "localTime");
            C9 = O3.l.C(l, "zoneId");
            C10 = O3.l.C(l, "fixedInstant");
            C11 = O3.l.C(l, "recurrenceType");
            C12 = O3.l.C(l, "recurrenceInterval");
            C13 = O3.l.C(l, "daysOfWeekMask");
            C14 = O3.l.C(l, "dayOfMonth");
            C15 = O3.l.C(l, "deliveryMode");
            C16 = O3.l.C(l, "status");
            C17 = O3.l.C(l, "language");
            rVar = rVar2;
        } catch (Throwable th) {
            th = th;
            rVar = rVar2;
        }
        try {
            int C18 = O3.l.C(l, "createdAt");
            int C19 = O3.l.C(l, "updatedAt");
            int C20 = O3.l.C(l, "completedAt");
            int C21 = O3.l.C(l, "lastFiredAt");
            int C22 = O3.l.C(l, "snoozeUntil");
            int C23 = O3.l.C(l, "snoozeCount");
            int C24 = O3.l.C(l, "audioPath");
            if (l.moveToFirst()) {
                long j2 = l.getLong(C4);
                String string = l.getString(C5);
                long j4 = l.getLong(C6);
                String string2 = l.getString(C7);
                String string3 = l.getString(C8);
                String string4 = l.getString(C9);
                boolean z4 = l.getInt(C10) != 0;
                String string5 = l.getString(C11);
                int i7 = l.getInt(C12);
                int i8 = l.getInt(C13);
                int i9 = l.getInt(C14);
                String string6 = l.getString(C15);
                String string7 = l.getString(C16);
                String string8 = l.getString(C17);
                long j5 = l.getLong(C18);
                long j6 = l.getLong(C19);
                if (l.isNull(C20)) {
                    i4 = C21;
                    valueOf = null;
                } else {
                    valueOf = Long.valueOf(l.getLong(C20));
                    i4 = C21;
                }
                if (l.isNull(i4)) {
                    i5 = C22;
                    valueOf2 = null;
                } else {
                    valueOf2 = Long.valueOf(l.getLong(i4));
                    i5 = C22;
                }
                if (l.isNull(i5)) {
                    i6 = C23;
                    valueOf3 = null;
                } else {
                    valueOf3 = Long.valueOf(l.getLong(i5));
                    i6 = C23;
                }
                eVar = new e(j2, string, j4, string2, string3, string4, z4, string5, i7, i8, i9, string6, string7, string8, j5, j6, valueOf, valueOf2, valueOf3, l.getInt(i6), l.isNull(C24) ? null : l.getString(C24));
            } else {
                eVar = null;
            }
            l.close();
            rVar.c();
            return eVar;
        } catch (Throwable th2) {
            th = th2;
            l.close();
            rVar.c();
            throw th;
        }
    }

    private final Object c() {
        c2.r rVar;
        Long valueOf;
        int i4;
        Long valueOf2;
        int i5;
        Long valueOf3;
        int i6;
        String string;
        AmiDatabase_Impl amiDatabase_Impl = (AmiDatabase_Impl) this.f11557c.f11561b;
        c2.r rVar2 = this.f11556b;
        Cursor l = amiDatabase_Impl.l(rVar2, null);
        try {
            int C4 = O3.l.C(l, "id");
            int C5 = O3.l.C(l, "text");
            int C6 = O3.l.C(l, "triggerAt");
            int C7 = O3.l.C(l, "localDate");
            int C8 = O3.l.C(l, "localTime");
            int C9 = O3.l.C(l, "zoneId");
            int C10 = O3.l.C(l, "fixedInstant");
            int C11 = O3.l.C(l, "recurrenceType");
            int C12 = O3.l.C(l, "recurrenceInterval");
            int C13 = O3.l.C(l, "daysOfWeekMask");
            int C14 = O3.l.C(l, "dayOfMonth");
            int C15 = O3.l.C(l, "deliveryMode");
            int C16 = O3.l.C(l, "status");
            int C17 = O3.l.C(l, "language");
            rVar = rVar2;
            try {
                int C18 = O3.l.C(l, "createdAt");
                int C19 = O3.l.C(l, "updatedAt");
                int C20 = O3.l.C(l, "completedAt");
                int C21 = O3.l.C(l, "lastFiredAt");
                int C22 = O3.l.C(l, "snoozeUntil");
                int C23 = O3.l.C(l, "snoozeCount");
                int C24 = O3.l.C(l, "audioPath");
                int i7 = C17;
                ArrayList arrayList = new ArrayList(l.getCount());
                while (l.moveToNext()) {
                    long j2 = l.getLong(C4);
                    String string2 = l.getString(C5);
                    long j4 = l.getLong(C6);
                    String string3 = l.getString(C7);
                    String string4 = l.getString(C8);
                    String string5 = l.getString(C9);
                    boolean z4 = l.getInt(C10) != 0;
                    String string6 = l.getString(C11);
                    int i8 = l.getInt(C12);
                    int i9 = l.getInt(C13);
                    int i10 = l.getInt(C14);
                    String string7 = l.getString(C15);
                    String string8 = l.getString(C16);
                    int i11 = i7;
                    String string9 = l.getString(i11);
                    int i12 = C4;
                    int i13 = C18;
                    long j5 = l.getLong(i13);
                    C18 = i13;
                    int i14 = C19;
                    long j6 = l.getLong(i14);
                    C19 = i14;
                    int i15 = C20;
                    if (l.isNull(i15)) {
                        C20 = i15;
                        i4 = C21;
                        valueOf = null;
                    } else {
                        valueOf = Long.valueOf(l.getLong(i15));
                        C20 = i15;
                        i4 = C21;
                    }
                    if (l.isNull(i4)) {
                        C21 = i4;
                        i5 = C22;
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(l.getLong(i4));
                        C21 = i4;
                        i5 = C22;
                    }
                    if (l.isNull(i5)) {
                        C22 = i5;
                        i6 = C23;
                        valueOf3 = null;
                    } else {
                        valueOf3 = Long.valueOf(l.getLong(i5));
                        C22 = i5;
                        i6 = C23;
                    }
                    int i16 = l.getInt(i6);
                    C23 = i6;
                    int i17 = C24;
                    if (l.isNull(i17)) {
                        C24 = i17;
                        string = null;
                    } else {
                        string = l.getString(i17);
                        C24 = i17;
                    }
                    arrayList.add(new e(j2, string2, j4, string3, string4, string5, z4, string6, i8, i9, i10, string7, string8, string9, j5, j6, valueOf, valueOf2, valueOf3, i16, string));
                    C4 = i12;
                    i7 = i11;
                }
                l.close();
                rVar.c();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                l.close();
                rVar.c();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = rVar2;
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        c2.r rVar;
        int C4;
        int C5;
        int C6;
        int C7;
        int C8;
        int C9;
        int C10;
        int C11;
        int C12;
        int C13;
        int C14;
        int C15;
        int C16;
        int C17;
        e eVar;
        Long valueOf;
        int i4;
        Long valueOf2;
        int i5;
        Long valueOf3;
        int i6;
        Cursor l;
        e eVar2;
        Long valueOf4;
        int i7;
        Long valueOf5;
        int i8;
        Long valueOf6;
        int i9;
        Long valueOf7;
        int i10;
        Long valueOf8;
        int i11;
        Long valueOf9;
        int i12;
        String string;
        Long valueOf10;
        int i13;
        Long valueOf11;
        int i14;
        Long valueOf12;
        int i15;
        String string2;
        c2.r rVar2;
        int C18;
        int C19;
        int C20;
        int C21;
        int C22;
        int C23;
        int C24;
        int C25;
        int C26;
        int C27;
        int C28;
        int C29;
        int C30;
        int C31;
        Long valueOf13;
        int i16;
        Long valueOf14;
        int i17;
        Long valueOf15;
        int i18;
        String string3;
        switch (this.f11555a) {
            case 0:
                AmiDatabase_Impl amiDatabase_Impl = (AmiDatabase_Impl) this.f11557c.f11561b;
                c2.r rVar3 = this.f11556b;
                Cursor l4 = amiDatabase_Impl.l(rVar3, null);
                try {
                    C4 = O3.l.C(l4, "id");
                    C5 = O3.l.C(l4, "text");
                    C6 = O3.l.C(l4, "triggerAt");
                    C7 = O3.l.C(l4, "localDate");
                    C8 = O3.l.C(l4, "localTime");
                    C9 = O3.l.C(l4, "zoneId");
                    C10 = O3.l.C(l4, "fixedInstant");
                    C11 = O3.l.C(l4, "recurrenceType");
                    C12 = O3.l.C(l4, "recurrenceInterval");
                    C13 = O3.l.C(l4, "daysOfWeekMask");
                    C14 = O3.l.C(l4, "dayOfMonth");
                    C15 = O3.l.C(l4, "deliveryMode");
                    C16 = O3.l.C(l4, "status");
                    C17 = O3.l.C(l4, "language");
                    rVar = rVar3;
                } catch (Throwable th) {
                    th = th;
                    rVar = rVar3;
                }
                try {
                    int C32 = O3.l.C(l4, "createdAt");
                    int C33 = O3.l.C(l4, "updatedAt");
                    int C34 = O3.l.C(l4, "completedAt");
                    int C35 = O3.l.C(l4, "lastFiredAt");
                    int C36 = O3.l.C(l4, "snoozeUntil");
                    int C37 = O3.l.C(l4, "snoozeCount");
                    int C38 = O3.l.C(l4, "audioPath");
                    if (l4.moveToFirst()) {
                        long j2 = l4.getLong(C4);
                        String string4 = l4.getString(C5);
                        long j4 = l4.getLong(C6);
                        String string5 = l4.getString(C7);
                        String string6 = l4.getString(C8);
                        String string7 = l4.getString(C9);
                        boolean z4 = l4.getInt(C10) != 0;
                        String string8 = l4.getString(C11);
                        int i19 = l4.getInt(C12);
                        int i20 = l4.getInt(C13);
                        int i21 = l4.getInt(C14);
                        String string9 = l4.getString(C15);
                        String string10 = l4.getString(C16);
                        String string11 = l4.getString(C17);
                        long j5 = l4.getLong(C32);
                        long j6 = l4.getLong(C33);
                        if (l4.isNull(C34)) {
                            i4 = C35;
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(l4.getLong(C34));
                            i4 = C35;
                        }
                        if (l4.isNull(i4)) {
                            i5 = C36;
                            valueOf2 = null;
                        } else {
                            valueOf2 = Long.valueOf(l4.getLong(i4));
                            i5 = C36;
                        }
                        if (l4.isNull(i5)) {
                            i6 = C37;
                            valueOf3 = null;
                        } else {
                            valueOf3 = Long.valueOf(l4.getLong(i5));
                            i6 = C37;
                        }
                        eVar = new e(j2, string4, j4, string5, string6, string7, z4, string8, i19, i20, i21, string9, string10, string11, j5, j6, valueOf, valueOf2, valueOf3, l4.getInt(i6), l4.isNull(C38) ? null : l4.getString(C38));
                    } else {
                        eVar = null;
                    }
                    l4.close();
                    rVar.c();
                    return eVar;
                } catch (Throwable th2) {
                    th = th2;
                    l4.close();
                    rVar.c();
                    throw th;
                }
            case 1:
                l = ((AmiDatabase_Impl) this.f11557c.f11561b).l(this.f11556b, null);
                try {
                    int C39 = O3.l.C(l, "id");
                    int C40 = O3.l.C(l, "text");
                    int C41 = O3.l.C(l, "triggerAt");
                    int C42 = O3.l.C(l, "localDate");
                    int C43 = O3.l.C(l, "localTime");
                    int C44 = O3.l.C(l, "zoneId");
                    int C45 = O3.l.C(l, "fixedInstant");
                    int C46 = O3.l.C(l, "recurrenceType");
                    int C47 = O3.l.C(l, "recurrenceInterval");
                    int C48 = O3.l.C(l, "daysOfWeekMask");
                    int C49 = O3.l.C(l, "dayOfMonth");
                    int C50 = O3.l.C(l, "deliveryMode");
                    int C51 = O3.l.C(l, "status");
                    int C52 = O3.l.C(l, "language");
                    int C53 = O3.l.C(l, "createdAt");
                    int C54 = O3.l.C(l, "updatedAt");
                    int C55 = O3.l.C(l, "completedAt");
                    int C56 = O3.l.C(l, "lastFiredAt");
                    int C57 = O3.l.C(l, "snoozeUntil");
                    int C58 = O3.l.C(l, "snoozeCount");
                    int C59 = O3.l.C(l, "audioPath");
                    if (l.moveToFirst()) {
                        long j7 = l.getLong(C39);
                        String string12 = l.getString(C40);
                        long j8 = l.getLong(C41);
                        String string13 = l.getString(C42);
                        String string14 = l.getString(C43);
                        String string15 = l.getString(C44);
                        boolean z5 = l.getInt(C45) != 0;
                        String string16 = l.getString(C46);
                        int i22 = l.getInt(C47);
                        int i23 = l.getInt(C48);
                        int i24 = l.getInt(C49);
                        String string17 = l.getString(C50);
                        String string18 = l.getString(C51);
                        String string19 = l.getString(C52);
                        long j9 = l.getLong(C53);
                        long j10 = l.getLong(C54);
                        if (l.isNull(C55)) {
                            i7 = C56;
                            valueOf4 = null;
                        } else {
                            valueOf4 = Long.valueOf(l.getLong(C55));
                            i7 = C56;
                        }
                        if (l.isNull(i7)) {
                            i8 = C57;
                            valueOf5 = null;
                        } else {
                            valueOf5 = Long.valueOf(l.getLong(i7));
                            i8 = C57;
                        }
                        if (l.isNull(i8)) {
                            i9 = C58;
                            valueOf6 = null;
                        } else {
                            valueOf6 = Long.valueOf(l.getLong(i8));
                            i9 = C58;
                        }
                        eVar2 = new e(j7, string12, j8, string13, string14, string15, z5, string16, i22, i23, i24, string17, string18, string19, j9, j10, valueOf4, valueOf5, valueOf6, l.getInt(i9), l.isNull(C59) ? null : l.getString(C59));
                    } else {
                        eVar2 = null;
                    }
                    return eVar2;
                } finally {
                }
            case 2:
                l = ((AmiDatabase_Impl) this.f11557c.f11561b).l(this.f11556b, null);
                try {
                    int C60 = O3.l.C(l, "id");
                    int C61 = O3.l.C(l, "text");
                    int C62 = O3.l.C(l, "triggerAt");
                    int C63 = O3.l.C(l, "localDate");
                    int C64 = O3.l.C(l, "localTime");
                    int C65 = O3.l.C(l, "zoneId");
                    int C66 = O3.l.C(l, "fixedInstant");
                    int C67 = O3.l.C(l, "recurrenceType");
                    int C68 = O3.l.C(l, "recurrenceInterval");
                    int C69 = O3.l.C(l, "daysOfWeekMask");
                    int C70 = O3.l.C(l, "dayOfMonth");
                    int C71 = O3.l.C(l, "deliveryMode");
                    int C72 = O3.l.C(l, "status");
                    int C73 = O3.l.C(l, "language");
                    int C74 = O3.l.C(l, "createdAt");
                    int C75 = O3.l.C(l, "updatedAt");
                    int C76 = O3.l.C(l, "completedAt");
                    int C77 = O3.l.C(l, "lastFiredAt");
                    int C78 = O3.l.C(l, "snoozeUntil");
                    int C79 = O3.l.C(l, "snoozeCount");
                    int C80 = O3.l.C(l, "audioPath");
                    int i25 = C73;
                    ArrayList arrayList = new ArrayList(l.getCount());
                    while (l.moveToNext()) {
                        long j11 = l.getLong(C60);
                        String string20 = l.getString(C61);
                        long j12 = l.getLong(C62);
                        String string21 = l.getString(C63);
                        String string22 = l.getString(C64);
                        String string23 = l.getString(C65);
                        boolean z6 = l.getInt(C66) != 0;
                        String string24 = l.getString(C67);
                        int i26 = l.getInt(C68);
                        int i27 = l.getInt(C69);
                        int i28 = l.getInt(C70);
                        String string25 = l.getString(C71);
                        String string26 = l.getString(C72);
                        int i29 = i25;
                        String string27 = l.getString(i29);
                        int i30 = C60;
                        int i31 = C74;
                        long j13 = l.getLong(i31);
                        C74 = i31;
                        int i32 = C75;
                        long j14 = l.getLong(i32);
                        C75 = i32;
                        int i33 = C76;
                        if (l.isNull(i33)) {
                            C76 = i33;
                            i10 = C77;
                            valueOf7 = null;
                        } else {
                            valueOf7 = Long.valueOf(l.getLong(i33));
                            C76 = i33;
                            i10 = C77;
                        }
                        if (l.isNull(i10)) {
                            C77 = i10;
                            i11 = C78;
                            valueOf8 = null;
                        } else {
                            valueOf8 = Long.valueOf(l.getLong(i10));
                            C77 = i10;
                            i11 = C78;
                        }
                        if (l.isNull(i11)) {
                            C78 = i11;
                            i12 = C79;
                            valueOf9 = null;
                        } else {
                            valueOf9 = Long.valueOf(l.getLong(i11));
                            C78 = i11;
                            i12 = C79;
                        }
                        int i34 = l.getInt(i12);
                        C79 = i12;
                        int i35 = C80;
                        if (l.isNull(i35)) {
                            C80 = i35;
                            string = null;
                        } else {
                            string = l.getString(i35);
                            C80 = i35;
                        }
                        arrayList.add(new e(j11, string20, j12, string21, string22, string23, z6, string24, i26, i27, i28, string25, string26, string27, j13, j14, valueOf7, valueOf8, valueOf9, i34, string));
                        C60 = i30;
                        i25 = i29;
                    }
                    return arrayList;
                } finally {
                }
            case 3:
                l = ((AmiDatabase_Impl) this.f11557c.f11561b).l(this.f11556b, null);
                try {
                    int C81 = O3.l.C(l, "id");
                    int C82 = O3.l.C(l, "text");
                    int C83 = O3.l.C(l, "triggerAt");
                    int C84 = O3.l.C(l, "localDate");
                    int C85 = O3.l.C(l, "localTime");
                    int C86 = O3.l.C(l, "zoneId");
                    int C87 = O3.l.C(l, "fixedInstant");
                    int C88 = O3.l.C(l, "recurrenceType");
                    int C89 = O3.l.C(l, "recurrenceInterval");
                    int C90 = O3.l.C(l, "daysOfWeekMask");
                    int C91 = O3.l.C(l, "dayOfMonth");
                    int C92 = O3.l.C(l, "deliveryMode");
                    int C93 = O3.l.C(l, "status");
                    int C94 = O3.l.C(l, "language");
                    int C95 = O3.l.C(l, "createdAt");
                    int C96 = O3.l.C(l, "updatedAt");
                    int C97 = O3.l.C(l, "completedAt");
                    int C98 = O3.l.C(l, "lastFiredAt");
                    int C99 = O3.l.C(l, "snoozeUntil");
                    int C100 = O3.l.C(l, "snoozeCount");
                    int C101 = O3.l.C(l, "audioPath");
                    int i36 = C94;
                    ArrayList arrayList2 = new ArrayList(l.getCount());
                    while (l.moveToNext()) {
                        long j15 = l.getLong(C81);
                        String string28 = l.getString(C82);
                        long j16 = l.getLong(C83);
                        String string29 = l.getString(C84);
                        String string30 = l.getString(C85);
                        String string31 = l.getString(C86);
                        boolean z7 = l.getInt(C87) != 0;
                        String string32 = l.getString(C88);
                        int i37 = l.getInt(C89);
                        int i38 = l.getInt(C90);
                        int i39 = l.getInt(C91);
                        String string33 = l.getString(C92);
                        String string34 = l.getString(C93);
                        int i40 = i36;
                        String string35 = l.getString(i40);
                        int i41 = C81;
                        int i42 = C95;
                        long j17 = l.getLong(i42);
                        C95 = i42;
                        int i43 = C96;
                        long j18 = l.getLong(i43);
                        C96 = i43;
                        int i44 = C97;
                        if (l.isNull(i44)) {
                            C97 = i44;
                            i13 = C98;
                            valueOf10 = null;
                        } else {
                            valueOf10 = Long.valueOf(l.getLong(i44));
                            C97 = i44;
                            i13 = C98;
                        }
                        if (l.isNull(i13)) {
                            C98 = i13;
                            i14 = C99;
                            valueOf11 = null;
                        } else {
                            valueOf11 = Long.valueOf(l.getLong(i13));
                            C98 = i13;
                            i14 = C99;
                        }
                        if (l.isNull(i14)) {
                            C99 = i14;
                            i15 = C100;
                            valueOf12 = null;
                        } else {
                            valueOf12 = Long.valueOf(l.getLong(i14));
                            C99 = i14;
                            i15 = C100;
                        }
                        int i45 = l.getInt(i15);
                        C100 = i15;
                        int i46 = C101;
                        if (l.isNull(i46)) {
                            C101 = i46;
                            string2 = null;
                        } else {
                            string2 = l.getString(i46);
                            C101 = i46;
                        }
                        arrayList2.add(new e(j15, string28, j16, string29, string30, string31, z7, string32, i37, i38, i39, string33, string34, string35, j17, j18, valueOf10, valueOf11, valueOf12, i45, string2));
                        C81 = i41;
                        i36 = i40;
                    }
                    return arrayList2;
                } finally {
                }
            case 4:
                AmiDatabase_Impl amiDatabase_Impl2 = (AmiDatabase_Impl) this.f11557c.f11561b;
                c2.r rVar4 = this.f11556b;
                Cursor l5 = amiDatabase_Impl2.l(rVar4, null);
                try {
                    C18 = O3.l.C(l5, "id");
                    C19 = O3.l.C(l5, "text");
                    C20 = O3.l.C(l5, "triggerAt");
                    C21 = O3.l.C(l5, "localDate");
                    C22 = O3.l.C(l5, "localTime");
                    C23 = O3.l.C(l5, "zoneId");
                    C24 = O3.l.C(l5, "fixedInstant");
                    C25 = O3.l.C(l5, "recurrenceType");
                    C26 = O3.l.C(l5, "recurrenceInterval");
                    C27 = O3.l.C(l5, "daysOfWeekMask");
                    C28 = O3.l.C(l5, "dayOfMonth");
                    C29 = O3.l.C(l5, "deliveryMode");
                    C30 = O3.l.C(l5, "status");
                    C31 = O3.l.C(l5, "language");
                    rVar2 = rVar4;
                } catch (Throwable th3) {
                    th = th3;
                    rVar2 = rVar4;
                }
                try {
                    int C102 = O3.l.C(l5, "createdAt");
                    int C103 = O3.l.C(l5, "updatedAt");
                    int C104 = O3.l.C(l5, "completedAt");
                    int C105 = O3.l.C(l5, "lastFiredAt");
                    int C106 = O3.l.C(l5, "snoozeUntil");
                    int C107 = O3.l.C(l5, "snoozeCount");
                    int C108 = O3.l.C(l5, "audioPath");
                    int i47 = C31;
                    ArrayList arrayList3 = new ArrayList(l5.getCount());
                    while (l5.moveToNext()) {
                        long j19 = l5.getLong(C18);
                        String string36 = l5.getString(C19);
                        long j20 = l5.getLong(C20);
                        String string37 = l5.getString(C21);
                        String string38 = l5.getString(C22);
                        String string39 = l5.getString(C23);
                        boolean z8 = l5.getInt(C24) != 0;
                        String string40 = l5.getString(C25);
                        int i48 = l5.getInt(C26);
                        int i49 = l5.getInt(C27);
                        int i50 = l5.getInt(C28);
                        String string41 = l5.getString(C29);
                        String string42 = l5.getString(C30);
                        int i51 = i47;
                        String string43 = l5.getString(i51);
                        int i52 = C18;
                        int i53 = C102;
                        long j21 = l5.getLong(i53);
                        C102 = i53;
                        int i54 = C103;
                        long j22 = l5.getLong(i54);
                        C103 = i54;
                        int i55 = C104;
                        if (l5.isNull(i55)) {
                            C104 = i55;
                            i16 = C105;
                            valueOf13 = null;
                        } else {
                            valueOf13 = Long.valueOf(l5.getLong(i55));
                            C104 = i55;
                            i16 = C105;
                        }
                        if (l5.isNull(i16)) {
                            C105 = i16;
                            i17 = C106;
                            valueOf14 = null;
                        } else {
                            valueOf14 = Long.valueOf(l5.getLong(i16));
                            C105 = i16;
                            i17 = C106;
                        }
                        if (l5.isNull(i17)) {
                            C106 = i17;
                            i18 = C107;
                            valueOf15 = null;
                        } else {
                            valueOf15 = Long.valueOf(l5.getLong(i17));
                            C106 = i17;
                            i18 = C107;
                        }
                        int i56 = l5.getInt(i18);
                        C107 = i18;
                        int i57 = C108;
                        if (l5.isNull(i57)) {
                            C108 = i57;
                            string3 = null;
                        } else {
                            string3 = l5.getString(i57);
                            C108 = i57;
                        }
                        arrayList3.add(new e(j19, string36, j20, string37, string38, string39, z8, string40, i48, i49, i50, string41, string42, string43, j21, j22, valueOf13, valueOf14, valueOf15, i56, string3));
                        C18 = i52;
                        i47 = i51;
                    }
                    l5.close();
                    rVar2.c();
                    return arrayList3;
                } catch (Throwable th4) {
                    th = th4;
                    l5.close();
                    rVar2.c();
                    throw th;
                }
            case 5:
                return a();
            case 6:
                return b();
            case 7:
                return c();
            default:
                l = ((AmiDatabase_Impl) this.f11557c.f11561b).l(this.f11556b, null);
                try {
                    int C109 = O3.l.C(l, "id");
                    int C110 = O3.l.C(l, "reminderId");
                    int C111 = O3.l.C(l, "text");
                    int C112 = O3.l.C(l, "scheduledAt");
                    int C113 = O3.l.C(l, "eventAt");
                    int C114 = O3.l.C(l, "outcome");
                    int C115 = O3.l.C(l, "deliveryMode");
                    ArrayList arrayList4 = new ArrayList(l.getCount());
                    while (l.moveToNext()) {
                        arrayList4.add(new c(l.getLong(C109), l.getLong(C110), l.getString(C111), l.getLong(C112), l.getLong(C113), l.getString(C114), l.getString(C115)));
                    }
                    return arrayList4;
                } finally {
                }
        }
    }

    public void finalize() {
        switch (this.f11555a) {
            case 1:
                this.f11556b.c();
                break;
            case 2:
                this.f11556b.c();
                break;
            case 3:
                this.f11556b.c();
                break;
            case 8:
                this.f11556b.c();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
