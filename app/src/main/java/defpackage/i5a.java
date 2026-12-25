package defpackage;

import android.os.LocaleList;
import android.os.Trace;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i5a {
    /* JADX WARN: Code duplicated, block: B:101:0x0118  */
    /* JADX WARN: Code duplicated, block: B:103:0x011b  */
    /* JADX WARN: Code duplicated, block: B:104:0x011d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0120  */
    /* JADX WARN: Code duplicated, block: B:107:0x0122  */
    /* JADX WARN: Code duplicated, block: B:109:0x0125  */
    /* JADX WARN: Code duplicated, block: B:110:0x0127  */
    /* JADX WARN: Code duplicated, block: B:113:0x0134  */
    /* JADX WARN: Code duplicated, block: B:115:0x0152  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:144:0x0230  */
    /* JADX WARN: Code duplicated, block: B:145:0x0236  */
    /* JADX WARN: Code duplicated, block: B:147:0x025c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0260  */
    /* JADX WARN: Code duplicated, block: B:152:0x026f  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
    public static final void a(final String str, lu4 lu4Var, final hd7 hd7Var, int i, boolean z, final int i2, int i3, vv vvVar, ra3 ra3Var, final int i4, final int i5) {
        int i6;
        lu4 lu4Var2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean zH;
        int i18;
        boolean z3;
        final vv vvVar2;
        final int i19;
        final lu4 lu4Var3;
        final int i20;
        final boolean z4;
        m16 m16VarT;
        iu4 iu4Var;
        final boolean z5;
        int i21;
        vv vvVar3;
        m53 m53Var;
        Executor executor;
        iu4 iu4Var2;
        lu4 lu4Var4;
        String str2;
        final m53 m53Var2;
        lu4 lu4VarC;
        int length;
        int i22;
        int i23;
        ra3Var.c0(-1040751001);
        if ((i4 & 6) == 0) {
            i6 = (ra3Var.f(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i24 = i5 & 2;
        if (i24 == 0) {
            if ((i4 & 48) == 0) {
                lu4Var2 = lu4Var;
                i6 |= ra3Var.f(lu4Var2) ? 32 : 16;
            }
            if ((i4 & 384) != 0) {
                if (ra3Var.f(hd7Var)) {
                    i23 = 256;
                } else {
                    i23 = 128;
                }
                i6 |= i23;
            }
            if ((i5 & 8) != 0) {
                i6 |= 3072;
            } else if ((i4 & 3072) == 0) {
                if (ra3Var.h(null)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i6 |= i7;
            }
            i8 = i5 & 16;
            if (i8 != 0) {
                if ((i4 & 24576) == 0) {
                    i9 = i;
                    if (ra3Var.d(i9)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 32;
                if (i11 != 0) {
                    if ((196608 & i4) == 0) {
                        z2 = z;
                        if (ra3Var.g(z2)) {
                            i12 = 131072;
                        } else {
                            i12 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i6 |= i12;
                    }
                    if ((i4 & 1572864) == 0) {
                        if (ra3Var.d(i2)) {
                            i22 = 1048576;
                        } else {
                            i22 = 524288;
                        }
                        i6 |= i22;
                    }
                    i13 = i5 & 128;
                    if (i13 != 0) {
                        i6 |= 12582912;
                        i14 = i3;
                    } else {
                        i14 = i3;
                        if ((i4 & 12582912) == 0) {
                            if (ra3Var.d(i14)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i6 |= i15;
                        }
                    }
                    i16 = i6 | 100663296;
                    i17 = i5 & 512;
                    if (i17 != 0) {
                        i16 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zH = ra3Var.f(vvVar);
                        } else {
                            zH = ra3Var.h(vvVar);
                        }
                        if (zH) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i16 |= i18;
                    }
                    if ((i16 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ra3Var.R(i16 & 1, z3)) {
                        iu4Var = iu4.b;
                        if (i24 != 0) {
                            lu4Var2 = iu4Var;
                        }
                        if (i8 != 0) {
                            i9 = 1;
                        }
                        if (i11 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i13 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i14;
                        }
                        if (i17 != 0) {
                            vvVar3 = null;
                        } else {
                            vvVar3 = vvVar;
                        }
                        i3a.d(i21, i2);
                        if (ra3Var.j(lk6.a) == null) {
                            e83.s();
                            return;
                        }
                        ra3Var.a0(357055103);
                        ra3Var.p(false);
                        m53Var = (m53) ra3Var.j(ol1.k);
                        executor = (Executor) ra3Var.j(h20.a);
                        if (executor != null || (length = str.length()) < 8 || length >= 1000) {
                            iu4Var2 = iu4Var;
                            lu4Var4 = lu4Var2;
                            str2 = str;
                            m53Var2 = m53Var;
                            ra3Var.a0(-1248455541);
                            ra3Var.p(false);
                        } else {
                            if (h20.b == null) {
                                h20.b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                            }
                            Boolean bool = h20.b;
                            bool.getClass();
                            if (bool.booleanValue()) {
                                ra3Var.a0(-1250263182);
                                final d64 d64Var = (d64) ra3Var.j(ol1.n);
                                final dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
                                try {
                                    iu4Var2 = iu4Var;
                                    lu4Var4 = lu4Var2;
                                    m53Var2 = m53Var;
                                    try {
                                        str2 = str;
                                        try {
                                            executor.execute(new Runnable() { // from class: g20
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    my4 my4VarC;
                                                    hd7 hd7Var2 = hd7Var;
                                                    d64 d64Var2 = d64Var;
                                                    String str3 = str;
                                                    dc2 dc2Var2 = dc2Var;
                                                    m53 m53Var3 = m53Var2;
                                                    boolean z6 = z5;
                                                    Trace.beginSection("BackgroundTextMeasurement");
                                                    try {
                                                        dw6 dw6VarJ = iw6.j();
                                                        my4 my4Var = dw6VarJ instanceof my4 ? (my4) dw6VarJ : null;
                                                        if (my4Var == null || (my4VarC = my4Var.C(null, null)) == null) {
                                                            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                        }
                                                        try {
                                                            dw6 dw6VarJ2 = my4VarC.j();
                                                            try {
                                                                hd7 hd7VarC = haa.c(hd7Var2, d64Var2);
                                                                kr2 kr2Var = kr2.U;
                                                                yf yfVar = new yf(str3, hd7VarC, kr2Var, kr2Var, m53Var3, dc2Var2, z6);
                                                                yfVar.i();
                                                                yfVar.b();
                                                                dw6.q(dw6VarJ2);
                                                                my4VarC.w().a();
                                                                my4VarC.c();
                                                                Trace.endSection();
                                                            } catch (Throwable th) {
                                                                dw6.q(dw6VarJ2);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            try {
                                                                throw th2;
                                                            } catch (Throwable th3) {
                                                                my4VarC.c();
                                                                throw th3;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        Trace.endSection();
                                                        throw th4;
                                                    }
                                                }
                                            });
                                        } catch (RejectedExecutionException unused) {
                                        }
                                    } catch (RejectedExecutionException unused2) {
                                        str2 = str;
                                    }
                                } catch (RejectedExecutionException unused3) {
                                    str2 = str;
                                    iu4Var2 = iu4Var;
                                    lu4Var4 = lu4Var2;
                                    m53Var2 = m53Var;
                                }
                                ra3Var.p(false);
                            } else {
                                iu4Var2 = iu4Var;
                                lu4Var4 = lu4Var2;
                                str2 = str;
                                m53Var2 = m53Var;
                                ra3Var.a0(-1248455541);
                                ra3Var.p(false);
                            }
                        }
                        if (vvVar3 != null) {
                            ra3Var.a0(357432497);
                            int i25 = i9;
                            i20 = i25;
                            i19 = i21;
                            lu4VarC = lu4Var4.c(iu4Var2).c(new c97(new nm(str2), hd7Var, (m53) ra3Var.j(ol1.k), null, i25, z5, i2, i21, vvVar3));
                            ra3Var.p(false);
                        } else {
                            i19 = i21;
                            i20 = i9;
                            ra3Var.a0(358076243);
                            ra3Var.p(false);
                            m53 m53Var3 = m53Var2;
                            boolean z6 = z5;
                            z5 = z6;
                            lu4VarC = lu4Var4.c(new dd7(str, hd7Var, m53Var3, i20, z6, i2, i19));
                        }
                        be beVar = be.e;
                        int iHashCode = Long.hashCode(ra3Var.T);
                        lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
                        qk5 qk5VarL = ra3Var.l();
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, beVar);
                        t58.e(m7a.Z, ra3Var, qk5VarL);
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                        ra3Var.p(true);
                        z4 = z5;
                        vvVar2 = vvVar3;
                        lu4Var3 = lu4Var4;
                    } else {
                        ra3Var.U();
                        vvVar2 = vvVar;
                        i19 = i14;
                        lu4Var3 = lu4Var2;
                        i20 = i9;
                        z4 = z2;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: f20
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                i5a.a(str, lu4Var3, hd7Var, i20, z4, i2, i19, vvVar2, (ra3) obj, hv9.j(i4 | 1), i5);
                                return mm7.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z2 = z;
                if ((i4 & 1572864) == 0) {
                    if (ra3Var.d(i2)) {
                        i22 = 1048576;
                    } else {
                        i22 = 524288;
                    }
                    i6 |= i22;
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                    i6 |= 12582912;
                    i14 = i3;
                } else {
                    i14 = i3;
                    if ((i4 & 12582912) == 0) {
                        if (ra3Var.d(i14)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i6 | 100663296;
                i17 = i5 & 512;
                if (i17 != 0) {
                    i16 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zH = ra3Var.f(vvVar);
                    } else {
                        zH = ra3Var.h(vvVar);
                    }
                    if (zH) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i16 |= i18;
                }
                if ((i16 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i16 & 1, z3)) {
                    iu4Var = iu4.b;
                    if (i24 != 0) {
                        lu4Var2 = iu4Var;
                    }
                    if (i8 != 0) {
                        i9 = 1;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i13 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i14;
                    }
                    if (i17 != 0) {
                        vvVar3 = null;
                    } else {
                        vvVar3 = vvVar;
                    }
                    i3a.d(i21, i2);
                    if (ra3Var.j(lk6.a) == null) {
                        e83.s();
                        return;
                    }
                    ra3Var.a0(357055103);
                    ra3Var.p(false);
                    m53Var = (m53) ra3Var.j(ol1.k);
                    executor = (Executor) ra3Var.j(h20.a);
                    if (executor != null) {
                        iu4Var2 = iu4Var;
                        lu4Var4 = lu4Var2;
                        str2 = str;
                        m53Var2 = m53Var;
                        ra3Var.a0(-1248455541);
                        ra3Var.p(false);
                    } else {
                        iu4Var2 = iu4Var;
                        lu4Var4 = lu4Var2;
                        str2 = str;
                        m53Var2 = m53Var;
                        ra3Var.a0(-1248455541);
                        ra3Var.p(false);
                    }
                    if (vvVar3 != null) {
                        ra3Var.a0(357432497);
                        int i26 = i9;
                        i20 = i26;
                        i19 = i21;
                        lu4VarC = lu4Var4.c(iu4Var2).c(new c97(new nm(str2), hd7Var, (m53) ra3Var.j(ol1.k), null, i26, z5, i2, i21, vvVar3));
                        ra3Var.p(false);
                    } else {
                        i19 = i21;
                        i20 = i9;
                        ra3Var.a0(358076243);
                        ra3Var.p(false);
                        m53 m53Var4 = m53Var2;
                        boolean z7 = z5;
                        z5 = z7;
                        lu4VarC = lu4Var4.c(new dd7(str, hd7Var, m53Var4, i20, z7, i2, i19));
                    }
                    be beVar2 = be.e;
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
                    qk5 qk5VarL2 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, beVar2);
                    t58.e(m7a.Z, ra3Var, qk5VarL2);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD2);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
                    ra3Var.p(true);
                    z4 = z5;
                    vvVar2 = vvVar3;
                    lu4Var3 = lu4Var4;
                } else {
                    ra3Var.U();
                    vvVar2 = vvVar;
                    i19 = i14;
                    lu4Var3 = lu4Var2;
                    i20 = i9;
                    z4 = z2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: f20
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i5a.a(str, lu4Var3, hd7Var, i20, z4, i2, i19, vvVar2, (ra3) obj, hv9.j(i4 | 1), i5);
                            return mm7.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i9 = i;
            i11 = i5 & 32;
            if (i11 != 0) {
                if ((196608 & i4) == 0) {
                    z2 = z;
                    if (ra3Var.g(z2)) {
                        i12 = 131072;
                    } else {
                        i12 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i6 |= i12;
                }
                if ((i4 & 1572864) == 0) {
                    if (ra3Var.d(i2)) {
                        i22 = 1048576;
                    } else {
                        i22 = 524288;
                    }
                    i6 |= i22;
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                    i6 |= 12582912;
                    i14 = i3;
                } else {
                    i14 = i3;
                    if ((i4 & 12582912) == 0) {
                        if (ra3Var.d(i14)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i6 | 100663296;
                i17 = i5 & 512;
                if (i17 != 0) {
                    i16 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zH = ra3Var.f(vvVar);
                    } else {
                        zH = ra3Var.h(vvVar);
                    }
                    if (zH) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i16 |= i18;
                }
                if ((i16 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i16 & 1, z3)) {
                    iu4Var = iu4.b;
                    if (i24 != 0) {
                        lu4Var2 = iu4Var;
                    }
                    if (i8 != 0) {
                        i9 = 1;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i13 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i14;
                    }
                    if (i17 != 0) {
                        vvVar3 = null;
                    } else {
                        vvVar3 = vvVar;
                    }
                    i3a.d(i21, i2);
                    if (ra3Var.j(lk6.a) == null) {
                        e83.s();
                        return;
                    }
                    ra3Var.a0(357055103);
                    ra3Var.p(false);
                    m53Var = (m53) ra3Var.j(ol1.k);
                    executor = (Executor) ra3Var.j(h20.a);
                    if (executor != null) {
                        iu4Var2 = iu4Var;
                        lu4Var4 = lu4Var2;
                        str2 = str;
                        m53Var2 = m53Var;
                        ra3Var.a0(-1248455541);
                        ra3Var.p(false);
                    } else {
                        iu4Var2 = iu4Var;
                        lu4Var4 = lu4Var2;
                        str2 = str;
                        m53Var2 = m53Var;
                        ra3Var.a0(-1248455541);
                        ra3Var.p(false);
                    }
                    if (vvVar3 != null) {
                        ra3Var.a0(357432497);
                        int i27 = i9;
                        i20 = i27;
                        i19 = i21;
                        lu4VarC = lu4Var4.c(iu4Var2).c(new c97(new nm(str2), hd7Var, (m53) ra3Var.j(ol1.k), null, i27, z5, i2, i21, vvVar3));
                        ra3Var.p(false);
                    } else {
                        i19 = i21;
                        i20 = i9;
                        ra3Var.a0(358076243);
                        ra3Var.p(false);
                        m53 m53Var5 = m53Var2;
                        boolean z8 = z5;
                        z5 = z8;
                        lu4VarC = lu4Var4.c(new dd7(str, hd7Var, m53Var5, i20, z8, i2, i19));
                    }
                    be beVar3 = be.e;
                    int iHashCode3 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarC);
                    qk5 qk5VarL3 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, beVar3);
                    t58.e(m7a.Z, ra3Var, qk5VarL3);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD3);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode3));
                    ra3Var.p(true);
                    z4 = z5;
                    vvVar2 = vvVar3;
                    lu4Var3 = lu4Var4;
                } else {
                    ra3Var.U();
                    vvVar2 = vvVar;
                    i19 = i14;
                    lu4Var3 = lu4Var2;
                    i20 = i9;
                    z4 = z2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: f20
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i5a.a(str, lu4Var3, hd7Var, i20, z4, i2, i19, vvVar2, (ra3) obj, hv9.j(i4 | 1), i5);
                            return mm7.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z2 = z;
            if ((i4 & 1572864) == 0) {
                if (ra3Var.d(i2)) {
                    i22 = 1048576;
                } else {
                    i22 = 524288;
                }
                i6 |= i22;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
                i14 = i3;
            } else {
                i14 = i3;
                if ((i4 & 12582912) == 0) {
                    if (ra3Var.d(i14)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
            }
            i16 = i6 | 100663296;
            i17 = i5 & 512;
            if (i17 != 0) {
                i16 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zH = ra3Var.f(vvVar);
                } else {
                    zH = ra3Var.h(vvVar);
                }
                if (zH) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i16 |= i18;
            }
            if ((i16 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i16 & 1, z3)) {
                iu4Var = iu4.b;
                if (i24 != 0) {
                    lu4Var2 = iu4Var;
                }
                if (i8 != 0) {
                    i9 = 1;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i13 != 0) {
                    i21 = 1;
                } else {
                    i21 = i14;
                }
                if (i17 != 0) {
                    vvVar3 = null;
                } else {
                    vvVar3 = vvVar;
                }
                i3a.d(i21, i2);
                if (ra3Var.j(lk6.a) == null) {
                    e83.s();
                    return;
                }
                ra3Var.a0(357055103);
                ra3Var.p(false);
                m53Var = (m53) ra3Var.j(ol1.k);
                executor = (Executor) ra3Var.j(h20.a);
                if (executor != null) {
                    iu4Var2 = iu4Var;
                    lu4Var4 = lu4Var2;
                    str2 = str;
                    m53Var2 = m53Var;
                    ra3Var.a0(-1248455541);
                    ra3Var.p(false);
                } else {
                    iu4Var2 = iu4Var;
                    lu4Var4 = lu4Var2;
                    str2 = str;
                    m53Var2 = m53Var;
                    ra3Var.a0(-1248455541);
                    ra3Var.p(false);
                }
                if (vvVar3 != null) {
                    ra3Var.a0(357432497);
                    int i28 = i9;
                    i20 = i28;
                    i19 = i21;
                    lu4VarC = lu4Var4.c(iu4Var2).c(new c97(new nm(str2), hd7Var, (m53) ra3Var.j(ol1.k), null, i28, z5, i2, i21, vvVar3));
                    ra3Var.p(false);
                } else {
                    i19 = i21;
                    i20 = i9;
                    ra3Var.a0(358076243);
                    ra3Var.p(false);
                    m53 m53Var6 = m53Var2;
                    boolean z9 = z5;
                    z5 = z9;
                    lu4VarC = lu4Var4.c(new dd7(str, hd7Var, m53Var6, i20, z9, i2, i19));
                }
                be beVar4 = be.e;
                int iHashCode4 = Long.hashCode(ra3Var.T);
                lu4 lu4VarD4 = x29.d(ra3Var, lu4VarC);
                qk5 qk5VarL4 = ra3Var.l();
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, beVar4);
                t58.e(m7a.Z, ra3Var, qk5VarL4);
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD4);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode4));
                ra3Var.p(true);
                z4 = z5;
                vvVar2 = vvVar3;
                lu4Var3 = lu4Var4;
            } else {
                ra3Var.U();
                vvVar2 = vvVar;
                i19 = i14;
                lu4Var3 = lu4Var2;
                i20 = i9;
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: f20
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i5a.a(str, lu4Var3, hd7Var, i20, z4, i2, i19, vvVar2, (ra3) obj, hv9.j(i4 | 1), i5);
                        return mm7.a;
                    }
                };
            }
        }
        i6 |= 48;
        lu4Var2 = lu4Var;
        if ((i4 & 384) != 0) {
            if (ra3Var.f(hd7Var)) {
                i23 = 256;
            } else {
                i23 = 128;
            }
            i6 |= i23;
        }
        if ((i5 & 8) != 0) {
            i6 |= 3072;
        } else if ((i4 & 3072) == 0) {
            if (ra3Var.h(null)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i6 |= i7;
        }
        i8 = i5 & 16;
        if (i8 != 0) {
            if ((i4 & 24576) == 0) {
                i9 = i;
                if (ra3Var.d(i9)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i6 |= i10;
            }
            i11 = i5 & 32;
            if (i11 != 0) {
                if ((196608 & i4) == 0) {
                    z2 = z;
                    if (ra3Var.g(z2)) {
                        i12 = 131072;
                    } else {
                        i12 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i6 |= i12;
                }
                if ((i4 & 1572864) == 0) {
                    if (ra3Var.d(i2)) {
                        i22 = 1048576;
                    } else {
                        i22 = 524288;
                    }
                    i6 |= i22;
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                    i6 |= 12582912;
                    i14 = i3;
                } else {
                    i14 = i3;
                    if ((i4 & 12582912) == 0) {
                        if (ra3Var.d(i14)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i6 | 100663296;
                i17 = i5 & 512;
                if (i17 != 0) {
                    i16 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zH = ra3Var.f(vvVar);
                    } else {
                        zH = ra3Var.h(vvVar);
                    }
                    if (zH) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i16 |= i18;
                }
                if ((i16 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i16 & 1, z3)) {
                    iu4Var = iu4.b;
                    if (i24 != 0) {
                        lu4Var2 = iu4Var;
                    }
                    if (i8 != 0) {
                        i9 = 1;
                    }
                    if (i11 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i13 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i14;
                    }
                    if (i17 != 0) {
                        vvVar3 = null;
                    } else {
                        vvVar3 = vvVar;
                    }
                    i3a.d(i21, i2);
                    if (ra3Var.j(lk6.a) == null) {
                        e83.s();
                        return;
                    }
                    ra3Var.a0(357055103);
                    ra3Var.p(false);
                    m53Var = (m53) ra3Var.j(ol1.k);
                    executor = (Executor) ra3Var.j(h20.a);
                    if (executor != null) {
                        iu4Var2 = iu4Var;
                        lu4Var4 = lu4Var2;
                        str2 = str;
                        m53Var2 = m53Var;
                        ra3Var.a0(-1248455541);
                        ra3Var.p(false);
                    } else {
                        iu4Var2 = iu4Var;
                        lu4Var4 = lu4Var2;
                        str2 = str;
                        m53Var2 = m53Var;
                        ra3Var.a0(-1248455541);
                        ra3Var.p(false);
                    }
                    if (vvVar3 != null) {
                        ra3Var.a0(357432497);
                        int i29 = i9;
                        i20 = i29;
                        i19 = i21;
                        lu4VarC = lu4Var4.c(iu4Var2).c(new c97(new nm(str2), hd7Var, (m53) ra3Var.j(ol1.k), null, i29, z5, i2, i21, vvVar3));
                        ra3Var.p(false);
                    } else {
                        i19 = i21;
                        i20 = i9;
                        ra3Var.a0(358076243);
                        ra3Var.p(false);
                        m53 m53Var7 = m53Var2;
                        boolean z10 = z5;
                        z5 = z10;
                        lu4VarC = lu4Var4.c(new dd7(str, hd7Var, m53Var7, i20, z10, i2, i19));
                    }
                    be beVar5 = be.e;
                    int iHashCode5 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD5 = x29.d(ra3Var, lu4VarC);
                    qk5 qk5VarL5 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, beVar5);
                    t58.e(m7a.Z, ra3Var, qk5VarL5);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD5);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode5));
                    ra3Var.p(true);
                    z4 = z5;
                    vvVar2 = vvVar3;
                    lu4Var3 = lu4Var4;
                } else {
                    ra3Var.U();
                    vvVar2 = vvVar;
                    i19 = i14;
                    lu4Var3 = lu4Var2;
                    i20 = i9;
                    z4 = z2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: f20
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i5a.a(str, lu4Var3, hd7Var, i20, z4, i2, i19, vvVar2, (ra3) obj, hv9.j(i4 | 1), i5);
                            return mm7.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z2 = z;
            if ((i4 & 1572864) == 0) {
                if (ra3Var.d(i2)) {
                    i22 = 1048576;
                } else {
                    i22 = 524288;
                }
                i6 |= i22;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
                i14 = i3;
            } else {
                i14 = i3;
                if ((i4 & 12582912) == 0) {
                    if (ra3Var.d(i14)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
            }
            i16 = i6 | 100663296;
            i17 = i5 & 512;
            if (i17 != 0) {
                i16 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zH = ra3Var.f(vvVar);
                } else {
                    zH = ra3Var.h(vvVar);
                }
                if (zH) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i16 |= i18;
            }
            if ((i16 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i16 & 1, z3)) {
                iu4Var = iu4.b;
                if (i24 != 0) {
                    lu4Var2 = iu4Var;
                }
                if (i8 != 0) {
                    i9 = 1;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i13 != 0) {
                    i21 = 1;
                } else {
                    i21 = i14;
                }
                if (i17 != 0) {
                    vvVar3 = null;
                } else {
                    vvVar3 = vvVar;
                }
                i3a.d(i21, i2);
                if (ra3Var.j(lk6.a) == null) {
                    e83.s();
                    return;
                }
                ra3Var.a0(357055103);
                ra3Var.p(false);
                m53Var = (m53) ra3Var.j(ol1.k);
                executor = (Executor) ra3Var.j(h20.a);
                if (executor != null) {
                    iu4Var2 = iu4Var;
                    lu4Var4 = lu4Var2;
                    str2 = str;
                    m53Var2 = m53Var;
                    ra3Var.a0(-1248455541);
                    ra3Var.p(false);
                } else {
                    iu4Var2 = iu4Var;
                    lu4Var4 = lu4Var2;
                    str2 = str;
                    m53Var2 = m53Var;
                    ra3Var.a0(-1248455541);
                    ra3Var.p(false);
                }
                if (vvVar3 != null) {
                    ra3Var.a0(357432497);
                    int i210 = i9;
                    i20 = i210;
                    i19 = i21;
                    lu4VarC = lu4Var4.c(iu4Var2).c(new c97(new nm(str2), hd7Var, (m53) ra3Var.j(ol1.k), null, i210, z5, i2, i21, vvVar3));
                    ra3Var.p(false);
                } else {
                    i19 = i21;
                    i20 = i9;
                    ra3Var.a0(358076243);
                    ra3Var.p(false);
                    m53 m53Var8 = m53Var2;
                    boolean z11 = z5;
                    z5 = z11;
                    lu4VarC = lu4Var4.c(new dd7(str, hd7Var, m53Var8, i20, z11, i2, i19));
                }
                be beVar6 = be.e;
                int iHashCode6 = Long.hashCode(ra3Var.T);
                lu4 lu4VarD6 = x29.d(ra3Var, lu4VarC);
                qk5 qk5VarL6 = ra3Var.l();
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, beVar6);
                t58.e(m7a.Z, ra3Var, qk5VarL6);
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD6);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode6));
                ra3Var.p(true);
                z4 = z5;
                vvVar2 = vvVar3;
                lu4Var3 = lu4Var4;
            } else {
                ra3Var.U();
                vvVar2 = vvVar;
                i19 = i14;
                lu4Var3 = lu4Var2;
                i20 = i9;
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: f20
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i5a.a(str, lu4Var3, hd7Var, i20, z4, i2, i19, vvVar2, (ra3) obj, hv9.j(i4 | 1), i5);
                        return mm7.a;
                    }
                };
            }
        }
        i6 |= 24576;
        i9 = i;
        i11 = i5 & 32;
        if (i11 != 0) {
            if ((196608 & i4) == 0) {
                z2 = z;
                if (ra3Var.g(z2)) {
                    i12 = 131072;
                } else {
                    i12 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i6 |= i12;
            }
            if ((i4 & 1572864) == 0) {
                if (ra3Var.d(i2)) {
                    i22 = 1048576;
                } else {
                    i22 = 524288;
                }
                i6 |= i22;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
                i14 = i3;
            } else {
                i14 = i3;
                if ((i4 & 12582912) == 0) {
                    if (ra3Var.d(i14)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
            }
            i16 = i6 | 100663296;
            i17 = i5 & 512;
            if (i17 != 0) {
                i16 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zH = ra3Var.f(vvVar);
                } else {
                    zH = ra3Var.h(vvVar);
                }
                if (zH) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i16 |= i18;
            }
            if ((i16 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i16 & 1, z3)) {
                iu4Var = iu4.b;
                if (i24 != 0) {
                    lu4Var2 = iu4Var;
                }
                if (i8 != 0) {
                    i9 = 1;
                }
                if (i11 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i13 != 0) {
                    i21 = 1;
                } else {
                    i21 = i14;
                }
                if (i17 != 0) {
                    vvVar3 = null;
                } else {
                    vvVar3 = vvVar;
                }
                i3a.d(i21, i2);
                if (ra3Var.j(lk6.a) == null) {
                    e83.s();
                    return;
                }
                ra3Var.a0(357055103);
                ra3Var.p(false);
                m53Var = (m53) ra3Var.j(ol1.k);
                executor = (Executor) ra3Var.j(h20.a);
                if (executor != null) {
                    iu4Var2 = iu4Var;
                    lu4Var4 = lu4Var2;
                    str2 = str;
                    m53Var2 = m53Var;
                    ra3Var.a0(-1248455541);
                    ra3Var.p(false);
                } else {
                    iu4Var2 = iu4Var;
                    lu4Var4 = lu4Var2;
                    str2 = str;
                    m53Var2 = m53Var;
                    ra3Var.a0(-1248455541);
                    ra3Var.p(false);
                }
                if (vvVar3 != null) {
                    ra3Var.a0(357432497);
                    int i211 = i9;
                    i20 = i211;
                    i19 = i21;
                    lu4VarC = lu4Var4.c(iu4Var2).c(new c97(new nm(str2), hd7Var, (m53) ra3Var.j(ol1.k), null, i211, z5, i2, i21, vvVar3));
                    ra3Var.p(false);
                } else {
                    i19 = i21;
                    i20 = i9;
                    ra3Var.a0(358076243);
                    ra3Var.p(false);
                    m53 m53Var9 = m53Var2;
                    boolean z12 = z5;
                    z5 = z12;
                    lu4VarC = lu4Var4.c(new dd7(str, hd7Var, m53Var9, i20, z12, i2, i19));
                }
                be beVar7 = be.e;
                int iHashCode7 = Long.hashCode(ra3Var.T);
                lu4 lu4VarD7 = x29.d(ra3Var, lu4VarC);
                qk5 qk5VarL7 = ra3Var.l();
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, beVar7);
                t58.e(m7a.Z, ra3Var, qk5VarL7);
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD7);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode7));
                ra3Var.p(true);
                z4 = z5;
                vvVar2 = vvVar3;
                lu4Var3 = lu4Var4;
            } else {
                ra3Var.U();
                vvVar2 = vvVar;
                i19 = i14;
                lu4Var3 = lu4Var2;
                i20 = i9;
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: f20
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i5a.a(str, lu4Var3, hd7Var, i20, z4, i2, i19, vvVar2, (ra3) obj, hv9.j(i4 | 1), i5);
                        return mm7.a;
                    }
                };
            }
        }
        i6 |= 196608;
        z2 = z;
        if ((i4 & 1572864) == 0) {
            if (ra3Var.d(i2)) {
                i22 = 1048576;
            } else {
                i22 = 524288;
            }
            i6 |= i22;
        }
        i13 = i5 & 128;
        if (i13 != 0) {
            i6 |= 12582912;
            i14 = i3;
        } else {
            i14 = i3;
            if ((i4 & 12582912) == 0) {
                if (ra3Var.d(i14)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i6 |= i15;
            }
        }
        i16 = i6 | 100663296;
        i17 = i5 & 512;
        if (i17 != 0) {
            i16 = i6 | 905969664;
        } else if ((805306368 & i4) == 0) {
            if ((1073741824 & i4) == 0) {
                zH = ra3Var.f(vvVar);
            } else {
                zH = ra3Var.h(vvVar);
            }
            if (zH) {
                i18 = 536870912;
            } else {
                i18 = 268435456;
            }
            i16 |= i18;
        }
        if ((i16 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i16 & 1, z3)) {
            iu4Var = iu4.b;
            if (i24 != 0) {
                lu4Var2 = iu4Var;
            }
            if (i8 != 0) {
                i9 = 1;
            }
            if (i11 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i13 != 0) {
                i21 = 1;
            } else {
                i21 = i14;
            }
            if (i17 != 0) {
                vvVar3 = null;
            } else {
                vvVar3 = vvVar;
            }
            i3a.d(i21, i2);
            if (ra3Var.j(lk6.a) == null) {
                e83.s();
                return;
            }
            ra3Var.a0(357055103);
            ra3Var.p(false);
            m53Var = (m53) ra3Var.j(ol1.k);
            executor = (Executor) ra3Var.j(h20.a);
            if (executor != null) {
                iu4Var2 = iu4Var;
                lu4Var4 = lu4Var2;
                str2 = str;
                m53Var2 = m53Var;
                ra3Var.a0(-1248455541);
                ra3Var.p(false);
            } else {
                iu4Var2 = iu4Var;
                lu4Var4 = lu4Var2;
                str2 = str;
                m53Var2 = m53Var;
                ra3Var.a0(-1248455541);
                ra3Var.p(false);
            }
            if (vvVar3 != null) {
                ra3Var.a0(357432497);
                int i212 = i9;
                i20 = i212;
                i19 = i21;
                lu4VarC = lu4Var4.c(iu4Var2).c(new c97(new nm(str2), hd7Var, (m53) ra3Var.j(ol1.k), null, i212, z5, i2, i21, vvVar3));
                ra3Var.p(false);
            } else {
                i19 = i21;
                i20 = i9;
                ra3Var.a0(358076243);
                ra3Var.p(false);
                m53 m53Var10 = m53Var2;
                boolean z13 = z5;
                z5 = z13;
                lu4VarC = lu4Var4.c(new dd7(str, hd7Var, m53Var10, i20, z13, i2, i19));
            }
            be beVar8 = be.e;
            int iHashCode8 = Long.hashCode(ra3Var.T);
            lu4 lu4VarD8 = x29.d(ra3Var, lu4VarC);
            qk5 qk5VarL8 = ra3Var.l();
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, beVar8);
            t58.e(m7a.Z, ra3Var, qk5VarL8);
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD8);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode8));
            ra3Var.p(true);
            z4 = z5;
            vvVar2 = vvVar3;
            lu4Var3 = lu4Var4;
        } else {
            ra3Var.U();
            vvVar2 = vvVar;
            i19 = i14;
            lu4Var3 = lu4Var2;
            i20 = i9;
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: f20
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i5a.a(str, lu4Var3, hd7Var, i20, z4, i2, i19, vvVar2, (ra3) obj, hv9.j(i4 | 1), i5);
                    return mm7.a;
                }
            };
        }
    }

    public static jz2 b(aj5 aj5Var, tz2 tz2Var, String str, r06 r06Var, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            r06Var = null;
        }
        return new jz2(aj5Var, tz2Var, str, r06Var);
    }

    public static final float c(long j, float f, dc2 dc2Var) {
        float fC;
        long jB = kd7.b(j);
        if (ld7.a(jB, 4294967296L)) {
            if (dc2Var.o() <= 1.05d) {
                return dc2Var.k0(j);
            }
            fC = kd7.c(j) / kd7.c(dc2Var.s0(f));
        } else {
            if (!ld7.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = kd7.c(j);
        }
        return fC * f;
    }

    public static final void d(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(hw4.j(j)), i, i2, 33);
        }
    }

    public static final void e(Spannable spannable, long j, dc2 dc2Var, int i, int i2) {
        long jB = kd7.b(j);
        if (ld7.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(ln4.i(dc2Var.k0(j)), false), i, i2, 33);
        } else if (ld7.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(kd7.c(j)), i, i2, 33);
        }
    }

    public static final void f(Spannable spannable, kf4 kf4Var, int i, int i2) {
        if (kf4Var != null) {
            ArrayList arrayList = new ArrayList(ye1.r(kf4Var, 10));
            Iterator it = kf4Var.U.iterator();
            while (it.hasNext()) {
                arrayList.add(((jf4) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }
}
