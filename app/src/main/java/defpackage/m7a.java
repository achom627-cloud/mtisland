package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowManager;
import com.pryshedko.mtisland.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m7a implements wq1, mr4, lz7, e13, ks, ms, cc0, zo1, pp7, bs1, kq6, zi1 {
    public static m7a V;
    public static final gg1 X;
    public static final xj1 Y;
    public static final xj1 Z;
    public static final xj1 a0;
    public static final xj1 b0;
    public static final ta1 c0;
    public final /* synthetic */ int U;
    public static final /* synthetic */ m7a W = new m7a(1);
    public static final /* synthetic */ m7a d0 = new m7a(3);
    public static final m7a e0 = new m7a(4);
    public static final /* synthetic */ m7a f0 = new m7a(5);
    public static final m7a g0 = new m7a(6);
    public static final m7a h0 = new m7a(7);
    public static final m7a i0 = new m7a(8);
    public static final /* synthetic */ m7a j0 = new m7a(28);

    static {
        int i = 3;
        X = new gg1(i);
        byte b = 0;
        Y = new xj1(i, b);
        Z = new xj1(4, b);
        a0 = new xj1(5, b);
        int i2 = 6;
        b0 = new xj1(i2, b);
        c0 = new ta1(i2);
    }

    public /* synthetic */ m7a(int i) {
        this.U = i;
    }

    public static dm1 A(int i, long j) {
        return new dm1(j, R.drawable.ic_capsule_text, iu0.D0, 0, 0, Integer.valueOf(i), null, 4056);
    }

    public static synchronized void B() {
        if (V == null) {
            V = new m7a(0);
        }
    }

    public static final void o(wd1 wd1Var) {
        tz6 tz6Var;
        al5 al5Var;
        al5 al5Var2;
        tz6 tz6Var2 = s16.z;
        do {
            tz6Var = s16.z;
            al5Var = (al5) tz6Var.getValue();
            rk5 rk5VarC = al5Var.W;
            md4 md4Var = (md4) rk5VarC.get(wd1Var);
            if (md4Var == null) {
                al5Var2 = al5Var;
            } else {
                Object obj = md4Var.a;
                Object obj2 = md4Var.b;
                ui7 ui7Var = rk5VarC.U;
                ui7 ui7VarV = ui7Var.v(wd1Var != null ? wd1Var.hashCode() : 0, wd1Var, 0);
                if (ui7Var != ui7VarV) {
                    rk5VarC = ui7VarV == null ? rk5.W : new rk5(ui7VarV, rk5VarC.V - 1);
                }
                ro3 ro3Var = ro3.n0;
                if (obj != ro3Var) {
                    Object obj3 = rk5VarC.get(obj);
                    obj3.getClass();
                    rk5VarC = rk5VarC.c(obj, new md4(((md4) obj3).a, obj2));
                }
                if (obj2 != ro3Var) {
                    Object obj4 = rk5VarC.get(obj2);
                    obj4.getClass();
                    rk5VarC = rk5VarC.c(obj2, new md4(obj, ((md4) obj4).b));
                }
                Object obj5 = obj != ro3Var ? al5Var.U : obj2;
                if (obj2 != ro3Var) {
                    obj = al5Var.V;
                }
                al5Var2 = new al5(obj5, obj, rk5VarC);
            }
            if (al5Var == al5Var2) {
                return;
            }
        } while (!tz6Var.j(al5Var, al5Var2));
    }

    public static dm1 p(int i, long j) {
        return x(j, R.drawable.ic_test_dot_8, i, iu0.Z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static xf7 q(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return xf7.Y;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return xf7.X;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return xf7.W;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return xf7.Z;
            }
        } else if (str.equals("SSLv3")) {
            return xf7.a0;
        }
        ev2.o("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static List s() {
        return qz8.l(z(0L, R.drawable.ic_album_player, iu0.h0), z(1L, R.drawable.ic_album_2_player, iu0.i0), z(2L, R.drawable.ic_album_wide_player, iu0.N0), z(3L, R.drawable.ic_album_wide_2_player, iu0.O0));
    }

    public static pd4 u() {
        pd4 pd4VarG = qz8.g();
        pd4VarG.add(z(0L, R.drawable.ic_small_other, iu0.j0));
        pd4VarG.add(z(10L, R.drawable.ic_equalizer_4, iu0.P0));
        pd4VarG.add(z(1L, R.drawable.ic_equalizer, iu0.k0));
        pd4VarG.add(z(11L, R.drawable.ic_equalizer_wide, iu0.Q0));
        if (Build.VERSION.SDK_INT >= 33) {
            pd4VarG.add(z(2L, R.drawable.ic_background_gradient, iu0.l0));
        }
        pd4VarG.add(x(3L, R.drawable.ic_progress_horizontal, 343, iu0.X));
        iu0 iu0Var = iu0.W;
        pd4VarG.add(x(4L, R.drawable.ic_round_circle_progress_2, 24, iu0Var));
        pd4VarG.add(x(5L, R.drawable.ic_round_circle_progress, 25, iu0Var));
        pd4VarG.add(z(6L, R.drawable.ic_progress_with_percentage, iu0.c0));
        pd4VarG.add(z(7L, R.drawable.ic_capsule_text_percent, iu0.F0));
        pd4VarG.add(z(8L, R.drawable.ic_capsule_text_time, iu0.E0));
        pd4VarG.add(z(9L, R.drawable.ic_capsule_text_player, iu0.H0));
        return qz8.f(pd4VarG);
    }

    public static dm1 v(int i, long j) {
        return new dm1(j, i, iu0.U, i, 0, null, null, 4080);
    }

    public static dm1 x(long j, int i, int i2, iu0 iu0Var) {
        return new dm1(j, i, iu0Var, 0, i2, null, null, 4072);
    }

    public static List y() {
        dm1 dm1VarX = x(0L, R.drawable.ic_progress_horizontal, 343, iu0.X);
        iu0 iu0Var = iu0.W;
        return qz8.l(dm1VarX, x(1L, R.drawable.ic_progress_vertical, 343, iu0Var), x(3L, R.drawable.ic_round_circle_progress_3, 344, iu0.Y), x(4L, R.drawable.ic_round_circle_progress_2, 24, iu0Var), x(6L, R.drawable.ic_round_circle_progress, 25, iu0Var), z(2L, R.drawable.ic_progress_with_05_percentage, iu0.c0), z(5L, R.drawable.ic_progress_number, iu0.b0), z(7L, R.drawable.ic_capsule_text_percent, iu0.F0));
    }

    public static dm1 z(long j, int i, iu0 iu0Var) {
        return new dm1(j, i, iu0Var, 0, 0, null, null, 4088);
    }

    @Override // defpackage.cc0
    public byte[] a(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.ks, defpackage.ms
    public float b() {
        return 0.0f;
    }

    @Override // defpackage.kq6
    public t13 c(r37 r37Var) {
        return new tw0(12, r37Var);
    }

    @Override // defpackage.jx2
    public zx4 d() {
        return zx4.e();
    }

    @Override // defpackage.zo1
    public long e(long j, long j2) {
        float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        int i = pb6.a;
        return jFloatToRawIntBits;
    }

    @Override // defpackage.lz7
    public hz7 f(Context context, ec2 ec2Var) {
        ec2Var.getClass();
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        float f = context.getResources().getDisplayMetrics().density;
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new hz7(bounds, f);
    }

    @Override // defpackage.e13
    public long g(float f) {
        return 0L;
    }

    @Override // defpackage.e13
    public float h() {
        return 0.0f;
    }

    @Override // defpackage.e13
    public float i(float f, float f2) {
        return 0.0f;
    }

    @Override // defpackage.zi1
    public /* synthetic */ Object j(d66 d66Var) {
        return new h36(d66Var.d(z09.class));
    }

    @Override // defpackage.ks
    public void k(dc2 dc2Var, int i, int[] iArr, d64 d64Var, int[] iArr2) {
        if (d64Var == d64.U) {
            i18.d(i, iArr, iArr2, false);
        } else {
            i18.d(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.pp7
    public qp7 l() {
        return new nr4();
    }

    @Override // defpackage.ms
    public void m(dc2 dc2Var, int i, int[] iArr, int[] iArr2) {
        i18.d(i, iArr, iArr2, false);
    }

    public void n(lu4 lu4Var, float f, long j, ra3 ra3Var, final int i) {
        lu4 lu4Var2;
        ra3 ra3Var2;
        final long j2;
        final float f2;
        int i2;
        ra3Var.c0(910934799);
        int i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i | 16 | (ra3Var.e(j) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                i2 = i3 & (-113);
                f = 1.0f;
            } else {
                ra3Var.U();
                i2 = i3 & (-113);
            }
            float f3 = f;
            ra3Var.q();
            lu4Var2 = lu4Var;
            ra3Var2 = ra3Var;
            uc9.a(f3, (i2 & 14) | ((i2 >> 3) & 112), 8, j, ra3Var2, lu4Var2);
            j2 = j;
            f2 = f3;
        } else {
            lu4Var2 = lu4Var;
            ra3Var2 = ra3Var;
            j2 = j;
            ra3Var2.U();
            f2 = f;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final lu4 lu4Var3 = lu4Var2;
            m16VarT.d = new n93(lu4Var3, f2, j2, i) { // from class: p77
                public final /* synthetic */ lu4 V;
                public final /* synthetic */ float W;
                public final /* synthetic */ long X;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(3073);
                    this.U.n(this.V, this.W, this.X, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public cf2 r(Context context) {
        cf2 cf2Var;
        context.getClass();
        cf2 cf2Var2 = cf2.k;
        if (cf2Var2 != null) {
            return cf2Var2;
        }
        synchronized (this) {
            cf2Var = cf2.k;
            if (cf2Var == null) {
                Context contextA = qp1.a(context);
                contextA.getClass();
                cf2Var = new cf2(contextA);
                cf2.k = cf2Var;
            }
        }
        return cf2Var;
    }

    @Override // defpackage.e13
    public float t(float f, long j) {
        return 0.0f;
    }

    public String toString() {
        switch (this.U) {
            case 10:
                return "Arrangement#SpaceEvenly";
            case 22:
                int iHashCode = hashCode();
                n58.b(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return j33.o("CreationExtras.Key@", string, "<", m26.a(ju7.class).d(), ">");
            case 23:
                return "SharingStarted.Lazily";
            case 25:
                int iHashCode2 = hashCode();
                n58.b(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return j33.o("CreationExtras.Key@", string2, "<", m26.a(Application.class).d(), ">");
            default:
                return super.toString();
        }
    }

    @Override // defpackage.e13
    public float w(float f, float f2, long j) {
        return 0.0f;
    }
}
