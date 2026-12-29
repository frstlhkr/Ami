package com.ami.assistant.data.backup;

import H3.d;
import K3.B;
import K3.C0267f;
import K3.H;
import K3.InterfaceC0283w;
import K3.K;
import K3.M;
import K3.O;
import K3.Z;
import M3.r;
import Z2.c;
import com.sun.jna.Function;
import com.sun.jna.Platform;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import n3.i;

@c
/* loaded from: classes.dex */
public /* synthetic */ class BackupReminder$$serializer implements InterfaceC0283w {
    public static final int $stable;
    public static final BackupReminder$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        BackupReminder$$serializer backupReminder$$serializer = new BackupReminder$$serializer();
        INSTANCE = backupReminder$$serializer;
        $stable = 8;
        O o4 = new O("com.ami.assistant.data.backup.BackupReminder", backupReminder$$serializer, 15);
        o4.m("text", false);
        o4.m("triggerAt", false);
        o4.m("localDate", false);
        o4.m("localTime", false);
        o4.m("zoneId", false);
        o4.m("fixedInstant", true);
        o4.m("recurrenceType", true);
        o4.m("recurrenceInterval", true);
        o4.m("daysOfWeekMask", true);
        o4.m("dayOfMonth", true);
        o4.m("deliveryMode", true);
        o4.m("status", true);
        o4.m("language", true);
        o4.m("createdAt", false);
        o4.m("audioPath", true);
        descriptor = o4;
    }

    private BackupReminder$$serializer() {
    }

    @Override // K3.InterfaceC0283w
    public final KSerializer[] childSerializers() {
        Z.f2993b.getClass();
        K k = new K();
        Z z4 = Z.f2992a;
        H h4 = H.f2959a;
        B b4 = B.f2950a;
        return new KSerializer[]{z4, h4, z4, z4, z4, C0267f.f3006a, z4, b4, b4, b4, z4, z4, z4, h4, k};
    }

    @Override // kotlinx.serialization.KSerializer
    public final BackupReminder deserialize(Decoder decoder) {
        i.f("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        J3.a a4 = decoder.a(serialDescriptor);
        String str = null;
        int i4 = 0;
        boolean z4 = false;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        long j2 = 0;
        long j4 = 0;
        boolean z5 = true;
        while (z5) {
            int r4 = a4.r(serialDescriptor);
            switch (r4) {
                case Platform.UNSPECIFIED /* -1 */:
                    z5 = false;
                    break;
                case 0:
                    str2 = a4.m(serialDescriptor, 0);
                    i4 |= 1;
                    break;
                case 1:
                    j2 = a4.w(serialDescriptor, 1);
                    i4 |= 2;
                    break;
                case 2:
                    str3 = a4.m(serialDescriptor, 2);
                    i4 |= 4;
                    break;
                case 3:
                    str4 = a4.m(serialDescriptor, 3);
                    i4 |= 8;
                    break;
                case 4:
                    str5 = a4.m(serialDescriptor, 4);
                    i4 |= 16;
                    break;
                case 5:
                    z4 = a4.h(serialDescriptor, 5);
                    i4 |= 32;
                    break;
                case 6:
                    str6 = a4.m(serialDescriptor, 6);
                    i4 |= 64;
                    break;
                case 7:
                    i5 = a4.o(serialDescriptor, 7);
                    i4 |= 128;
                    break;
                case 8:
                    i6 = a4.o(serialDescriptor, 8);
                    i4 |= Function.MAX_NARGS;
                    break;
                case 9:
                    i7 = a4.o(serialDescriptor, 9);
                    i4 |= 512;
                    break;
                case 10:
                    str7 = a4.m(serialDescriptor, 10);
                    i4 |= 1024;
                    break;
                case Platform.NETBSD /* 11 */:
                    str8 = a4.m(serialDescriptor, 11);
                    i4 |= 2048;
                    break;
                case 12:
                    str9 = a4.m(serialDescriptor, 12);
                    i4 |= 4096;
                    break;
                case 13:
                    j4 = a4.w(serialDescriptor, 13);
                    i4 |= 8192;
                    break;
                case 14:
                    Z z6 = Z.f2992a;
                    str = (String) a4.y(serialDescriptor, str);
                    i4 |= 16384;
                    break;
                default:
                    throw new d(r4);
            }
        }
        a4.z(serialDescriptor);
        return new BackupReminder(i4, str2, j2, str3, str4, str5, z4, str6, i5, i6, i7, str7, str8, str9, j4, str);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, BackupReminder backupReminder) {
        i.f("encoder", encoder);
        i.f("value", backupReminder);
        SerialDescriptor serialDescriptor = descriptor;
        r a4 = encoder.a(serialDescriptor);
        a4.u(serialDescriptor, 0, backupReminder.f9026a);
        a4.s(serialDescriptor, 1, backupReminder.f9027b);
        a4.u(serialDescriptor, 2, backupReminder.f9028c);
        a4.u(serialDescriptor, 3, backupReminder.f9029d);
        a4.u(serialDescriptor, 4, backupReminder.f9030e);
        boolean w4 = a4.w(serialDescriptor);
        boolean z4 = backupReminder.f9031f;
        if (w4 || z4) {
            a4.p(serialDescriptor, 5);
            a4.m(z4);
        }
        boolean w5 = a4.w(serialDescriptor);
        String str = backupReminder.g;
        if (w5 || !i.a(str, "NONE")) {
            a4.u(serialDescriptor, 6, str);
        }
        boolean w6 = a4.w(serialDescriptor);
        int i4 = backupReminder.f9032h;
        if (w6 || i4 != 1) {
            a4.r(7, i4, serialDescriptor);
        }
        boolean w7 = a4.w(serialDescriptor);
        int i5 = backupReminder.f9033i;
        if (w7 || i5 != 0) {
            a4.r(8, i5, serialDescriptor);
        }
        boolean w8 = a4.w(serialDescriptor);
        int i6 = backupReminder.f9034j;
        if (w8 || i6 != 0) {
            a4.r(9, i6, serialDescriptor);
        }
        boolean w9 = a4.w(serialDescriptor);
        String str2 = backupReminder.k;
        if (w9 || !i.a(str2, "NOTIFICATION")) {
            a4.u(serialDescriptor, 10, str2);
        }
        boolean w10 = a4.w(serialDescriptor);
        String str3 = backupReminder.l;
        if (w10 || !i.a(str3, "ACTIVE")) {
            a4.u(serialDescriptor, 11, str3);
        }
        boolean w11 = a4.w(serialDescriptor);
        String str4 = backupReminder.f9035m;
        if (w11 || !i.a(str4, "en")) {
            a4.u(serialDescriptor, 12, str4);
        }
        a4.s(serialDescriptor, 13, backupReminder.f9036n);
        boolean w12 = a4.w(serialDescriptor);
        String str5 = backupReminder.f9037o;
        if (w12 || str5 != null) {
            Z z5 = Z.f2992a;
            a4.getClass();
            Z z6 = Z.f2992a;
            i.f("descriptor", serialDescriptor);
            if (str5 != null || a4.f3622f.f3488f) {
                Z z7 = Z.f2992a;
                i.f("descriptor", serialDescriptor);
                a4.p(serialDescriptor, 14);
                Z.f2993b.getClass();
                if (str5 == null) {
                    a4.g();
                } else {
                    a4.e(z7, str5);
                }
            }
        }
        a4.v(serialDescriptor);
    }

    @Override // K3.InterfaceC0283w
    public KSerializer[] typeParametersSerializers() {
        return M.f2967b;
    }
}
