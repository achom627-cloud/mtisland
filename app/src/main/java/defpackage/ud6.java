package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ud6 extends hb3 {
    public static final int COLLAPSED_CAPSULE_ALPHA_FIELD_NUMBER = 10;
    public static final int COLLAPSED_CAPSULE_BORDER_WIDTH_FIELD_NUMBER = 19;
    public static final int COLLAPSED_CAPSULE_HEIGHT_FIELD_NUMBER = 9;
    public static final int COLLAPSED_CAPSULE_WIDTH_FIELD_NUMBER = 8;
    public static final int COLLAPSED_CAPSULE_X_FIELD_NUMBER = 6;
    public static final int COLLAPSED_CAPSULE_Y_FIELD_NUMBER = 7;
    public static final int COLLAPSED_SIZE_MODE_FIELD_NUMBER = 21;
    private static final ud6 DEFAULT_INSTANCE;
    public static final int EXPANDED_CAPSULE_MODE_FIELD_NUMBER = 17;
    public static final int EXPANDED_CAPSULE_RADIUS_CUSTOM_ENABLED_FIELD_NUMBER = 11;
    public static final int EXPANDED_CAPSULE_RADIUS_FIELD_NUMBER = 12;
    public static final int EXPANDED_CAPSULE_TAP_OUTSIDE_CLOSES_ONLY_FIELD_NUMBER = 20;
    public static final int EXPANDED_CAPSULE_WIDTH_MODE_FIELD_NUMBER = 18;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int IS_ENABLED_FIELD_NUMBER = 2;
    public static final int LANDSCAPE_AT_CAMERA_FIELD_NUMBER = 24;
    public static final int LANDSCAPE_VERTICAL_SWIPES_FIELD_NUMBER = 25;
    public static final int MINI_CAPSULE_ALIGNMENT_FIELD_NUMBER = 13;
    public static final int MINI_CAPSULE_FADE_ANIMATION_ENABLED_FIELD_NUMBER = 16;
    public static final int MINI_CAPSULE_SCALE_ALIGNMENT_FIELD_NUMBER = 15;
    public static final int MINI_CAPSULE_SCALE_FIELD_NUMBER = 14;
    public static final int MINI_CAPSULE_SQUIRCLE_FIELD_NUMBER = 23;
    public static final int MINI_SIDES_BALANCE_FIELD_NUMBER = 22;
    private static volatile pi5 PARSER = null;
    public static final int SCREEN_HEIGHT_FIELD_NUMBER = 4;
    public static final int SCREEN_ORIENTATION_FIELD_NUMBER = 5;
    public static final int SCREEN_WIDTH_FIELD_NUMBER = 3;
    private float collapsedCapsuleAlpha_;
    private float collapsedCapsuleBorderWidth_;
    private int collapsedCapsuleHeight_;
    private int collapsedCapsuleWidth_;
    private int collapsedCapsuleX_;
    private int collapsedCapsuleY_;
    private int collapsedSizeMode_;
    private int expandedCapsuleMode_;
    private boolean expandedCapsuleRadiusCustomEnabled_;
    private int expandedCapsuleRadius_;
    private boolean expandedCapsuleTapOutsideClosesOnly_;
    private int expandedCapsuleWidthMode_;
    private String id_ = "";
    private boolean isEnabled_;
    private boolean landscapeAtCamera_;
    private boolean landscapeVerticalSwipes_;
    private int miniCapsuleAlignment_;
    private boolean miniCapsuleFadeAnimationEnabled_;
    private int miniCapsuleScaleAlignment_;
    private float miniCapsuleScale_;
    private boolean miniCapsuleSquircle_;
    private int miniSidesBalance_;
    private int screenHeight_;
    private int screenOrientation_;
    private int screenWidth_;

    static {
        ud6 ud6Var = new ud6();
        DEFAULT_INSTANCE = ud6Var;
        hb3.p(ud6.class, ud6Var);
    }

    public static void A(ud6 ud6Var, int i) {
        ud6Var.expandedCapsuleRadius_ = i;
    }

    public static void B(ud6 ud6Var, boolean z) {
        ud6Var.expandedCapsuleRadiusCustomEnabled_ = z;
    }

    public static void C(ud6 ud6Var, boolean z) {
        ud6Var.expandedCapsuleTapOutsideClosesOnly_ = z;
    }

    public static void D(ud6 ud6Var, o01 o01Var) {
        ud6Var.getClass();
        if (o01Var != o01.Y) {
            ud6Var.expandedCapsuleWidthMode_ = o01Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static void E(ud6 ud6Var, String str) {
        ud6Var.getClass();
        str.getClass();
        ud6Var.id_ = str;
    }

    public static void F(ud6 ud6Var, boolean z) {
        ud6Var.isEnabled_ = z;
    }

    public static void G(ud6 ud6Var, boolean z) {
        ud6Var.landscapeAtCamera_ = z;
    }

    public static void H(ud6 ud6Var, boolean z) {
        ud6Var.landscapeVerticalSwipes_ = z;
    }

    public static void I(ud6 ud6Var, wr4 wr4Var) {
        ud6Var.getClass();
        if (wr4Var != wr4.Z) {
            ud6Var.miniCapsuleAlignment_ = wr4Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static void J(ud6 ud6Var, boolean z) {
        ud6Var.miniCapsuleFadeAnimationEnabled_ = z;
    }

    public static void K(ud6 ud6Var, float f) {
        ud6Var.miniCapsuleScale_ = f;
    }

    public static void L(ud6 ud6Var, ds4 ds4Var) {
        ud6Var.getClass();
        if (ds4Var != ds4.Z) {
            ud6Var.miniCapsuleScaleAlignment_ = ds4Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static void M(ud6 ud6Var, boolean z) {
        ud6Var.miniCapsuleSquircle_ = z;
    }

    public static void N(ud6 ud6Var, int i) {
        ud6Var.miniSidesBalance_ = i;
    }

    public static void O(ud6 ud6Var, int i) {
        ud6Var.screenHeight_ = i;
    }

    public static void P(ud6 ud6Var, rd6 rd6Var) {
        ud6Var.getClass();
        if (rd6Var != rd6.Y) {
            ud6Var.screenOrientation_ = rd6Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static void Q(ud6 ud6Var, int i) {
        ud6Var.screenWidth_ = i;
    }

    public static td6 q0() {
        return (td6) DEFAULT_INSTANCE.f();
    }

    public static void s(ud6 ud6Var, float f) {
        ud6Var.collapsedCapsuleAlpha_ = f;
    }

    public static void t(ud6 ud6Var, float f) {
        ud6Var.collapsedCapsuleBorderWidth_ = f;
    }

    public static void u(ud6 ud6Var, int i) {
        ud6Var.collapsedCapsuleHeight_ = i;
    }

    public static void v(ud6 ud6Var, int i) {
        ud6Var.collapsedCapsuleWidth_ = i;
    }

    public static void w(ud6 ud6Var, int i) {
        ud6Var.collapsedCapsuleX_ = i;
    }

    public static void x(ud6 ud6Var, int i) {
        ud6Var.collapsedCapsuleY_ = i;
    }

    public static void y(ud6 ud6Var, int i) {
        ud6Var.collapsedSizeMode_ = i;
    }

    public static void z(ud6 ud6Var, ax2 ax2Var) {
        ud6Var.getClass();
        if (ax2Var != ax2.Z) {
            ud6Var.expandedCapsuleMode_ = ax2Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public final float R() {
        return this.collapsedCapsuleAlpha_;
    }

    public final float S() {
        return this.collapsedCapsuleBorderWidth_;
    }

    public final int T() {
        return this.collapsedCapsuleHeight_;
    }

    public final int U() {
        return this.collapsedCapsuleWidth_;
    }

    public final int V() {
        return this.collapsedCapsuleX_;
    }

    public final int W() {
        return this.collapsedCapsuleY_;
    }

    public final int X() {
        return this.collapsedSizeMode_;
    }

    public final ax2 Y() {
        ax2 ax2Var;
        int i = this.expandedCapsuleMode_;
        if (i == 0) {
            ax2Var = ax2.V;
        } else if (i == 1) {
            ax2Var = ax2.W;
        } else if (i != 2) {
            ax2Var = i != 3 ? null : ax2.Y;
        } else {
            ax2Var = ax2.X;
        }
        return ax2Var == null ? ax2.Z : ax2Var;
    }

    public final int Z() {
        return this.expandedCapsuleRadius_;
    }

    public final boolean a0() {
        return this.expandedCapsuleRadiusCustomEnabled_;
    }

    public final boolean b0() {
        return this.expandedCapsuleTapOutsideClosesOnly_;
    }

    public final o01 c0() {
        o01 o01Var;
        int i = this.expandedCapsuleWidthMode_;
        if (i == 0) {
            o01Var = o01.V;
        } else if (i != 1) {
            o01Var = i != 2 ? null : o01.X;
        } else {
            o01Var = o01.W;
        }
        return o01Var == null ? o01.Y : o01Var;
    }

    public final String d0() {
        return this.id_;
    }

    public final boolean e0() {
        return this.isEnabled_;
    }

    public final boolean f0() {
        return this.landscapeAtCamera_;
    }

    @Override // defpackage.hb3
    public final Object g(int i) {
        pi5 fb3Var;
        int iD = uq1.D(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new tz5(DEFAULT_INSTANCE, "\u0000\u0019\u0000\u0000\u0001\u0019\u0019\u0000\u0000\u0000\u0001Ȉ\u0002\u0007\u0003\u0004\u0004\u0004\u0005\f\u0006\u0004\u0007\u0004\b\u0004\t\u0004\n\u0001\u000b\u0007\f\u0004\r\f\u000e\u0001\u000f\f\u0010\u0007\u0011\f\u0012\f\u0013\u0001\u0014\u0007\u0015\u0004\u0016\u0004\u0017\u0007\u0018\u0007\u0019\u0007", new Object[]{"id_", "isEnabled_", "screenWidth_", "screenHeight_", "screenOrientation_", "collapsedCapsuleX_", "collapsedCapsuleY_", "collapsedCapsuleWidth_", "collapsedCapsuleHeight_", "collapsedCapsuleAlpha_", "expandedCapsuleRadiusCustomEnabled_", "expandedCapsuleRadius_", "miniCapsuleAlignment_", "miniCapsuleScale_", "miniCapsuleScaleAlignment_", "miniCapsuleFadeAnimationEnabled_", "expandedCapsuleMode_", "expandedCapsuleWidthMode_", "collapsedCapsuleBorderWidth_", "expandedCapsuleTapOutsideClosesOnly_", "collapsedSizeMode_", "miniSidesBalance_", "miniCapsuleSquircle_", "landscapeAtCamera_", "landscapeVerticalSwipes_"});
        }
        if (iD == 3) {
            return new ud6();
        }
        if (iD == 4) {
            return new td6(DEFAULT_INSTANCE);
        }
        if (iD == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iD != 6) {
            throw null;
        }
        pi5 pi5Var = PARSER;
        if (pi5Var != null) {
            return pi5Var;
        }
        synchronized (ud6.class) {
            try {
                fb3Var = PARSER;
                if (fb3Var == null) {
                    fb3Var = new fb3(DEFAULT_INSTANCE);
                    PARSER = fb3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fb3Var;
    }

    public final boolean g0() {
        return this.landscapeVerticalSwipes_;
    }

    public final wr4 h0() {
        wr4 wr4Var;
        int i = this.miniCapsuleAlignment_;
        if (i == 0) {
            wr4Var = wr4.V;
        } else if (i == 1) {
            wr4Var = wr4.W;
        } else if (i != 2) {
            wr4Var = i != 3 ? null : wr4.Y;
        } else {
            wr4Var = wr4.X;
        }
        return wr4Var == null ? wr4.Z : wr4Var;
    }

    public final boolean i0() {
        return this.miniCapsuleFadeAnimationEnabled_;
    }

    public final float j0() {
        return this.miniCapsuleScale_;
    }

    public final ds4 k0() {
        ds4 ds4Var;
        int i = this.miniCapsuleScaleAlignment_;
        if (i == 0) {
            ds4Var = ds4.V;
        } else if (i == 1) {
            ds4Var = ds4.W;
        } else if (i != 2) {
            ds4Var = i != 3 ? null : ds4.Y;
        } else {
            ds4Var = ds4.X;
        }
        return ds4Var == null ? ds4.Z : ds4Var;
    }

    public final boolean l0() {
        return this.miniCapsuleSquircle_;
    }

    public final int m0() {
        return this.miniSidesBalance_;
    }

    public final int n0() {
        return this.screenHeight_;
    }

    public final rd6 o0() {
        rd6 rd6Var;
        int i = this.screenOrientation_;
        if (i == 0) {
            rd6Var = rd6.V;
        } else if (i != 1) {
            rd6Var = i != 2 ? null : rd6.X;
        } else {
            rd6Var = rd6.W;
        }
        return rd6Var == null ? rd6.Y : rd6Var;
    }

    public final int p0() {
        return this.screenWidth_;
    }
}
