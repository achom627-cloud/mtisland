package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hg1 {
    public static final i07 a = new i07(new gg1(0));

    public static final long a(fg1 fg1Var, long j) {
        long j2 = fg1Var.a;
        long j3 = fg1Var.U;
        long j4 = fg1Var.Q;
        long j5 = fg1Var.M;
        long j6 = fg1Var.q;
        if (ef1.d(j, j2)) {
            return fg1Var.b;
        }
        if (ef1.d(j, fg1Var.f)) {
            return fg1Var.g;
        }
        if (ef1.d(j, fg1Var.j)) {
            return fg1Var.k;
        }
        if (ef1.d(j, fg1Var.n)) {
            return fg1Var.o;
        }
        if (ef1.d(j, fg1Var.w)) {
            return fg1Var.x;
        }
        if (ef1.d(j, fg1Var.c)) {
            return fg1Var.d;
        }
        if (ef1.d(j, fg1Var.h)) {
            return fg1Var.i;
        }
        if (ef1.d(j, fg1Var.l)) {
            return fg1Var.m;
        }
        if (ef1.d(j, fg1Var.y)) {
            return fg1Var.z;
        }
        if (ef1.d(j, fg1Var.u)) {
            return fg1Var.v;
        }
        if (ef1.d(j, fg1Var.p)) {
            return j6;
        }
        if (ef1.d(j, fg1Var.r)) {
            return fg1Var.s;
        }
        if (ef1.d(j, fg1Var.D) || ef1.d(j, fg1Var.F) || ef1.d(j, fg1Var.G) || ef1.d(j, fg1Var.H) || ef1.d(j, fg1Var.I) || ef1.d(j, fg1Var.J) || ef1.d(j, fg1Var.E)) {
            return j6;
        }
        if (ef1.d(j, fg1Var.K) || ef1.d(j, fg1Var.L)) {
            return j5;
        }
        if (ef1.d(j, fg1Var.O) || ef1.d(j, fg1Var.P)) {
            return j4;
        }
        if (ef1.d(j, fg1Var.S) || ef1.d(j, fg1Var.T)) {
            return j3;
        }
        int i = ef1.k;
        return ef1.j;
    }

    public static final long b(long j, ra3 ra3Var) {
        ra3Var.a0(89374138);
        long jA = a(((hn4) ra3Var.j(jn4.a)).a, j);
        if (jA == 16) {
            jA = ((ef1) ra3Var.j(ao1.a)).a;
        }
        ra3Var.p(false);
        return jA;
    }

    public static fg1 c(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, int i, int i2) {
        int i3;
        long jD;
        long jD2 = (i & 1) != 0 ? hw4.d(208, 188, 255) : j;
        long jD3 = (i & 2) != 0 ? hw4.d(56, 30, 114) : j2;
        long jD4 = (i & 4) != 0 ? hw4.d(79, 55, 139) : j3;
        long jD5 = (i & 8) != 0 ? hw4.d(234, 221, 255) : j4;
        long jD6 = (i & 16) != 0 ? hw4.d(103, 80, 164) : j5;
        long jD7 = (i & 32) != 0 ? hw4.d(204, 194, 220) : j6;
        long jD8 = (i & 64) != 0 ? hw4.d(51, 45, 65) : j7;
        long jD9 = (i & 128) != 0 ? hw4.d(74, 68, 88) : j8;
        long jD10 = (i & 256) != 0 ? hw4.d(232, 222, 248) : j9;
        long jD11 = (i & 512) != 0 ? hw4.d(239, 184, 200) : j10;
        long jD12 = (i & 1024) != 0 ? hw4.d(73, 37, 50) : j11;
        long jD13 = (i & 2048) != 0 ? hw4.d(99, 59, 72) : j12;
        long jD14 = (i & 4096) != 0 ? hw4.d(255, 216, 228) : j13;
        long jD15 = (i & 8192) != 0 ? hw4.d(20, 18, 24) : j14;
        long jD16 = (i & 16384) != 0 ? hw4.d(230, 224, 233) : j15;
        long jD17 = (i & 32768) != 0 ? hw4.d(20, 18, 24) : j16;
        long jD18 = (65536 & i) != 0 ? hw4.d(230, 224, 233) : j17;
        long jD19 = (131072 & i) != 0 ? hw4.d(73, 69, 79) : j18;
        long jD20 = (262144 & i) != 0 ? hw4.d(202, 196, 208) : j19;
        long j45 = (524288 & i) != 0 ? jD2 : j20;
        long jD21 = (1048576 & i) != 0 ? hw4.d(230, 224, 233) : j21;
        long jD22 = (i & 2097152) != 0 ? hw4.d(50, 47, 53) : j22;
        long jD23 = hw4.d(242, 184, 181);
        long jD24 = hw4.d(96, 20, 16);
        long jD25 = hw4.d(140, 29, 24);
        long jD26 = hw4.d(249, 222, 220);
        long jD27 = (i & 67108864) != 0 ? hw4.d(147, 143, 153) : j23;
        long jD28 = (i & 134217728) != 0 ? hw4.d(73, 69, 79) : j24;
        long jD29 = (i & 268435456) != 0 ? hw4.d(0, 0, 0) : j25;
        long jD30 = (i & 536870912) != 0 ? hw4.d(59, 56, 62) : j26;
        long jD31 = (i & 1073741824) != 0 ? hw4.d(33, 31, 38) : j27;
        long jD32 = (i & Integer.MIN_VALUE) != 0 ? hw4.d(43, 41, 48) : j28;
        long jD33 = (i2 & 1) != 0 ? hw4.d(54, 52, 59) : j29;
        long jD34 = (i2 & 2) != 0 ? hw4.d(29, 27, 32) : j30;
        long jD35 = (i2 & 4) != 0 ? hw4.d(15, 13, 19) : j31;
        long jD36 = (i2 & 8) != 0 ? hw4.d(20, 18, 24) : j32;
        if ((i2 & 16) != 0) {
            i3 = 255;
            jD = hw4.d(234, 221, 255);
        } else {
            i3 = 255;
            jD = j33;
        }
        return new fg1(jD2, jD3, jD4, jD5, jD6, jD7, jD8, jD9, jD10, jD11, jD12, jD13, jD14, jD15, jD16, jD17, jD18, jD19, jD20, j45, jD21, jD22, jD23, jD24, jD25, jD26, jD27, jD28, jD29, jD30, jD36, jD31, jD32, jD33, jD34, jD35, jD, (i2 & 32) != 0 ? hw4.d(208, 188, i3) : j34, (i2 & 64) != 0 ? hw4.d(33, 0, 93) : j35, (i2 & 128) != 0 ? hw4.d(79, 55, 139) : j36, (i2 & 256) != 0 ? hw4.d(232, 222, 248) : j37, (i2 & 512) != 0 ? hw4.d(204, 194, 220) : j38, (i2 & 1024) != 0 ? hw4.d(29, 25, 43) : j39, (i2 & 2048) != 0 ? hw4.d(74, 68, 88) : j40, (i2 & 4096) != 0 ? hw4.d(255, 216, 228) : j41, (i2 & 8192) != 0 ? hw4.d(239, 184, 200) : j42, (i2 & 16384) != 0 ? hw4.d(49, 17, 29) : j43, (i2 & 32768) != 0 ? hw4.d(99, 59, 72) : j44);
    }

    public static final long d(fg1 fg1Var, int i) {
        if (i == 0) {
            return fg1Var.n;
        }
        if (i == 1) {
            return fg1Var.w;
        }
        if (i == 2) {
            return fg1Var.y;
        }
        if (i == 3) {
            return fg1Var.v;
        }
        if (i == 4) {
            return fg1Var.e;
        }
        if (i == 5) {
            return fg1Var.u;
        }
        if (i == 6) {
            return fg1Var.o;
        }
        if (i == 7) {
            return fg1Var.x;
        }
        if (i == 8) {
            return fg1Var.z;
        }
        if (i == 9) {
            return fg1Var.b;
        }
        if (i == 10) {
            return fg1Var.d;
        }
        if (i == 13) {
            return fg1Var.g;
        }
        if (i == 14) {
            return fg1Var.i;
        }
        if (i == 17) {
            return fg1Var.q;
        }
        if (i == 18) {
            return fg1Var.s;
        }
        if (i == 42) {
            return fg1Var.t;
        }
        if (i == 19) {
            return fg1Var.k;
        }
        if (i == 20) {
            return fg1Var.m;
        }
        if (i == 23) {
            return fg1Var.A;
        }
        if (i == 24) {
            return fg1Var.B;
        }
        if (i == 25) {
            return fg1Var.a;
        }
        if (i == 26) {
            return fg1Var.c;
        }
        if (i == 29) {
            return fg1Var.C;
        }
        if (i == 30) {
            return fg1Var.f;
        }
        if (i == 31) {
            return fg1Var.h;
        }
        if (i == 34) {
            return fg1Var.p;
        }
        if (i == 43) {
            return fg1Var.r;
        }
        if (i == 35) {
            return fg1Var.D;
        }
        if (i == 36) {
            return fg1Var.F;
        }
        if (i == 37) {
            return fg1Var.G;
        }
        if (i == 38) {
            return fg1Var.H;
        }
        if (i == 39) {
            return fg1Var.I;
        }
        if (i == 40) {
            return fg1Var.J;
        }
        if (i == 41) {
            return fg1Var.E;
        }
        if (i == 44) {
            return fg1Var.j;
        }
        if (i == 45) {
            return fg1Var.l;
        }
        if (i == 27) {
            return fg1Var.K;
        }
        if (i == 28) {
            return fg1Var.L;
        }
        if (i == 11) {
            return fg1Var.M;
        }
        if (i == 12) {
            return fg1Var.N;
        }
        if (i == 32) {
            return fg1Var.O;
        }
        if (i == 33) {
            return fg1Var.P;
        }
        if (i == 15) {
            return fg1Var.Q;
        }
        if (i == 16) {
            return fg1Var.R;
        }
        if (i == 46) {
            return fg1Var.S;
        }
        if (i == 47) {
            return fg1Var.T;
        }
        if (i == 21) {
            return fg1Var.U;
        }
        return i == 22 ? fg1Var.V : ef1.j;
    }

    public static final long e(int i, ra3 ra3Var) {
        return d(((hn4) ra3Var.j(jn4.a)).a, i);
    }

    public static fg1 f(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, int i, int i2) {
        long jD = (i & 1) != 0 ? hw4.d(103, 80, 164) : j;
        long jD2 = (i & 2) != 0 ? hw4.d(255, 255, 255) : j2;
        long jD3 = (i & 4) != 0 ? hw4.d(234, 221, 255) : j3;
        long jD4 = (i & 8) != 0 ? hw4.d(33, 0, 93) : j4;
        long jD5 = (i & 16) != 0 ? hw4.d(208, 188, 255) : j5;
        long jD6 = (i & 32) != 0 ? hw4.d(98, 91, 113) : j6;
        long jD7 = (i & 64) != 0 ? hw4.d(255, 255, 255) : j7;
        long jD8 = (i & 128) != 0 ? hw4.d(232, 222, 248) : j8;
        long jD9 = (i & 256) != 0 ? hw4.d(29, 25, 43) : j9;
        long jD10 = (i & 512) != 0 ? hw4.d(125, 82, 96) : j10;
        long jD11 = (i & 1024) != 0 ? hw4.d(255, 255, 255) : j11;
        long jD12 = (i & 2048) != 0 ? hw4.d(255, 216, 228) : j12;
        long jD13 = (i & 4096) != 0 ? hw4.d(49, 17, 29) : j13;
        long jD14 = (i & 8192) != 0 ? hw4.d(254, 247, 255) : j14;
        long jD15 = (i & 16384) != 0 ? hw4.d(29, 27, 32) : j15;
        long jD16 = (i & 32768) != 0 ? hw4.d(254, 247, 255) : j16;
        long jD17 = (i & ShadeBlockUserService.DISABLE_EXPAND) != 0 ? hw4.d(29, 27, 32) : j17;
        long jD18 = (131072 & i) != 0 ? hw4.d(231, 224, 236) : j18;
        long jD19 = (262144 & i) != 0 ? hw4.d(73, 69, 79) : j19;
        long j45 = (524288 & i) != 0 ? jD : j20;
        long jD20 = (1048576 & i) != 0 ? hw4.d(50, 47, 53) : j21;
        long jD21 = (2097152 & i) != 0 ? hw4.d(245, 239, 247) : j22;
        long jD22 = hw4.d(179, 38, 30);
        long j46 = jD4;
        long j47 = jD6;
        long j48 = jD8;
        long j49 = jD10;
        long j50 = jD11;
        long j51 = jD13;
        long j52 = jD14;
        long j53 = jD16;
        long j54 = jD17;
        long j55 = jD18;
        long j56 = j45;
        long j57 = jD20;
        long jD23 = hw4.d(255, 255, 255);
        long jD24 = hw4.d(249, 222, 220);
        long jD25 = hw4.d(65, 14, 11);
        long jD26 = (67108864 & i) != 0 ? hw4.d(121, 116, 126) : j23;
        long jD27 = (134217728 & i) != 0 ? hw4.d(202, 196, 208) : j24;
        long jD28 = (268435456 & i) != 0 ? hw4.d(0, 0, 0) : j25;
        long jD29 = (536870912 & i) != 0 ? hw4.d(254, 247, 255) : j26;
        long jD30 = (1073741824 & i) != 0 ? hw4.d(243, 237, 247) : j27;
        long jD31 = (i & Integer.MIN_VALUE) != 0 ? hw4.d(236, 230, 240) : j28;
        long jD32 = (i2 & 1) != 0 ? hw4.d(230, 224, 233) : j29;
        long jD33 = (i2 & 2) != 0 ? hw4.d(247, 242, 250) : j30;
        long jD34 = (i2 & 4) != 0 ? hw4.d(255, 255, 255) : j31;
        return new fg1(jD, jD2, jD3, j46, jD5, j47, jD7, j48, jD9, j49, j50, jD12, j51, j52, jD15, j53, j54, j55, jD19, j56, j57, jD21, jD22, jD23, jD24, jD25, jD26, jD27, jD28, jD29, (i2 & 8) != 0 ? hw4.d(222, 216, 225) : j32, jD30, jD31, jD32, jD33, jD34, (i2 & 16) != 0 ? hw4.d(234, 221, 255) : j33, (i2 & 32) != 0 ? hw4.d(208, 188, 255) : j34, (i2 & 64) != 0 ? hw4.d(33, 0, 93) : j35, (i2 & 128) != 0 ? hw4.d(79, 55, 139) : j36, (i2 & 256) != 0 ? hw4.d(232, 222, 248) : j37, (i2 & 512) != 0 ? hw4.d(204, 194, 220) : j38, (i2 & 1024) != 0 ? hw4.d(29, 25, 43) : j39, (i2 & 2048) != 0 ? hw4.d(74, 68, 88) : j40, (i2 & 4096) != 0 ? hw4.d(255, 216, 228) : j41, (i2 & 8192) != 0 ? hw4.d(239, 184, 200) : j42, (i2 & 16384) != 0 ? hw4.d(49, 17, 29) : j43, (i2 & 32768) != 0 ? hw4.d(99, 59, 72) : j44);
    }
}
