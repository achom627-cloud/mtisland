package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vd6 {
    public final os4 A;
    public final String a;
    public final boolean b;
    public final int c;
    public final int d;
    public final qd6 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public final float k;
    public boolean l;
    public final int m;
    public vr4 n;
    public float o;
    public final lt0 p;
    public boolean q;
    public mt0 r;
    public bx2 s;
    public final boolean t;
    public final te1 u;
    public final is4 v;
    public final boolean w;
    public boolean x;
    public final boolean y;
    public final yj0 z;

    public /* synthetic */ vd6(String str, boolean z, int i, int i2, qd6 qd6Var, int i3, int i4, int i5, int i6, float f, float f2, boolean z2, int i7, vr4 vr4Var, float f3, lt0 lt0Var, boolean z3, mt0 mt0Var, bx2 bx2Var, boolean z4, te1 te1Var, is4 is4Var, boolean z5, boolean z6, boolean z7, int i8) {
        this((i8 & 1) != 0 ? "" : str, (i8 & 2) != 0 ? false : z, (i8 & 4) != 0 ? 0 : i, (i8 & 8) != 0 ? 0 : i2, (i8 & 16) != 0 ? qd6.U : qd6Var, (i8 & 32) != 0 ? 0 : i3, (i8 & 64) != 0 ? 0 : i4, (i8 & 128) != 0 ? 0 : i5, (i8 & 256) != 0 ? 0 : i6, (i8 & 512) != 0 ? 0.0f : f, (i8 & 1024) != 0 ? 0.0f : f2, (i8 & 2048) != 0 ? false : z2, (i8 & 4096) != 0 ? 0 : i7, (i8 & 8192) != 0 ? vr4.U : vr4Var, (i8 & 16384) != 0 ? 1.0f : f3, (32768 & i8) != 0 ? lt0.U : lt0Var, (65536 & i8) != 0 ? false : z3, (131072 & i8) != 0 ? mt0.U : mt0Var, (262144 & i8) != 0 ? bx2.U : bx2Var, (524288 & i8) != 0 ? false : z4, (1048576 & i8) != 0 ? te1.W : te1Var, (2097152 & i8) != 0 ? is4.MODERATE : is4Var, (4194304 & i8) != 0 ? false : z5, (8388608 & i8) != 0 ? false : z6, (i8 & 16777216) != 0 ? false : z7, yj0.U, os4.U);
    }

    public static vd6 b(vd6 vd6Var, String str, boolean z, int i, int i2, qd6 qd6Var, int i3, int i4, int i5, int i6, float f, float f2, boolean z2, int i7, vr4 vr4Var, float f3, lt0 lt0Var, boolean z3, mt0 mt0Var, bx2 bx2Var, boolean z4, te1 te1Var, is4 is4Var, boolean z5, boolean z6, boolean z7, yj0 yj0Var, os4 os4Var, int i8) {
        String str2 = (i8 & 1) != 0 ? vd6Var.a : str;
        boolean z8 = (i8 & 2) != 0 ? vd6Var.b : z;
        int i9 = (i8 & 4) != 0 ? vd6Var.c : i;
        int i10 = (i8 & 8) != 0 ? vd6Var.d : i2;
        qd6 qd6Var2 = (i8 & 16) != 0 ? vd6Var.e : qd6Var;
        int i11 = (i8 & 32) != 0 ? vd6Var.f : i3;
        int i12 = (i8 & 64) != 0 ? vd6Var.g : i4;
        int i13 = (i8 & 128) != 0 ? vd6Var.h : i5;
        int i14 = (i8 & 256) != 0 ? vd6Var.i : i6;
        float f4 = (i8 & 512) != 0 ? vd6Var.j : f;
        float f5 = (i8 & 1024) != 0 ? vd6Var.k : f2;
        boolean z9 = (i8 & 2048) != 0 ? vd6Var.l : z2;
        int i15 = (i8 & 4096) != 0 ? vd6Var.m : i7;
        vr4 vr4Var2 = (i8 & 8192) != 0 ? vd6Var.n : vr4Var;
        String str3 = str2;
        float f6 = (i8 & 16384) != 0 ? vd6Var.o : f3;
        lt0 lt0Var2 = (i8 & 32768) != 0 ? vd6Var.p : lt0Var;
        boolean z10 = (i8 & ShadeBlockUserService.DISABLE_EXPAND) != 0 ? vd6Var.q : z3;
        mt0 mt0Var2 = (i8 & 131072) != 0 ? vd6Var.r : mt0Var;
        bx2 bx2Var2 = (i8 & 262144) != 0 ? vd6Var.s : bx2Var;
        boolean z11 = (i8 & 524288) != 0 ? vd6Var.t : z4;
        te1 te1Var2 = (i8 & 1048576) != 0 ? vd6Var.u : te1Var;
        is4 is4Var2 = (i8 & 2097152) != 0 ? vd6Var.v : is4Var;
        boolean z12 = (i8 & 4194304) != 0 ? vd6Var.w : z5;
        boolean z13 = (i8 & 8388608) != 0 ? vd6Var.x : z6;
        boolean z14 = (i8 & 16777216) != 0 ? vd6Var.y : z7;
        yj0 yj0Var2 = (i8 & 33554432) != 0 ? vd6Var.z : yj0Var;
        os4 os4Var2 = (i8 & 67108864) != 0 ? vd6Var.A : os4Var;
        vd6Var.getClass();
        str3.getClass();
        qd6Var2.getClass();
        vr4Var2.getClass();
        lt0Var2.getClass();
        mt0Var2.getClass();
        bx2Var2.getClass();
        te1Var2.getClass();
        is4Var2.getClass();
        yj0Var2.getClass();
        os4Var2.getClass();
        return new vd6(str3, z8, i9, i10, qd6Var2, i11, i12, i13, i14, f4, f5, z9, i15, vr4Var2, f6, lt0Var2, z10, mt0Var2, bx2Var2, z11, te1Var2, is4Var2, z12, z13, z14, yj0Var2, os4Var2);
    }

    public final float a() {
        return Math.min(this.h, this.i) / 2.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd6)) {
            return false;
        }
        vd6 vd6Var = (vd6) obj;
        return oz3.d(this.a, vd6Var.a) && this.b == vd6Var.b && this.c == vd6Var.c && this.d == vd6Var.d && this.e == vd6Var.e && this.f == vd6Var.f && this.g == vd6Var.g && this.h == vd6Var.h && this.i == vd6Var.i && Float.compare(this.j, vd6Var.j) == 0 && Float.compare(this.k, vd6Var.k) == 0 && this.l == vd6Var.l && this.m == vd6Var.m && this.n == vd6Var.n && Float.compare(this.o, vd6Var.o) == 0 && this.p == vd6Var.p && this.q == vd6Var.q && this.r == vd6Var.r && this.s == vd6Var.s && this.t == vd6Var.t && this.u == vd6Var.u && this.v == vd6Var.v && this.w == vd6Var.w && this.x == vd6Var.x && this.y == vd6Var.y && this.z == vd6Var.z && this.A == vd6Var.A;
    }

    public final int hashCode() {
        return this.A.hashCode() + ((this.z.hashCode() + kq5.g(kq5.g(kq5.g((this.v.hashCode() + ((this.u.hashCode() + kq5.g((this.s.hashCode() + ((this.r.hashCode() + kq5.g((this.p.hashCode() + kq5.d(this.o, (this.n.hashCode() + hi0.x(this.m, kq5.g(kq5.d(this.k, kq5.d(this.j, hi0.x(this.i, hi0.x(this.h, hi0.x(this.g, hi0.x(this.f, (this.e.hashCode() + hi0.x(this.d, hi0.x(this.c, kq5.g(this.a.hashCode() * 31, 31, this.b), 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31, this.l), 31)) * 31, 31)) * 31, 31, this.q)) * 31)) * 31, 31, this.t)) * 31)) * 31, 31, this.w), 31, this.x), 31, this.y)) * 31);
    }

    public final String toString() {
        return "ScreenProfileSettings(id=" + this.a + ", is_enabled=" + this.b + ", screen_width=" + this.c + ", screen_height=" + this.d + ", screen_orientation=" + this.e + ", collapsed_capsule_x=" + this.f + ", collapsed_capsule_y=" + this.g + ", collapsed_capsule_width=" + this.h + ", collapsed_capsule_height=" + this.i + ", collapsed_capsule_alpha=" + this.j + ", collapsed_capsule_border_width=" + this.k + ", expanded_capsule_custom_radius_enabled=" + this.l + ", expanded_capsule_radius=" + this.m + ", mini_capsule_alignment=" + this.n + ", mini_capsule_scale=" + this.o + ", mini_capsule_scale_alignment=" + this.p + ", mini_capsule_fade_animation_enabled=" + this.q + ", expanded_capsule_mode=" + this.r + ", expanded_capsule_width_mode=" + this.s + ", expanded_capsule_tap_outside_closes_only=" + this.t + ", collapsed_size_mode=" + this.u + ", mini_sides_balance=" + this.v + ", mini_capsule_squircle=" + this.w + ", landscape_at_camera=" + this.x + ", landscape_vertical_swipes=" + this.y + ", camera_side=" + this.z + ", mini_vertical_layout=" + this.A + ")";
    }

    public vd6(String str, boolean z, int i, int i2, qd6 qd6Var, int i3, int i4, int i5, int i6, float f, float f2, boolean z2, int i7, vr4 vr4Var, float f3, lt0 lt0Var, boolean z3, mt0 mt0Var, bx2 bx2Var, boolean z4, te1 te1Var, is4 is4Var, boolean z5, boolean z6, boolean z7, yj0 yj0Var, os4 os4Var) {
        str.getClass();
        qd6Var.getClass();
        vr4Var.getClass();
        lt0Var.getClass();
        mt0Var.getClass();
        bx2Var.getClass();
        te1Var.getClass();
        is4Var.getClass();
        this.a = str;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = qd6Var;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = f;
        this.k = f2;
        this.l = z2;
        this.m = i7;
        this.n = vr4Var;
        this.o = f3;
        this.p = lt0Var;
        this.q = z3;
        this.r = mt0Var;
        this.s = bx2Var;
        this.t = z4;
        this.u = te1Var;
        this.v = is4Var;
        this.w = z5;
        this.x = z6;
        this.y = z7;
        this.z = yj0Var;
        this.A = os4Var;
    }
}
