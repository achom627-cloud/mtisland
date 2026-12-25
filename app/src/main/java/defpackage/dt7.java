package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dt7 {
    public final boolean a;
    public final g77 b;
    public final g77 c;
    public final g77 d;
    public final g77 e;
    public final g77 f;
    public final g77 g;

    public dt7(Context context, boolean z) {
        context.getClass();
        this.a = z;
        this.b = new g77(new v1(context, 14));
        this.c = new g77(new a51(this, 20));
        this.d = new g77(new a51(this, 21));
        this.e = new g77(new a51(this, 22));
        this.f = new g77(new a51(this, 23));
        this.g = new g77(new a51(this, 24));
    }

    public static VibrationEffect f(long j, int i, pi3 pi3Var) {
        VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(j + pi3Var.W, xu9.c(ln4.i(i * pi3Var.V), 1, 255));
        vibrationEffectCreateOneShot.getClass();
        return vibrationEffectCreateOneShot;
    }

    public static VibrationEffect g(et7 et7Var, pi3 pi3Var) {
        int i;
        int i2;
        int i3 = 0;
        switch (et7Var.ordinal()) {
            case 0:
            case 7:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            case 2:
            case 3:
            case 4:
            case 8:
            case 9:
            case 10:
                i = 0;
                break;
            default:
                ev2.m();
            case 5:
            case 6:
                return null;
        }
        int iOrdinal = pi3Var.ordinal();
        if (iOrdinal != 2) {
            i2 = iOrdinal != 3 ? 0 : 2;
        } else {
            i2 = 1;
        }
        int i4 = i + i2;
        if (i4 > 2) {
            i4 = 2;
        }
        if (i4 == 0) {
            i3 = 2;
        } else if (i4 != 1) {
            i3 = 5;
        }
        return VibrationEffect.createPredefined(i3);
    }

    public static VibrationEffect h(int i, float f) {
        VibrationEffect vibrationEffectCompose = VibrationEffect.startComposition().addPrimitive(i, xu9.b(f, 0.0f, 1.0f)).compose();
        vibrationEffectCompose.getClass();
        return vibrationEffectCompose;
    }

    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final Vibrator b() {
        Object value = this.b.getValue();
        value.getClass();
        return (Vibrator) value;
    }

    public final boolean c(int i) {
        Object g66Var;
        try {
            g66Var = Boolean.valueOf(b().areAllPrimitivesSupported(i));
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        Object obj = Boolean.FALSE;
        if (g66Var instanceof g66) {
            g66Var = obj;
        }
        return ((Boolean) g66Var).booleanValue();
    }

    public final void d() {
        i(et7.X);
    }

    public final void e() {
        i(et7.b0);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0135  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136 A[Catch: Exception -> 0x0153, TryCatch #1 {Exception -> 0x0153, blocks: (B:12:0x001b, B:14:0x0029, B:16:0x0034, B:19:0x003e, B:21:0x0046, B:24:0x0050, B:25:0x0063, B:26:0x0066, B:27:0x006b, B:28:0x006c, B:30:0x0072, B:72:0x0136, B:31:0x0078, B:32:0x007e, B:34:0x008c, B:35:0x0093, B:37:0x00a1, B:38:0x00a8, B:40:0x00ae, B:43:0x00b6, B:45:0x00c0, B:46:0x00c8, B:47:0x00d0, B:48:0x00d5, B:50:0x00db, B:51:0x00e0, B:52:0x00e5, B:55:0x00ed, B:56:0x00f3, B:57:0x00f8, B:58:0x00fd, B:61:0x0105, B:62:0x010a, B:63:0x0113, B:64:0x011c, B:67:0x0124, B:68:0x0129, B:69:0x012e, B:74:0x0145, B:76:0x014b), top: B:83:0x001b }] */
    public final void i(et7 et7Var) {
        VibrationEffect vibrationEffectH;
        et7Var.getClass();
        pi3 pi3Var = qi3.a;
        pi3 pi3Var2 = qi3.a;
        VibrationEffect vibrationEffectF = null;
        if (pi3Var2 == pi3.OFF || (this.a && !qi3.b)) {
            pi3Var2 = null;
        }
        if (pi3Var2 == null) {
            return;
        }
        try {
            try {
                if (((Boolean) this.c.getValue()).booleanValue()) {
                    String str = Build.MANUFACTURER;
                    if (!y27.n(str, "Nothing", true) && !y27.n(str, "nothing", true) && !y27.n(str, "Motorola", true) && !y27.n(str, "motorola", true)) {
                        switch (et7Var.ordinal()) {
                            case 0:
                            case 9:
                                int iOrdinal = pi3Var2.ordinal();
                                if (iOrdinal != 2) {
                                    vibrationEffectH = iOrdinal != 3 ? h(1, 1.0f) : h(2, 1.0f);
                                } else {
                                    vibrationEffectH = h(2, 0.6f);
                                }
                                vibrationEffectF = vibrationEffectH;
                                if (vibrationEffectF == null) {
                                    return;
                                }
                                b().cancel();
                                b().vibrate(vibrationEffectF);
                                return;
                            case 1:
                            case 8:
                            case 10:
                                int iOrdinal2 = pi3Var2.ordinal();
                                if (iOrdinal2 != 2) {
                                    vibrationEffectH = iOrdinal2 != 3 ? h(2, 1.0f) : VibrationEffect.createOneShot(28L, 255);
                                } else {
                                    vibrationEffectH = VibrationEffect.createOneShot(18L, 170);
                                }
                                vibrationEffectF = vibrationEffectH;
                                if (vibrationEffectF == null) {
                                    return;
                                }
                                b().cancel();
                                b().vibrate(vibrationEffectF);
                                return;
                            case 2:
                                int iOrdinal3 = pi3Var2.ordinal();
                                if (iOrdinal3 != 2) {
                                    vibrationEffectH = iOrdinal3 != 3 ? h(7, 1.0f) : h(1, 1.0f);
                                } else {
                                    vibrationEffectH = h(1, 0.6f);
                                }
                                vibrationEffectF = vibrationEffectH;
                                if (vibrationEffectF == null) {
                                    return;
                                }
                                b().cancel();
                                b().vibrate(vibrationEffectF);
                                return;
                            case 3:
                                vibrationEffectF = a() ? f(1L, 8, pi3Var2) : g(et7Var, pi3Var2);
                                if (vibrationEffectF == null) {
                                    return;
                                }
                                b().cancel();
                                b().vibrate(vibrationEffectF);
                                return;
                            case 4:
                                if (a()) {
                                    int iOrdinal4 = pi3Var2.ordinal();
                                    if (iOrdinal4 == 2) {
                                        vibrationEffectH = VibrationEffect.createOneShot(1L, 8);
                                        vibrationEffectH.getClass();
                                    } else if (iOrdinal4 != 3) {
                                        vibrationEffectH = VibrationEffect.createOneShot(1L, 1);
                                        vibrationEffectH.getClass();
                                    } else {
                                        vibrationEffectH = VibrationEffect.createOneShot(3L, 18);
                                        vibrationEffectH.getClass();
                                    }
                                    vibrationEffectF = vibrationEffectH;
                                } else {
                                    vibrationEffectF = g(et7Var, pi3Var2);
                                }
                                if (vibrationEffectF == null) {
                                    return;
                                }
                                b().cancel();
                                b().vibrate(vibrationEffectF);
                                return;
                            case 5:
                                if (((Boolean) this.e.getValue()).booleanValue()) {
                                    vibrationEffectF = h(5, 1.0f);
                                }
                                if (vibrationEffectF == null) {
                                    return;
                                }
                                b().cancel();
                                b().vibrate(vibrationEffectF);
                                return;
                            case 6:
                                if (((Boolean) this.f.getValue()).booleanValue()) {
                                    vibrationEffectF = h(6, 1.0f);
                                }
                                if (vibrationEffectF == null) {
                                    return;
                                }
                                b().cancel();
                                b().vibrate(vibrationEffectF);
                                return;
                            case 7:
                                vibrationEffectF = a() ? f(3L, 18, pi3Var2) : g(et7Var, pi3Var2);
                                if (vibrationEffectF == null) {
                                    return;
                                }
                                b().cancel();
                                b().vibrate(vibrationEffectF);
                                return;
                            default:
                                throw new ii1();
                        }
                    }
                }
                VibrationEffect vibrationEffectG = g(et7Var, pi3Var2);
                if (vibrationEffectG != null) {
                    b().vibrate(vibrationEffectG);
                }
            } catch (Throwable unused) {
            }
        } catch (Exception unused2) {
            VibrationEffect vibrationEffectG2 = g(et7Var, pi3Var2);
            if (vibrationEffectG2 != null) {
                b().vibrate(vibrationEffectG2);
            }
        }
    }

    public final void j(float f) {
        pi3 pi3Var = qi3.a;
        pi3 pi3Var2 = qi3.a;
        if (pi3Var2 == pi3.OFF || (this.a && !qi3.b)) {
            pi3Var2 = null;
        }
        if (pi3Var2 == null) {
            return;
        }
        try {
            if (!a() && !((Boolean) this.g.getValue()).booleanValue()) {
                VibrationEffect vibrationEffectG = g(et7.W, pi3Var2);
                if (vibrationEffectG != null) {
                    b().vibrate(vibrationEffectG);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT >= 33 && ((Boolean) this.g.getValue()).booleanValue()) {
                String str = Build.MANUFACTURER;
                if (!y27.n(str, "Nothing", true) && !y27.n(str, "nothing", true) && !y27.n(str, "Motorola", true) && !y27.n(str, "motorola", true)) {
                    VibrationAttributes vibrationAttributesBuild = new VibrationAttributes.Builder().setUsage(18).build();
                    vibrationAttributesBuild.getClass();
                    VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
                    compositionStartComposition.addPrimitive(8, xu9.b(((f * 0.15f) + 0.1f) * pi3Var2.V, 0.0f, 1.0f), 0);
                    VibrationEffect vibrationEffectCompose = compositionStartComposition.compose();
                    vibrationEffectCompose.getClass();
                    b().vibrate(vibrationEffectCompose, vibrationAttributesBuild);
                    return;
                }
            }
            String str2 = Build.MANUFACTURER;
            if (!y27.n(str2, "Nothing", true) && !y27.n(str2, "nothing", true) && !y27.n(str2, "Motorola", true) && !y27.n(str2, "motorola", true)) {
                b().vibrate(f(((long) (3.0f * f)) + 1, ln4.i(10.0f * f) + 2, pi3Var2));
                return;
            }
            b().vibrate(f(((long) (6.0f * f)) + 1, ln4.i(25.0f * f) + 2, pi3Var2));
        } catch (Exception unused) {
        }
    }
}
