package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bd extends r1 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final kx4 H0;
    public final lx4 A0;
    public tk6 B0;
    public boolean C0;
    public final jx4 D0;
    public final b0 E0;
    public final ArrayList F0;
    public final vc G0;
    public final uc X;
    public int Y = Integer.MIN_VALUE;
    public final vc Z = new vc(this, 0);
    public final AccessibilityManager a0;
    public long b0;
    public List c0;
    public final xc d0;
    public int e0;
    public int f0;
    public i2 g0;
    public i2 h0;
    public boolean i0;
    public final lx4 j0;
    public final lx4 k0;
    public final hy6 l0;
    public final hy6 m0;
    public int n0;
    public Integer o0;
    public final at p0;
    public final o90 q0;
    public boolean r0;
    public yc s0;
    public lx4 t0;
    public final mx4 u0;
    public final jx4 v0;
    public final jx4 w0;
    public final String x0;
    public final String y0;
    public final uu4 z0;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        kx4 kx4Var = ix3.a;
        kx4 kx4Var2 = new kx4(32);
        int i = kx4Var2.b;
        if (i < 0) {
            ev2.j("");
            return;
        }
        int i2 = i + 32;
        kx4Var2.b(i2);
        int[] iArr2 = kx4Var2.a;
        int i3 = kx4Var2.b;
        if (i != i3) {
            bt.j(i2, i, i3, iArr2, iArr2);
        }
        bt.n(i, 0, 12, iArr, iArr2);
        kx4Var2.b += 32;
        H0 = kx4Var2;
    }

    public bd(uc ucVar) {
        this.X = ucVar;
        Object systemService = ucVar.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.a0 = (AccessibilityManager) systemService;
        this.b0 = 100L;
        new Handler(Looper.getMainLooper());
        this.d0 = new xc(this);
        this.e0 = Integer.MIN_VALUE;
        this.f0 = Integer.MIN_VALUE;
        this.j0 = new lx4();
        this.k0 = new lx4();
        this.l0 = new hy6(0);
        this.m0 = new hy6(0);
        this.n0 = -1;
        this.p0 = new at(0);
        int i = 1;
        this.q0 = d58.a(1, null, null, 6);
        this.r0 = true;
        lx4 lx4Var = kx3.a;
        lx4Var.getClass();
        this.t0 = lx4Var;
        this.u0 = new mx4();
        this.v0 = new jx4();
        this.w0 = new jx4();
        this.x0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.y0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.z0 = new uu4(20);
        this.A0 = new lx4();
        this.B0 = new tk6(ucVar.getSemanticsOwner().a(), lx4Var);
        int i2 = gx3.a;
        this.D0 = new jx4();
        ucVar.addOnAttachStateChangeListener(this);
        this.E0 = new b0(i, this);
        this.F0 = new ArrayList();
        this.G0 = new vc(this, i);
    }

    public static Rect G(c89 c89Var, float f, float f2) {
        if (!(c89Var instanceof de5) && !(c89Var instanceof ee5)) {
            return null;
        }
        x16 x16VarD = c89Var.d();
        return new Rect((int) (x16VarD.a + f), (int) (x16VarD.b + f2), (int) (x16VarD.c + f), (int) (x16VarD.d + f2));
    }

    public static float[] I(c89 c89Var) {
        if (!(c89Var instanceof ee5)) {
            return null;
        }
        p86 p86Var = ((ee5) c89Var).a;
        long j = p86Var.h;
        long j2 = p86Var.g;
        long j3 = p86Var.f;
        long j4 = p86Var.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region J(c89 c89Var, float f, float f2) {
        if (c89Var instanceof ce5) {
            ce5 ce5Var = (ce5) c89Var;
            x16 x16VarI = ce5Var.d().i(f, f2);
            Region region = new Region(new Rect((int) (x16VarI.a + 0.0f), (int) (x16VarI.b + 0.0f), (int) (x16VarI.c + 0.0f), (int) (x16VarI.d + 0.0f)));
            Region region2 = new Region();
            zf zfVar = ce5Var.a;
            if (zfVar instanceof zf) {
                Path path = zfVar.a;
                path.offset(f, f2);
                region2.setPath(path, region);
                return region2;
            }
            b66.o("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence K(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String o(sk6 sk6Var) {
        nm nmVar;
        if (sk6Var != null) {
            nk6 nk6Var = sk6Var.d;
            hy4 hy4Var = nk6Var.U;
            yk6 yk6Var = wk6.a;
            if (hy4Var.c(yk6Var)) {
                return je4.a((List) nk6Var.e(yk6Var), ",", null, 62);
            }
            yk6 yk6Var2 = wk6.G;
            if (hy4Var.c(yk6Var2)) {
                Object objG = hy4Var.g(yk6Var2);
                if (objG == null) {
                    objG = null;
                }
                nm nmVar2 = (nm) objG;
                if (nmVar2 != null) {
                    return nmVar2.V;
                }
            } else {
                Object objG2 = hy4Var.g(wk6.C);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (nmVar = (nm) df1.H(list)) != null) {
                    return nmVar.V;
                }
            }
        }
        return null;
    }

    public static final boolean s(le6 le6Var, float f) {
        x83 x83Var = le6Var.a;
        if (f >= 0.0f || ((Number) x83Var.c()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) x83Var.c()).floatValue() < ((Number) le6Var.b.c()).floatValue();
        }
        return true;
    }

    public static final boolean t(le6 le6Var) {
        x83 x83Var = le6Var.a;
        if (((Number) x83Var.c()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) x83Var.c()).floatValue();
        ((Number) le6Var.b.c()).floatValue();
        return false;
    }

    public static final boolean u(le6 le6Var) {
        x83 x83Var = le6Var.a;
        if (((Number) x83Var.c()).floatValue() < ((Number) le6Var.b.c()).floatValue()) {
            return true;
        }
        ((Number) x83Var.c()).floatValue();
        return false;
    }

    public static /* synthetic */ void z(bd bdVar, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        bdVar.y(i, i2, num, null);
    }

    public final void A(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventJ = j(v(i), 32);
        accessibilityEventJ.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventJ.getText().add(str);
        }
        x(accessibilityEventJ);
    }

    public final void B(int i) {
        yc ycVar = this.s0;
        if (ycVar != null) {
            sk6 sk6Var = ycVar.a;
            if (i != sk6Var.f) {
                return;
            }
            if (SystemClock.uptimeMillis() - ycVar.f <= 1000) {
                AccessibilityEvent accessibilityEventJ = j(v(sk6Var.f), 131072);
                accessibilityEventJ.setFromIndex(ycVar.d);
                accessibilityEventJ.setToIndex(ycVar.e);
                accessibilityEventJ.setAction(ycVar.b);
                accessibilityEventJ.setMovementGranularity(ycVar.c);
                accessibilityEventJ.getText().add(o(sk6Var));
                x(accessibilityEventJ);
            }
        }
        this.s0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0256  */
    /* JADX WARN: Code duplicated, block: B:102:0x0263  */
    /* JADX WARN: Code duplicated, block: B:105:0x0293  */
    /* JADX WARN: Code duplicated, block: B:107:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02de  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:129:0x0308  */
    /* JADX WARN: Code duplicated, block: B:130:0x030a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0312  */
    /* JADX WARN: Code duplicated, block: B:137:0x031f A[LOOP:4: B:132:0x030e->B:137:0x031f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x032d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0341 A[LOOP:5: B:140:0x0329->B:145:0x0341, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x0367  */
    /* JADX WARN: Code duplicated, block: B:157:0x0372  */
    /* JADX WARN: Code duplicated, block: B:162:0x039a  */
    /* JADX WARN: Code duplicated, block: B:165:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:169:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:171:0x03df  */
    /* JADX WARN: Code duplicated, block: B:172:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:174:0x0401  */
    /* JADX WARN: Code duplicated, block: B:176:0x0407  */
    /* JADX WARN: Code duplicated, block: B:185:0x044f  */
    /* JADX WARN: Code duplicated, block: B:214:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:215:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:246:0x053a  */
    /* JADX WARN: Code duplicated, block: B:249:0x054d A[LOOP:8: B:245:0x0538->B:249:0x054d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x055e  */
    /* JADX WARN: Code duplicated, block: B:256:0x056b  */
    /* JADX WARN: Code duplicated, block: B:260:0x0579  */
    /* JADX WARN: Code duplicated, block: B:286:0x0660  */
    /* JADX WARN: Code duplicated, block: B:306:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0328 A[EDGE_INSN: B:307:0x0328->B:139:0x0328 BREAK  A[LOOP:4: B:132:0x030e->B:137:0x031f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0346 A[EDGE_INSN: B:309:0x0346->B:147:0x0346 BREAK  A[LOOP:5: B:140:0x0329->B:145:0x0341], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0546 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0142  */
    /* JADX WARN: Code duplicated, block: B:56:0x014f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0153  */
    /* JADX WARN: Code duplicated, block: B:59:0x015d  */
    /* JADX WARN: Code duplicated, block: B:60:0x016e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0178  */
    /* JADX WARN: Code duplicated, block: B:63:0x018f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0197  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01af  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x021d  */
    /* JADX WARN: Code duplicated, block: B:89:0x022b  */
    /* JADX WARN: Code duplicated, block: B:92:0x023e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0245  */
    /* JADX WARN: Code duplicated, block: B:96:0x024d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0251  */
    public final void C(jx3 jx3Var) {
        Integer num;
        ArrayList arrayList;
        ArrayList arrayList2;
        int[] iArr;
        long[] jArr;
        Integer num2;
        int i;
        int i2;
        Integer num3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int i4;
        Integer num4;
        int i5;
        int i6;
        nk6 nk6Var;
        sk6 sk6Var;
        boolean z;
        boolean z2;
        boolean z3;
        hy4 hy4Var;
        u64 u64Var;
        int i7;
        ArrayList arrayList5;
        nk6 nk6Var2;
        long j;
        int i8;
        Integer num5;
        we6 we6Var;
        boolean z4;
        yk6 yk6Var;
        int i9;
        yk6 yk6Var2;
        ArrayList arrayList6;
        yk6 yk6Var3;
        String str;
        yk6 yk6Var4;
        int size;
        int i10;
        we6 we6Var2;
        Object objG;
        Object objG2;
        j93 j93Var;
        boolean z5;
        int i11;
        Object objG3;
        nm nmVar;
        String str2;
        Object objG4;
        nm nmVar2;
        Object objG5;
        CharSequence charSequence;
        CharSequence charSequenceK;
        int length;
        int length2;
        int i12;
        Integer num6;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean zC;
        boolean z6;
        boolean z7;
        AccessibilityEvent accessibilityEventK;
        Object objG6;
        y76 y76Var;
        Object objG7;
        AccessibilityEvent accessibilityEventJ;
        Object objG8;
        String strA;
        Object objG9;
        List list;
        String strA2;
        String str3;
        boolean zC2;
        int i17;
        bd bdVar = this;
        jx3 jx3Var2 = jx3Var;
        Integer num7 = 64;
        ArrayList arrayList7 = bdVar.F0;
        ArrayList arrayList8 = new ArrayList(arrayList7);
        arrayList7.clear();
        int[] iArr3 = jx3Var2.b;
        long[] jArr3 = jx3Var2.a;
        int i18 = 2;
        int length3 = jArr3.length - 2;
        int i19 = 0;
        Integer num8 = 0;
        if (length3 < 0) {
            return;
        }
        int i20 = 0;
        while (true) {
            long j2 = jArr3[i20];
            int i21 = i18;
            int i22 = length3;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i23 = 8;
                int i24 = 8 - ((~(i20 - i22)) >>> 31);
                long j3 = j2;
                int i25 = i19;
                while (i25 < i24) {
                    if ((j3 & 255) < 128) {
                        int i26 = iArr3[(i20 << 3) + i25];
                        tk6 tk6Var = (tk6) bdVar.A0.b(i26);
                        if (tk6Var == null) {
                            i2 = i25;
                            num3 = num7;
                            arrayList3 = arrayList8;
                            arrayList4 = arrayList7;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i3 = i24;
                            i4 = i20;
                            num4 = num8;
                            i5 = i23;
                        } else {
                            nk6 nk6Var3 = tk6Var.a;
                            hy4 hy4Var2 = nk6Var3.U;
                            uk6 uk6Var = (uk6) jx3Var2.b(i26);
                            int i27 = i23;
                            sk6 sk6Var2 = uk6Var != null ? uk6Var.a : null;
                            if (sk6Var2 == null) {
                                throw uq1.f("no value for specified key");
                            }
                            u64 u64Var2 = sk6Var2.c;
                            nk6 nk6Var4 = sk6Var2.d;
                            iArr2 = iArr3;
                            int i28 = sk6Var2.f;
                            jArr2 = jArr3;
                            hy4 hy4Var3 = nk6Var4.U;
                            i4 = i20;
                            Object[] objArr = hy4Var3.b;
                            Object[] objArr2 = hy4Var3.c;
                            long[] jArr4 = hy4Var3.a;
                            i2 = i25;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                u64 u64Var3 = u64Var2;
                                i3 = i24;
                                int i29 = 0;
                                z2 = false;
                                while (true) {
                                    long j4 = jArr4[i29];
                                    sk6 sk6Var3 = sk6Var2;
                                    int i30 = i29;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i31 = 8 - ((~(i30 - length4)) >>> 31);
                                        int i32 = 0;
                                        while (i32 < i31) {
                                            if ((j4 & 255) < 128) {
                                                int i33 = (i30 << 3) + i32;
                                                Object obj = objArr[i33];
                                                int i34 = length4;
                                                Object obj2 = objArr2[i33];
                                                nk6Var2 = nk6Var3;
                                                yk6 yk6Var5 = (yk6) obj;
                                                j = j4;
                                                yk6 yk6Var6 = wk6.v;
                                                if (oz3.d(yk6Var5, yk6Var6) || oz3.d(yk6Var5, wk6.w)) {
                                                    int size2 = arrayList8.size();
                                                    int i35 = 0;
                                                    while (true) {
                                                        if (i35 >= size2) {
                                                            we6Var = null;
                                                            break;
                                                        }
                                                        int i36 = size2;
                                                        if (((we6) arrayList8.get(i35)).U == i26) {
                                                            we6Var = (we6) arrayList8.get(i35);
                                                            break;
                                                        } else {
                                                            i35++;
                                                            size2 = i36;
                                                        }
                                                    }
                                                    if (we6Var != null) {
                                                        z4 = false;
                                                    } else {
                                                        we6Var = new we6(i26, arrayList7);
                                                        z4 = true;
                                                    }
                                                    arrayList7.add(we6Var);
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    yk6Var = wk6.d;
                                                    if (oz3.d(yk6Var5, yk6Var)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        zC2 = hy4Var2.c(yk6Var);
                                                        i17 = i27;
                                                        if (zC2) {
                                                            bdVar.A(i26, i17, str3);
                                                        }
                                                    } else {
                                                        i9 = i27;
                                                        if (oz3.d(yk6Var5, wk6.b)) {
                                                            z(bdVar, bdVar.v(i26), 2048, num7, i9);
                                                            z(bdVar, bdVar.v(i26), 2048, num8, i9);
                                                        } else if (oz3.d(yk6Var5, wk6.L)) {
                                                            z(bdVar, bdVar.v(i26), 2048, 8192, 8);
                                                            z(bdVar, bdVar.v(i26), 2048, num8, 8);
                                                        } else if (oz3.d(yk6Var5, wk6.O)) {
                                                            z(bdVar, bdVar.v(i26), 2048, 3072, 8);
                                                        } else if (oz3.d(yk6Var5, wk6.c)) {
                                                            z(bdVar, bdVar.v(i26), 2048, num7, 8);
                                                            z(bdVar, bdVar.v(i26), 2048, num8, 8);
                                                        } else {
                                                            yk6Var2 = wk6.K;
                                                            arrayList8 = arrayList8;
                                                            if (oz3.d(yk6Var5, yk6Var2)) {
                                                                objG6 = hy4Var3.g(wk6.z);
                                                                if (objG6 == null) {
                                                                    objG6 = null;
                                                                }
                                                                y76Var = (y76) objG6;
                                                                if (y76Var == null && y76Var.a == 4) {
                                                                    objG7 = hy4Var3.g(yk6Var2);
                                                                    if (objG7 == null) {
                                                                        objG7 = null;
                                                                    }
                                                                    if (oz3.d(objG7, Boolean.TRUE)) {
                                                                        accessibilityEventJ = bdVar.j(bdVar.v(i26), 4);
                                                                        sk6Var3 = sk6Var3;
                                                                        u64Var3 = u64Var3;
                                                                        sk6 sk6Var4 = new sk6(sk6Var3.a, true, u64Var3, nk6Var4);
                                                                        objG8 = sk6Var4.k().U.g(wk6.a);
                                                                        if (objG8 == null) {
                                                                            objG8 = null;
                                                                        }
                                                                        List list2 = (List) objG8;
                                                                        strA = list2 != null ? je4.a(list2, ",", null, 62) : null;
                                                                        objG9 = sk6Var4.k().U.g(wk6.C);
                                                                        if (objG9 == null) {
                                                                            objG9 = null;
                                                                        }
                                                                        list = (List) objG9;
                                                                        if (list != null) {
                                                                            strA2 = je4.a(list, ",", null, 62);
                                                                        } else {
                                                                            strA2 = null;
                                                                        }
                                                                        if (strA != null) {
                                                                            accessibilityEventJ.setContentDescription(strA);
                                                                        }
                                                                        if (strA2 != null) {
                                                                            accessibilityEventJ.getText().add(strA2);
                                                                        }
                                                                        bdVar.x(accessibilityEventJ);
                                                                    } else {
                                                                        u64Var3 = u64Var3;
                                                                        sk6Var3 = sk6Var3;
                                                                        z(bdVar, bdVar.v(i26), 2048, num8, 8);
                                                                    }
                                                                } else {
                                                                    u64Var3 = u64Var3;
                                                                    sk6Var3 = sk6Var3;
                                                                    z(bdVar, bdVar.v(i26), 2048, num7, 8);
                                                                    z(bdVar, bdVar.v(i26), 2048, num8, 8);
                                                                }
                                                                num5 = num8;
                                                                i26 = i26;
                                                                hy4Var2 = hy4Var2;
                                                                num7 = num7;
                                                                arrayList5 = arrayList7;
                                                                i8 = i34;
                                                            } else {
                                                                arrayList6 = arrayList7;
                                                                u64Var3 = u64Var3;
                                                                sk6Var3 = sk6Var3;
                                                                i31 = i31;
                                                                if (oz3.d(yk6Var5, wk6.a)) {
                                                                    int iV = bdVar.v(i26);
                                                                    obj2.getClass();
                                                                    bdVar.y(iV, 2048, 4, (List) obj2);
                                                                    num5 = num8;
                                                                    i26 = i26;
                                                                    hy4Var2 = hy4Var2;
                                                                    num7 = num7;
                                                                } else {
                                                                    yk6Var3 = wk6.G;
                                                                    str = "";
                                                                    if (oz3.d(yk6Var5, yk6Var3)) {
                                                                        if (hy4Var3.c(mk6.k)) {
                                                                            objG4 = hy4Var2.g(yk6Var3);
                                                                            if (objG4 == null) {
                                                                                objG4 = null;
                                                                            }
                                                                            nmVar2 = (nm) objG4;
                                                                            if (nmVar2 == null) {
                                                                                nmVar2 = "";
                                                                            }
                                                                            objG5 = hy4Var3.g(yk6Var3);
                                                                            if (objG5 == null) {
                                                                                objG5 = null;
                                                                            }
                                                                            charSequence = (nm) objG5;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceK = K(charSequence);
                                                                            length = nmVar2.length();
                                                                            length2 = charSequence.length();
                                                                            if (length > length2) {
                                                                                i12 = length2;
                                                                            } else {
                                                                                i12 = length;
                                                                            }
                                                                            num6 = num8;
                                                                            i13 = 0;
                                                                            while (true) {
                                                                                num7 = num7;
                                                                                if (i13 < i12) {
                                                                                    i14 = length;
                                                                                    break;
                                                                                }
                                                                                i14 = length;
                                                                                if (nmVar2.charAt(i13) != charSequence.charAt(i13)) {
                                                                                    break;
                                                                                }
                                                                                i13++;
                                                                                length = i14;
                                                                                num7 = num7;
                                                                            }
                                                                            i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < i12 - i13) {
                                                                                    i16 = i15;
                                                                                    break;
                                                                                }
                                                                                i16 = i15;
                                                                                if (nmVar2.charAt((i14 - 1) - i15) != charSequence.charAt((length2 - 1) - i16)) {
                                                                                    break;
                                                                                } else {
                                                                                    i15 = i16 + 1;
                                                                                }
                                                                            }
                                                                            int i37 = (i14 - i16) - i13;
                                                                            int i38 = (length2 - i16) - i13;
                                                                            yk6 yk6Var7 = wk6.N;
                                                                            boolean zC3 = hy4Var2.c(yk6Var7);
                                                                            boolean zC4 = hy4Var3.c(yk6Var7);
                                                                            zC = hy4Var2.c(wk6.G);
                                                                            if (zC || zC3 || !zC4) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = true;
                                                                            }
                                                                            if (zC || !zC3 || zC4) {
                                                                                z7 = false;
                                                                            } else {
                                                                                z7 = true;
                                                                            }
                                                                            if (!z6 || z7) {
                                                                                i26 = i26;
                                                                                num8 = num6;
                                                                                accessibilityEventK = bdVar.k(bdVar.v(i26), num8, num6, Integer.valueOf(length2), charSequenceK);
                                                                            } else {
                                                                                accessibilityEventK = bdVar.j(bdVar.v(i26), 16);
                                                                                accessibilityEventK.setFromIndex(i13);
                                                                                accessibilityEventK.setRemovedCount(i37);
                                                                                accessibilityEventK.setAddedCount(i38);
                                                                                accessibilityEventK.setBeforeText(nmVar2);
                                                                                accessibilityEventK.getText().add(charSequenceK);
                                                                                i26 = i26;
                                                                                num8 = num6;
                                                                            }
                                                                            accessibilityEventK.setClassName("android.widget.EditText");
                                                                            if (Build.VERSION.SDK_INT >= 37) {
                                                                                wc.b(sk6Var3, accessibilityEventK);
                                                                            }
                                                                            bdVar.x(accessibilityEventK);
                                                                            if (z6 || z7) {
                                                                                long j5 = ((ad7) nk6Var4.e(wk6.H)).a;
                                                                                accessibilityEventK.setFromIndex((int) (j5 >> 32));
                                                                                accessibilityEventK.setToIndex((int) (j5 & 4294967295L));
                                                                                bdVar.x(accessibilityEventK);
                                                                            }
                                                                        } else {
                                                                            i26 = i26;
                                                                            hy4Var2 = hy4Var2;
                                                                            num7 = num7;
                                                                            z(bdVar, bdVar.v(i26), 2048, Integer.valueOf(i21), 8);
                                                                        }
                                                                        num5 = num8;
                                                                    } else {
                                                                        i26 = i26;
                                                                        hy4Var2 = hy4Var2;
                                                                        num7 = num7;
                                                                        i8 = i34;
                                                                        yk6Var4 = wk6.H;
                                                                        if (oz3.d(yk6Var5, yk6Var4)) {
                                                                            objG3 = hy4Var3.g(yk6Var3);
                                                                            if (objG3 == null) {
                                                                                objG3 = null;
                                                                            }
                                                                            nmVar = (nm) objG3;
                                                                            if (nmVar != null && (str2 = nmVar.V) != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j6 = ((ad7) nk6Var4.e(yk6Var4)).a;
                                                                            num5 = num8;
                                                                            bdVar = this;
                                                                            bdVar.x(bdVar.k(bdVar.v(i26), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), K(str)));
                                                                            bdVar.B(i28);
                                                                        } else {
                                                                            num5 = num8;
                                                                            if (!oz3.d(yk6Var5, yk6Var6) || oz3.d(yk6Var5, wk6.w)) {
                                                                                bdVar.r(u64Var3);
                                                                                size = arrayList6.size();
                                                                                i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 < size) {
                                                                                        arrayList5 = arrayList6;
                                                                                        we6Var2 = null;
                                                                                        break;
                                                                                    }
                                                                                    arrayList5 = arrayList6;
                                                                                    if (((we6) arrayList5.get(i10)).U == i26) {
                                                                                        we6Var2 = (we6) arrayList5.get(i10);
                                                                                        break;
                                                                                    } else {
                                                                                        i10++;
                                                                                        arrayList6 = arrayList5;
                                                                                    }
                                                                                }
                                                                                we6Var2.getClass();
                                                                                objG = hy4Var3.g(yk6Var6);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                we6Var2.Y = (le6) objG;
                                                                                objG2 = hy4Var3.g(wk6.w);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                we6Var2.Z = (le6) objG2;
                                                                                if (we6Var2.V.contains(we6Var2)) {
                                                                                    bdVar.X.getSnapshotObserver().a.d(we6Var2, bdVar.G0, new p3(5, we6Var2, bdVar));
                                                                                }
                                                                            } else if (oz3.d(yk6Var5, wk6.l)) {
                                                                                obj2.getClass();
                                                                                if (((Boolean) obj2).booleanValue()) {
                                                                                    i11 = 8;
                                                                                    bdVar.x(bdVar.j(bdVar.v(i28), 8));
                                                                                } else {
                                                                                    i11 = 8;
                                                                                }
                                                                                z(bdVar, bdVar.v(i28), 2048, num5, i11);
                                                                            } else {
                                                                                yk6 yk6Var8 = mk6.x;
                                                                                if (oz3.d(yk6Var5, yk6Var8)) {
                                                                                    List list3 = (List) nk6Var4.e(yk6Var8);
                                                                                    Object objG10 = hy4Var2.g(yk6Var8);
                                                                                    if (objG10 == null) {
                                                                                        objG10 = null;
                                                                                    }
                                                                                    List list4 = (List) objG10;
                                                                                    if (list4 != null) {
                                                                                        iy4 iy4Var = sb6.a;
                                                                                        iy4 iy4Var2 = new iy4();
                                                                                        int size3 = list3.size();
                                                                                        for (int i39 = 0; i39 < size3; i39++) {
                                                                                            iy4Var2.a(((us1) list3.get(i39)).a);
                                                                                        }
                                                                                        iy4 iy4Var3 = new iy4();
                                                                                        int size4 = list4.size();
                                                                                        for (int i40 = 0; i40 < size4; i40++) {
                                                                                            iy4Var3.a(((us1) list4.get(i40)).a);
                                                                                        }
                                                                                        if (z2 || !iy4Var2.equals(iy4Var3)) {
                                                                                            z5 = true;
                                                                                        } else {
                                                                                            z5 = false;
                                                                                        }
                                                                                    } else if (z2 || !list3.isEmpty()) {
                                                                                        z5 = true;
                                                                                    } else {
                                                                                        z5 = false;
                                                                                    }
                                                                                    z2 = z5;
                                                                                } else if (z2 || !(obj2 instanceof l1)) {
                                                                                    z2 = true;
                                                                                } else {
                                                                                    l1 l1Var = (l1) obj2;
                                                                                    Object objG11 = hy4Var2.g(yk6Var5);
                                                                                    if (objG11 == null) {
                                                                                        objG11 = null;
                                                                                    }
                                                                                    if (l1Var != objG11) {
                                                                                        if (objG11 instanceof l1) {
                                                                                            String str4 = l1Var.a;
                                                                                            l1 l1Var2 = (l1) objG11;
                                                                                            j93 j93Var2 = l1Var2.b;
                                                                                            if (oz3.d(str4, l1Var2.a) && (((j93Var = l1Var.b) != null || j93Var2 == null) && (j93Var == null || j93Var2 != null))) {
                                                                                            }
                                                                                        }
                                                                                        z2 = true;
                                                                                    }
                                                                                    z2 = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        arrayList5 = arrayList6;
                                                                    }
                                                                }
                                                                arrayList5 = arrayList6;
                                                                i8 = i34;
                                                            }
                                                        }
                                                    }
                                                    arrayList5 = arrayList7;
                                                    i8 = i34;
                                                } else {
                                                    Object objG12 = hy4Var2.g(yk6Var5);
                                                    if (objG12 == null) {
                                                        objG12 = null;
                                                    }
                                                    if (!oz3.d(obj2, objG12)) {
                                                        yk6Var = wk6.d;
                                                        if (oz3.d(yk6Var5, yk6Var)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = hy4Var2.c(yk6Var);
                                                            i17 = i27;
                                                            if (zC2) {
                                                                bdVar.A(i26, i17, str3);
                                                            }
                                                        } else {
                                                            i9 = i27;
                                                            if (oz3.d(yk6Var5, wk6.b)) {
                                                                z(bdVar, bdVar.v(i26), 2048, num7, i9);
                                                                z(bdVar, bdVar.v(i26), 2048, num8, i9);
                                                            } else if (oz3.d(yk6Var5, wk6.L)) {
                                                                z(bdVar, bdVar.v(i26), 2048, 8192, 8);
                                                                z(bdVar, bdVar.v(i26), 2048, num8, 8);
                                                            } else if (oz3.d(yk6Var5, wk6.O)) {
                                                                z(bdVar, bdVar.v(i26), 2048, 3072, 8);
                                                            } else if (oz3.d(yk6Var5, wk6.c)) {
                                                                z(bdVar, bdVar.v(i26), 2048, num7, 8);
                                                                z(bdVar, bdVar.v(i26), 2048, num8, 8);
                                                            } else {
                                                                yk6Var2 = wk6.K;
                                                                arrayList8 = arrayList8;
                                                                if (oz3.d(yk6Var5, yk6Var2)) {
                                                                    objG6 = hy4Var3.g(wk6.z);
                                                                    if (objG6 == null) {
                                                                        objG6 = null;
                                                                    }
                                                                    y76Var = (y76) objG6;
                                                                    if (y76Var == null) {
                                                                        u64Var3 = u64Var3;
                                                                        sk6Var3 = sk6Var3;
                                                                        z(bdVar, bdVar.v(i26), 2048, num7, 8);
                                                                        z(bdVar, bdVar.v(i26), 2048, num8, 8);
                                                                    } else {
                                                                        objG7 = hy4Var3.g(yk6Var2);
                                                                        if (objG7 == null) {
                                                                            objG7 = null;
                                                                        }
                                                                        if (oz3.d(objG7, Boolean.TRUE)) {
                                                                            accessibilityEventJ = bdVar.j(bdVar.v(i26), 4);
                                                                            sk6Var3 = sk6Var3;
                                                                            u64Var3 = u64Var3;
                                                                            sk6 sk6Var5 = new sk6(sk6Var3.a, true, u64Var3, nk6Var4);
                                                                            objG8 = sk6Var5.k().U.g(wk6.a);
                                                                            if (objG8 == null) {
                                                                                objG8 = null;
                                                                            }
                                                                            List list5 = (List) objG8;
                                                                            if (list5 != null) {
                                                                            }
                                                                            objG9 = sk6Var5.k().U.g(wk6.C);
                                                                            if (objG9 == null) {
                                                                                objG9 = null;
                                                                            }
                                                                            list = (List) objG9;
                                                                            if (list != null) {
                                                                                strA2 = je4.a(list, ",", null, 62);
                                                                            } else {
                                                                                strA2 = null;
                                                                            }
                                                                            if (strA != null) {
                                                                                accessibilityEventJ.setContentDescription(strA);
                                                                            }
                                                                            if (strA2 != null) {
                                                                                accessibilityEventJ.getText().add(strA2);
                                                                            }
                                                                            bdVar.x(accessibilityEventJ);
                                                                        } else {
                                                                            u64Var3 = u64Var3;
                                                                            sk6Var3 = sk6Var3;
                                                                            z(bdVar, bdVar.v(i26), 2048, num8, 8);
                                                                        }
                                                                    }
                                                                    num5 = num8;
                                                                    i26 = i26;
                                                                    hy4Var2 = hy4Var2;
                                                                    num7 = num7;
                                                                    arrayList5 = arrayList7;
                                                                    i8 = i34;
                                                                } else {
                                                                    arrayList6 = arrayList7;
                                                                    u64Var3 = u64Var3;
                                                                    sk6Var3 = sk6Var3;
                                                                    i31 = i31;
                                                                    if (oz3.d(yk6Var5, wk6.a)) {
                                                                        int iV2 = bdVar.v(i26);
                                                                        obj2.getClass();
                                                                        bdVar.y(iV2, 2048, 4, (List) obj2);
                                                                        num5 = num8;
                                                                        i26 = i26;
                                                                        hy4Var2 = hy4Var2;
                                                                        num7 = num7;
                                                                    } else {
                                                                        yk6Var3 = wk6.G;
                                                                        str = "";
                                                                        if (oz3.d(yk6Var5, yk6Var3)) {
                                                                            if (hy4Var3.c(mk6.k)) {
                                                                                objG4 = hy4Var2.g(yk6Var3);
                                                                                if (objG4 == null) {
                                                                                    objG4 = null;
                                                                                }
                                                                                nmVar2 = (nm) objG4;
                                                                                if (nmVar2 == null) {
                                                                                    nmVar2 = "";
                                                                                }
                                                                                objG5 = hy4Var3.g(yk6Var3);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                charSequence = (nm) objG5;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceK = K(charSequence);
                                                                                length = nmVar2.length();
                                                                                length2 = charSequence.length();
                                                                                if (length > length2) {
                                                                                    i12 = length2;
                                                                                } else {
                                                                                    i12 = length;
                                                                                }
                                                                                num6 = num8;
                                                                                i13 = 0;
                                                                                while (true) {
                                                                                    num7 = num7;
                                                                                    if (i13 < i12) {
                                                                                        i14 = length;
                                                                                        break;
                                                                                    }
                                                                                    i14 = length;
                                                                                    if (nmVar2.charAt(i13) != charSequence.charAt(i13)) {
                                                                                        break;
                                                                                        break;
                                                                                    } else {
                                                                                        i13++;
                                                                                        length = i14;
                                                                                        num7 = num7;
                                                                                    }
                                                                                }
                                                                                i15 = 0;
                                                                                while (true) {
                                                                                    if (i15 < i12 - i13) {
                                                                                        i16 = i15;
                                                                                        break;
                                                                                    }
                                                                                    i16 = i15;
                                                                                    if (nmVar2.charAt((i14 - 1) - i15) != charSequence.charAt((length2 - 1) - i16)) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i15 = i16 + 1;
                                                                                }
                                                                                int i310 = (i14 - i16) - i13;
                                                                                int i311 = (length2 - i16) - i13;
                                                                                yk6 yk6Var9 = wk6.N;
                                                                                boolean zC5 = hy4Var2.c(yk6Var9);
                                                                                boolean zC6 = hy4Var3.c(yk6Var9);
                                                                                zC = hy4Var2.c(wk6.G);
                                                                                if (zC) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                if (zC) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                                if (z6) {
                                                                                    i26 = i26;
                                                                                    num8 = num6;
                                                                                    accessibilityEventK = bdVar.k(bdVar.v(i26), num8, num6, Integer.valueOf(length2), charSequenceK);
                                                                                } else {
                                                                                    i26 = i26;
                                                                                    num8 = num6;
                                                                                    accessibilityEventK = bdVar.k(bdVar.v(i26), num8, num6, Integer.valueOf(length2), charSequenceK);
                                                                                }
                                                                                accessibilityEventK.setClassName("android.widget.EditText");
                                                                                if (Build.VERSION.SDK_INT >= 37) {
                                                                                    wc.b(sk6Var3, accessibilityEventK);
                                                                                }
                                                                                bdVar.x(accessibilityEventK);
                                                                                if (z6) {
                                                                                    long j7 = ((ad7) nk6Var4.e(wk6.H)).a;
                                                                                    accessibilityEventK.setFromIndex((int) (j7 >> 32));
                                                                                    accessibilityEventK.setToIndex((int) (j7 & 4294967295L));
                                                                                    bdVar.x(accessibilityEventK);
                                                                                } else {
                                                                                    long j8 = ((ad7) nk6Var4.e(wk6.H)).a;
                                                                                    accessibilityEventK.setFromIndex((int) (j8 >> 32));
                                                                                    accessibilityEventK.setToIndex((int) (j8 & 4294967295L));
                                                                                    bdVar.x(accessibilityEventK);
                                                                                }
                                                                            } else {
                                                                                i26 = i26;
                                                                                hy4Var2 = hy4Var2;
                                                                                num7 = num7;
                                                                                z(bdVar, bdVar.v(i26), 2048, Integer.valueOf(i21), 8);
                                                                            }
                                                                            num5 = num8;
                                                                        } else {
                                                                            i26 = i26;
                                                                            hy4Var2 = hy4Var2;
                                                                            num7 = num7;
                                                                            i8 = i34;
                                                                            yk6Var4 = wk6.H;
                                                                            if (oz3.d(yk6Var5, yk6Var4)) {
                                                                                objG3 = hy4Var3.g(yk6Var3);
                                                                                if (objG3 == null) {
                                                                                    objG3 = null;
                                                                                }
                                                                                nmVar = (nm) objG3;
                                                                                if (nmVar != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j9 = ((ad7) nk6Var4.e(yk6Var4)).a;
                                                                                num5 = num8;
                                                                                bdVar = this;
                                                                                bdVar.x(bdVar.k(bdVar.v(i26), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str.length()), K(str)));
                                                                                bdVar.B(i28);
                                                                            } else {
                                                                                num5 = num8;
                                                                                if (oz3.d(yk6Var5, yk6Var6)) {
                                                                                }
                                                                                bdVar.r(u64Var3);
                                                                                size = arrayList6.size();
                                                                                i10 = 0;
                                                                                while (true) {
                                                                                    if (i10 < size) {
                                                                                        arrayList5 = arrayList6;
                                                                                        we6Var2 = null;
                                                                                        break;
                                                                                    }
                                                                                    arrayList5 = arrayList6;
                                                                                    if (((we6) arrayList5.get(i10)).U == i26) {
                                                                                        we6Var2 = (we6) arrayList5.get(i10);
                                                                                        break;
                                                                                    } else {
                                                                                        i10++;
                                                                                        arrayList6 = arrayList5;
                                                                                    }
                                                                                }
                                                                                we6Var2.getClass();
                                                                                objG = hy4Var3.g(yk6Var6);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                we6Var2.Y = (le6) objG;
                                                                                objG2 = hy4Var3.g(wk6.w);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                we6Var2.Z = (le6) objG2;
                                                                                if (we6Var2.V.contains(we6Var2)) {
                                                                                    bdVar.X.getSnapshotObserver().a.d(we6Var2, bdVar.G0, new p3(5, we6Var2, bdVar));
                                                                                }
                                                                            }
                                                                            arrayList5 = arrayList6;
                                                                        }
                                                                    }
                                                                    arrayList5 = arrayList6;
                                                                    i8 = i34;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    arrayList5 = arrayList7;
                                                    i8 = i34;
                                                }
                                                int i41 = i26;
                                                arrayList7 = arrayList5;
                                                i26 = i41;
                                                i27 = 8;
                                                u64Var3 = u64Var3;
                                                nk6Var3 = nk6Var2;
                                                i32++;
                                                hy4Var2 = hy4Var2;
                                                i31 = i31;
                                                sk6Var3 = sk6Var3;
                                                j4 = j >> 8;
                                                length4 = i8;
                                                num8 = num5;
                                                arrayList8 = arrayList8;
                                                num7 = num7;
                                            } else {
                                                arrayList5 = arrayList7;
                                                nk6Var2 = nk6Var3;
                                                j = j4;
                                                i32 = i32;
                                                i8 = length4;
                                            }
                                            num5 = num8;
                                            i31 = i31;
                                            hy4Var2 = hy4Var2;
                                            int i42 = i26;
                                            arrayList7 = arrayList5;
                                            i26 = i42;
                                            i27 = 8;
                                            u64Var3 = u64Var3;
                                            nk6Var3 = nk6Var2;
                                            i32++;
                                            hy4Var2 = hy4Var2;
                                            i31 = i31;
                                            sk6Var3 = sk6Var3;
                                            j4 = j >> 8;
                                            length4 = i8;
                                            num8 = num5;
                                            arrayList8 = arrayList8;
                                            num7 = num7;
                                        }
                                        ArrayList arrayList9 = arrayList7;
                                        i6 = i26;
                                        arrayList4 = arrayList9;
                                        nk6Var = nk6Var3;
                                        num3 = num7;
                                        arrayList3 = arrayList8;
                                        int i43 = i31;
                                        u64Var = u64Var3;
                                        sk6Var = sk6Var3;
                                        z = true;
                                        i7 = length4;
                                        num4 = num8;
                                        hy4Var = hy4Var2;
                                        if (i43 != i27) {
                                            break;
                                        }
                                    } else {
                                        ArrayList arrayList10 = arrayList7;
                                        i6 = i26;
                                        arrayList4 = arrayList10;
                                        nk6Var = nk6Var3;
                                        hy4Var = hy4Var2;
                                        num3 = num7;
                                        arrayList3 = arrayList8;
                                        u64Var = u64Var3;
                                        sk6Var = sk6Var3;
                                        z = true;
                                        i7 = length4;
                                        num4 = num8;
                                    }
                                    if (i30 == i7) {
                                        break;
                                    }
                                    int i44 = i6;
                                    arrayList7 = arrayList4;
                                    i26 = i44;
                                    num8 = num4;
                                    hy4Var2 = hy4Var;
                                    u64Var3 = u64Var;
                                    nk6Var3 = nk6Var;
                                    arrayList8 = arrayList3;
                                    i27 = 8;
                                    i29 = i30 + 1;
                                    length4 = i7;
                                    sk6Var2 = sk6Var;
                                    num7 = num3;
                                }
                            } else {
                                ArrayList arrayList11 = arrayList7;
                                i6 = i26;
                                arrayList4 = arrayList11;
                                nk6Var = nk6Var3;
                                num3 = num7;
                                arrayList3 = arrayList8;
                                i3 = i24;
                                sk6Var = sk6Var2;
                                z = true;
                                num4 = num8;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = nk6Var.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    if (!sk6Var.k().U.c((yk6) ((Map.Entry) it.next()).getKey())) {
                                        z3 = z;
                                        break;
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                i5 = 8;
                                z(bdVar, bdVar.v(i6), 2048, num4, 8);
                            } else {
                                i5 = 8;
                            }
                        }
                    } else {
                        i2 = i25;
                        num3 = num7;
                        arrayList3 = arrayList8;
                        arrayList4 = arrayList7;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i3 = i24;
                        i4 = i20;
                        num4 = num8;
                        i5 = i23;
                    }
                    j3 >>= i5;
                    i25 = i2 + 1;
                    jx3Var2 = jx3Var;
                    arrayList7 = arrayList4;
                    num8 = num4;
                    i23 = i5;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i20 = i4;
                    i24 = i3;
                    arrayList8 = arrayList3;
                    num7 = num3;
                }
                num = num7;
                arrayList = arrayList8;
                arrayList2 = arrayList7;
                iArr = iArr3;
                jArr = jArr3;
                int i45 = i20;
                num2 = num8;
                if (i24 != i23) {
                    return;
                } else {
                    i = i45;
                }
            } else {
                num = num7;
                arrayList = arrayList8;
                arrayList2 = arrayList7;
                iArr = iArr3;
                jArr = jArr3;
                num2 = num8;
                i = i20;
            }
            if (i == i22) {
                return;
            }
            i20 = i + 1;
            jx3Var2 = jx3Var;
            length3 = i22;
            arrayList7 = arrayList2;
            num8 = num2;
            i18 = i21;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList8 = arrayList;
            num7 = num;
            i19 = 0;
        }
    }

    public final void D(u64 u64Var, mx4 mx4Var) {
        nk6 nk6VarW;
        if (u64Var.I() && !this.X.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(u64Var)) {
            u64 u64Var2 = null;
            if (!u64Var.z0.j(8)) {
                u64Var = u64Var.u();
                while (true) {
                    if (u64Var == null) {
                        u64Var = null;
                        break;
                    } else if (u64Var.z0.j(8)) {
                        break;
                    } else {
                        u64Var = u64Var.u();
                    }
                }
            }
            if (u64Var == null || (nk6VarW = u64Var.w()) == null) {
                return;
            }
            if (!nk6VarW.W) {
                for (u64 u64VarU = u64Var.u(); u64VarU != null; u64VarU = u64VarU.u()) {
                    nk6 nk6VarW2 = u64VarU.w();
                    if (nk6VarW2 != null && nk6VarW2.W) {
                        u64Var2 = u64VarU;
                        break;
                    }
                }
                if (u64Var2 != null) {
                    u64Var = u64Var2;
                }
            }
            int i = u64Var.V;
            if (mx4Var.a(i)) {
                z(this, v(i), 2048, 1, 8);
            }
        }
    }

    public final void E(u64 u64Var) {
        if (u64Var.I() && !this.X.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(u64Var)) {
            int i = u64Var.V;
            le6 le6Var = (le6) this.j0.b(i);
            le6 le6Var2 = (le6) this.k0.b(i);
            if (le6Var == null && le6Var2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventJ = j(i, 4096);
            if (le6Var != null) {
                accessibilityEventJ.setScrollX((int) ((Number) le6Var.a.c()).floatValue());
                accessibilityEventJ.setMaxScrollX((int) ((Number) le6Var.b.c()).floatValue());
            }
            if (le6Var2 != null) {
                accessibilityEventJ.setScrollY((int) ((Number) le6Var2.a.c()).floatValue());
                accessibilityEventJ.setMaxScrollY((int) ((Number) le6Var2.b.c()).floatValue());
            }
            x(accessibilityEventJ);
        }
    }

    public final boolean F(sk6 sk6Var, int i, int i2, boolean z) {
        String strO;
        nk6 nk6Var = sk6Var.d;
        int i3 = sk6Var.f;
        yk6 yk6Var = mk6.j;
        if (nk6Var.U.c(yk6Var) && c2a.a(sk6Var)) {
            o93 o93Var = (o93) ((l1) sk6Var.d.e(yk6Var)).b;
            if (o93Var != null) {
                return ((Boolean) o93Var.h(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.n0) && (strO = o(sk6Var)) != null) {
            if (i < 0 || i != i2 || i2 > strO.length()) {
                i = -1;
            }
            this.n0 = i;
            boolean z2 = strO.length() > 0;
            x(k(v(i3), z2 ? Integer.valueOf(this.n0) : null, z2 ? Integer.valueOf(this.n0) : null, z2 ? Integer.valueOf(strO.length()) : null, strO));
            B(i3);
            return true;
        }
        return false;
    }

    public final Rect H(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f2)) & 4294967295L;
        uc ucVar = this.X;
        long jP = ucVar.p(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jP2 = ucVar.p((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jP >> 32);
        int i2 = (int) (jP2 >> 32);
        int i3 = (int) (jP & 4294967295L);
        int i4 = (int) (jP2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void L() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        tk6 tk6Var;
        mx4 mx4Var = new mx4();
        mx4 mx4Var2 = this.u0;
        int[] iArr = mx4Var2.b;
        long[] jArr3 = mx4Var2.a;
        int length = jArr3.length - 2;
        lx4 lx4Var = this.A0;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            uk6 uk6Var = (uk6) n().b(i6);
                            Object obj = null;
                            sk6 sk6Var = uk6Var != null ? uk6Var.a : null;
                            if (sk6Var != null) {
                                if (!sk6Var.d.U.c(wk6.d)) {
                                    mx4Var.a(i6);
                                    tk6Var = (tk6) lx4Var.b(i6);
                                    if (tk6Var != null) {
                                        Object objG = tk6Var.a.U.g(wk6.d);
                                        obj = (String) (objG != null ? objG : null);
                                    }
                                    A(i6, 32, obj);
                                }
                            } else {
                                mx4Var.a(i6);
                                tk6Var = (tk6) lx4Var.b(i6);
                                if (tk6Var != null) {
                                    Object objG2 = tk6Var.a.U.g(wk6.d);
                                    obj = (String) (objG2 != null ? objG2 : null);
                                }
                                A(i6, 32, obj);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = mx4Var.b;
        long[] jArr4 = mx4Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10) * (-862048943);
                            int i11 = iHashCode ^ (iHashCode << 16);
                            int i12 = i11 & 127;
                            int i13 = mx4Var2.c;
                            int i14 = (i11 >>> 7) & i13;
                            i = i2;
                            int i15 = 0;
                            while (true) {
                                long[] jArr5 = mx4Var2.a;
                                int i16 = i14 >> 3;
                                jArr2 = jArr4;
                                int i17 = (i14 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i16] >>> i17) | ((jArr5[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                int i18 = i13;
                                long j8 = (((long) i12) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (j9 != 0) {
                                    iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j9) >> 3)) & i18;
                                    int i19 = i18;
                                    if (mx4Var2.b[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i18 = i19;
                                }
                                int i20 = i18;
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i15 += 8;
                                i14 = (i14 + i15) & i20;
                                jArr4 = jArr2;
                                i13 = i20;
                                j6 = j4;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                mx4Var2.h(i21);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        lx4Var.c();
        jx3 jx3VarN = n();
        int[] iArr3 = jx3VarN.b;
        Object[] objArr = jx3VarN.c;
        long[] jArr6 = jx3VarN.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i22 = 0;
            while (true) {
                long j10 = jArr6[i22];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j10 & j2) < j) {
                            int i25 = (i22 << 3) + i24;
                            int i26 = iArr3[i25];
                            sk6 sk6Var2 = ((uk6) objArr[i25]).a;
                            nk6 nk6Var = sk6Var2.d;
                            yk6 yk6Var = wk6.d;
                            if (nk6Var.U.c(yk6Var) && mx4Var2.a(i26)) {
                                A(i26, 16, (String) sk6Var2.d.e(yk6Var));
                            }
                            lx4Var.i(i26, new tk6(sk6Var2, n()));
                        }
                        j10 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length3) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.B0 = new tk6(this.X.getSemanticsOwner().a(), n());
    }

    @Override // defpackage.r1
    public final i36 a(View view) {
        return this.d0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    public final void e(int i, i2 i2Var, String str, Bundle bundle) {
        sk6 sk6Var;
        RectF[] rectFArr;
        int i2;
        AccessibilityNodeInfo accessibilityNodeInfo = i2Var.a;
        uk6 uk6Var = (uk6) n().b(i);
        if (uk6Var == null || (sk6Var = uk6Var.a) == null) {
            return;
        }
        u64 u64Var = sk6Var.c;
        nk6 nk6Var = sk6Var.d;
        hy4 hy4Var = nk6Var.U;
        String strO = o(sk6Var);
        if (oz3.d(str, this.x0)) {
            int iD = this.v0.d(i);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (oz3.d(str, this.y0)) {
            int iD2 = this.w0.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = hy4Var.c(mk6.a);
        uc ucVar = this.X;
        int i3 = 0;
        if (zC && bundle != null && oz3.d(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i5 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i5 > 0 && i4 >= 0) {
                if (i4 < (strO != null ? strO.length() : Integer.MAX_VALUE)) {
                    sc7 sc7VarB = r1a.b(nk6Var);
                    if (sc7VarB == null) {
                        rectFArr = null;
                    } else {
                        bw3 bw3Var = (bw3) u64Var.z0.d;
                        if (!bw3Var.W0.h0) {
                            bw3Var = null;
                        }
                        if (bw3Var != null) {
                            long jT = bw3Var.T(0L);
                            x16 x16VarG = sk6Var.g();
                            RectF[] rectFArr2 = new RectF[i5];
                            while (i3 < i5) {
                                int i6 = i4 + i3;
                                if (i6 >= sc7VarB.a.a.V.length()) {
                                    i2 = i3;
                                } else {
                                    x16 x16VarJ = sc7VarB.b(i6).j(jT);
                                    x16 x16VarF = x16VarJ.h(x16VarG) ? x16VarJ.f(x16VarG) : null;
                                    if (x16VarF != null) {
                                        i2 = i3;
                                        long jP = ucVar.p((((long) Float.floatToRawIntBits(x16VarF.a)) << 32) | (((long) Float.floatToRawIntBits(x16VarF.b)) & 4294967295L));
                                        long jP2 = ucVar.p((((long) Float.floatToRawIntBits(x16VarF.d)) & 4294967295L) | (((long) Float.floatToRawIntBits(x16VarF.c)) << 32));
                                        int i7 = (int) (jP >> 32);
                                        int i8 = (int) (jP2 >> 32);
                                        int i9 = (int) (jP & 4294967295L);
                                        int i10 = (int) (jP2 & 4294967295L);
                                        rectFArr2[i2] = new RectF(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)));
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                i3 = i2 + 1;
                                sc7VarB = sc7VarB;
                                i5 = i5;
                                x16VarG = x16VarG;
                                i4 = i4;
                            }
                            rectFArr = rectFArr2;
                        } else {
                            rectFArr = null;
                        }
                    }
                    if (rectFArr == null) {
                        return;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, rectFArr);
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        yk6 yk6Var = wk6.A;
        if (hy4Var.c(yk6Var) && bundle != null && oz3.d(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = hy4Var.g(yk6Var);
            String str2 = (String) (objG == null ? null : objG);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (oz3.d(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, sk6Var.f);
            return;
        }
        if (oz3.d(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objG2 = hy4Var.g(wk6.S);
            mo6 mo6Var = (mo6) (objG2 == null ? null : objG2);
            if (mo6Var != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                x16 x16VarP = p(sk6Var, rect, mo6Var);
                float f = x16VarP.b;
                float f2 = x16VarP.a;
                c89 c89VarA = mo6Var.a(x16VarP.d(), u64Var.t0, ucVar.getDensity());
                if (c89VarA instanceof de5) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(c89VarA, f2, f));
                    return;
                } else if (c89VarA instanceof ee5) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(c89VarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", I(c89VarA));
                    return;
                } else if (!(c89VarA instanceof ce5)) {
                    ev2.m();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", J(c89VarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (oz3.d(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = hy4Var.g(wk6.S);
            mo6 mo6Var2 = (mo6) (objG3 == null ? null : objG3);
            if (mo6Var2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                x16 x16VarP2 = p(sk6Var, rect2, mo6Var2);
                Rect rectG = G(mo6Var2.a(x16VarP2.d(), u64Var.t0, ucVar.getDensity()), x16VarP2.a, x16VarP2.b);
                if (rectG != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectG);
                    return;
                }
                return;
            }
            return;
        }
        if (oz3.d(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = hy4Var.g(wk6.S);
            mo6 mo6Var3 = (mo6) (objG4 == null ? null : objG4);
            if (mo6Var3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrI = I(mo6Var3.a(p(sk6Var, rect3, mo6Var3).d(), u64Var.t0, ucVar.getDensity()));
                if (fArrI != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrI);
                    return;
                }
                return;
            }
            return;
        }
        if (oz3.d(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object objG5 = hy4Var.g(wk6.S);
            mo6 mo6Var4 = (mo6) (objG5 == null ? null : objG5);
            if (mo6Var4 != null) {
                Rect rect4 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect4);
                x16 x16VarP3 = p(sk6Var, rect4, mo6Var4);
                Region regionJ = J(mo6Var4.a(x16VarP3.d(), u64Var.t0, ucVar.getDensity()), x16VarP3.a, x16VarP3.b);
                if (regionJ != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionJ);
                }
            }
        }
    }

    public final Rect f(uk6 uk6Var) {
        px3 px3Var = uk6Var.b;
        return H(px3Var.a, px3Var.b, px3Var.c, px3Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[Catch: all -> 0x0032, TryCatch #1 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0068, B:30:0x0070, B:32:0x0079, B:39:0x0097, B:42:0x00a6, B:43:0x00ae, B:44:0x00b1, B:45:0x00b2, B:20:0x0040, B:23:0x0047, B:33:0x007e, B:35:0x0083, B:38:0x0094), top: B:54:0x0022, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #1 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0068, B:30:0x0070, B:32:0x0079, B:39:0x0097, B:42:0x00a6, B:43:0x00ae, B:44:0x00b1, B:45:0x00b2, B:20:0x0040, B:23:0x0047, B:33:0x007e, B:35:0x0083, B:38:0x0094), top: B:54:0x0022, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0083 A[Catch: all -> 0x0092, LOOP:0: B:34:0x0081->B:35:0x0083, LOOP_END, TryCatch #0 {all -> 0x0092, blocks: (B:33:0x007e, B:35:0x0083, B:38:0x0094), top: B:52:0x007e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cb, code lost:
    
        if (defpackage.u99.b(r7, r0) == r5) goto L47;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00cb -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.sp1 r11) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd.g(sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    public final boolean h(int i, long j, boolean z) {
        yk6 yk6Var;
        int i2;
        if (oz3.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            jx3 jx3VarN = n();
            if (!p95.c(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    yk6Var = wk6.w;
                } else {
                    if (z) {
                        ev2.m();
                        return false;
                    }
                    yk6Var = wk6.v;
                }
                Object[] objArr = jx3VarN.c;
                long[] jArr = jx3VarN.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((255 & j2) < 128) {
                                    uk6 uk6Var = (uk6) objArr[(i3 << 3) + i6];
                                    px3 px3Var = uk6Var.b;
                                    float f = px3Var.a;
                                    i2 = i4;
                                    float f2 = px3Var.b;
                                    float f3 = px3Var.c;
                                    float f4 = px3Var.d;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((fIntBitsToFloat2 < f4) & (fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2)) {
                                        Object objG = uk6Var.a.d.U.g(yk6Var);
                                        if (objG == null) {
                                            objG = null;
                                        }
                                        le6 le6Var = (le6) objG;
                                        if (le6Var != null) {
                                            x83 x83Var = le6Var.a;
                                            if (i < 0) {
                                                if (((Number) x83Var.c()).floatValue() > 0.0f) {
                                                    z2 = true;
                                                }
                                            } else if (((Number) x83Var.c()).floatValue() < ((Number) le6Var.b.c()).floatValue()) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void i() {
        Trace.beginSection("Compose:semantics:sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (q()) {
                w(this.X.getSemanticsOwner().a(), this.B0);
            }
            Trace.endSection();
            Trace.beginSection("Compose:semantics:sendSemanticsPropertyChangeEvents");
            try {
                C(n());
                Trace.endSection();
                Trace.beginSection("Compose:semantics:updateSemanticsNodesCopyAndPanes");
                try {
                    L();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent j(int i, int i2) {
        uk6 uk6Var;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        uc ucVar = this.X;
        accessibilityEventObtain.setPackageName(ucVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(ucVar, i);
        if (q() && (uk6Var = (uk6) n().b(i)) != null) {
            sk6 sk6Var = uk6Var.a;
            accessibilityEventObtain.setPassword(sk6Var.d.U.c(wk6.N));
            Object objG = sk6Var.d.U.g(wk6.o);
            if (objG == null) {
                objG = null;
            }
            boolean zD = oz3.d(objG, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                w1.k(accessibilityEventObtain, zD);
            }
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent k(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventJ = j(i, 8192);
        if (num != null) {
            accessibilityEventJ.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventJ.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventJ.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventJ.getText().add(charSequence);
        }
        return accessibilityEventJ;
    }

    public final int l(sk6 sk6Var) {
        nk6 nk6Var = sk6Var.d;
        if (!nk6Var.U.c(wk6.a)) {
            yk6 yk6Var = wk6.H;
            if (nk6Var.U.c(yk6Var)) {
                return (int) (((ad7) nk6Var.e(yk6Var)).a & 4294967295L);
            }
        }
        return this.n0;
    }

    public final int m(sk6 sk6Var) {
        nk6 nk6Var = sk6Var.d;
        if (!nk6Var.U.c(wk6.a)) {
            yk6 yk6Var = wk6.H;
            if (nk6Var.U.c(yk6Var)) {
                return (int) (((ad7) nk6Var.e(yk6Var)).a >> 32);
            }
        }
        return this.n0;
    }

    public final jx3 n() {
        if (this.r0) {
            this.r0 = false;
            uc ucVar = this.X;
            this.t0 = wr9.c(ucVar.getSemanticsOwner(), new g1(15));
            if (q()) {
                lx4 lx4Var = this.t0;
                Resources resources = ucVar.getContext().getResources();
                jx4 jx4Var = this.v0;
                jx4Var.a();
                jx4 jx4Var2 = this.w0;
                jx4Var2.a();
                uk6 uk6Var = (uk6) lx4Var.b(-1);
                sk6 sk6Var = uk6Var != null ? uk6Var.a : null;
                sk6Var.getClass();
                ArrayList arrayListB = al6.b(sk6Var, new x(7, lx4Var), new x(8, resources), qz8.k(sk6Var));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((sk6) arrayListB.get(i - 1)).f;
                        int i3 = ((sk6) arrayListB.get(i)).f;
                        jx4Var.f(i2, i3);
                        jx4Var2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.t0;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.c0 = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.c0 = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.a0;
        if (accessibilityManager.isEnabled()) {
            this.c0 = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.X.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.E0);
        AccessibilityManager accessibilityManager = this.a0;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:4:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:37:0x0078 BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0075], SYNTHETIC] */
    public final x16 p(sk6 sk6Var, Rect rect, mo6 mo6Var) {
        ad adVar = new ad(mo6Var);
        u64 u64Var = sk6Var.c;
        ku4 ku4Var = (ku4) u64Var.z0.g;
        ob2 ob2Var = null;
        if ((ku4Var.X & 8) != 0) {
            loop0: while (ku4Var != null) {
                if ((ku4Var.W & 8) == 0) {
                    if ((ku4Var.X & 8) != 0) {
                        break;
                        break;
                    }
                    ku4Var = ku4Var.Z;
                } else {
                    ku4 ku4VarB = ku4Var;
                    ty4 ty4Var = null;
                    while (ku4VarB != null) {
                        if (ku4VarB instanceof qk6) {
                            ((qk6) ku4VarB).m0(adVar);
                            if (adVar.U) {
                                ob2Var = ku4VarB;
                                break loop0;
                            }
                        } else if ((ku4VarB.W & 8) != 0 && (ku4VarB instanceof qb2)) {
                            int i = 0;
                            for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                if ((ku4Var2.W & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        ku4VarB = ku4Var2;
                                    } else {
                                        if (ty4Var == null) {
                                            ty4Var = new ty4(new ku4[16]);
                                        }
                                        if (ku4VarB != null) {
                                            ty4Var.c(ku4VarB);
                                            ku4VarB = null;
                                        }
                                        ty4Var.c(ku4Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        ku4VarB = x99.b(ty4Var);
                    }
                    if ((ku4Var.X & 8) != 0) {
                        break;
                    }
                    ku4Var = ku4Var.Z;
                }
            }
        }
        ob2 ob2Var2 = (qk6) ob2Var;
        if (ob2Var2 == null || !((ku4) ob2Var2).U.h0) {
            return g8a.b((z35) u64Var.z0.e, false);
        }
        z35 z35VarG = x99.g(ob2Var2);
        x16 x16VarQ = g8a.d(z35VarG).Q(z35VarG, false);
        Rect rectH = H(x16VarQ.a, x16VarQ.b, x16VarQ.c, x16VarQ.d);
        float f = rectH.left - rect.left;
        float f2 = rectH.top - rect.top;
        return new x16(f, f2, rectH.width() + f, rectH.height() + f2);
    }

    public final boolean q() {
        AccessibilityManager accessibilityManager = this.a0;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.c0;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.c0 = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void r(u64 u64Var) {
        if (this.p0.add(u64Var)) {
            this.q0.c(mm7.a);
        }
    }

    public final int v(int i) {
        if (i == this.X.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    public final void w(sk6 sk6Var, tk6 tk6Var) {
        int[] iArr = sx3.a;
        mx4 mx4Var = new mx4();
        List listI = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
        u64 u64Var = sk6Var.c;
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            sk6 sk6Var2 = (sk6) listI.get(i);
            jx3 jx3VarN = n();
            int i2 = sk6Var2.f;
            if (jx3VarN.a(i2)) {
                if (!tk6Var.b.c(i2)) {
                    r(u64Var);
                    return;
                }
                mx4Var.a(i2);
            }
        }
        mx4 mx4Var2 = tk6Var.b;
        int[] iArr2 = mx4Var2.b;
        long[] jArr = mx4Var2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !mx4Var.c(iArr2[(i3 << 3) + i5])) {
                            r(u64Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listI2 = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            sk6 sk6Var3 = (sk6) listI2.get(i6);
            tk6 tk6Var2 = (tk6) this.A0.b(sk6Var3.f);
            if (tk6Var2 != null && n().a(sk6Var3.f)) {
                w(sk6Var3, tk6Var2);
            }
        }
    }

    public final boolean x(AccessibilityEvent accessibilityEvent) {
        if (!q()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.i0 = true;
        }
        try {
            return ((Boolean) this.Z.n(accessibilityEvent)).booleanValue();
        } finally {
            this.i0 = false;
        }
    }

    public final boolean y(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !q()) {
            return false;
        }
        AccessibilityEvent accessibilityEventJ = j(i, i2);
        if (num != null) {
            accessibilityEventJ.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventJ.setContentDescription(je4.a(list, ",", null, 62));
        }
        return x(accessibilityEventJ);
    }
}
