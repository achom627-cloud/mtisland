package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a85 extends hb3 {
    public static final int ANIM_SPEED_LEFT_FIELD_NUMBER = 27;
    public static final int ANIM_SPEED_RIGHT_FIELD_NUMBER = 28;
    public static final int CAPSULE_EFFECT_COLOR_ID_DAY_FIELD_NUMBER = 23;
    public static final int CAPSULE_EFFECT_COLOR_ID_NIGHT_FIELD_NUMBER = 24;
    public static final int CAPSULE_EFFECT_COLOR_IS_USER_DAY_FIELD_NUMBER = 25;
    public static final int CAPSULE_EFFECT_COLOR_IS_USER_NIGHT_FIELD_NUMBER = 26;
    public static final int CAPSULE_EFFECT_COLOR_SOURCE_FIELD_NUMBER = 22;
    public static final int CAPSULE_EFFECT_FIELD_NUMBER = 21;
    public static final int COLOR_ID_ONE_DAY_FIELD_NUMBER = 3;
    public static final int COLOR_ID_ONE_NIGHT_FIELD_NUMBER = 5;
    public static final int COLOR_ID_TWO_DAY_FIELD_NUMBER = 4;
    public static final int COLOR_ID_TWO_NIGHT_FIELD_NUMBER = 6;
    public static final int COLOR_IS_DEFAULT_ONE_DAY_FIELD_NUMBER = 7;
    public static final int COLOR_IS_DEFAULT_ONE_NIGHT_FIELD_NUMBER = 9;
    public static final int COLOR_IS_DEFAULT_TWO_DAY_FIELD_NUMBER = 8;
    public static final int COLOR_IS_DEFAULT_TWO_NIGHT_FIELD_NUMBER = 10;
    private static final a85 DEFAULT_INSTANCE;
    public static final int ICON_ANIMATION_LEFT_FIELD_NUMBER = 31;
    public static final int ICON_ANIMATION_RIGHT_FIELD_NUMBER = 32;
    public static final int ICON_EFFECT_LEFT_FIELD_NUMBER = 19;
    public static final int ICON_EFFECT_RIGHT_FIELD_NUMBER = 20;
    public static final int ICON_STYLE_LEFT_FIELD_NUMBER = 17;
    public static final int ICON_STYLE_RIGHT_FIELD_NUMBER = 18;
    public static final int IS_ENABLED_FIELD_NUMBER = 1;
    public static final int LEFT_PART_CONTENT_ID_FIELD_NUMBER = 11;
    public static final int LEFT_SHAPE_FIELD_NUMBER = 14;
    public static final int LOW_BATTERY_LEVEL_FIELD_NUMBER = 16;
    private static volatile pi5 PARSER = null;
    public static final int RIGHT_PART_CONTENT_ID_FIELD_NUMBER = 12;
    public static final int RIGHT_SHAPE_FIELD_NUMBER = 15;
    public static final int SHOW_HEADPHONES_BATTERY_FIELD_NUMBER = 13;
    public static final int TYPE_FIELD_NUMBER = 2;
    private float animSpeedLeft_;
    private float animSpeedRight_;
    private int bitField0_;
    private long capsuleEffectColorIdDay_;
    private long capsuleEffectColorIdNight_;
    private boolean capsuleEffectColorIsUserDay_;
    private boolean capsuleEffectColorIsUserNight_;
    private int capsuleEffectColorSource_;
    private int capsuleEffect_;
    private long colorIdOneDay_;
    private long colorIdOneNight_;
    private long colorIdTwoDay_;
    private long colorIdTwoNight_;
    private boolean colorIsDefaultOneDay_;
    private boolean colorIsDefaultOneNight_;
    private boolean colorIsDefaultTwoDay_;
    private boolean colorIsDefaultTwoNight_;
    private int iconAnimationLeft_;
    private int iconAnimationRight_;
    private int iconEffectLeft_;
    private int iconEffectRight_;
    private int iconStyleLeft_;
    private int iconStyleRight_;
    private boolean isEnabled_;
    private int leftPartContentId_;
    private int leftShape_;
    private int lowBatteryLevel_;
    private int rightPartContentId_;
    private int rightShape_;
    private boolean showHeadphonesBattery_;
    private int type_;

    static {
        a85 a85Var = new a85();
        DEFAULT_INSTANCE = a85Var;
        hb3.p(a85.class, a85Var);
    }

    public static void A(a85 a85Var, long j) {
        a85Var.colorIdOneDay_ = j;
    }

    public static void B(a85 a85Var, long j) {
        a85Var.colorIdOneNight_ = j;
    }

    public static void C(a85 a85Var, long j) {
        a85Var.colorIdTwoDay_ = j;
    }

    public static void D(a85 a85Var, long j) {
        a85Var.colorIdTwoNight_ = j;
    }

    public static void E(a85 a85Var, boolean z) {
        a85Var.colorIsDefaultOneDay_ = z;
    }

    public static z75 E0() {
        return (z75) DEFAULT_INSTANCE.f();
    }

    public static void F(a85 a85Var, boolean z) {
        a85Var.colorIsDefaultOneNight_ = z;
    }

    public static void G(a85 a85Var, boolean z) {
        a85Var.colorIsDefaultTwoDay_ = z;
    }

    public static void H(a85 a85Var, boolean z) {
        a85Var.colorIsDefaultTwoNight_ = z;
    }

    public static void I(a85 a85Var, kq3 kq3Var) {
        a85Var.getClass();
        a85Var.iconAnimationLeft_ = kq3Var.b();
    }

    public static void J(a85 a85Var, kq3 kq3Var) {
        a85Var.getClass();
        a85Var.iconAnimationRight_ = kq3Var.b();
    }

    public static void K(a85 a85Var, rq3 rq3Var) {
        a85Var.getClass();
        a85Var.iconEffectLeft_ = rq3Var.b();
    }

    public static void L(a85 a85Var, rq3 rq3Var) {
        a85Var.getClass();
        a85Var.iconEffectRight_ = rq3Var.b();
    }

    public static void M(a85 a85Var, hr3 hr3Var) {
        a85Var.getClass();
        a85Var.iconStyleLeft_ = hr3Var.b();
    }

    public static void N(a85 a85Var, hr3 hr3Var) {
        a85Var.getClass();
        a85Var.iconStyleRight_ = hr3Var.b();
    }

    public static void O(a85 a85Var, boolean z) {
        a85Var.isEnabled_ = z;
    }

    public static void P(int i, a85 a85Var) {
        a85Var.leftPartContentId_ = i;
    }

    public static void Q(int i, a85 a85Var) {
        a85Var.leftShape_ = i;
    }

    public static void R(int i, a85 a85Var) {
        a85Var.lowBatteryLevel_ = i;
    }

    public static void S(int i, a85 a85Var) {
        a85Var.rightPartContentId_ = i;
    }

    public static void T(int i, a85 a85Var) {
        a85Var.rightShape_ = i;
    }

    public static void U(a85 a85Var, boolean z) {
        a85Var.showHeadphonesBattery_ = z;
    }

    public static void V(a85 a85Var, b85 b85Var) {
        a85Var.getClass();
        if (b85Var != b85.D0) {
            a85Var.type_ = b85Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static void s(a85 a85Var, float f) {
        a85Var.bitField0_ |= 4;
        a85Var.animSpeedLeft_ = f;
    }

    public static void t(a85 a85Var, float f) {
        a85Var.bitField0_ |= 8;
        a85Var.animSpeedRight_ = f;
    }

    public static void u(a85 a85Var, yr0 yr0Var) {
        a85Var.getClass();
        if (yr0Var != yr0.g0) {
            a85Var.capsuleEffect_ = yr0Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static void v(a85 a85Var, long j) {
        a85Var.bitField0_ |= 1;
        a85Var.capsuleEffectColorIdDay_ = j;
    }

    public static void w(a85 a85Var, long j) {
        a85Var.bitField0_ |= 2;
        a85Var.capsuleEffectColorIdNight_ = j;
    }

    public static void x(a85 a85Var, boolean z) {
        a85Var.capsuleEffectColorIsUserDay_ = z;
    }

    public static void y(a85 a85Var, boolean z) {
        a85Var.capsuleEffectColorIsUserNight_ = z;
    }

    public static void z(a85 a85Var, vr0 vr0Var) {
        a85Var.getClass();
        if (vr0Var != vr0.Y) {
            a85Var.capsuleEffectColorSource_ = vr0Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public final boolean A0() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean B0() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean C0() {
        return (this.bitField0_ & 1) != 0;
    }

    public final boolean D0() {
        return (this.bitField0_ & 2) != 0;
    }

    public final float W() {
        return this.animSpeedLeft_;
    }

    public final float X() {
        return this.animSpeedRight_;
    }

    public final yr0 Y() {
        yr0 yr0Var;
        switch (this.capsuleEffect_) {
            case 0:
                yr0Var = yr0.V;
                break;
            case 1:
                yr0Var = yr0.W;
                break;
            case 2:
                yr0Var = yr0.X;
                break;
            case 3:
                yr0Var = yr0.Y;
                break;
            case 4:
                yr0Var = yr0.Z;
                break;
            case 5:
                yr0Var = yr0.a0;
                break;
            case 6:
                yr0Var = yr0.b0;
                break;
            case 7:
                yr0Var = yr0.c0;
                break;
            case 8:
                yr0Var = yr0.d0;
                break;
            case 9:
                yr0Var = yr0.e0;
                break;
            case 10:
                yr0Var = yr0.f0;
                break;
            default:
                yr0Var = null;
                break;
        }
        return yr0Var == null ? yr0.g0 : yr0Var;
    }

    public final long Z() {
        return this.capsuleEffectColorIdDay_;
    }

    public final long a0() {
        return this.capsuleEffectColorIdNight_;
    }

    public final boolean b0() {
        return this.capsuleEffectColorIsUserDay_;
    }

    public final boolean c0() {
        return this.capsuleEffectColorIsUserNight_;
    }

    public final vr0 d0() {
        vr0 vr0Var;
        int i = this.capsuleEffectColorSource_;
        if (i == 0) {
            vr0Var = vr0.V;
        } else if (i != 1) {
            vr0Var = i != 2 ? null : vr0.X;
        } else {
            vr0Var = vr0.W;
        }
        return vr0Var == null ? vr0.Y : vr0Var;
    }

    public final long e0() {
        return this.colorIdOneDay_;
    }

    public final long f0() {
        return this.colorIdOneNight_;
    }

    @Override // defpackage.hb3
    public final Object g(int i) {
        pi5 fb3Var;
        int iD = uq1.D(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new tz5(DEFAULT_INSTANCE, "\u0000\u001e\u0000\u0001\u0001 \u001e\u0000\u0000\u0000\u0001\u0007\u0002\f\u0003\u0002\u0004\u0002\u0005\u0002\u0006\u0002\u0007\u0007\b\u0007\t\u0007\n\u0007\u000b\u0004\f\u0004\r\u0007\u000e\u0004\u000f\u0004\u0010\u0004\u0011\f\u0012\f\u0013\f\u0014\f\u0015\f\u0016\f\u0017ဂ\u0000\u0018ဂ\u0001\u0019\u0007\u001a\u0007\u001bခ\u0002\u001cခ\u0003\u001f\f \f", new Object[]{"bitField0_", "isEnabled_", "type_", "colorIdOneDay_", "colorIdTwoDay_", "colorIdOneNight_", "colorIdTwoNight_", "colorIsDefaultOneDay_", "colorIsDefaultTwoDay_", "colorIsDefaultOneNight_", "colorIsDefaultTwoNight_", "leftPartContentId_", "rightPartContentId_", "showHeadphonesBattery_", "leftShape_", "rightShape_", "lowBatteryLevel_", "iconStyleLeft_", "iconStyleRight_", "iconEffectLeft_", "iconEffectRight_", "capsuleEffect_", "capsuleEffectColorSource_", "capsuleEffectColorIdDay_", "capsuleEffectColorIdNight_", "capsuleEffectColorIsUserDay_", "capsuleEffectColorIsUserNight_", "animSpeedLeft_", "animSpeedRight_", "iconAnimationLeft_", "iconAnimationRight_"});
        }
        if (iD == 3) {
            return new a85();
        }
        if (iD == 4) {
            return new z75(DEFAULT_INSTANCE);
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
        synchronized (a85.class) {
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

    public final long g0() {
        return this.colorIdTwoDay_;
    }

    public final long h0() {
        return this.colorIdTwoNight_;
    }

    public final boolean i0() {
        return this.colorIsDefaultOneDay_;
    }

    public final boolean j0() {
        return this.colorIsDefaultOneNight_;
    }

    public final boolean k0() {
        return this.colorIsDefaultTwoDay_;
    }

    public final boolean l0() {
        return this.colorIsDefaultTwoNight_;
    }

    public final kq3 m0() {
        kq3 kq3VarA = kq3.a(this.iconAnimationLeft_);
        return kq3VarA == null ? kq3.Z : kq3VarA;
    }

    public final kq3 n0() {
        kq3 kq3VarA = kq3.a(this.iconAnimationRight_);
        return kq3VarA == null ? kq3.Z : kq3VarA;
    }

    public final rq3 o0() {
        rq3 rq3VarA = rq3.a(this.iconEffectLeft_);
        return rq3VarA == null ? rq3.f0 : rq3VarA;
    }

    public final rq3 p0() {
        rq3 rq3VarA = rq3.a(this.iconEffectRight_);
        return rq3VarA == null ? rq3.f0 : rq3VarA;
    }

    public final hr3 q0() {
        hr3 hr3VarA = hr3.a(this.iconStyleLeft_);
        return hr3VarA == null ? hr3.Y : hr3VarA;
    }

    public final hr3 r0() {
        hr3 hr3VarA = hr3.a(this.iconStyleRight_);
        return hr3VarA == null ? hr3.Y : hr3VarA;
    }

    public final boolean s0() {
        return this.isEnabled_;
    }

    public final int t0() {
        return this.leftPartContentId_;
    }

    public final int u0() {
        return this.leftShape_;
    }

    public final int v0() {
        return this.lowBatteryLevel_;
    }

    public final int w0() {
        return this.rightPartContentId_;
    }

    public final int x0() {
        return this.rightShape_;
    }

    public final boolean y0() {
        return this.showHeadphonesBattery_;
    }

    public final b85 z0() {
        b85 b85Var;
        switch (this.type_) {
            case 0:
                b85Var = b85.V;
                break;
            case 1:
                b85Var = b85.W;
                break;
            case 2:
                b85Var = b85.X;
                break;
            case 3:
                b85Var = b85.Y;
                break;
            case 4:
                b85Var = b85.Z;
                break;
            case 5:
                b85Var = b85.a0;
                break;
            case 6:
                b85Var = b85.b0;
                break;
            case 7:
                b85Var = b85.c0;
                break;
            case 8:
                b85Var = b85.d0;
                break;
            case 9:
                b85Var = b85.e0;
                break;
            case 10:
                b85Var = b85.f0;
                break;
            case 11:
                b85Var = b85.g0;
                break;
            case 12:
                b85Var = b85.h0;
                break;
            case 13:
                b85Var = b85.i0;
                break;
            case 14:
                b85Var = b85.j0;
                break;
            case 15:
                b85Var = b85.k0;
                break;
            case 16:
                b85Var = b85.l0;
                break;
            case 17:
                b85Var = b85.m0;
                break;
            case 18:
                b85Var = b85.n0;
                break;
            case 19:
                b85Var = b85.o0;
                break;
            case 20:
                b85Var = b85.p0;
                break;
            case 21:
                b85Var = b85.q0;
                break;
            case 22:
                b85Var = b85.r0;
                break;
            case 23:
                b85Var = b85.s0;
                break;
            case 24:
                b85Var = b85.t0;
                break;
            case 25:
                b85Var = b85.u0;
                break;
            case 26:
                b85Var = b85.v0;
                break;
            case ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                b85Var = b85.w0;
                break;
            case ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                b85Var = b85.x0;
                break;
            case 29:
                b85Var = b85.y0;
                break;
            case 30:
                b85Var = b85.z0;
                break;
            case ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                b85Var = b85.A0;
                break;
            case ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                b85Var = b85.B0;
                break;
            case 33:
                b85Var = b85.C0;
                break;
            default:
                b85Var = null;
                break;
        }
        return b85Var == null ? b85.D0 : b85Var;
    }
}
