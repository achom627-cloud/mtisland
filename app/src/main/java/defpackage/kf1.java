package defpackage;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kf1 implements wh5, m74, nh8 {
    public static final e53 a0 = new e53(16);
    public final /* synthetic */ int U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;

    public kf1(nm nmVar, hd7 hd7Var, List list, dc2 dc2Var, m53 m53Var, boolean z) {
        int i;
        nm nmVar2 = nmVar;
        hd7 hd7Var2 = hd7Var;
        this.U = 10;
        this.V = nmVar2;
        this.W = list;
        final int i2 = 0;
        x83 x83Var = new x83(this) { // from class: wv4
            public final /* synthetic */ kf1 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                Object obj = null;
                int i4 = 1;
                kf1 kf1Var = this.V;
                switch (i3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) kf1Var.X;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fB = ((vh5) obj2).a.b();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i4);
                                    float fB2 = ((vh5) obj3).a.b();
                                    if (Float.compare(fB, fB2) < 0) {
                                        obj2 = obj3;
                                        fB = fB2;
                                    }
                                    if (i4 != size) {
                                        i4++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        vh5 vh5Var = (vh5) obj;
                        return Float.valueOf(vh5Var != null ? vh5Var.a.b() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) kf1Var.X;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fC = ((vh5) obj4).a.c0.c();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i4);
                                    float fC2 = ((vh5) obj5).a.c0.c();
                                    if (Float.compare(fC, fC2) < 0) {
                                        obj4 = obj5;
                                        fC = fC2;
                                    }
                                    if (i4 != size2) {
                                        i4++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        vh5 vh5Var2 = (vh5) obj;
                        return Float.valueOf(vh5Var2 != null ? vh5Var2.a.c0.c() : 0.0f);
                }
            }
        };
        ya4 ya4Var = ya4.V;
        this.Y = u8a.d(ya4Var, x83Var);
        final int i3 = 1;
        this.Z = u8a.d(ya4Var, new x83(this) { // from class: wv4
            public final /* synthetic */ kf1 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                Object obj = null;
                int i5 = 1;
                kf1 kf1Var = this.V;
                switch (i4) {
                    case 0:
                        ArrayList arrayList = (ArrayList) kf1Var.X;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fB = ((vh5) obj2).a.b();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i5);
                                    float fB2 = ((vh5) obj3).a.b();
                                    if (Float.compare(fB, fB2) < 0) {
                                        obj2 = obj3;
                                        fB = fB2;
                                    }
                                    if (i5 != size) {
                                        i5++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        vh5 vh5Var = (vh5) obj;
                        return Float.valueOf(vh5Var != null ? vh5Var.a.b() : 0.0f);
                    default:
                        ArrayList arrayList2 = (ArrayList) kf1Var.X;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fC = ((vh5) obj4).a.c0.c();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i5);
                                    float fC2 = ((vh5) obj5).a.c0.c();
                                    if (Float.compare(fC, fC2) < 0) {
                                        obj4 = obj5;
                                        fC = fC2;
                                    }
                                    if (i5 != size2) {
                                        i5++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        vh5 vh5Var2 = (vh5) obj;
                        return Float.valueOf(vh5Var2 != null ? vh5Var2.a.c0.c() : 0.0f);
                }
            }
        });
        yh5 yh5Var = hd7Var2.b;
        nm nmVar3 = om.a;
        ArrayList arrayList = nmVar2.X;
        String str = nmVar2.V;
        kr2 kr2Var = kr2.U;
        List listG0 = arrayList != null ? df1.g0(arrayList, new e53(8)) : kr2Var;
        ArrayList arrayList2 = new ArrayList();
        rs rsVar = new rs();
        int size = listG0.size();
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            mm mmVar = (mm) listG0.get(i4);
            yh5 yh5VarA = yh5Var.a((yh5) mmVar.a);
            int i6 = mmVar.b;
            int i7 = mmVar.c;
            if (i6 > i7) {
                wv3.a("Reversed range is not supported");
            }
            while (i5 < i6 && !rsVar.isEmpty()) {
                mm mmVar2 = (mm) rsVar.last();
                listG0 = listG0;
                int i8 = mmVar2.c;
                kr2Var = kr2Var;
                Object obj = mmVar2.a;
                if (i6 < i8) {
                    arrayList2.add(new mm(obj, i5, i6));
                    i5 = i6;
                } else {
                    int i9 = size;
                    arrayList2.add(new mm(obj, i5, i8));
                    i5 = mmVar2.c;
                    while (!rsVar.isEmpty() && i5 == ((mm) rsVar.last()).c) {
                        rsVar.removeLast();
                    }
                    size = i9;
                }
            }
            List list2 = listG0;
            kr2 kr2Var2 = kr2Var;
            int i10 = size;
            if (i5 < i6) {
                arrayList2.add(new mm(yh5Var, i5, i6));
                i5 = i6;
            }
            mm mmVar3 = (mm) rsVar.k();
            if (mmVar3 != null) {
                int i11 = mmVar3.c;
                Object obj2 = mmVar3.a;
                int i12 = mmVar3.b;
                if (i12 == i6 && i11 == i7) {
                    rsVar.removeLast();
                    rsVar.addLast(new mm(((yh5) obj2).a(yh5VarA), i6, i7));
                } else if (i12 == i11) {
                    arrayList2.add(new mm(obj2, i12, i11));
                    rsVar.removeLast();
                    rsVar.addLast(new mm(yh5VarA, i6, i7));
                } else {
                    if (i11 < i7) {
                        b66.j();
                        throw null;
                    }
                    rsVar.addLast(new mm(((yh5) obj2).a(yh5VarA), i6, i7));
                }
            } else {
                rsVar.addLast(new mm(yh5VarA, i6, i7));
            }
            i4++;
            listG0 = list2;
            kr2Var = kr2Var2;
            size = i10;
        }
        kr2 kr2Var3 = kr2Var;
        while (i5 <= str.length() && !rsVar.isEmpty()) {
            mm mmVar4 = (mm) rsVar.last();
            Object obj3 = mmVar4.a;
            int i13 = mmVar4.c;
            arrayList2.add(new mm(obj3, i5, i13));
            while (!rsVar.isEmpty() && i13 == ((mm) rsVar.last()).c) {
                rsVar.removeLast();
            }
            i5 = i13;
        }
        if (i5 < str.length()) {
            arrayList2.add(new mm(yh5Var, i5, str.length()));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new mm(yh5Var, 0, 0));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int i14 = i;
        for (int size2 = arrayList2.size(); i14 < size2; size2 = size2) {
            mm mmVar5 = (mm) arrayList2.get(i14);
            int i15 = mmVar5.b;
            int i16 = mmVar5.c;
            String strSubstring = i15 != i16 ? str.substring(i15, i16) : "";
            List listA = om.a(nmVar2, i15, i16, new zl(1));
            nm nmVar4 = new nm(strSubstring, listA == null ? kr2Var3 : listA);
            yh5 yh5Var2 = (yh5) mmVar5.a;
            if (yh5Var2.b == 0) {
                yh5Var2 = new yh5(yh5Var2.a, yh5Var.b, yh5Var2.c, yh5Var2.d, yh5Var2.e, yh5Var2.f, yh5Var2.g, yh5Var2.h, yh5Var2.i);
            }
            hd7 hd7Var3 = new hd7(hd7Var2.a, yh5Var.a(yh5Var2));
            List list3 = nmVar4.U;
            List list4 = list3 == null ? kr2Var3 : list3;
            List list5 = (List) this.W;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i17 = 0;
            while (i17 < size3) {
                mm mmVar6 = (mm) list5.get(i17);
                yh5 yh5Var3 = yh5Var;
                int i18 = mmVar6.b;
                hd7 hd7Var4 = hd7Var3;
                int i19 = mmVar6.c;
                if (om.b(i15, i16, i18, i19)) {
                    if (i15 > i18 || i19 > i16) {
                        wv3.a("placeholder can not overlap with paragraph.");
                    }
                    arrayList4.add(new mm(mmVar6.a, i18 - i15, i19 - i15));
                }
                i17++;
                list5 = list5;
                hd7Var3 = hd7Var4;
                yh5Var = yh5Var3;
            }
            arrayList3.add(new vh5(new yf(strSubstring, hd7Var3, list4, arrayList4, m53Var, dc2Var, z), i15, i16));
            i14++;
            nmVar2 = nmVar;
            hd7Var2 = hd7Var;
        }
        this.X = arrayList3;
    }

    public static void I(int i, int i2, int i3, int[] iArr) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (i4 & 31) | (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = ((i5 >> 10) & 31) | ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5);
            i2++;
        }
    }

    public static int J(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:35:0x007c, B:26:0x0052, B:28:0x0058, B:29:0x005c, B:31:0x0060, B:32:0x006b, B:22:0x0043, B:25:0x004f, B:19:0x003c), top: B:40:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:35:0x007c, B:26:0x0052, B:28:0x0058, B:29:0x005c, B:31:0x0060, B:32:0x006b, B:22:0x0043, B:25:0x004f, B:19:0x003c), top: B:40:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:35:0x007c, B:26:0x0052, B:28:0x0058, B:29:0x005c, B:31:0x0060, B:32:0x006b, B:22:0x0043, B:25:0x004f, B:19:0x003c), top: B:40:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[Catch: all -> 0x0034, LOOP:0: B:29:0x005c->B:31:0x0060, LOOP_END, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:35:0x007c, B:26:0x0052, B:28:0x0058, B:29:0x005c, B:31:0x0060, B:32:0x006b, B:22:0x0043, B:25:0x004f, B:19:0x003c), top: B:40:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0079 -> B:35:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0043
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void m(defpackage.kf1 r7, defpackage.sp1 r8) {
        /*
            java.lang.Object r0 = r7.Y
            o90 r0 = (defpackage.o90) r0
            java.lang.Object r1 = r7.Z
            rs r1 = (defpackage.rs) r1
            boolean r2 = r8 instanceof defpackage.zu5
            if (r2 == 0) goto L1b
            r2 = r8
            zu5 r2 = (defpackage.zu5) r2
            int r3 = r2.a0
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.a0 = r3
            goto L20
        L1b:
            zu5 r2 = new zu5
            r2.<init>(r7, r8)
        L20:
            java.lang.Object r8 = r2.Y
            int r3 = r2.a0
            r4 = 2
            r5 = 1
            hr1 r6 = defpackage.hr1.U
            if (r3 == 0) goto L40
            if (r3 == r5) goto L3c
            if (r3 != r4) goto L36
            int r3 = r2.X
            defpackage.fy9.e(r8)     // Catch: java.lang.Throwable -> L34
            goto L7c
        L34:
            r8 = move-exception
            goto L81
        L36:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            return
        L3c:
            defpackage.fy9.e(r8)     // Catch: java.lang.Throwable -> L34
            goto L4f
        L40:
            defpackage.fy9.e(r8)
        L43:
            r2.a0 = r5     // Catch: java.lang.Throwable -> L34
            r0.getClass()     // Catch: java.lang.Throwable -> L34
            java.lang.Object r8 = defpackage.o90.L(r0, r2)     // Catch: java.lang.Throwable -> L34
            if (r8 != r6) goto L4f
            goto L7b
        L4f:
            r1.addLast(r8)     // Catch: java.lang.Throwable -> L34
        L52:
            boolean r8 = r1.isEmpty()     // Catch: java.lang.Throwable -> L34
            if (r8 != 0) goto L43
            java.lang.Object r8 = r0.q()     // Catch: java.lang.Throwable -> L34
        L5c:
            boolean r3 = r8 instanceof defpackage.b91     // Catch: java.lang.Throwable -> L34
            if (r3 != 0) goto L6b
            defpackage.c91.c(r8)     // Catch: java.lang.Throwable -> L34
            r1.addLast(r8)     // Catch: java.lang.Throwable -> L34
            java.lang.Object r8 = r0.q()     // Catch: java.lang.Throwable -> L34
            goto L5c
        L6b:
            int r3 = r1.W     // Catch: java.lang.Throwable -> L34
            java.lang.Object r8 = r7.W     // Catch: java.lang.Throwable -> L34
            mn r8 = (defpackage.mn) r8     // Catch: java.lang.Throwable -> L34
            r2.X = r3     // Catch: java.lang.Throwable -> L34
            r2.a0 = r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r8 = r8.k(r1, r2)     // Catch: java.lang.Throwable -> L34
            if (r8 != r6) goto L7c
        L7b:
            return
        L7c:
            int r8 = r1.W     // Catch: java.lang.Throwable -> L34
            if (r3 != r8) goto L52
            goto L43
        L81:
            r7.K(r8)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf1.m(kf1, sp1):void");
    }

    public void A(z83 z83Var) {
        int i;
        synchronized (this.V) {
            try {
                yx4 yx4Var = (yx4) this.Y;
                this.Y = (yx4) this.Z;
                this.Z = yx4Var;
                mu muVar = (mu) this.X;
                do {
                    i = muVar.get();
                } while (!muVar.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int i2 = yx4Var.b;
                for (int i3 = 0; i3 < i2; i3++) {
                    z83Var.n(yx4Var.g(i3));
                }
                yx4Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public float B(int i, boolean z) {
        Layout layout = (Layout) this.V;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public float C(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        Layout layout = (Layout) this.V;
        if (!z2) {
            return B(i, z);
        }
        int iB = e8a.b(layout, i, z2);
        int lineStart = layout.getLineStart(iB);
        int lineEnd = layout.getLineEnd(iB);
        if (i != lineStart && i != lineEnd) {
            return B(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return B(i, z);
        }
        int iD = D(i, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(E(iD))) == -1;
        int iG = G(lineEnd, lineStart);
        int iE = E(iD);
        int i4 = lineStart - iE;
        int i5 = iG - iE;
        Bidi bidiW = w(iD);
        Bidi bidiCreateLineBidi = bidiW != null ? bidiW.createLineBidi(i4, i5) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return i == lineStart ? z3 : !z3 ? layout.getLineLeft(iB) : layout.getLineRight(iB);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        f64[] f64VarArr = new f64[runCount];
        for (int i6 = 0; i6 < runCount; i6++) {
            f64VarArr[i6] = new f64(bidiCreateLineBidi.getRunStart(i6) + lineStart, bidiCreateLineBidi.getRunLimit(i6) + lineStart, bidiCreateLineBidi.getRunLevel(i6) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i7 = 0; i7 < runCount2; i7++) {
            bArr[i7] = (byte) bidiCreateLineBidi.getRunLevel(i7);
        }
        Bidi.reorderVisually(bArr, 0, f64VarArr, 0, runCount);
        if (i == lineStart) {
            int i8 = 0;
            while (true) {
                if (i8 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (f64VarArr[i8].a == i) {
                    i3 = i8;
                    break;
                }
                i8++;
            }
            boolean z4 = (z || z3 == f64VarArr[i3].c) ? !z3 : z3;
            if (i3 == 0 && z4) {
                return layout.getLineLeft(iB);
            }
            if (i3 != runCount - 1 || z4) {
                return z4 ? layout.getPrimaryHorizontal(f64VarArr[i3 - 1].a) : layout.getPrimaryHorizontal(f64VarArr[i3 + 1].a);
            }
            return layout.getLineRight(iB);
        }
        int iG2 = i > iG ? G(i, lineStart) : i;
        int i9 = 0;
        while (true) {
            if (i9 >= runCount) {
                i2 = -1;
                break;
            }
            if (f64VarArr[i9].b == iG2) {
                i2 = i9;
                break;
            }
            i9++;
        }
        boolean z5 = (z || z3 == f64VarArr[i2].c) ? z3 : !z3;
        if (i2 == 0 && z5) {
            return layout.getLineLeft(iB);
        }
        if (i2 != runCount - 1 || z5) {
            return z5 ? layout.getPrimaryHorizontal(f64VarArr[i2 - 1].b) : layout.getPrimaryHorizontal(f64VarArr[i2 + 1].b);
        }
        return layout.getLineRight(iB);
    }

    public int D(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.X;
        int iE = qz8.e(arrayList, Integer.valueOf(i));
        int i2 = iE < 0 ? -(iE + 1) : iE + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    public int E(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.X).get(i - 1)).intValue();
    }

    public void F(String str, String str2) {
        str2.getClass();
        oj ojVar = (oj) this.X;
        ojVar.getClass();
        a69.f(str);
        a69.g(str2, str);
        ojVar.c(str);
        a69.c(ojVar, str, str2);
    }

    public int G(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.V).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((oz3.e(cCharAt, 8192) < 0 || oz3.e(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    public void H(String str, p46 p46Var) {
        str.getClass();
        if (str.length() <= 0) {
            ev2.o("method.isEmpty() == true");
            return;
        }
        if (p46Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("QUERY") || str.equals("REPORT")) {
                ev2.g(kq5.o("method ", str, " must have a request body."));
                return;
            }
        } else if (!m4a.d(str)) {
            ev2.g(kq5.o("method ", str, " must not have a request body."));
            return;
        }
        this.W = str;
        this.Y = p46Var;
    }

    public void K(Throwable th) {
        rs rsVar = (rs) this.Z;
        o90 o90Var = (o90) this.Y;
        if (o90Var.j(th, false)) {
            for (Object objQ = o90Var.q(); !(objQ instanceof b91); objQ = o90Var.q()) {
                c91.c(objQ);
                rsVar.addLast(objQ);
            }
            if (rsVar.isEmpty()) {
                return;
            }
            ((z83) this.V).n(new ArrayList(rsVar));
            rsVar.clear();
        }
    }

    public void L(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.V).put(str, obj);
        py4 py4Var = (py4) ((LinkedHashMap) this.X).get(str);
        if (py4Var != null) {
            ((tz6) py4Var).k(obj);
        }
        py4 py4Var2 = (py4) ((LinkedHashMap) this.Y).get(str);
        if (py4Var2 != null) {
            ((tz6) py4Var2).k(obj);
        }
    }

    public boolean M(float[] fArr) {
        eh5[] eh5VarArr = (eh5[]) this.Y;
        if (eh5VarArr != null && eh5VarArr.length > 0) {
            for (eh5 eh5Var : eh5VarArr) {
                eh5Var.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean N(ag3 ag3Var) {
        return !(((o90) this.Y).c(ag3Var) instanceof b91);
    }

    public void O(String str) {
        if (y27.t(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (y27.t(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        np3 np3Var = new np3();
        np3Var.c(null, str);
        this.V = np3Var.a();
    }

    @Override // defpackage.nh8
    public boolean a() {
        return ((og8) this.X).a.l();
    }

    @Override // defpackage.wh5
    public float b() {
        return ((Number) ((m74) this.Y).getValue()).floatValue();
    }

    @Override // defpackage.wh5
    public boolean c() {
        ArrayList arrayList = (ArrayList) this.X;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((vh5) arrayList.get(i)).a.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nh8
    public void d() {
        try {
            og8 og8Var = (og8) this.X;
            synchronized (og8Var) {
                ob8 ob8Var = (ob8) this.Z;
                if (ob8Var != null) {
                    od8 od8Var = og8Var.l;
                    hd8 hd8Var = dj8.c;
                    od8Var.b(hd8Var);
                    od8Var.a(hd8Var, Long.valueOf(ob8Var.a()));
                }
                og8Var.d = true;
                gb0 gb0Var = (gb0) this.Y;
                if (gb0Var != null) {
                    og8Var.d = true;
                    ConcurrentLinkedQueue concurrentLinkedQueue = og8Var.f;
                    if (concurrentLinkedQueue != null) {
                        concurrentLinkedQueue.add(gb0Var);
                    } else if (og8Var.e == null) {
                        og8Var.e = gb0Var;
                    } else {
                        ConcurrentLinkedQueue concurrentLinkedQueue2 = new ConcurrentLinkedQueue();
                        og8Var.f = concurrentLinkedQueue2;
                        concurrentLinkedQueue2.add(gb0Var);
                    }
                }
                og8Var.g = true;
                og8Var.d();
            }
        } catch (qe8 e) {
            xf8 xf8Var = (xf8) this.W;
            synchronized (xf8Var) {
                pe8 pe8Var = e.U;
                xf8Var.g(pe8Var, pe8Var, false);
            }
        }
    }

    @Override // defpackage.m74
    public boolean e() {
        return ((cu7) this.Z) != null;
    }

    @Override // defpackage.m74
    public Object getValue() {
        cu7 cu7Var = (cu7) this.Z;
        if (cu7Var != null) {
            return cu7Var;
        }
        iu7 iu7Var = (iu7) ((x83) this.W).c();
        gu7 gu7Var = (gu7) ((x83) this.X).c();
        cs1 cs1Var = (cs1) ((x83) this.Y).c();
        iu7Var.getClass();
        gu7Var.getClass();
        cs1Var.getClass();
        gh5 gh5Var = new gh5(iu7Var, gu7Var, cs1Var);
        pb1 pb1Var = (pb1) this.V;
        String strC = pb1Var.c();
        if (strC == null) {
            ev2.o("Local and anonymous classes can not be ViewModels");
            return null;
        }
        cu7 cu7VarB = gh5Var.B(pb1Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
        this.Z = cu7VarB;
        return cu7VarB;
    }

    @Override // defpackage.wh5
    public float i() {
        return ((Number) ((m74) this.Z).getValue()).floatValue();
    }

    @Override // defpackage.nh8
    public void j(ob8 ob8Var) {
        this.Z = ob8Var;
    }

    @Override // defpackage.nh8
    public void l(int i) {
        xf8 xf8Var = (xf8) this.W;
        synchronized (xf8Var) {
            xf8Var.p += i;
            xf8Var.c();
        }
    }

    public void n(hi hiVar, pb1 pb1Var) {
        ((ArrayList) this.V).add(new ch5(hiVar, pb1Var));
    }

    public void p(bz2 bz2Var, pb1 pb1Var) {
        ((ArrayList) this.Y).add(new up0(12, bz2Var, pb1Var));
    }

    @Override // defpackage.nh8
    public void q(gb0 gb0Var) {
        if (((gb0) this.Y) == null) {
            this.Y = gb0Var;
            return;
        }
        xf8 xf8Var = (xf8) this.W;
        synchronized (xf8Var) {
            pe8 pe8VarE = pe8.m.e("too many messages");
            xf8Var.g(pe8VarE, pe8VarE, false);
        }
    }

    @Override // defpackage.nh8
    public void s(ph8 ph8Var) {
        qf8 qf8Var = (qf8) this.V;
        xf8 xf8Var = (xf8) this.W;
        og8 og8Var = (og8) this.X;
        if (qf8Var.n(xf8Var, og8Var, ph8Var) && og8Var.a.l()) {
            ph8Var.c();
        }
    }

    public String toString() {
        switch (this.U) {
            case 17:
                String string = ((xf8) this.W).toString();
                int length = string.length();
                String string2 = ((og8) this.X).toString();
                StringBuilder sb = new StringBuilder(length + 27 + string2.length() + 1);
                sb.append("SingleMessageClientStream[");
                sb.append(string);
                sb.append('/');
                sb.append(string2);
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public xl0 u(ay ayVar, x83 x83Var) {
        int i;
        int i2;
        int i3;
        h26 h26Var = new h26();
        h26Var.U = -1;
        synchronized (this.V) {
            Throwable th = (Throwable) this.W;
            if (th != null) {
                ayVar.b(th);
                return z09.V;
            }
            mu muVar = (mu) this.X;
            do {
                i = muVar.get();
                i2 = i + 1;
            } while (!muVar.compareAndSet(i, i2));
            int i4 = 1;
            boolean z = (134217727 & i2) == 1;
            h26Var.U = (i2 >>> 27) & 15;
            ((yx4) this.Y).a(ayVar);
            if (z && x83Var != null) {
                try {
                    x83Var.c();
                } catch (Throwable th2) {
                    synchronized (this.V) {
                        try {
                            if (((Throwable) this.W) == null) {
                                this.W = th2;
                                yx4 yx4Var = (yx4) this.Y;
                                Object[] objArr = yx4Var.a;
                                int i5 = yx4Var.b;
                                for (int i6 = 0; i6 < i5; i6++) {
                                    ((ay) objArr[i6]).b(th2);
                                }
                                ((yx4) this.Y).d();
                                mu muVar2 = (mu) this.X;
                                do {
                                    i3 = muVar2.get();
                                } while (!muVar2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new ds1(new e5(i4, ayVar, this, h26Var));
        }
    }

    @Override // defpackage.nh8
    public void v(pe8 pe8Var) {
        xf8 xf8Var = (xf8) this.W;
        synchronized (xf8Var) {
            c89.k("cancel() before start()", !(xf8Var.n == yf8.U));
            xf8Var.g(pe8.f, pe8Var, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public Bidi w(int i) {
        Bidi bidi;
        Layout layout = (Layout) this.V;
        ArrayList arrayList = (ArrayList) this.X;
        ArrayList arrayList2 = (ArrayList) this.W;
        boolean[] zArr = (boolean[]) this.Y;
        if (zArr[i]) {
            return (Bidi) arrayList2.get(i);
        }
        int iIntValue = i == 0 ? 0 : ((Number) arrayList.get(i - 1)).intValue();
        int iIntValue2 = ((Number) arrayList.get(i)).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.Z;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(E(i))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList2.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.Z;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.Z = cArr2;
        return bidi;
    }

    public ex x() {
        String strConcat = ((db2) this.V) == null ? " surface" : "";
        if (((List) this.W) == null) {
            strConcat = strConcat.concat(" sharedSurfaces");
        }
        if (((Integer) this.X) == null) {
            strConcat = strConcat.concat(" mirrorMode");
        }
        if (((Integer) this.Y) == null) {
            strConcat = strConcat.concat(" surfaceGroupId");
        }
        if (((ul2) this.Z) == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (strConcat.isEmpty()) {
            return new ex((db2) this.V, (List) this.W, ((Integer) this.X).intValue(), ((Integer) this.Y).intValue(), (ul2) this.Z);
        }
        ev2.r("Missing required properties:".concat(strConcat));
        return null;
    }

    public pf0 y(yg0 yg0Var, Map map, Map map2) {
        yg0Var.getClass();
        map.getClass();
        map2.getClass();
        he7 he7Var = (he7) this.V;
        uh0 uh0Var = (uh0) this.W;
        int i = uh0Var.i;
        t17 t17Var = (t17) this.X;
        h27 h27Var = (h27) this.Z;
        dg0 dg0Var = (dg0) this.Y;
        dg0Var.getClass();
        dg0Var.b.getClass();
        uh0Var.o.getClass();
        ui0 ui0Var = vi0.f;
        vi0 vi0VarD = dg0Var.a.d(uh0Var.a);
        ui0Var.getClass();
        return new pf0(yg0Var, he7Var, i, map, map2, t17Var, h27Var, ui0.c(vi0VarD));
    }

    public void z(oi0 oi0Var, oi0 oi0Var2, g57 g57Var, g57 g57Var2, Map.Entry entry) {
        g57 g57Var3 = (g57) entry.getValue();
        cba.b("DualSurfaceProcessorNode", "     -> outputEdge = " + g57Var3);
        hx hxVar = new hx(g57Var.g.a, ((iw) entry.getKey()).a.d, g57Var.c ? oi0Var : null, ((iw) entry.getKey()).a.f, ((iw) entry.getKey()).a.g);
        hx hxVar2 = new hx(g57Var2.g.a, ((iw) entry.getKey()).b.d, g57Var2.c ? oi0Var2 : null, ((iw) entry.getKey()).b.f, ((iw) entry.getKey()).b.g);
        int i = ((iw) entry.getKey()).a.c;
        g57Var3.getClass();
        saa.a();
        g57Var3.a();
        bj9.f("Consumer can only be linked once.", !g57Var3.j);
        g57Var3.j = true;
        f57 f57Var = g57Var3.l;
        c61 c61VarI = d89.i(f57Var.c(), new d57(g57Var3, f57Var, i, hxVar, hxVar2), faa.g());
        c61VarI.a(new ca3(0, c61VarI, new ds1(this, g57Var3)), faa.g());
    }

    public /* synthetic */ kf1(mj mjVar, p00 p00Var, nj njVar, nj njVar2, p00 p00Var2, int i) {
        this.U = i;
        this.V = mjVar;
        this.W = p00Var;
        this.X = njVar;
        this.Y = njVar2;
        this.Z = p00Var2;
    }

    public kf1(qf8 qf8Var, xf8 xf8Var, og8 og8Var) {
        this.U = 17;
        this.V = qf8Var;
        this.W = xf8Var;
        this.X = og8Var;
    }

    public /* synthetic */ kf1(boolean z) {
        this.U = 12;
    }

    public kf1(Map map) {
        this.U = 13;
        map.getClass();
        this.V = new LinkedHashMap(map);
        this.W = new LinkedHashMap();
        this.X = new LinkedHashMap();
        this.Y = new LinkedHashMap();
        this.Z = new pi1(4, this);
    }

    public kf1(int i) {
        this.U = i;
        switch (i) {
            case 12:
                this.Z = cn2.Y;
                this.W = "GET";
                this.X = new oj(2);
                break;
            default:
                this.V = new Object();
                this.X = new mu(0);
                this.Y = new yx4();
                this.Z = new yx4();
                break;
        }
    }

    public kf1(Drawable.Callback callback) {
        this.U = 7;
        this.V = new ze3(2);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Z = ".ttf";
        if (!(callback instanceof View)) {
            dg4.a("LottieDrawable must be inside of a view for images to work.");
            this.Y = null;
        } else {
            this.Y = ((View) callback).getContext().getAssets();
        }
    }

    public kf1(Layout layout) {
        this.U = 9;
        this.V = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iD = r27.D(((Layout) this.V).getText(), '\n', length, 4);
            length = iD < 0 ? ((Layout) this.V).getText().length() : iD + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.V).getText().length());
        this.X = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.W = arrayList2;
        this.Y = new boolean[((ArrayList) this.X).size()];
        ((ArrayList) this.X).size();
    }

    public kf1(pb1 pb1Var, x83 x83Var, x83 x83Var2, x83 x83Var3) {
        this.U = 15;
        this.V = pb1Var;
        this.W = x83Var;
        this.X = x83Var2;
        this.Y = x83Var3;
    }

    public /* synthetic */ kf1(int i, boolean z) {
        this.U = i;
    }

    public kf1(he7 he7Var, uh0 uh0Var, t17 t17Var, dg0 dg0Var, h27 h27Var) {
        this.U = 14;
        he7Var.getClass();
        uh0Var.getClass();
        dg0Var.getClass();
        h27Var.getClass();
        this.V = he7Var;
        this.W = uh0Var;
        this.X = t17Var;
        this.Y = dg0Var;
        this.Z = h27Var;
    }

    public kf1(p pVar, mn mnVar) {
        this.U = 11;
        this.V = pVar;
        this.W = mnVar;
        this.X = f4a.a(false);
        this.Y = d58.a(Integer.MAX_VALUE, null, new h84(24, this), 2);
        this.Z = new rs();
    }

    public kf1(int[] iArr, int i, eh5[] eh5VarArr) {
        jf1 jf1Var;
        this.U = 0;
        this.Z = new float[3];
        this.Y = eh5VarArr;
        int[] iArr2 = new int[32768];
        this.W = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int iJ = J(Color.blue(i3), 8, 5) | (J(Color.red(i3), 8, 5) << 10) | (J(Color.green(i3), 8, 5) << 5);
            iArr[i2] = iJ;
            iArr2[iJ] = iArr2[iJ] + 1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 32768; i5++) {
            if (iArr2[i5] > 0) {
                int iRgb = Color.rgb(J((i5 >> 10) & 31, 5, 8), J((i5 >> 5) & 31, 5, 8), J(i5 & 31, 5, 8));
                float[] fArr = (float[]) this.Z;
                ng1.f(iRgb, fArr);
                if (M(fArr)) {
                    iArr2[i5] = 0;
                }
            }
            if (iArr2[i5] > 0) {
                i4++;
            }
        }
        int[] iArr3 = new int[i4];
        this.V = iArr3;
        int i6 = 0;
        for (int i7 = 0; i7 < 32768; i7++) {
            if (iArr2[i7] > 0) {
                iArr3[i6] = i7;
                i6++;
            }
        }
        if (i4 <= i) {
            this.X = new ArrayList();
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = iArr3[i8];
                ((ArrayList) this.X).add(new fh5(Color.rgb(J((i9 >> 10) & 31, 5, 8), J((i9 >> 5) & 31, 5, 8), J(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue<jf1> priorityQueue = new PriorityQueue(i, a0);
        priorityQueue.offer(new jf1(this, 0, ((int[]) this.V).length - 1));
        while (priorityQueue.size() < i && (jf1Var = (jf1) priorityQueue.poll()) != null) {
            int i10 = jf1Var.b;
            int iMin = jf1Var.a;
            if ((i10 + 1) - iMin <= 1) {
                break;
            }
            kf1 kf1Var = jf1Var.j;
            if ((i10 + 1) - iMin > 1) {
                int i11 = jf1Var.e - jf1Var.d;
                int i12 = jf1Var.g - jf1Var.f;
                int i13 = jf1Var.i - jf1Var.h;
                int i14 = (i11 < i12 || i11 < i13) ? (i12 < i11 || i12 < i13) ? -1 : -2 : -3;
                int[] iArr4 = (int[]) kf1Var.V;
                int[] iArr5 = (int[]) kf1Var.W;
                I(i14, iMin, i10, iArr4);
                Arrays.sort(iArr4, iMin, jf1Var.b + 1);
                I(i14, iMin, jf1Var.b, iArr4);
                int i15 = jf1Var.c / 2;
                int i16 = 0;
                int i17 = iMin;
                while (true) {
                    int i18 = jf1Var.b;
                    if (i17 > i18) {
                        break;
                    }
                    i16 += iArr5[iArr4[i17]];
                    if (i16 >= i15) {
                        iMin = Math.min(i18 - 1, i17);
                        break;
                    }
                    i17++;
                }
                jf1 jf1Var2 = new jf1(kf1Var, iMin + 1, jf1Var.b);
                jf1Var.b = iMin;
                jf1Var.a();
                priorityQueue.offer(jf1Var2);
                priorityQueue.offer(jf1Var);
            } else {
                ev2.r("Can not split a box with only 1 color");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (jf1 jf1Var3 : priorityQueue) {
            kf1 kf1Var2 = jf1Var3.j;
            int[] iArr6 = (int[]) kf1Var2.V;
            int[] iArr7 = (int[]) kf1Var2.W;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            for (int i23 = jf1Var3.a; i23 <= jf1Var3.b; i23++) {
                int i24 = iArr6[i23];
                int i25 = iArr7[i24];
                i20 += i25;
                i19 = (((i24 >> 10) & 31) * i25) + i19;
                i21 = (((i24 >> 5) & 31) * i25) + i21;
                i22 += i25 * (i24 & 31);
            }
            float f = i20;
            fh5 fh5Var = new fh5(Color.rgb(J(Math.round(i19 / f), 5, 8), J(Math.round(i21 / f), 5, 8), J(Math.round(i22 / f), 5, 8)), i20);
            if (!M(fh5Var.b())) {
                arrayList.add(fh5Var);
            }
        }
        this.X = arrayList;
    }

    public kf1(oi0 oi0Var, oi0 oi0Var2, n57 n57Var) {
        this.U = 6;
        this.W = oi0Var;
        this.X = oi0Var2;
        this.V = n57Var;
    }

    public kf1(cj1 cj1Var) {
        this.U = 4;
        this.X = df1.o0(cj1Var.a);
        this.V = df1.o0(cj1Var.b);
        this.W = df1.o0(cj1Var.c);
        List list = (List) cj1Var.f.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new e71((ch5) it.next(), 2));
        }
        this.Y = arrayList;
        List list2 = (List) cj1Var.g.getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new bj1((u82) it2.next(), 0));
        }
        this.Z = arrayList2;
    }

    public kf1(t87 t87Var) {
        this.U = 8;
        t87Var.getClass();
        this.V = t87Var;
        this.Y = jm3.a;
        this.Z = v13.a;
    }

    @Override // defpackage.nh8
    public void f(ab8 ab8Var) {
    }

    @Override // defpackage.nh8
    public void h(qb8 qb8Var) {
    }

    @Override // defpackage.nh8
    public void k(int i) {
    }

    @Override // defpackage.nh8
    public void r(gj8 gj8Var) {
    }

    @Override // defpackage.nh8
    public void t(int i) {
    }

    @Override // defpackage.nh8
    public void g() {
    }

    @Override // defpackage.nh8
    public void o() {
    }
}
