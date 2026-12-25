package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.util.Size;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hu4 implements mr4, fq7, pw6, dc1, zi1, ib2, tr2, dc0, zo1, n08, wq1, lv5, re6 {
    public static final hu4 V = new hu4(1);
    public static final b66 W = new b66(22);
    public static final hu4 X = new hu4(3);
    public static final hu4 Y = new hu4(4);
    public static final hu4 Z = new hu4(5);
    public static final hu4 a0 = new hu4(6);
    public static final hu4 b0 = new hu4(7);
    public static final hu4 c0 = new hu4(8);
    public static final /* synthetic */ hu4 d0 = new hu4(9);
    public static final /* synthetic */ hu4 e0 = new hu4(27);
    public final /* synthetic */ int U;

    public hu4(es3 es3Var) {
        this.U = 17;
    }

    public static boolean B(pq2 pq2Var, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                wj7[] wj7VarArr = (wj7[]) editable.getSpans(selectionStart, iMin, wj7.class);
                if (wj7VarArr != null && wj7VarArr.length > 0) {
                    for (wj7 wj7Var : wj7VarArr) {
                        int spanStart = editable.getSpanStart(wj7Var);
                        int spanEnd = editable.getSpanEnd(wj7Var);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    pq2Var.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    pq2Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static long C(float f, float f2, float f3) {
        int i = ef1.k;
        d76 d76Var = kg1.e;
        if (0.0f > f || f > 360.0f || 0.0f > f2 || f2 > 1.0f || 0.0f > f3 || f3 > 1.0f) {
            StringBuilder sbP = hi0.p("HSV (", f, ", ", f2, ", ");
            sbP.append(f3);
            sbP.append(") must be in range (0..360, 0..1, 0..1)");
            uv3.a(sbP.toString());
        }
        return hw4.a(D(5, f, f2, f3), D(3, f, f2, f3), D(1, f, f2, f3), 1.0f, d76Var);
    }

    public static float D(int i, float f, float f2, float f3) {
        float f4 = ((f / 60.0f) + i) % 6.0f;
        return f3 - (Math.max(0.0f, Math.min(f4, Math.min(4.0f - f4, 1.0f))) * (f2 * f3));
    }

    public static dm1 E(hu4 hu4Var, long j, int i) {
        return new dm1(j, i, iu0.U, i, 0, null, null, 3952);
    }

    public static dm1 F(hu4 hu4Var, long j, int i, iu0 iu0Var, int i2) {
        if ((i2 & 4) != 0) {
            iu0Var = iu0.Z;
        }
        hu4Var.getClass();
        return new dm1(j, R.drawable.ic_test_dot_8, iu0Var, 0, i, null, null, 3944);
    }

    public static dm1 G(hu4 hu4Var, long j, iu0 iu0Var, Integer num, Integer num2, int i) {
        Integer num3 = (i & 4) != 0 ? null : num;
        return new dm1(j, num3 != null ? num3.intValue() : R.drawable.ic_test_dot_8, iu0Var, 0, 0, null, (i & 8) != 0 ? null : num2, 3064);
    }

    public static dm1 H(int i, long j) {
        return new dm1(j, R.drawable.ic_capsule_text, iu0.D0, 0, 0, Integer.valueOf(i), null, 4056);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    public static z47 I(int i, Size size, lx lxVar, int i2, x47 x47Var, b27 b27Var) {
        LinkedHashMap linkedHashMap = lxVar.f;
        size.getClass();
        x47Var.getClass();
        b27Var.getClass();
        y47 y47Var = (y47) z47.h.get(Integer.valueOf(i));
        if (y47Var == null) {
            y47Var = y47.U;
        }
        w47 w47Var = w47.NOT_SUPPORT;
        Size size2 = rt6.a;
        int height = size.getHeight() * size.getWidth();
        if (i2 == 1) {
            if (height <= rt6.a((Size) lxVar.b.get(Integer.valueOf(i)))) {
                w47Var = w47.S720P_16_9;
            } else if (height <= rt6.a((Size) lxVar.d.get(Integer.valueOf(i)))) {
                w47Var = w47.S1440P_4_3;
            }
        } else if (x47Var == x47.U) {
            Size size3 = (Size) linkedHashMap.get(Integer.valueOf(i));
            for (w47 w47Var2 : z47.f) {
                if (size.equals(w47Var2.V)) {
                    w47Var = w47Var2;
                    break;
                }
            }
            if (w47Var == w47.NOT_SUPPORT && size.equals(size3)) {
                w47Var = w47.MAXIMUM;
            }
        } else if (height <= rt6.a(lxVar.a)) {
            w47Var = w47.VGA;
        } else {
            Size size4 = lxVar.c;
            if (height <= size4.getHeight() * size4.getWidth()) {
                w47Var = w47.PREVIEW;
            } else {
                Size size5 = lxVar.e;
                if (height <= size5.getHeight() * size5.getWidth()) {
                    w47Var = w47.RECORD;
                } else {
                    Size size6 = (Size) linkedHashMap.get(Integer.valueOf(i));
                    Size size7 = (Size) lxVar.i.get(Integer.valueOf(i));
                    if (size6 != null) {
                        if (height <= size6.getHeight() * size6.getWidth()) {
                            if (i2 != 2) {
                                w47Var = w47.MAXIMUM;
                            } else if (size7 != null) {
                                if (height <= size7.getHeight() * size7.getWidth()) {
                                    w47Var = w47.ULTRA_MAXIMUM;
                                }
                            }
                        } else if (size7 != null) {
                            if (height <= size7.getHeight() * size7.getWidth()) {
                                w47Var = w47.ULTRA_MAXIMUM;
                            }
                        }
                    } else if (i2 != 2) {
                        w47Var = w47.MAXIMUM;
                    } else if (size7 != null) {
                        if (height <= size7.getHeight() * size7.getWidth()) {
                            w47Var = w47.ULTRA_MAXIMUM;
                        }
                    }
                }
            }
        }
        return f(y47Var, w47Var, b27Var);
    }

    public static z47 f(y47 y47Var, w47 w47Var, b27 b27Var) {
        w47Var.getClass();
        b27Var.getClass();
        return new z47(y47Var, w47Var, b27Var);
    }

    public static dm1 h(hu4 hu4Var, long j, int i, float f, int i2) {
        if ((i2 & 4) != 0) {
            f = 22.0f;
        }
        hs1 hs1Var = (i2 & 8) != 0 ? j69.a : hs1.V;
        hu4Var.getClass();
        dm1 dm1VarF = F(hu4Var, j, i, null, 12);
        ch2 ch2Var = new ch2(f);
        hs1Var.getClass();
        return dm1.a(dm1VarF, 0L, null, Boolean.TRUE, ch2Var, hs1Var, jq3.X, false, 3135);
    }

    public ArrayList A() {
        return q39.d(0L, qz8.l(F(this, 2L, 306, null, 12), F(this, 0L, 307, null, 12), F(this, 1L, 312, null, 12), F(this, 10L, 313, null, 12), F(this, 5L, 314, null, 12), F(this, 3L, 315, null, 12), F(this, 4L, 316, null, 12), F(this, 9L, 317, null, 12), F(this, 8L, 318, null, 12), F(this, 18L, 319, null, 12), F(this, 19L, 308, null, 12), F(this, 6L, 309, null, 12), F(this, 7L, 310, null, 12), F(this, 20L, 311, null, 12), H(R.string.capsule_text_off, 11L), H(R.string.capsule_text_disabled, 14L), H(R.string.capsule_text_inactive, 15L), H(R.string.capsule_text_stopped, 21L)));
    }

    @Override // defpackage.dc0
    public byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.ib2
    public boolean b(SSLSocket sSLSocket) {
        return y27.t(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.pw6
    public boolean c(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // defpackage.ib2
    public zw6 d(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new fh(superclass);
    }

    @Override // defpackage.zo1
    public long e(long j, long j2) {
        if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
            int i = pb6.a;
            return jFloatToRawIntBits;
        }
        float fA = d59.a(j, j2);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        int i2 = pb6.a;
        return jFloatToRawIntBits2;
    }

    public List i() {
        return qz8.l(F(this, 0L, 118, null, 12), F(this, 11L, 119, null, 12), F(this, 5L, 123, null, 12), F(this, 1L, 124, null, 12), F(this, 2L, 125, null, 12), F(this, 12L, 126, null, 12), F(this, 13L, 127, null, 12), F(this, 14L, 128, null, 12), F(this, 15L, 129, null, 12), F(this, 3L, 130, null, 12), F(this, 4L, 120, null, 12), F(this, 6L, 121, null, 12), F(this, 16L, 122, null, 12), H(R.string.capsule_text_bt, 9L), H(R.string.capsule_text_bluetooth, 7L), H(R.string.capsule_text_bt_on, 17L), H(R.string.capsule_text_paired, 18L));
    }

    @Override // defpackage.zi1
    public Object j(d66 d66Var) {
        switch (this.U) {
            case 9:
                return new sv4(d66Var.e(rv4.class));
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new jt4();
            default:
                return new v09((x69) d66Var.b(x69.class), (nw2) d66Var.b(nw2.class), (ht4) d66Var.b(ht4.class));
        }
    }

    public List k() {
        iu0 iu0Var = iu0.f0;
        dm1 dm1VarF = F(this, 0L, 6, iu0Var, 8);
        dm1 dm1VarF2 = F(this, 1L, 7, iu0Var, 8);
        iu0 iu0Var2 = iu0.g0;
        return qz8.l(dm1VarF, dm1VarF2, F(this, 2L, 6, iu0Var2, 8), F(this, 3L, 7, iu0Var2, 8), G(this, 4L, iu0.e0, Integer.valueOf(R.drawable.ic_progress_with_percentage), null, 8), G(this, 5L, iu0.d0, Integer.valueOf(R.drawable.ic_progress_number), null, 8), G(this, 6L, iu0.F0, Integer.valueOf(R.drawable.ic_capsule_text_percent), null, 8));
    }

    @Override // defpackage.n08
    public c40 l(int i, int i2, uz uzVar, String str) {
        n08 ro3Var;
        int i3 = 0;
        int i4 = 2;
        int i5 = 1;
        switch (uzVar.ordinal()) {
            case 0:
                ro3Var = new ro3(11);
                break;
            case 1:
                ro3Var = new he1();
                break;
            case 2:
                ro3Var = new iq3(i4);
                break;
            case 3:
                ro3Var = new iq3(3);
                break;
            case 4:
                ro3Var = new iq3(i5);
                break;
            case 5:
                ro3Var = new g68(14);
                break;
            case 6:
                ro3Var = new im2(i5);
                break;
            case 7:
                ro3Var = new im2(i3);
                break;
            case 8:
                ro3Var = new iq3(i3);
                break;
            case 9:
            case 12:
            case 13:
            default:
                e83.y(uzVar, "No encoder available for format ");
                return null;
            case 10:
                ro3Var = new ro3(20);
                break;
            case 11:
                ro3Var = new k6a(21);
                break;
            case 14:
                ro3Var = new th7(1);
                break;
            case 15:
                ro3Var = new im2(i4);
                break;
        }
        return ro3Var.l(i, i2, uzVar, str);
    }

    @Override // defpackage.lv5
    public void m() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.lv5
    public void n(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // defpackage.tr2
    public void o(xr2 xr2Var) {
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            boolean zB = xr2Var.b();
            sb = xr2Var.c;
            if (!zB) {
                break;
            }
            sb2.append(xr2Var.a());
            int i = xr2Var.d + 1;
            xr2Var.d = i;
            if (l3a.h(xr2Var.a, i, 5) != 5) {
                xr2Var.e = 0;
                break;
            }
        }
        int length = sb2.length() - 1;
        int length2 = sb.length() + length + 1;
        xr2Var.c(length2);
        boolean z = xr2Var.f.b - length2 > 0;
        if (xr2Var.b() || z) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else if (length > 1555) {
                ev2.r(kq5.n("Message length not in valid ranges: ", length));
                return;
            } else {
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length3 = sb2.length();
        for (int i2 = 0; i2 < length3; i2++) {
            int length4 = (((sb.length() + 1) * 149) % 255) + 1 + sb2.charAt(i2);
            if (length4 > 255) {
                length4 -= 256;
            }
            xr2Var.d((char) length4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dc1
    public void p(cn3 cn3Var, e67 e67Var) {
        rp1 rp1Var = null;
        switch (this.U) {
            case 7:
                o93 o93Var = (o93) e67Var;
                cn3Var.getClass();
                k6a k6aVar = fp3.b;
                pu puVar = qn3.a;
                wl1 wl1Var = (wl1) cn3Var.b0.d(qn3.a);
                Object objD = wl1Var != null ? wl1Var.d(fp3.c) : null;
                if (objD != null) {
                    ((fp3) objD).a.add(new t23(o93Var, cn3Var, (rp1) null));
                    return;
                }
                StringBuilder sb = new StringBuilder("Plugin ");
                sb.append(k6aVar);
                pu puVar2 = fp3.c;
                sb.append(" is not installed. Consider using `install(");
                sb.append(puVar2);
                sb.append(")` in client config first.");
                throw new IllegalStateException(sb.toString());
            default:
                cn3Var.getClass();
                cn3Var.X.f(ho3.l, new db((q93) e67Var, rp1Var, 7));
                return;
        }
    }

    public ArrayList q() {
        return q39.d(0L, qz8.l(F(this, 2L, 156, null, 12), F(this, 0L, 157, null, 12), F(this, 1L, 160, null, 12), F(this, 7L, 161, null, 12), F(this, 15L, 162, null, 12), F(this, 6L, 163, null, 12), F(this, 5L, 164, null, 12), F(this, 16L, 165, null, 12), F(this, 17L, 166, null, 12), F(this, 3L, 167, null, 12), F(this, 4L, 158, null, 12), F(this, 18L, 159, null, 12), H(R.string.capsule_text_on, 10L), H(R.string.capsule_text_ok, 11L), H(R.string.capsule_text_done, 12L), H(R.string.capsule_text_active, 13L), H(R.string.capsule_text_enabled, 14L), H(R.string.capsule_text_ready, 19L)));
    }

    public ArrayList r() {
        return q39.d(0L, qz8.l(h(this, 1L, 94, 24.0f, 8), h(this, 15L, 95, 0.0f, 12), h(this, 17L, 98, 0.0f, 12), h(this, 0L, 99, 24.0f, 8), h(this, 20L, 100, 0.0f, 12), h(this, 22L, 101, 0.0f, 12), h(this, 24L, 102, 0.0f, 12), h(this, 26L, 103, 0.0f, 12), h(this, 27L, 104, 0.0f, 12), h(this, 29L, 105, 0.0f, 12), h(this, 2L, 96, 22.0f, 8), h(this, 3L, 97, 22.0f, 8), E(this, 4L, R.drawable.ic_airplane_off_5), E(this, 9L, R.drawable.ic_airplane_5), H(R.string.capsule_text_flight, 12L), H(R.string.capsule_text_airplane, 11L), H(R.string.capsule_text_flight_off, 13L), H(R.string.capsule_text_airplane_off, 10L), H(R.string.capsule_text_online, 30L), H(R.string.capsule_text_landed, 31L)));
    }

    public ArrayList s() {
        return q39.d(12L, qz8.l(F(this, 1L, 94, null, 12), F(this, 8L, 95, null, 12), F(this, 9L, 98, null, 12), F(this, 10L, 99, null, 12), F(this, 11L, 100, null, 12), F(this, 12L, 101, null, 12), F(this, 13L, 102, null, 12), F(this, 14L, 103, null, 12), F(this, 0L, 104, null, 12), F(this, 15L, 105, null, 12), F(this, 2L, 96, null, 12), F(this, 3L, 97, null, 12), E(this, 4L, R.drawable.ic_airplane_5), H(R.string.capsule_text_flight, 6L), H(R.string.capsule_text_airplane, 5L), H(R.string.capsule_text_flight_mode, 7L), H(R.string.capsule_text_flight_on, 16L)));
    }

    public ArrayList t() {
        return q39.d(0L, qz8.l(F(this, 0L, 137, null, 12), F(this, 11L, 138, null, 12), F(this, 12L, 148, null, 12), F(this, 13L, 149, null, 12), F(this, 1L, 150, null, 12), F(this, 2L, 151, null, 12), F(this, 14L, 152, null, 12), F(this, 15L, 153, null, 12), F(this, 3L, 154, null, 12), F(this, 16L, 155, null, 12), F(this, 4L, 139, null, 12), F(this, 5L, 140, null, 12), F(this, 6L, 141, null, 12), F(this, 17L, 142, null, 12), F(this, 18L, 143, null, 12), F(this, 19L, 144, null, 12), F(this, 20L, 145, null, 12), F(this, 21L, 146, null, 12), F(this, 7L, 269, null, 12), H(R.string.capsule_text_power, 10L), H(R.string.capsule_text_charging, 8L), H(R.string.capsule_text_plugged_in, 9L), H(R.string.capsule_text_charge, 22L), H(R.string.capsule_text_ac, 23L), H(R.string.capsule_text_connected, 24L)));
    }

    public String toString() {
        switch (this.U) {
            case 6:
                return "ReferentialEqualityPolicy";
            default:
                return super.toString();
        }
    }

    public ArrayList u() {
        return q39.d(0L, qz8.l(h(this, 0L, 137, 0.0f, 12), h(this, 10L, 138, 0.0f, 12), h(this, 11L, 148, 0.0f, 12), h(this, 12L, 149, 0.0f, 12), h(this, 1L, 150, 20.0f, 8), h(this, 2L, 151, 20.0f, 8), h(this, 13L, 152, 0.0f, 12), h(this, 14L, 153, 0.0f, 12), h(this, 3L, 154, 20.0f, 8), h(this, 15L, 155, 0.0f, 12), h(this, 4L, 139, 0.0f, 12), h(this, 5L, 140, 0.0f, 12), h(this, 6L, 141, 0.0f, 12), h(this, 16L, 142, 0.0f, 12), h(this, 17L, 143, 0.0f, 12), h(this, 18L, 144, 0.0f, 12), h(this, 19L, 145, 0.0f, 12), h(this, 20L, 146, 0.0f, 12), h(this, 7L, 269, 0.0f, 12), H(R.string.capsule_text_unplugged, 8L), H(R.string.capsule_text_on_battery, 9L), H(R.string.capsule_text_battery, 21L), H(R.string.capsule_text_disconnected, 22L)));
    }

    public ArrayList v() {
        return q39.d(0L, qz8.l(F(this, 0L, 181, null, 12), F(this, 5L, 182, null, 12), F(this, 11L, 185, null, 12), F(this, 12L, 186, null, 12), F(this, 13L, 187, null, 12), F(this, 14L, 188, null, 12), F(this, 6L, 189, null, 12), F(this, 7L, 190, null, 12), F(this, 1L, 191, null, 12), F(this, 2L, 192, null, 12), F(this, 3L, 183, null, 12), F(this, 4L, 184, null, 12), H(R.string.capsule_text_audio, 9L), H(R.string.capsule_text_connected, 10L), H(R.string.capsule_text_headphones, 8L), H(R.string.capsule_text_buds, 15L), H(R.string.capsule_text_paired, 16L)));
    }

    public ArrayList w() {
        return q39.d(6L, qz8.l(h(this, 6L, 193, 24.0f, 8), h(this, 1L, 194, 0.0f, 12), h(this, 3L, 199, 20.0f, 8), h(this, 2L, 200, 20.0f, 8), h(this, 16L, 201, 0.0f, 12), h(this, 18L, 202, 0.0f, 12), h(this, 20L, 203, 0.0f, 12), h(this, 22L, 204, 0.0f, 12), h(this, 24L, 205, 0.0f, 12), h(this, 26L, 206, 0.0f, 12), h(this, 5L, 195, 24.0f, 8), h(this, 28L, 196, 0.0f, 12), h(this, 30L, 197, 0.0f, 12), h(this, 4L, 198, 24.0f, 8), H(R.string.capsule_text_hotspot, 13L), H(R.string.capsule_text_stopped, 14L), H(R.string.capsule_text_hotspot_off, 12L), H(R.string.capsule_text_sharing_off, 31L)));
    }

    public ArrayList x() {
        return q39.d(0L, qz8.l(F(this, 0L, 193, null, 12), F(this, 1L, 194, null, 12), F(this, 3L, 199, null, 12), F(this, 2L, 200, null, 12), F(this, 9L, 201, null, 12), F(this, 10L, 202, null, 12), F(this, 11L, 203, null, 12), F(this, 12L, 204, null, 12), F(this, 13L, 205, null, 12), F(this, 14L, 206, null, 12), F(this, 5L, 195, null, 12), F(this, 15L, 196, null, 12), F(this, 16L, 197, null, 12), F(this, 4L, 198, null, 12), H(R.string.capsule_text_hotspot, 6L), H(R.string.capsule_text_sharing, 7L), H(R.string.capsule_text_tethering, 8L), H(R.string.capsule_text_hotspot_on, 17L)));
    }

    public ArrayList y() {
        return q39.d(1L, qz8.l(F(this, 1L, 292, null, 12), F(this, 0L, 293, null, 12), F(this, 9L, 298, null, 12), F(this, 10L, 299, null, 12), F(this, 11L, 300, null, 12), F(this, 12L, 301, null, 12), F(this, 13L, 302, null, 12), F(this, 5L, 303, null, 12), F(this, 2L, 294, null, 12), F(this, 3L, 295, null, 12), F(this, 4L, 296, null, 12), F(this, 14L, 297, null, 12), H(R.string.capsule_text_vpn, 6L), H(R.string.capsule_text_secure, 7L), H(R.string.capsule_text_protected, 8L), H(R.string.capsule_text_vpn_on, 15L), H(R.string.capsule_text_private, 16L), H(R.string.capsule_text_connected, 17L)));
    }

    public ArrayList z() {
        return q39.d(19L, qz8.l(h(this, 19L, 320, 0.0f, 12), h(this, 1L, 321, 24.0f, 8), h(this, 21L, 326, 0.0f, 12), h(this, 3L, 327, 22.0f, 8), h(this, 2L, 328, 22.0f, 8), h(this, 5L, 329, 24.0f, 8), h(this, 4L, 330, 20.0f, 8), h(this, 13L, 331, 0.0f, 12), h(this, 22L, 332, 0.0f, 12), F(this, 6L, 333, null, 12), F(this, 23L, 322, null, 12), h(this, 25L, 323, 0.0f, 12), h(this, 0L, 324, 0.0f, 12), h(this, 27L, 325, 0.0f, 12), H(R.string.capsule_text_wifi, 15L), H(R.string.capsule_text_offline, 16L), H(R.string.capsule_text_no_wifi, 17L), H(R.string.capsule_text_wifi_off, 14L), H(R.string.capsule_text_no_signal, 28L), H(R.string.capsule_text_disconnected, 29L)));
    }

    public /* synthetic */ hu4(int i) {
        this.U = i;
    }

    @Override // defpackage.re6
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // defpackage.re6
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
