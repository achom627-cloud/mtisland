package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class il1 implements cl1 {
    public final dl1 U;
    public final il7 V;
    public final AtomicReference W = new AtomicReference(null);
    public final Object X = new Object();
    public final ky4 Y;
    public final jv6 Z;
    public final hy4 a0;
    public final iy4 b0;
    public final iy4 c0;
    public final hy4 d0;
    public final l81 e0;
    public final l81 f0;
    public final hy4 g0;
    public hy4 h0;
    public boolean i0;
    public xr6 j0;
    public fk5 k0;
    public il1 l0;
    public int m0;
    public final i86 n0;
    public final ev1 o0;
    public final ra3 p0;
    public int q0;

    public il1(dl1 dl1Var, il7 il7Var) {
        this.U = dl1Var;
        this.V = il7Var;
        ky4 ky4Var = new ky4(new iy4());
        this.Y = ky4Var;
        jv6 jv6Var = new jv6();
        if (dl1Var.d()) {
            jv6Var.e0 = new lx4();
        }
        if (dl1Var.f()) {
            jv6Var.c();
        }
        this.Z = jv6Var;
        this.a0 = k0a.c();
        this.b0 = new iy4();
        this.c0 = new iy4();
        this.d0 = k0a.c();
        l81 l81Var = new l81();
        this.e0 = l81Var;
        l81 l81Var2 = new l81();
        this.f0 = l81Var2;
        this.g0 = k0a.c();
        this.h0 = k0a.c();
        i86 i86Var = new i86(17, dl1Var);
        this.n0 = i86Var;
        this.o0 = new ev1();
        ra3 ra3Var = new ra3(il7Var, dl1Var, lv6.d(jv6Var), ky4Var, l81Var, l81Var2, i86Var, this);
        dl1Var.p(ra3Var);
        this.p0 = ra3Var;
    }

    public final void A(n93 n93Var) {
        boolean zI = i();
        q();
        dl1 dl1Var = this.U;
        if (!zI) {
            dl1Var.a(this, n93Var);
            return;
        }
        ra3 ra3Var = this.p0;
        ra3Var.z = 0;
        ra3Var.y = true;
        dl1Var.a(this, n93Var);
        if (ra3Var.F || ra3Var.z != 0) {
            wr5.a("Cannot disable reuse from root if it was caused by other groups");
        }
        ra3Var.z = -1;
        ra3Var.y = false;
    }

    public final void a() {
        this.W.set(null);
        this.e0.a.c();
        this.f0.a.c();
        ky4 ky4Var = this.Y;
        if (ky4Var.U.g()) {
            return;
        }
        ev1 ev1Var = this.o0;
        try {
            ev1Var.g(ky4Var, this.p0.B());
            ev1Var.b();
        } finally {
            ev1Var.a();
        }
    }

    public final void b(Object obj, boolean z) {
        Object objG = this.a0.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof iy4;
        d04 d04Var = d04.U;
        iy4 iy4Var = this.b0;
        iy4 iy4Var2 = this.c0;
        hy4 hy4Var = this.g0;
        if (!z2) {
            m16 m16Var = (m16) objG;
            if (k0a.i(hy4Var, obj, m16Var) || m16Var.b(obj) == d04Var) {
                return;
            }
            if (m16Var.g == null || z) {
                iy4Var.a(m16Var);
                return;
            } else {
                iy4Var2.a(m16Var);
                return;
            }
        }
        iy4 iy4Var3 = (iy4) objG;
        Object[] objArr = iy4Var3.b;
        long[] jArr = iy4Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        m16 m16Var2 = (m16) objArr[(i << 3) + i3];
                        if (!k0a.i(hy4Var, obj, m16Var2) && m16Var2.b(obj) != d04Var) {
                            if (m16Var2.g == null || z) {
                                iy4Var.a(m16Var2);
                            } else {
                                iy4Var2.a(m16Var2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0122 A[EDGE_INSN: B:220:0x0122->B:215:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0185 A[LOOP:13: B:63:0x0151->B:74:0x0185, LOOP_END] */
    public final void c(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zC;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zG;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z2 = set instanceof tb6;
        hy4 hy4Var = this.d0;
        Object obj = null;
        int i3 = 8;
        if (z2) {
            iy4 iy4Var = ((tb6) set).U;
            Object[] objArr = iy4Var.b;
            long[] jArr9 = iy4Var.a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof m16) {
                                    ((m16) obj2).b(obj);
                                } else {
                                    b(obj2, z);
                                    Object objG = hy4Var.g(obj2);
                                    if (objG != null) {
                                        if (objG instanceof iy4) {
                                            iy4 iy4Var2 = (iy4) objG;
                                            Object[] objArr2 = iy4Var2.b;
                                            long[] jArr10 = iy4Var2.a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = i3;
                                                i = length;
                                                int i8 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i8];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                        int i10 = 0;
                                                        while (i10 < i9) {
                                                            if ((j10 & 255) < 128) {
                                                                b((mc2) objArr2[(i8 << 3) + i10], z);
                                                            }
                                                            j10 >>= i7;
                                                            i10++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i9 != i7) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i8 == length2) {
                                                        break;
                                                    }
                                                    i8++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i7 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                            b((mc2) objG, z);
                                        }
                                    }
                                    i2 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i = length;
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof m16) {
                    ((m16) obj3).b(null);
                } else {
                    b(obj3, z);
                    Object objG2 = hy4Var.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof iy4) {
                            iy4 iy4Var3 = (iy4) objG2;
                            Object[] objArr3 = iy4Var3.b;
                            long[] jArr12 = iy4Var3.a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                b((mc2) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            b((mc2) objG2, z);
                        }
                    }
                }
            }
        }
        hy4 hy4Var2 = this.a0;
        iy4 iy4Var4 = this.b0;
        if (z) {
            iy4 iy4Var5 = this.c0;
            if (iy4Var5.h()) {
                long[] jArr13 = hy4Var2.a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = hy4Var2.b[i18];
                                    Object obj5 = hy4Var2.c[i18];
                                    if (obj5 instanceof iy4) {
                                        iy4 iy4Var6 = (iy4) obj5;
                                        Object[] objArr4 = iy4Var6.b;
                                        long[] jArr14 = iy4Var6.a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            m16 m16Var = (m16) objArr5[i22];
                                                            if (iy4Var5.c(m16Var) || iy4Var4.c(m16Var)) {
                                                                iy4Var6.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zG = iy4Var6.g();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        m16 m16Var2 = (m16) obj5;
                                        zG = iy4Var5.c(m16Var2) || iy4Var4.c(m16Var2);
                                    }
                                    if (zG) {
                                        hy4Var2.l(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                iy4Var5.b();
                h();
                return;
            }
        }
        if (iy4Var4.h()) {
            long[] jArr16 = hy4Var2.a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = hy4Var2.b[i26];
                                Object obj7 = hy4Var2.c[i26];
                                if (obj7 instanceof iy4) {
                                    iy4 iy4Var7 = (iy4) obj7;
                                    Object[] objArr6 = iy4Var7.b;
                                    long[] jArr17 = iy4Var7.a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (iy4Var4.c((m16) objArr7[i30])) {
                                                            iy4Var7.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zC = iy4Var7.g();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zC = iy4Var4.c((m16) obj7);
                                }
                                if (zC) {
                                    hy4Var2.l(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            h();
            iy4Var4.b();
        }
    }

    public final void d() {
        synchronized (this.X) {
            try {
                e(this.e0);
                o();
            } catch (Throwable th) {
                try {
                    if (!this.Y.U.g()) {
                        ev1 ev1Var = this.o0;
                        try {
                            ev1Var.g(this.Y, this.p0.B());
                            ev1Var.b();
                        } finally {
                            ev1Var.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x013a A[EDGE_INSN: B:164:0x013a->B:82:0x013a BREAK  A[LOOP:2: B:140:0x00ed->B:80:0x0130], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0130 A[Catch: all -> 0x0120, LOOP:2: B:140:0x00ed->B:80:0x0130, LOOP_END, TryCatch #1 {all -> 0x0120, blocks: (B:64:0x00ed, B:66:0x00fc, B:68:0x0106, B:70:0x010c, B:72:0x011c, B:76:0x0125, B:82:0x013a, B:90:0x015c, B:93:0x016f, B:80:0x0130, B:85:0x0144, B:99:0x018d, B:101:0x0199), top: B:140:0x00ed }] */
    public final void e(l81 l81Var) throws Throwable {
        yr yrVar;
        ev1 ev1Var;
        ev1 ev1Var2;
        long[] jArr;
        int i;
        long[] jArr2;
        ev1 ev1Var3;
        long j;
        char c;
        long j2;
        int i2;
        boolean zG;
        long j3;
        l81 l81Var2 = this.f0;
        ra3 ra3Var = this.p0;
        gl1 gl1VarB = ra3Var.B();
        ev1 ev1Var4 = this.o0;
        ev1Var4.g(this.Y, gl1VarB);
        try {
            if (l81Var.a.e()) {
                try {
                    if (l81Var2.a.e() && this.k0 == null) {
                        ev1Var4.b();
                    }
                    return;
                } finally {
                    ev1Var4.a();
                }
            }
            fk5 fk5Var = this.k0;
            if (fk5Var == null || (yrVar = fk5Var.l) == null) {
                yrVar = this.V;
            }
            try {
                Trace.beginSection(yrVar.equals(fk5Var != null ? fk5Var.l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                try {
                    fk5 fk5Var2 = this.k0;
                    if (fk5Var2 == null || (ev1Var = fk5Var2.k) == null) {
                        ev1Var = ev1Var4;
                    }
                    jv6 jv6Var = this.Z;
                    gl1 gl1VarB2 = ra3Var.B();
                    mv6 mv6VarH = lv6.d(jv6Var).h();
                    int i3 = 0;
                    try {
                        l81Var.c(yrVar, mv6VarH, ev1Var, gl1VarB2);
                        mv6VarH.e(true);
                        yrVar.g();
                        Trace.endSection();
                        ev1Var4.c();
                        ev1Var4.d();
                        if (this.i0) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.i0 = false;
                                hy4 hy4Var = this.a0;
                                long[] jArr3 = hy4Var.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j4 = jArr3[i4];
                                        char c2 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8;
                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                            int i7 = i3;
                                            while (i7 < i6) {
                                                if ((j4 & 255) < 128) {
                                                    c = c2;
                                                    int i8 = (i4 << 3) + i7;
                                                    j2 = j5;
                                                    Object obj = hy4Var.b[i8];
                                                    Object obj2 = hy4Var.c[i8];
                                                    if (obj2 instanceof iy4) {
                                                        iy4 iy4Var = (iy4) obj2;
                                                        Object[] objArr = iy4Var.b;
                                                        long[] jArr4 = iy4Var.a;
                                                        int i9 = i5;
                                                        int length2 = jArr4.length - 2;
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        ev1Var3 = ev1Var4;
                                                        if (length2 >= 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr4[i10];
                                                                    j = j4;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j6) << c) & j6 & j2) == j2) {
                                                                        if (i10 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    } else {
                                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                                            if ((j6 & 255) < 128) {
                                                                                j3 = j6;
                                                                                int i13 = (i10 << 3) + i12;
                                                                                if (!((m16) objArr[i13]).a()) {
                                                                                    iy4Var.m(i13);
                                                                                }
                                                                            } else {
                                                                                j3 = j6;
                                                                            }
                                                                            j6 = j3 >> i9;
                                                                        }
                                                                        if (i11 != i9) {
                                                                            break;
                                                                        }
                                                                        if (i10 != length2) {
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j4;
                                                        }
                                                        zG = iy4Var.g();
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        ev1Var3 = ev1Var4;
                                                        j = j4;
                                                        obj2.getClass();
                                                        zG = !((m16) obj2).a();
                                                    }
                                                    if (zG) {
                                                        hy4Var.l(i8);
                                                    }
                                                    i2 = 8;
                                                } else {
                                                    i = i7;
                                                    jArr2 = jArr3;
                                                    ev1Var3 = ev1Var4;
                                                    j = j4;
                                                    c = c2;
                                                    j2 = j5;
                                                    i2 = i5;
                                                }
                                                j4 = j >> i2;
                                                i7 = i + 1;
                                                i5 = i2;
                                                c2 = c;
                                                j5 = j2;
                                                ev1Var4 = ev1Var3;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            ev1Var2 = ev1Var4;
                                            if (i6 != i5) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            ev1Var2 = ev1Var4;
                                        }
                                        if (i4 == length) {
                                            break;
                                        }
                                        i4++;
                                        ev1Var4 = ev1Var2;
                                        jArr3 = jArr;
                                        i3 = 0;
                                    }
                                } else {
                                    ev1Var2 = ev1Var4;
                                }
                                h();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            ev1Var2 = ev1Var4;
                        }
                        try {
                            if (l81Var2.a.e() && this.k0 == null) {
                                ev1Var2.b();
                            }
                            return;
                        } finally {
                            ev1Var2.a();
                        }
                    } catch (Throwable th3) {
                        try {
                            mv6VarH.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            if (l81Var2.a.e() && this.k0 == null) {
                ev1Var4.b();
            }
            throw th;
        } finally {
            ev1Var4.a();
        }
    }

    public final void f() {
        synchronized (this.X) {
            try {
                l81 l81Var = this.f0;
                l81Var.getClass();
                if (!l81Var.a.e()) {
                    e(this.f0);
                }
            } catch (Throwable th) {
                try {
                    if (!this.Y.U.g()) {
                        ev1 ev1Var = this.o0;
                        try {
                            ev1Var.g(this.Y, this.p0.B());
                            ev1Var.b();
                        } finally {
                            ev1Var.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.X) {
            try {
                this.p0.v = null;
                if (!this.Y.U.g()) {
                    ev1 ev1Var = this.o0;
                    try {
                        ev1Var.g(this.Y, this.p0.B());
                        ev1Var.b();
                        ev1Var.a();
                    } catch (Throwable th) {
                        ev1Var.a();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.Y.U.g()) {
                        ev1 ev1Var2 = this.o0;
                        try {
                            ev1Var2.g(this.Y, this.p0.B());
                            ev1Var2.b();
                        } finally {
                            ev1Var2.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    public final void h() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zG;
        int i4;
        int i5;
        hy4 hy4Var = this.d0;
        long[] jArr3 = hy4Var.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = hy4Var.b[i10];
                            Object obj2 = hy4Var.c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof iy4;
                            j5 = j8;
                            hy4 hy4Var2 = this.a0;
                            if (z) {
                                iy4 iy4Var = (iy4) obj2;
                                Object[] objArr = iy4Var.b;
                                long[] jArr4 = iy4Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!hy4Var2.c((mc2) objArr[i15])) {
                                                        iy4Var.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zG = iy4Var.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zG = !hy4Var2.c((mc2) obj2);
                            }
                            if (zG) {
                                hy4Var.l(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        iy4 iy4Var2 = this.c0;
        if (!iy4Var2.h()) {
            return;
        }
        Object[] objArr2 = iy4Var2.b;
        long[] jArr5 = iy4Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((m16) objArr2[i20]).g == null) {
                            iy4Var2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean i() {
        boolean z;
        synchronized (this.X) {
            z = true;
            if (this.q0 != 1) {
                z = false;
            }
            if (z) {
                this.q0 = 0;
            }
        }
        return z;
    }

    public final void j(n93 n93Var) {
        try {
            synchronized (this.X) {
                n();
                hy4 hy4Var = this.h0;
                this.h0 = k0a.c();
                try {
                    ra3 ra3Var = this.p0;
                    xr6 xr6Var = this.j0;
                    if (!ra3Var.e.a.e()) {
                        al1.a("Expected applyChanges() to have been called");
                    }
                    ra3Var.P = xr6Var;
                    try {
                        ra3Var.n(hy4Var, n93Var);
                        ra3Var.P = null;
                    } catch (Throwable th) {
                        ra3Var.P = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.h0 = hy4Var;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (!this.Y.U.g()) {
                    ev1 ev1Var = this.o0;
                    try {
                        ev1Var.g(this.Y, this.p0.B());
                        ev1Var.b();
                    } finally {
                        ev1Var.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final fk5 k(boolean z, n93 n93Var) {
        if (this.k0 != null) {
            wr5.b("A pausable composition is in progress");
        }
        fk5 fk5Var = new fk5(this, this.U, this.p0, this.Y, n93Var, z, this.V, this.X);
        this.k0 = fk5Var;
        return fk5Var;
    }

    public final void l() {
        synchronized (this.X) {
            try {
                if (this.k0 != null) {
                    wr5.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.Z.V == 0;
                if (!z || !this.Y.U.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        ev1 ev1Var = this.o0;
                        try {
                            ev1Var.g(this.Y, this.p0.B());
                            if (!z) {
                                jv6 jv6Var = this.Z;
                                ev1 ev1Var2 = this.o0;
                                mv6 mv6VarH = jv6Var.h();
                                try {
                                    mv6VarH.n(mv6VarH.t, new yn2(10, ev1Var2, mv6VarH));
                                    mv6VarH.e(true);
                                    this.V.g();
                                    ev1Var.c();
                                } catch (Throwable th) {
                                    mv6VarH.e(false);
                                    throw th;
                                }
                            }
                            ev1Var.b();
                            ev1Var.a();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            ev1Var.a();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                this.a0.a();
                this.d0.a();
                this.h0.a();
                this.e0.a.c();
                this.f0.a.c();
                ra3 ra3Var = this.p0;
                ra3Var.E.clear();
                ra3Var.s.clear();
                ra3Var.e.a.c();
                ra3Var.v = null;
                this.q0 = 1;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void m() {
        synchronized (this.X) {
            try {
                if (this.p0.F) {
                    wr5.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.q0 != 3) {
                    this.q0 = 3;
                    l81 l81Var = this.p0.L;
                    if (l81Var != null) {
                        e(l81Var);
                    }
                    boolean z = this.Z.V == 0;
                    if (!z || !this.Y.U.g()) {
                        ev1 ev1Var = this.o0;
                        try {
                            ev1Var.g(this.Y, this.p0.B());
                            if (!z) {
                                jv6 jv6Var = this.Z;
                                ev1 ev1Var2 = this.o0;
                                mv6 mv6VarH = jv6Var.h();
                                try {
                                    mv6VarH.n(mv6VarH.t, new a0(13, ev1Var2));
                                    mv6VarH.H();
                                    mv6VarH.e(true);
                                    this.V.a();
                                    this.V.g();
                                    ev1Var.c();
                                } catch (Throwable th) {
                                    mv6VarH.e(false);
                                    throw th;
                                }
                            }
                            ev1Var.b();
                            ev1Var.a();
                        } catch (Throwable th2) {
                            ev1Var.a();
                            throw th2;
                        }
                    }
                    this.g0.a();
                    ra3 ra3Var = this.p0;
                    ra3Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        ra3Var.b.u(ra3Var);
                        ra3Var.E.clear();
                        ra3Var.s.clear();
                        ra3Var.e.a.c();
                        ra3Var.v = null;
                        ra3Var.a.a();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.U.v(this);
    }

    public final void n() {
        AtomicReference atomicReference = this.W;
        Object obj = y59.a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                al1.b("pending composition has not been applied");
                ev2.q();
                return;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                al1.b("corrupt pendingModifications drain: " + atomicReference);
                ev2.q();
                return;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.W;
        Object andSet = atomicReference.getAndSet(null);
        if (oz3.d(andSet, y59.a)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.k0 == null) {
                al1.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            al1.b("corrupt pendingModifications drain: " + atomicReference);
            ev2.q();
        }
    }

    public final void p() {
        qr2 qr2Var = qr2.U;
        AtomicReference atomicReference = this.W;
        Object andSet = atomicReference.getAndSet(qr2Var);
        if (oz3.d(andSet, y59.a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            al1.b("corrupt pendingModifications drain: " + atomicReference);
            ev2.q();
            return;
        }
        for (Set set : (Set[]) andSet) {
            c(set, false);
        }
    }

    public final void q() {
        String str;
        int i = this.q0;
        if (i != 0) {
            if (i == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i != 2) {
                str = i != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            wr5.b(str);
        }
        if (this.k0 == null) {
            return;
        }
        wr5.b("A pausable composition is in progress");
    }

    public final void r(ArrayList arrayList) {
        ky4 ky4Var = this.Y;
        ra3 ra3Var = this.p0;
        if (arrayList.size() > 0) {
            ((ov4) ((ch5) arrayList.get(0)).U).getClass();
            throw null;
        }
        try {
            ra3Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    ra3Var.E(arrayList);
                    ra3Var.i();
                    Trace.endSection();
                } catch (Throwable th) {
                    ra3Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!ky4Var.U.g()) {
                    ev1 ev1Var = this.o0;
                    try {
                        ev1Var.g(ky4Var, ra3Var.B());
                        ev1Var.b();
                    } finally {
                        ev1Var.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final d04 s(m16 m16Var, Object obj) {
        il1 il1Var;
        int i = m16Var.b;
        if ((i & 2) != 0) {
            m16Var.b = i | 4;
        }
        ma3 ma3Var = m16Var.c;
        if (ma3Var == null || !ma3Var.a()) {
            return d04.U;
        }
        jv6 jv6Var = this.Z;
        jv6Var.getClass();
        ma3 ma3Var2 = m16Var.c;
        if (ma3Var2 != null && jv6Var.i(l1a.a(ma3Var2))) {
            if (m16Var.d == null) {
                return d04.U;
            }
            d04 d04VarT = t(m16Var, ma3Var, obj);
            if (d04VarT != d04.U) {
                this.n0.h();
            }
            return d04VarT;
        }
        synchronized (this.X) {
            il1Var = this.l0;
        }
        if (il1Var != null) {
            ra3 ra3Var = il1Var.p0;
            if (ra3Var.F && ra3Var.g0(m16Var, obj)) {
                return d04.X;
            }
        }
        return d04.U;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1 A[Catch: all -> 0x0044, LOOP:0: B:48:0x008a->B:60:0x00c1, LOOP_END, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9 A[Catch: all -> 0x0044, EDGE_INSN: B:64:0x00c9->B:65:0x00ce BREAK  A[LOOP:0: B:48:0x008a->B:60:0x00c1], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c9 A[SYNTHETIC] */
    public final d04 t(m16 m16Var, ma3 ma3Var, Object obj) {
        synchronized (this.X) {
            try {
                il1 il1Var = this.l0;
                il1 il1Var2 = null;
                if (il1Var != null) {
                    jv6 jv6Var = this.Z;
                    int i = this.m0;
                    if (jv6Var.a0) {
                        al1.a("Writer is active");
                    }
                    if (i < 0 || i >= jv6Var.V) {
                        al1.a("Invalid group index");
                    }
                    ma3 ma3VarA = l1a.a(ma3Var);
                    if (jv6Var.i(ma3VarA)) {
                        int i2 = jv6Var.U[(i * 5) + 3] + i;
                        int i3 = ma3VarA.a;
                        if (i > i3 || i3 >= i2) {
                            il1Var = null;
                        }
                    } else {
                        il1Var = null;
                    }
                    il1Var2 = il1Var;
                }
                if (il1Var2 == null) {
                    ra3 ra3Var = this.p0;
                    if (ra3Var.F && ra3Var.g0(m16Var, obj)) {
                        return d04.X;
                    }
                    if (obj != null) {
                        boolean z = obj instanceof mc2;
                        hy4 hy4Var = this.h0;
                        if (z) {
                            Object objG = hy4Var.g(m16Var);
                            if (objG == null) {
                                k0a.b(this.h0, m16Var, obj);
                                break;
                            }
                            if (objG instanceof iy4) {
                                iy4 iy4Var = (iy4) objG;
                                Object[] objArr = iy4Var.b;
                                long[] jArr = iy4Var.a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    k0a.b(this.h0, m16Var, obj);
                                    break;
                                }
                                int i4 = 0;
                                loop0: while (true) {
                                    long j = jArr[i4];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == m7a.g0) {
                                                break loop0;
                                            }
                                            j >>= 8;
                                        }
                                        if (i5 == 8) {
                                            if (i4 == length) {
                                                i4++;
                                            }
                                        }
                                        k0a.b(this.h0, m16Var, obj);
                                        break;
                                    }
                                    if (i4 == length) {
                                        k0a.b(this.h0, m16Var, obj);
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                if (objG != m7a.g0) {
                                    k0a.b(this.h0, m16Var, obj);
                                    break;
                                }
                            }
                        } else {
                            hy4Var.m(m16Var, m7a.g0);
                        }
                    } else {
                        this.h0.m(m16Var, m7a.g0);
                    }
                }
                if (il1Var2 != null) {
                    return il1Var2.t(m16Var, ma3Var, obj);
                }
                this.U.l(this);
                return this.p0.F ? d04.W : d04.V;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(Object obj) {
        Object objG = this.a0.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof iy4;
        d04 d04Var = d04.X;
        hy4 hy4Var = this.g0;
        if (!z) {
            m16 m16Var = (m16) objG;
            if (m16Var.b(obj) != d04Var || (obj instanceof mc2)) {
                return;
            }
            k0a.b(hy4Var, obj, m16Var);
            return;
        }
        iy4 iy4Var = (iy4) objG;
        Object[] objArr = iy4Var.b;
        long[] jArr = iy4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        m16 m16Var2 = (m16) objArr[(i << 3) + i3];
                        if (m16Var2.b(obj) == d04Var && !(obj instanceof mc2)) {
                            k0a.b(hy4Var, obj, m16Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x001c->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    public final boolean v(Set set) {
        boolean z = set instanceof tb6;
        hy4 hy4Var = this.d0;
        hy4 hy4Var2 = this.a0;
        if (z) {
            iy4 iy4Var = ((tb6) set).U;
            Object[] objArr = iy4Var.b;
            long[] jArr = iy4Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (hy4Var2.c(obj) || hy4Var.c(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (hy4Var2.c(obj2) || hy4Var.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        synchronized (this.X) {
            fk5 fk5Var = this.k0;
            boolean z = false;
            if (fk5Var != null && (fk5Var.h.get() != hk5.Y || fk5Var.i != raa.a())) {
                AtomicReference atomicReference = fk5Var.h;
                hk5 hk5Var = hk5.Z;
                hk5 hk5Var2 = hk5.X;
                while (!atomicReference.compareAndSet(hk5Var, hk5Var2) && atomicReference.get() == hk5Var) {
                }
                fk5Var.l.U.a(9);
                return false;
            }
            n();
            try {
                hy4 hy4Var = this.h0;
                this.h0 = k0a.c();
                try {
                    ra3 ra3Var = this.p0;
                    xr6 xr6Var = this.j0;
                    nd5 nd5Var = ra3Var.e.a;
                    if (!nd5Var.e()) {
                        al1.a("Expected applyChanges() to have been called");
                    }
                    if (hy4Var.e > 0 || !ra3Var.s.isEmpty()) {
                        ra3Var.P = xr6Var;
                        try {
                            ra3Var.n(hy4Var, null);
                            ra3Var.P = null;
                            z = !nd5Var.e();
                        } catch (Throwable th) {
                            ra3Var.P = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        o();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.h0 = hy4Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.Y.U.g()) {
                        ev1 ev1Var = this.o0;
                        try {
                            ev1Var.g(this.Y, this.p0.B());
                            ev1Var.b();
                        } finally {
                            ev1Var.a();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    a();
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(tb6 tb6Var) {
        Object obj;
        while (true) {
            Object obj2 = this.W.get();
            if (obj2 == null || obj2.equals(y59.a)) {
                obj = tb6Var;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, tb6Var};
            } else {
                if (!(obj2 instanceof Object[])) {
                    b66.c(this.W, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = tb6Var;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.W;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.X) {
                            o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[LOOP:0: B:30:0x0077->B:45:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[EDGE_INSN: B:52:0x00c8->B:46:0x00c8 BREAK  A[LOOP:0: B:30:0x0077->B:45:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final void y(Object obj) {
        m16 m16VarZ;
        int i;
        boolean z;
        ra3 ra3Var = this.p0;
        if (ra3Var.A <= 0 && (m16VarZ = ra3Var.z()) != null) {
            int i2 = m16VarZ.b | 1;
            m16VarZ.b = i2;
            if ((i2 & 32) == 0) {
                ux4 ux4Var = m16VarZ.f;
                if (ux4Var == null) {
                    ux4Var = new ux4();
                    m16VarZ.f = ux4Var;
                }
                int i3 = m16VarZ.e;
                int iC = ux4Var.c(obj);
                if (iC < 0) {
                    iC = ~iC;
                    i = -1;
                } else {
                    i = ux4Var.c[iC];
                }
                ux4Var.b[iC] = obj;
                ux4Var.c[iC] = i3;
                if (i == m16VarZ.e) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.n0.h();
            if (z) {
                return;
            }
            if (obj instanceof a07) {
                ((a07) obj).h(1);
            }
            k0a.b(this.a0, obj, m16VarZ);
            if (obj instanceof mc2) {
                mc2 mc2Var = (mc2) obj;
                lc2 lc2VarJ = mc2Var.j();
                hy4 hy4Var = this.d0;
                k0a.j(hy4Var, obj);
                ux4 ux4Var2 = lc2VarJ.e;
                Object[] objArr = ux4Var2.b;
                long[] jArr = ux4Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    zz6 zz6Var = (zz6) objArr[(i4 << 3) + i7];
                                    if (zz6Var instanceof a07) {
                                        ((a07) zz6Var).h(1);
                                    }
                                    k0a.b(hy4Var, zz6Var, obj);
                                }
                                j >>= i5;
                                i7++;
                                i5 = i5;
                            }
                            if (i6 != i5) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Object obj2 = lc2VarJ.f;
                hy4 hy4Var2 = m16VarZ.g;
                if (hy4Var2 == null) {
                    hy4Var2 = new hy4();
                    m16VarZ.g = hy4Var2;
                }
                hy4Var2.m(mc2Var, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[EDGE_INSN: B:31:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    public final void z(Object obj) {
        synchronized (this.X) {
            try {
                u(obj);
                Object objG = this.d0.g(obj);
                if (objG != null) {
                    if (objG instanceof iy4) {
                        iy4 iy4Var = (iy4) objG;
                        Object[] objArr = iy4Var.b;
                        long[] jArr = iy4Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            u((mc2) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    } else if (i != length) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    } else {
                        u((mc2) objG);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
