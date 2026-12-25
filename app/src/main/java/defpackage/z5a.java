package defpackage;

import android.view.inputmethod.ExtractedText;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z5a {
    public static final void a(lu4 lu4Var, Integer num, int i, x83 x83Var, mo6 mo6Var, ra3 ra3Var, int i2, int i3) {
        int i4;
        mo6 mo6VarA;
        ra3Var.c0(183757614);
        if ((i2 & 6) == 0) {
            i4 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.f(num) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.h(x83Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                mo6VarA = mo6Var;
                int i5 = ra3Var.f(mo6VarA) ? 16384 : 8192;
                i4 |= i5;
            } else {
                mo6VarA = mo6Var;
            }
            i4 |= i5;
        } else {
            mo6VarA = mo6Var;
        }
        int i6 = 0;
        if (ra3Var.R(i4 & 1, (i4 & 9363) != 9362)) {
            ra3Var.W();
            if ((i2 & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                }
            } else if ((i3 & 16) != 0) {
                mo6VarA = t86.a(50);
                i4 &= -57345;
            }
            ra3Var.q();
            int i7 = st6.a;
            lu4 lu4VarE = nt6.e(lu4Var, 56.0f);
            i07 i07Var = jn4.a;
            l57.b(x83Var, lu4VarE, false, mo6VarA, ((hn4) ra3Var.j(i07Var)).a.a, ((hn4) ra3Var.j(i07Var)).a.b, 0.0f, 0.0f, null, null, i29.c(1511537273, new c30(num, i, i6), ra3Var), ra3Var, ((i4 >> 9) & 14) | 14155776 | ((i4 >> 3) & 7168), 772);
        } else {
            ra3Var.U();
        }
        mo6 mo6Var2 = mo6VarA;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new d30(lu4Var, num, i, x83Var, mo6Var2, i2, i3);
        }
    }

    public static final void b(lu4 lu4Var, Integer num, int i, long j, long j2, s86 s86Var, x83 x83Var, ra3 ra3Var, int i2) {
        ra3Var.c0(-951195477);
        int i3 = i2 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(num) ? 32 : 16) | (ra3Var.d(i) ? 256 : 128) | (ra3Var.e(j) ? 2048 : 1024) | (ra3Var.e(j2) ? 16384 : 8192) | (ra3Var.f(s86Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(x83Var) ? 1048576 : 524288);
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            ra3Var.W();
            if ((i2 & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            int i5 = st6.a;
            int i6 = ((i3 >> 18) & 14) | 14155776 | ((i3 >> 6) & 7168);
            int i7 = i3 << 3;
            l57.b(x83Var, nt6.e(lu4Var, 56.0f), false, s86Var, j, j2, 0.0f, 0.0f, null, null, i29.c(-360244426, new c30(num, i, i4), ra3Var), ra3Var, i6 | (57344 & i7) | (i7 & 458752), 772);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e30(lu4Var, num, i, j, j2, s86Var, x83Var, i2);
        }
    }

    public static final void c(final lu4 lu4Var, final Integer num, final String str, final long j, final long j2, final s86 s86Var, final x83 x83Var, ra3 ra3Var, final int i) {
        ra3Var.c0(677761553);
        int i2 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(num) ? 32 : 16) | (ra3Var.f(str) ? 256 : 128) | (ra3Var.e(j) ? 2048 : 1024) | (ra3Var.e(j2) ? 16384 : 8192) | (ra3Var.f(s86Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(x83Var) ? 1048576 : 524288);
        if (ra3Var.R(i2 & 1, (599187 & i2) != 599186)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            int i3 = st6.a;
            int i4 = ((i2 >> 18) & 14) | 14155776 | ((i2 >> 6) & 7168);
            int i5 = i2 << 3;
            l57.b(x83Var, nt6.e(lu4Var, 56.0f), false, s86Var, j, j2, 0.0f, 0.0f, null, null, i29.c(629575590, new ud0(23, num, str), ra3Var), ra3Var, i4 | (57344 & i5) | (i5 & 458752), 772);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(num, str, j, j2, s86Var, x83Var, i) { // from class: f30
                public final /* synthetic */ Integer V;
                public final /* synthetic */ String W;
                public final /* synthetic */ long X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ s86 Z;
                public final /* synthetic */ x83 a0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    z5a.c(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static cf d(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean zT = y27.t(str, "HTTP/1.", false);
        cx5 cx5Var = cx5.W;
        cx5 cx5Var2 = cx5.X;
        if (zT) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                cx5Var = cx5Var2;
            }
        } else if (y27.t(str, "ICY ", false)) {
            i = 4;
        } else {
            if (!y27.t(str, "SOURCETABLE ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 12;
            cx5Var = cx5Var2;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        Integer numU = y27.u(str.substring(i, i2));
        if (numU == null) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int iIntValue = numU.intValue();
        if (str.length() <= i2) {
            strSubstring = "";
        } else {
            if (str.charAt(i2) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            strSubstring = str.substring(i + 4);
        }
        return new cf(cx5Var, iIntValue, strSubstring);
    }

    public static final ExtractedText e(ac7 ac7Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = ac7Var.a.V;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = ac7Var.b;
        extractedText.selectionStart = ad7.f(j);
        extractedText.selectionEnd = ad7.e(j);
        extractedText.flags = !r27.x(ac7Var.a.V, '\n') ? 1 : 0;
        return extractedText;
    }
}
