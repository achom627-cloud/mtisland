package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class cn2 implements dc1, y87, k70, i53, zo1, tr2, jh7, d28, zi1, fm2 {
    public static volatile cn2 X;
    public final /* synthetic */ int U;
    public static final cn2 V = new cn2(1);
    public static final Object W = new Object();
    public static final cn2 Y = new cn2(3);
    public static final cn2 Z = new cn2(4);
    public static final cn2 a0 = new cn2(5);
    public static final cn2 b0 = new cn2(6);
    public static final cn2 c0 = new cn2(7);
    public static final cn2 d0 = new cn2(8);

    public cn2() {
        this.U = 2;
        new ConcurrentHashMap();
    }

    public static final f88 A(Object obj) {
        f78 f78Var = (f78) obj;
        f88 f88Var = f78Var.zzc;
        if (f88Var != f88.f) {
            return f88Var;
        }
        f88 f88Var2 = new f88(0, new int[8], new Object[8], true);
        f78Var.zzc = f88Var2;
        return f88Var2;
    }

    public static final gb1 h(cn2 cn2Var, String str) {
        gb1 gb1Var = new gb1(str);
        gb1.d.put(str, gb1Var);
        return gb1Var;
    }

    public static final void i(eu euVar) {
        ts8 ts8Var = eu.h;
        if (eu.i == null) {
            eu.i = new eu();
            du duVar = new du("Okio Watchdog");
            duVar.setDaemon(true);
            duVar.start();
        }
        long jNanoTime = System.nanoTime();
        long j = euVar.c;
        boolean z = euVar.a;
        if (j != 0 && z) {
            euVar.g = Math.min(j, euVar.c() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            euVar.g = jNanoTime + j;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            euVar.g = euVar.c();
        }
        ts8 ts8Var2 = eu.h;
        int i = ts8Var2.b + 1;
        ts8Var2.b = i;
        eu[] euVarArr = (eu[]) ts8Var2.c;
        if (i == euVarArr.length) {
            eu[] euVarArr2 = new eu[i * 2];
            bt.o(0, 0, 14, euVarArr, euVarArr2);
            ts8Var2.c = euVarArr2;
        }
        ts8Var2.h(i, euVar);
        if (euVar.f == 1) {
            eu.k.signal();
        }
    }

    public static final float k(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f6 = fArr[fArr.length - 1];
            float f7 = fArr2[fArr.length - 1];
            if (f6 == 0.0f) {
                return 0.0f;
            }
            return (f7 / f6) * f;
        }
        if (i2 == -1) {
            float f8 = fArr[0];
            f4 = fArr2[0];
            f5 = f8;
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            float f9 = fArr[i2];
            float f10 = fArr[i];
            f2 = fArr2[i2];
            f3 = f9;
            f4 = fArr2[i];
            f5 = f10;
        }
        return (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2) * fSignum;
    }

    public static final int l(int i) {
        int i2 = q27.i;
        int i3 = i - 1;
        int i4 = i3 | (i3 >>> 1);
        int i5 = i4 | (i4 >>> 2);
        int i6 = i5 | (i5 >>> 4);
        int i7 = i6 | (i6 >>> 8);
        int i8 = i7 | (i7 >>> 16);
        if (i8 < 4) {
            return 4;
        }
        return i8 + 1;
    }

    public static eu m() throws InterruptedException {
        ts8 ts8Var = eu.h;
        eu euVar = ((eu[]) ts8Var.c)[1];
        if (euVar == null) {
            long jNanoTime = System.nanoTime();
            eu.k.await(eu.l, TimeUnit.MILLISECONDS);
            if (((eu[]) ts8Var.c)[1] != null || System.nanoTime() - jNanoTime < eu.m) {
                return null;
            }
            return eu.i;
        }
        long jNanoTime2 = euVar.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            eu.k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        ts8Var.l(euVar);
        euVar.e = 2;
        return euVar;
    }

    public static ma7 n(long j, long j2, long j3, long j4, long j5, long j6, long j7, ra3 ra3Var, int i) {
        long j8 = (i & 1) != 0 ? ef1.j : j;
        long j9 = (i & 2) != 0 ? ef1.j : j2;
        long j10 = ef1.j;
        return s(((hn4) ra3Var.j(jn4.a)).a, (bd7) ra3Var.j(cd7.a)).a(j8, j9, j10, j10, j3, j4, j10, j10, j10, j10, null, j5, j6, j7, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10, j10);
    }

    public static re5 q(int i, int i2, se5 se5Var, te5 te5Var, ue5 ue5Var, ve5 ve5Var, fa6 fa6Var, Size size, String str) {
        fa6 fa6Var2 = fa6.Z;
        fa6 fa6Var3 = (i2 & 8) != 0 ? fa6Var2 : fa6Var;
        se5 se5Var2 = (i2 & 64) != 0 ? null : se5Var;
        ue5 ue5Var2 = (i2 & 128) != 0 ? null : ue5Var;
        ve5 ve5Var2 = (i2 & 256) != 0 ? null : ve5Var;
        size.getClass();
        fa6 fa6Var4 = fa6.b0;
        kr2 kr2Var = kr2.U;
        if (fa6Var3 == fa6Var4 || fa6Var3 == fa6.a0 || ((fa6Var3 == fa6.d0 || fa6Var3 == fa6.e0) && Build.VERSION.SDK_INT >= 35)) {
            return new pe5(size, i, str, fa6Var3, te5Var, se5Var2, ue5Var2, ve5Var2, kr2Var);
        }
        if (fa6Var3 == fa6Var2) {
            return new qe5(size, i, str, te5Var, se5Var2, ue5Var2, ve5Var2, kr2Var);
        }
        ev2.r("Check failed.");
        return null;
    }

    public static ic0 r(String str) {
        if (str.length() % 2 != 0) {
            ev2.g("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (by9.a(str.charAt(i2 + 1)) + (by9.a(str.charAt(i2)) << 4));
        }
        return new ic0(bArr);
    }

    public static ma7 s(fg1 fg1Var, bd7 bd7Var) {
        ma7 ma7Var = fg1Var.g0;
        if (ma7Var == null) {
            ma7 ma7Var2 = new ma7(hg1.d(fg1Var, 17), hg1.d(fg1Var, 17), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 17), hg1.d(fg1Var, 38), hg1.d(fg1Var, 38), hg1.d(fg1Var, 38), hg1.d(fg1Var, 38), hg1.d(fg1Var, 25), hg1.d(fg1Var, 1), bd7Var, hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 1), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 1), hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 1), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 1), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 18)), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 18)), hg1.d(fg1Var, 18));
            fg1Var.g0 = ma7Var2;
            return ma7Var2;
        }
        if (oz3.d(ma7Var.k, bd7Var)) {
            return ma7Var;
        }
        ma7 ma7VarA = ma7Var.a(ma7Var.a, ma7Var.b, ma7Var.c, ma7Var.d, ma7Var.e, ma7Var.f, ma7Var.g, ma7Var.h, ma7Var.i, ma7Var.j, bd7Var, ma7Var.l, ma7Var.m, ma7Var.n, ma7Var.o, ma7Var.p, ma7Var.q, ma7Var.r, ma7Var.s, ma7Var.t, ma7Var.u, ma7Var.v, ma7Var.w, ma7Var.x, ma7Var.y, ma7Var.z, ma7Var.A, ma7Var.B, ma7Var.C, ma7Var.D, ma7Var.E, ma7Var.F, ma7Var.G, ma7Var.H, ma7Var.I, ma7Var.J, ma7Var.K, ma7Var.L, ma7Var.M, ma7Var.N, ma7Var.O, ma7Var.P, ma7Var.Q);
        fg1Var.g0 = ma7VarA;
        return ma7VarA;
    }

    public static String t(StringBuilder sb) {
        int length = sb.length();
        if (length == 0) {
            ev2.r("StringBuilder must not be empty");
            return null;
        }
        int iCharAt = (sb.charAt(0) << 18) + ((length >= 2 ? sb.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? sb.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb.charAt(3) : (char) 0);
        char c = (char) ((iCharAt >> 16) & 255);
        char c2 = (char) ((iCharAt >> 8) & 255);
        char c3 = (char) (iCharAt & 255);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c);
        if (length >= 2) {
            sb2.append(c2);
        }
        if (length >= 3) {
            sb2.append(c3);
        }
        return sb2.toString();
    }

    public static ic0 u(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(fa1.a);
        bytes.getClass();
        ic0 ic0Var = new ic0(bytes);
        ic0Var.W = str;
        return ic0Var;
    }

    public static ic0 w(byte[] bArr) {
        int length = bArr.length;
        fy9.b(bArr.length, 0L, length);
        return new ic0(bt.q(bArr, 0, length));
    }

    public static boolean z(int i, vz vzVar, Object obj) throws l78 {
        s68 s68Var = (s68) vzVar.e;
        int i2 = vzVar.b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            vzVar.q0(0);
            ((f88) obj).c(i3 << 3, Long.valueOf(s68Var.m()));
            return true;
        }
        if (i4 == 1) {
            vzVar.q0(1);
            ((f88) obj).c((i3 << 3) | 1, Long.valueOf(s68Var.o()));
            return true;
        }
        if (i4 == 2) {
            ((f88) obj).c((i3 << 3) | 2, vzVar.y0());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                b66.p("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 != 5) {
                b66.n();
                return false;
            }
            vzVar.q0(5);
            ((f88) obj).c(5 | (i3 << 3), Integer.valueOf(s68Var.p()));
            return true;
        }
        f88 f88Var = new f88(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i + 1;
        if (i6 >= 100) {
            b66.p("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (vzVar.w0() != Integer.MAX_VALUE && z(i6, vzVar, f88Var)) {
        }
        if ((i5 | 4) != vzVar.b) {
            b66.p("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (f88Var.e) {
            f88Var.e = false;
        }
        ((f88) obj).c(i5 | 3, f88Var);
        return true;
    }

    @Override // defpackage.e28
    public Object a() {
        return new wd1(27);
    }

    @Override // defpackage.y87
    public Map b(c56 c56Var) {
        return lr2.U;
    }

    @Override // defpackage.k70
    public long c(vz vzVar, int i) {
        return ((sc7) vzVar.e).j(i);
    }

    public void d(boolean z, boolean z2, nx4 nx4Var, lu4 lu4Var, ma7 ma7Var, mo6 mo6Var, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        long j;
        ra3Var.c0(-818661242);
        int i2 = i | (ra3Var.g(z) ? 4 : 2) | (ra3Var.g(z2) ? 32 : 16) | (ra3Var.f(nx4Var) ? 256 : 128) | (ra3Var.f(ma7Var) ? 16384 : 8192) | (ra3Var.f(mo6Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var.R(i2 & 1, (38347923 & i2) != 38347922)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            boolean zBooleanValue = ((Boolean) j0a.a(nx4Var, ra3Var, (i2 >> 6) & 14).getValue()).booleanValue();
            if (!z) {
                j = ma7Var.g;
            } else if (z2) {
                j = ma7Var.h;
            } else {
                j = zBooleanValue ? ma7Var.e : ma7Var.f;
            }
            qp5 qp5Var = new qp5(19, mo6Var, new oa7(new r84(0, 4, qz6.class, at6.b(j, ox8.d(4, ra3Var), null, ra3Var, 0, 12), "value", "getValue()Ljava/lang/Object;")));
            lu4Var2 = lu4Var;
            o70.a(d79.c(lu4Var2, qp5Var).c(new su3(z, z2, nx4Var, ma7Var, mo6Var)), ra3Var, 0);
        } else {
            lu4Var2 = lu4Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rr6(this, z, z2, nx4Var, lu4Var2, ma7Var, mo6Var, i);
        }
    }

    @Override // defpackage.zo1
    public long e(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        int i = pb6.a;
        return jFloatToRawIntBits;
    }

    @Override // defpackage.fm2
    public em2 f(Context context, String str, dm2 dm2Var) {
        em2 em2Var = new em2();
        int iE = dm2Var.e(context, str);
        em2Var.a = iE;
        if (iE != 0) {
            em2Var.c = -1;
            return em2Var;
        }
        int iD = dm2Var.d(context, str, true);
        em2Var.b = iD;
        if (iD != 0) {
            em2Var.c = 1;
        }
        return em2Var;
    }

    public void g(final String str, final n93 n93Var, final boolean z, final boolean z2, final b66 b66Var, final nx4 nx4Var, final n93 n93Var2, n93 n93Var3, mo6 mo6Var, final ma7 ma7Var, wf5 wf5Var, n93 n93Var4, ra3 ra3Var, final int i, final int i2, final int i3) {
        int i4;
        boolean z3;
        Object obj;
        n93 n93Var5;
        int i5;
        n93 n93Var6;
        int i6;
        int i7;
        int i8;
        mo6 mo6Var2;
        final wf5 wf5Var2;
        final n93 n93Var7;
        final mo6 mo6Var3;
        final n93 n93Var8;
        mo6 mo6VarB;
        wf5 wf5Var3;
        mo6 mo6Var4;
        n93 n93VarC;
        n93 n93Var9;
        ra3Var.c0(1806980801);
        if ((i & 6) == 0) {
            i4 = (ra3Var.f(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= ra3Var.h(n93Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z3 = z;
            i4 |= ra3Var.g(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        if ((i & 3072) == 0) {
            i4 |= ra3Var.g(z2) ? 2048 : 1024;
        }
        int i9 = 8192;
        if ((i & 24576) == 0) {
            obj = b66Var;
            i4 |= ra3Var.f(obj) ? 16384 : 8192;
        } else {
            obj = b66Var;
        }
        if ((i & 196608) == 0) {
            i4 |= ra3Var.f(nx4Var) ? 131072 : 65536;
        }
        int i10 = 524288;
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i4 |= ra3Var.g(false) ? 1048576 : 524288;
        }
        if ((i3 & 128) != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i4 |= ra3Var.h(null) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            n93Var5 = n93Var2;
            i4 |= ra3Var.h(n93Var5) ? 67108864 : 33554432;
        } else {
            n93Var5 = n93Var2;
        }
        if ((i3 & 512) != 0) {
            i4 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i4 |= ra3Var.h(null) ? 536870912 : 268435456;
        }
        if ((i3 & 1024) != 0) {
            i5 = i2 | 6;
        } else {
            i5 = i2 | (ra3Var.h(null) ? 4 : 2);
        }
        int i11 = i3 & 2048;
        if (i11 != 0) {
            i6 = i5 | 48;
            n93Var6 = n93Var3;
        } else {
            n93Var6 = n93Var3;
            i6 = i5 | (ra3Var.h(n93Var6) ? 32 : 16);
        }
        if ((i3 & 4096) != 0) {
            i7 = i6 | 384;
        } else {
            i7 = i6 | (ra3Var.h(null) ? 256 : 128);
        }
        if ((i3 & 8192) != 0) {
            i8 = i7 | 3072;
        } else {
            i8 = i7 | (ra3Var.h(null) ? 2048 : 1024);
        }
        if ((i3 & 16384) == 0) {
            mo6Var2 = mo6Var;
            if (ra3Var.f(mo6Var2)) {
                i9 = 16384;
            }
        } else {
            mo6Var2 = mo6Var;
        }
        int i12 = i8 | i9 | (ra3Var.f(ma7Var) ? 131072 : 65536);
        if ((i2 & 1572864) == 0) {
            if ((i3 & ShadeBlockUserService.DISABLE_EXPAND) == 0 && ra3Var.f(wf5Var)) {
                i10 = 1048576;
            }
            i12 |= i10;
        }
        int i13 = i3 & 131072;
        if (i13 != 0) {
            i12 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            i12 |= ra3Var.h(n93Var4) ? 8388608 : 4194304;
        }
        int i14 = i4;
        if (ra3Var.R(i14 & 1, ((i4 & 306783379) == 306783378 && (38347923 & i12) == 38347922) ? false : true)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                if (i11 != 0) {
                    n93Var6 = null;
                }
                if ((i3 & 16384) != 0) {
                    mo6VarB = vp6.b(5, ra3Var);
                    i12 &= -57345;
                } else {
                    mo6VarB = mo6Var2;
                }
                if ((i3 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                    wf5Var3 = new wf5(16.0f, 16.0f, 16.0f, 16.0f);
                    i12 = (-3670017) & i12;
                } else {
                    wf5Var3 = wf5Var;
                }
                if (i13 != 0) {
                    mo6Var4 = mo6VarB;
                    n93VarC = i29.c(417908150, new vu6(z3, false, (Object) nx4Var, (Object) ma7Var, (Object) mo6Var4, 2), ra3Var);
                } else {
                    mo6Var4 = mo6VarB;
                    n93VarC = n93Var4;
                }
                n93Var9 = n93Var6;
                wf5Var2 = wf5Var3;
            } else {
                ra3Var.U();
                if ((i3 & 16384) != 0) {
                    i12 &= -57345;
                }
                if ((i3 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                    i12 &= -3670017;
                }
                wf5Var2 = wf5Var;
                n93VarC = n93Var4;
                n93Var9 = n93Var6;
                mo6Var4 = mo6Var2;
            }
            ra3Var.q();
            boolean z4 = ((i14 & 14) == 4) | ((i14 & 57344) == 16384);
            Object objO = ra3Var.O();
            if (z4 || objO == wk1.a) {
                nm nmVar = new nm(str);
                obj.getClass();
                objO = new vh7(nmVar, r95.a);
                ra3Var.k0(objO);
            }
            String str2 = ((vh7) objO).a.V;
            int i15 = i12;
            ab7 ab7Var = new ab7();
            ra3Var.a0(-1353189719);
            ra3Var.p(false);
            int i16 = i14 >> 12;
            int i17 = i15 << 18;
            m9a.a(str2, n93Var, ab7Var, null, n93Var5, n93Var9, z2, z, nx4Var, wf5Var2, ma7Var, n93VarC, ra3Var, (i14 & 112) | (i16 & 57344) | (i16 & 458752) | (i17 & 3670016) | (i17 & 29360128) | (i17 & 234881024) | (i17 & 1879048192), (57344 & (i15 >> 6)) | ((i14 >> 9) & 14) | ((i14 >> 3) & 112) | (i16 & 896) | ((i14 >> 6) & 7168) | (i15 & 458752) | ((i15 >> 3) & 3670016));
            n93Var7 = n93Var9;
            n93Var8 = n93VarC;
            mo6Var3 = mo6Var4;
        } else {
            ra3Var.U();
            wf5Var2 = wf5Var;
            n93Var7 = n93Var6;
            mo6Var3 = mo6Var2;
            n93Var8 = n93Var4;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: na7
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    this.U.g(str, n93Var, z, z2, b66Var, nx4Var, n93Var2, n93Var7, mo6Var3, ma7Var, wf5Var2, n93Var8, (ra3) obj2, iJ, iJ2, i3);
                    return mm7.a;
                }
            };
        }
    }

    @Override // defpackage.zi1
    public Object j(d66 d66Var) {
        return new x69((ht4) d66Var.b(ht4.class));
    }

    @Override // defpackage.tr2
    public void o(xr2 xr2Var) {
        boolean z;
        String str = xr2Var.a;
        StringBuilder sb = xr2Var.c;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            z = true;
            if (!xr2Var.b()) {
                break;
            }
            char cA = xr2Var.a();
            if (cA >= ' ' && cA <= '?') {
                sb2.append(cA);
            } else {
                if (cA < '@' || cA > '^') {
                    l3a.c(cA);
                    throw null;
                }
                sb2.append((char) (cA - '@'));
            }
            xr2Var.d++;
            if (sb2.length() >= 4) {
                sb.append(t(sb2));
                sb2.delete(0, 4);
                if (l3a.h(str, xr2Var.d, 4) != 4) {
                    xr2Var.e = 0;
                    break;
                }
            }
        }
        sb2.append((char) 31);
        try {
            int length = sb2.length();
            if (length == 0) {
                xr2Var.e = 0;
                return;
            }
            if (length == 1) {
                xr2Var.c(sb.length());
                int length2 = xr2Var.f.b - sb.length();
                int length3 = (str.length() - xr2Var.g) - xr2Var.d;
                if (length3 > length2) {
                    xr2Var.c(sb.length() + 1);
                    length2 = xr2Var.f.b - sb.length();
                }
                if (length3 <= length2 && length2 <= 2) {
                    xr2Var.e = 0;
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i = length - 1;
            String strT = t(sb2);
            if (xr2Var.b() || i > 2) {
                z = false;
            }
            if (i <= 2) {
                xr2Var.c(sb.length() + i);
                if (xr2Var.f.b - sb.length() >= 3) {
                    xr2Var.c(sb.length() + strT.length());
                    z = false;
                }
            }
            if (z) {
                xr2Var.f = null;
                xr2Var.d -= i;
            } else {
                sb.append(strT);
            }
            xr2Var.e = 0;
        } catch (Throwable th) {
            xr2Var.e = 0;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dc1
    public void p(cn3 cn3Var, e67 e67Var) throws w0 {
        dc9 dc9Var;
        nn1 nn1Var;
        o93 o93Var = (o93) e67Var;
        cn3Var.getClass();
        nn1 nn1Var2 = new nn1("ObservableContent", 3);
        ho3 ho3Var = cn3Var.X;
        nn1 nn1Var3 = ho3.m;
        ArrayList arrayList = ho3Var.a;
        nn1Var3.getClass();
        rp1 rp1Var = null;
        if (!ho3Var.e(nn1Var2)) {
            int iC = ho3Var.c(nn1Var3);
            if (iC == -1) {
                throw new w0("Phase " + nn1Var3 + " was not registered for this pipeline", 2);
            }
            int i = iC + 1;
            int i2 = qz8.i(arrayList);
            if (i <= i2) {
                while (true) {
                    Object obj = arrayList.get(i);
                    fl5 fl5Var = obj instanceof fl5 ? (fl5) obj : null;
                    if (fl5Var != null && (dc9Var = fl5Var.b) != null) {
                        nl5 nl5Var = dc9Var instanceof nl5 ? (nl5) dc9Var : null;
                        if (nl5Var != null && (nn1Var = nl5Var.b) != null && nn1Var == nn1Var3) {
                            iC = i;
                        }
                        if (i == i2) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        break;
                    }
                }
            }
            arrayList.add(iC + 1, new fl5(nn1Var2, new nl5(nn1Var3)));
        }
        ho3Var.f(nn1Var2, new s8(o93Var, rp1Var, 0));
    }

    public String toString() {
        switch (this.U) {
            case 3:
                return "{}";
            default:
                return super.toString();
        }
    }

    public synchronized gb1 v(String str) {
        gb1 gb1Var;
        String strConcat;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = gb1.d;
            gb1Var = (gb1) linkedHashMap.get(str);
            if (gb1Var == null) {
                if (y27.t(str, "TLS_", false)) {
                    strConcat = "SSL_".concat(str.substring(4));
                } else {
                    strConcat = y27.t(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
                }
                gb1Var = (gb1) linkedHashMap.get(strConcat);
                if (gb1Var == null) {
                    gb1Var = new gb1(str);
                }
                linkedHashMap.put(str, gb1Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return gb1Var;
    }

    public void x(Context context, kp9 kp9Var) {
        try {
            context.unbindService(kp9Var);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    public boolean y(Context context, String str, Intent intent, kp9 kp9Var, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((j08.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (executor == null) {
            executor = null;
        }
        return executor != null ? context.bindService(intent, 4225, executor, kp9Var) : context.bindService(intent, kp9Var, 4225);
    }

    public cn2(xr xrVar) {
        this.U = 27;
    }

    public /* synthetic */ cn2(int i) {
        this.U = i;
    }
}
