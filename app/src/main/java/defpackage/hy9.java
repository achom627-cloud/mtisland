package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hy9 {
    public static final void a(final List list, final lu4 lu4Var, final long j, final long j2, ra3 ra3Var, final int i) {
        m16 m16VarT;
        n93 n93Var;
        list.getClass();
        ra3Var.c0(471722867);
        int i2 = i | (ra3Var.d(R.string.featured_on) ? 4 : 2) | (ra3Var.f(list) ? 32 : 16) | (ra3Var.f(lu4Var) ? 256 : 128) | (ra3Var.e(j) ? 2048 : 1024) | (ra3Var.e(j2) ? 16384 : 8192);
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            if (list.isEmpty()) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                }
                final int i3 = 0;
                n93Var = new n93(list, lu4Var, j, j2, i, i3) { // from class: xy2
                    public final /* synthetic */ int U;
                    public final /* synthetic */ List V;
                    public final /* synthetic */ lu4 W;
                    public final /* synthetic */ long X;
                    public final /* synthetic */ long Y;

                    {
                        this.U = i3;
                    }

                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i4 = this.U;
                        mm7 mm7Var = mm7.a;
                        switch (i4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(1);
                                hy9.a(this.V, this.W, this.X, this.Y, (ra3) obj, iJ);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iJ2 = hv9.j(1);
                                hy9.a(this.V, this.W, this.X, this.Y, (ra3) obj, iJ2);
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                e0a.b(lu4Var, i18.d, new ls(4.0f, true, new ev2(2)), ro3.f0, 0, 0, i29.c(-1528459602, new yy2(j, list, (gi) ra3Var.j(ol1.s), j2), ra3Var), ra3Var, ((i2 >> 6) & 14) | 1576368, 48);
            }
            m16VarT.d = n93Var;
        }
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i4 = 1;
            n93Var = new n93(list, lu4Var, j, j2, i, i4) { // from class: xy2
                public final /* synthetic */ int U;
                public final /* synthetic */ List V;
                public final /* synthetic */ lu4 W;
                public final /* synthetic */ long X;
                public final /* synthetic */ long Y;

                {
                    this.U = i4;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    int i5 = this.U;
                    mm7 mm7Var = mm7.a;
                    switch (i5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(1);
                            hy9.a(this.V, this.W, this.X, this.Y, (ra3) obj, iJ);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iJ2 = hv9.j(1);
                            hy9.a(this.V, this.W, this.X, this.Y, (ra3) obj, iJ2);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static float b(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float fA = j33.a(f, f6, (((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3), 0.5f);
        return fA < 0.0f ? -fA : fA;
    }

    public static boolean c() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                return false;
            }
        }
        return y27.n(Build.DEVICE, "m55xq", true);
    }
}
