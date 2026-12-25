package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ks5 extends ib3 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final ks5 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile qi5 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        ks5 ks5Var = new ks5();
        DEFAULT_INSTANCE = ks5Var;
        ib3.j(ks5.class, ks5Var);
    }

    public static js5 D() {
        return (js5) ((eb3) DEFAULT_INSTANCE.c(5));
    }

    public static void l(ks5 ks5Var, long j) {
        ks5Var.valueCase_ = 4;
        ks5Var.value_ = Long.valueOf(j);
    }

    public static void m(ks5 ks5Var, String str) {
        ks5Var.getClass();
        ks5Var.valueCase_ = 5;
        ks5Var.value_ = str;
    }

    public static void n(ks5 ks5Var, is5 is5Var) {
        ks5Var.getClass();
        ks5Var.value_ = is5Var;
        ks5Var.valueCase_ = 6;
    }

    public static void o(ks5 ks5Var, double d) {
        ks5Var.valueCase_ = 7;
        ks5Var.value_ = Double.valueOf(d);
    }

    public static void p(ks5 ks5Var, gc0 gc0Var) {
        ks5Var.getClass();
        ks5Var.valueCase_ = 8;
        ks5Var.value_ = gc0Var;
    }

    public static void q(ks5 ks5Var, boolean z) {
        ks5Var.valueCase_ = 1;
        ks5Var.value_ = Boolean.valueOf(z);
    }

    public static void r(ks5 ks5Var, float f) {
        ks5Var.valueCase_ = 2;
        ks5Var.value_ = Float.valueOf(f);
    }

    public static void s(ks5 ks5Var, int i) {
        ks5Var.valueCase_ = 3;
        ks5Var.value_ = Integer.valueOf(i);
    }

    public static ks5 v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final is5 B() {
        return this.valueCase_ == 6 ? (is5) this.value_ : is5.m();
    }

    public final int C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // defpackage.ib3
    public final Object c(int i) {
        qi5 gb3Var;
        switch (uq1.D(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new uz5(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", is5.class});
            case 3:
                return new ks5();
            case 4:
                return new js5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qi5 qi5Var = PARSER;
                if (qi5Var != null) {
                    return qi5Var;
                }
                synchronized (ks5.class) {
                    try {
                        gb3Var = PARSER;
                        if (gb3Var == null) {
                            gb3Var = new gb3();
                            PARSER = gb3Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return gb3Var;
            default:
                b66.b();
                return null;
        }
    }

    public final boolean t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final gc0 u() {
        return this.valueCase_ == 8 ? (gc0) this.value_ : gc0.W;
    }

    public final double w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
