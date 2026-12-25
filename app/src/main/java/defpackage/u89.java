package defpackage;

import com.pryshedko.mtisland.R;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u89 {
    public static final void a(boolean z, x83 x83Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        ra3Var.c0(1683695904);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            l59.b(new u65(fg1Var.h, fg1Var.i, fg1Var.g, fg1Var.f), z ? R.drawable.ic_moon_scaled : R.drawable.ic_sun_scaled, p6a.c(z ? R.string.colors_day_night_hint_night_title : R.string.colors_day_night_hint_day_title, ra3Var), p6a.c(z ? R.string.colors_day_night_hint_night : R.string.colors_day_night_hint_day, ra3Var), null, x83Var, null, null, ra3Var, (i2 << 12) & 458752, 208);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new py(i, 1, x83Var, z);
        }
    }

    public static final pd4 b(x83 x83Var, x83 x83Var2) {
        x83Var2.getClass();
        pd4 pd4VarG = qz8.g();
        if (x83Var != null) {
            pd4VarG.add(new lk3(R.drawable.ic_edit, R.string.palette_control_edit, false, null, x83Var));
        }
        pd4VarG.add(new lk3(R.drawable.ic_delete, R.string.palette_control_delete, true, 54, x83Var2));
        return qz8.f(pd4VarG);
    }

    public static int c(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (hz8.a[roundingMode.ordinal()]) {
            case 1:
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i3;
                }
                if (iAbs2 <= 0) {
                    return i3;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i3 + i5;
    }
}
