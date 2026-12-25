package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cp6 extends z00 {
    public final vo6 i;
    public final Path j;
    public Path k;
    public Path l;
    public ArrayList m;

    public cp6(List list) {
        super(list);
        this.i = new vo6();
        this.j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x016f  */
    @Override // defpackage.z00
    public final Object f(l44 l44Var, float f) {
        vo6 vo6Var;
        vo6 vo6Var2;
        int i;
        int i2;
        vo6 vo6Var3;
        vo6 vo6Var4 = (vo6) l44Var.b;
        vo6 vo6Var5 = (vo6) l44Var.c;
        vo6 vo6Var6 = vo6Var5 == null ? vo6Var4 : vo6Var5;
        vo6 vo6Var7 = this.i;
        ArrayList arrayList = vo6Var7.a;
        if (vo6Var7.b == null) {
            vo6Var7.b = new PointF();
        }
        boolean z = vo6Var4.c;
        ArrayList arrayList2 = vo6Var4.a;
        boolean z2 = true;
        vo6Var7.c = z || vo6Var6.c;
        int size = arrayList2.size();
        ArrayList arrayList3 = vo6Var6.a;
        if (size != arrayList3.size()) {
            dg4.a("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new os1());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = vo6Var4.b;
        PointF pointF2 = vo6Var6.b;
        vo6Var7.a(et4.f(pointF.x, pointF2.x, f), et4.f(pointF.y, pointF2.y, f));
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            os1 os1Var = (os1) arrayList2.get(size4);
            os1 os1Var2 = (os1) arrayList3.get(size4);
            PointF pointF3 = os1Var.a;
            PointF pointF4 = os1Var.b;
            PointF pointF5 = os1Var.c;
            boolean z3 = z2;
            PointF pointF6 = os1Var2.a;
            PointF pointF7 = os1Var2.b;
            PointF pointF8 = os1Var2.c;
            ((os1) arrayList.get(size4)).a.set(et4.f(pointF3.x, pointF6.x, f), et4.f(pointF3.y, pointF6.y, f));
            ((os1) arrayList.get(size4)).b.set(et4.f(pointF4.x, pointF7.x, f), et4.f(pointF4.y, pointF7.y, f));
            ((os1) arrayList.get(size4)).c.set(et4.f(pointF5.x, pointF8.x, f), et4.f(pointF5.y, pointF8.y, f));
            size4--;
            z2 = z3;
            arrayList2 = arrayList2;
            vo6Var7 = vo6Var7;
            arrayList3 = arrayList3;
        }
        vo6 vo6Var8 = vo6Var7;
        boolean z4 = z2;
        ArrayList arrayList4 = this.m;
        if (arrayList4 != null) {
            int size5 = arrayList4.size() - 1;
            vo6Var = vo6Var8;
            while (true) {
                ArrayList arrayList5 = vo6Var.a;
                if (size5 < 0) {
                    break;
                }
                w86 w86Var = (w86) this.m.get(size5);
                w86Var.getClass();
                if (arrayList5.size() <= 2) {
                    i = size5;
                } else {
                    float fFloatValue = ((Float) w86Var.b.e()).floatValue();
                    if (fFloatValue == 0.0f) {
                        i = size5;
                    } else {
                        boolean z5 = vo6Var.c;
                        int size6 = arrayList5.size() - 1;
                        int i3 = 0;
                        while (size6 >= 0) {
                            os1 os1Var3 = (os1) arrayList5.get(size6);
                            os1 os1Var4 = (os1) arrayList5.get(w86.d(size6 - 1, arrayList5.size()));
                            PointF pointF9 = (size6 != 0 || z5) ? os1Var4.c : vo6Var.b;
                            int i4 = size5;
                            i3 = (((size6 != 0 || z5) ? os1Var4.b : pointF9).equals(pointF9) && os1Var3.a.equals(pointF9) && !((vo6Var.c || (size6 != 0 && size6 != arrayList5.size() + (-1))) ? false : z4)) ? i3 + 2 : i3 + 1;
                            size6--;
                            size5 = i4;
                        }
                        i = size5;
                        vo6 vo6Var9 = w86Var.c;
                        if (vo6Var9 == null || vo6Var9.a.size() != i3) {
                            ArrayList arrayList6 = new ArrayList(i3);
                            for (int i5 = 0; i5 < i3; i5++) {
                                arrayList6.add(new os1());
                            }
                            i2 = 0;
                            w86Var.c = new vo6(new PointF(0.0f, 0.0f), false, arrayList6);
                        } else {
                            i2 = 0;
                        }
                        vo6 vo6Var10 = w86Var.c;
                        vo6Var10.c = z5;
                        PointF pointF10 = vo6Var.b;
                        vo6Var10.a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = vo6Var10.a;
                        boolean z6 = vo6Var.c;
                        int i6 = i2;
                        int i7 = i6;
                        while (i6 < arrayList5.size()) {
                            os1 os1Var5 = (os1) arrayList5.get(i6);
                            os1 os1Var6 = (os1) arrayList5.get(w86.d(i6 - 1, arrayList5.size()));
                            os1 os1Var7 = (os1) arrayList5.get(w86.d(i6 - 2, arrayList5.size()));
                            PointF pointF11 = (i6 != 0 || z6) ? os1Var6.c : vo6Var.b;
                            PointF pointF12 = (i6 != 0 || z6) ? os1Var6.b : pointF11;
                            float f2 = fFloatValue;
                            PointF pointF13 = os1Var5.a;
                            PointF pointF14 = os1Var7.c;
                            boolean z7 = z6;
                            PointF pointF15 = os1Var5.c;
                            boolean z8 = (vo6Var.c || !(i6 == 0 || i6 == arrayList5.size() + (-1))) ? false : z4;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z8) {
                                float f3 = pointF11.x;
                                float f4 = f3 - pointF14.x;
                                float f5 = pointF11.y;
                                float f6 = f5 - pointF14.y;
                                float f7 = pointF15.x - f3;
                                float f8 = pointF15.y - f5;
                                vo6 vo6Var11 = vo6Var;
                                float fHypot = (float) Math.hypot(f4, f6);
                                float fHypot2 = (float) Math.hypot(f7, f8);
                                float fMin = Math.min(f2 / fHypot, 0.5f);
                                float fMin2 = Math.min(f2 / fHypot2, 0.5f);
                                float f9 = pointF11.x;
                                float fB = uq1.b(pointF14.x, f9, fMin, f9);
                                float f10 = pointF11.y;
                                float fB2 = uq1.b(pointF14.y, f10, fMin, f10);
                                float fB3 = uq1.b(pointF15.x, f9, fMin2, f9);
                                float fB4 = uq1.b(pointF15.y, f10, fMin2, f10);
                                float f11 = fB - ((fB - f9) * 0.5519f);
                                float f12 = fB2 - ((fB2 - f10) * 0.5519f);
                                float f13 = fB3 - ((fB3 - f9) * 0.5519f);
                                float f14 = fB4 - ((fB4 - f10) * 0.5519f);
                                os1 os1Var8 = (os1) arrayList7.get(w86.d(i7 - 1, arrayList7.size()));
                                os1 os1Var9 = (os1) arrayList7.get(i7);
                                vo6Var3 = vo6Var11;
                                os1Var8.b.set(fB, fB2);
                                os1Var8.c.set(fB, fB2);
                                if (i6 == 0) {
                                    vo6Var10.a(fB, fB2);
                                }
                                os1Var9.a.set(f11, f12);
                                os1 os1Var10 = (os1) arrayList7.get(i7 + 1);
                                os1Var9.b.set(f13, f14);
                                os1Var9.c.set(fB3, fB4);
                                os1Var10.a.set(fB3, fB4);
                                i7 += 2;
                            } else {
                                vo6Var3 = vo6Var;
                                os1 os1Var11 = (os1) arrayList7.get(w86.d(i7 - 1, arrayList7.size()));
                                os1 os1Var12 = (os1) arrayList7.get(i7);
                                PointF pointF16 = os1Var6.b;
                                os1Var11.b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = os1Var6.c;
                                os1Var11.c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = os1Var5.a;
                                os1Var12.a.set(pointF18.x, pointF18.y);
                                i7++;
                            }
                            i6++;
                            arrayList5 = arrayList5;
                            fFloatValue = f2;
                            z6 = z7;
                            vo6Var4 = vo6Var4;
                            vo6Var5 = vo6Var5;
                            vo6Var = vo6Var3;
                        }
                        vo6Var = vo6Var10;
                    }
                }
                size5 = i - 1;
                vo6Var4 = vo6Var4;
                vo6Var5 = vo6Var5;
            }
        } else {
            vo6Var = vo6Var8;
        }
        vo6 vo6Var12 = vo6Var4;
        vo6 vo6Var13 = vo6Var5;
        Path path = this.j;
        et4.e(vo6Var, path);
        if (this.e == null) {
            return path;
        }
        if (this.k == null) {
            this.k = new Path();
            this.l = new Path();
        }
        et4.e(vo6Var12, this.k);
        if (vo6Var13 != null) {
            vo6Var2 = vo6Var13;
            et4.e(vo6Var2, this.l);
        } else {
            vo6Var2 = vo6Var13;
        }
        p00 p00Var = this.e;
        float f15 = l44Var.g;
        float fFloatValue2 = l44Var.h.floatValue();
        vo6 vo6Var14 = vo6Var2;
        Path path2 = this.k;
        return (Path) p00Var.y(f15, fFloatValue2, path2, vo6Var14 == null ? path2 : this.l, f, d(), this.d);
    }

    @Override // defpackage.z00
    public final boolean k() {
        ArrayList arrayList = this.m;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }
}
