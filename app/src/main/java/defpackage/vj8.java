package defpackage;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vj8 {
    public static final Logger a = Logger.getLogger(vj8.class.getName());

    private vj8() {
    }

    public static Object a(String str) {
        m59 m59Var = new m59(new StringReader(str));
        try {
            Object objB = b(m59Var);
            try {
                return objB;
            } catch (IOException e) {
                return objB;
            }
        } finally {
            try {
                m59Var.close();
            } catch (IOException e2) {
                a.logp(Level.WARNING, "io.grpc.internal.JsonParser", "parse", "Failed to close", (Throwable) e2);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Object b(m59 m59Var) throws IOException {
        String strY;
        String string;
        double d;
        boolean zG = m59Var.g();
        char[] cArr = m59Var.V;
        c89.k("unexpected end of JSON", zG);
        int iR = m59Var.r() - 1;
        boolean z = true;
        if (iR == 0) {
            int iH = m59Var.b0;
            if (iH == 0) {
                iH = m59Var.h();
            }
            if (iH != 3) {
                throw m59Var.R("BEGIN_ARRAY");
            }
            m59Var.E(1);
            m59Var.i0[m59Var.g0 - 1] = 0;
            m59Var.b0 = 0;
            ArrayList arrayList = new ArrayList();
            while (m59Var.g()) {
                arrayList.add(b(m59Var));
            }
            c89.k("Bad token: ".concat(m59Var.I()), m59Var.r() == 2);
            int iH2 = m59Var.b0;
            if (iH2 == 0) {
                iH2 = m59Var.h();
            }
            if (iH2 != 4) {
                throw m59Var.R("END_ARRAY");
            }
            int i = m59Var.g0;
            m59Var.g0 = i - 1;
            int[] iArr = m59Var.i0;
            int i2 = i - 2;
            iArr[i2] = iArr[i2] + 1;
            m59Var.b0 = 0;
            return Collections.unmodifiableList(arrayList);
        }
        if (iR == 2) {
            int iH3 = m59Var.b0;
            if (iH3 == 0) {
                iH3 = m59Var.h();
            }
            if (iH3 != 1) {
                throw m59Var.R("BEGIN_OBJECT");
            }
            m59Var.E(3);
            m59Var.b0 = 0;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (m59Var.g()) {
                int iH4 = m59Var.b0;
                if (iH4 == 0) {
                    iH4 = m59Var.h();
                }
                switch (iH4) {
                    case 12:
                        strY = m59Var.y('\'');
                        break;
                    case 13:
                        strY = m59Var.y('\"');
                        break;
                    case 14:
                        strY = m59Var.z();
                        break;
                    default:
                        throw m59Var.R("a name");
                }
                m59Var.b0 = 0;
                m59Var.h0[m59Var.g0 - 1] = strY;
                c89.h(strY, "Duplicate key found: %s", !linkedHashMap.containsKey(strY));
                linkedHashMap.put(strY, b(m59Var));
            }
            c89.k("Bad token: ".concat(m59Var.I()), m59Var.r() == 4);
            int iH5 = m59Var.b0;
            if (iH5 == 0) {
                iH5 = m59Var.h();
            }
            if (iH5 != 2) {
                throw m59Var.R("END_OBJECT");
            }
            int i3 = m59Var.g0;
            int i4 = i3 - 1;
            m59Var.g0 = i4;
            m59Var.h0[i4] = null;
            int[] iArr2 = m59Var.i0;
            int i5 = i3 - 2;
            iArr2[i5] = iArr2[i5] + 1;
            m59Var.b0 = 0;
            return Collections.unmodifiableMap(linkedHashMap);
        }
        if (iR == 5) {
            int iH6 = m59Var.b0;
            if (iH6 == 0) {
                iH6 = m59Var.h();
            }
            if (iH6 == 15) {
                string = Long.toString(m59Var.c0);
            } else if (iH6 != 16) {
                switch (iH6) {
                    case 8:
                        string = m59Var.y('\'');
                        break;
                    case 9:
                        string = m59Var.y('\"');
                        break;
                    case 10:
                        string = m59Var.z();
                        break;
                    case 11:
                        string = m59Var.e0;
                        m59Var.e0 = null;
                        break;
                    default:
                        throw m59Var.R("a string");
                }
            } else {
                string = new String(cArr, m59Var.W, m59Var.d0);
                m59Var.W += m59Var.d0;
            }
            m59Var.b0 = 0;
            int[] iArr3 = m59Var.i0;
            int i6 = m59Var.g0 - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return string;
        }
        if (iR != 6) {
            if (iR != 7) {
                if (iR != 8) {
                    ev2.r("Bad token: ".concat(m59Var.I()));
                    return null;
                }
                int iH7 = m59Var.b0;
                if (iH7 == 0) {
                    iH7 = m59Var.h();
                }
                if (iH7 != 7) {
                    throw m59Var.R("null");
                }
                m59Var.b0 = 0;
                int[] iArr4 = m59Var.i0;
                int i7 = m59Var.g0 - 1;
                iArr4[i7] = iArr4[i7] + 1;
                return null;
            }
            int iH8 = m59Var.b0;
            if (iH8 == 0) {
                iH8 = m59Var.h();
            }
            if (iH8 == 5) {
                m59Var.b0 = 0;
                int[] iArr5 = m59Var.i0;
                int i8 = m59Var.g0 - 1;
                iArr5[i8] = iArr5[i8] + 1;
            } else {
                if (iH8 != 6) {
                    throw m59Var.R("a boolean");
                }
                m59Var.b0 = 0;
                int[] iArr6 = m59Var.i0;
                int i9 = m59Var.g0 - 1;
                iArr6[i9] = iArr6[i9] + 1;
                z = false;
            }
            return Boolean.valueOf(z);
        }
        int iH9 = m59Var.b0;
        if (iH9 == 0) {
            iH9 = m59Var.h();
        }
        if (iH9 != 15) {
            if (iH9 != 16) {
                switch (iH9) {
                    case 8:
                    case 9:
                        m59Var.e0 = m59Var.y(iH9 == 8 ? '\'' : '\"');
                        break;
                    case 10:
                        m59Var.e0 = m59Var.z();
                        break;
                    case 11:
                        break;
                    default:
                        throw m59Var.R("a double");
                }
            } else {
                int i10 = m59Var.W;
                int i11 = m59Var.d0;
                m59Var.e0 = new String(cArr, i10, i11);
                m59Var.W = i10 + i11;
            }
            m59Var.b0 = 11;
            try {
                d = Double.parseDouble(m59Var.e0);
                if (Double.isNaN(d) || Double.isInfinite(d)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 33);
                    sb.append("JSON forbids NaN and infinities: ");
                    sb.append(d);
                    m59Var.Q(sb.toString());
                    throw null;
                }
                m59Var.e0 = null;
                m59Var.b0 = 0;
                int[] iArr7 = m59Var.i0;
                int i12 = m59Var.g0 - 1;
                iArr7[i12] = iArr7[i12] + 1;
            } catch (NumberFormatException e) {
                String str = m59Var.e0;
                String strM = m59Var.m();
                NumberFormatException numberFormatException = new NumberFormatException(kq5.r(new StringBuilder(String.valueOf(str).length() + 26 + strM.length()), "Expected a double but was ", str, strM));
                numberFormatException.initCause(e);
                throw numberFormatException;
            }
        } else {
            m59Var.b0 = 0;
            int[] iArr8 = m59Var.i0;
            int i13 = m59Var.g0 - 1;
            iArr8[i13] = iArr8[i13] + 1;
            d = m59Var.c0;
        }
        return Double.valueOf(d);
    }
}
