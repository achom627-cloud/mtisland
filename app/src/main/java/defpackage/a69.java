package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a69 {
    public static final v2 a = new v2("CLOSED", 2);

    public static final void a(a01 a01Var, a01 a01Var2, ht0 ht0Var, ye yeVar, ye yeVar2, String str, String str2, String str3, ra3 ra3Var, int i) {
        int i2;
        Object obj;
        a01Var.getClass();
        a01Var2.getClass();
        ht0Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        ra3Var.c0(-1029393349);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ra3Var.f(yeVar) : ra3Var.h(yeVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ra3Var.f(yeVar2) : ra3Var.h(yeVar2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            obj = str;
            i2 |= ra3Var.f(obj) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            obj = str;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.f(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.f(str3) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (4793491 & i3) != 4793490)) {
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(1700883754, new vq3(a01Var, ht0Var, obj, yeVar, 17), ra3Var), i29.c(1779004843, new c7(a01Var2, ht0Var, str2, str3, yeVar2, 3), ra3Var), ra3Var, 27648 | ((i3 >> 6) & 14));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new u05(a01Var, a01Var2, ht0Var, yeVar, yeVar2, str, str2, str3, i, 3);
        }
    }

    public static final void b(hr0 hr0Var, ht0 ht0Var, ra3 ra3Var, int i) {
        hr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(1296595347);
        int i2 = (ra3Var.h(hr0Var) ? 4 : 2) | i | (ra3Var.f(ht0Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            boolean zD = j89.d(ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            a01 a01VarB = hr0Var.b(context, zD, pg1Var);
            a01 a01VarI = hr0Var.i(false, zD, pg1Var);
            us6 us6Var = hr0Var.b;
            qq qqVar = us6Var.p;
            a(a01VarB, a01VarI, ht0Var, qqVar != null ? qqVar.b : null, us6Var.n, us6Var.c, us6Var.h, us6Var.b(), ra3Var, (i2 << 3) & 896);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, hr0Var, ht0Var, 10);
        }
    }

    public static final void c(oj ojVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = ojVar.a;
        arrayList.add(str);
        arrayList.add(r27.Z(str2).toString());
    }

    public static final Object d(og6 og6Var, long j, n93 n93Var) {
        while (true) {
            if (og6Var.Y >= j && !og6Var.g()) {
                return og6Var;
            }
            Object objE = og6Var.e();
            v2 v2Var = a;
            if (objE == v2Var) {
                return v2Var;
            }
            og6 og6Var2 = (og6) ((vl1) objE);
            if (og6Var2 == null) {
                og6Var2 = (og6) n93Var.k(Long.valueOf(og6Var.Y + 1), og6Var);
                if (og6Var.j(og6Var2)) {
                    if (og6Var.g()) {
                        og6Var.i();
                    }
                }
            }
            og6Var = og6Var2;
        }
    }

    public static final void f(String str) {
        str.getClass();
        if (str.length() <= 0) {
            ev2.o("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                n58.b(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in header name: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static final void g(String str, String str2) {
        str.getClass();
        str2.getClass();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                n58.b(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(l18.k(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public abstract void e(kp6 kp6Var, float f, float f2);
}
