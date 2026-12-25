package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wo6 implements jr7 {
    public static final wo6 U = new wo6();
    public static final ds1 V = ds1.R("c", "v", "i", "o");

    @Override // defpackage.jr7
    public final Object n(u24 u24Var, float f) {
        if (u24Var.I() == 1) {
            u24Var.g();
        }
        u24Var.h();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean z = false;
        while (u24Var.y()) {
            int iR = u24Var.R(V);
            if (iR == 0) {
                z = u24Var.z();
            } else if (iR == 1) {
                arrayListC = a34.c(u24Var, f);
            } else if (iR == 2) {
                arrayListC2 = a34.c(u24Var, f);
            } else if (iR != 3) {
                u24Var.T();
                u24Var.U();
            } else {
                arrayListC3 = a34.c(u24Var, f);
            }
        }
        u24Var.r();
        if (u24Var.I() == 2) {
            u24Var.m();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            ev2.o("Shape data was missing information.");
            return null;
        }
        if (arrayListC.isEmpty()) {
            return new vo6(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) arrayListC.get(i);
            int i2 = i - 1;
            arrayList.add(new os1(et4.a((PointF) arrayListC.get(i2), (PointF) arrayListC3.get(i2)), et4.a(pointF2, (PointF) arrayListC2.get(i)), pointF2));
        }
        if (z) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i3 = size - 1;
            arrayList.add(new os1(et4.a((PointF) arrayListC.get(i3), (PointF) arrayListC3.get(i3)), et4.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new vo6(pointF, z, arrayList);
    }
}
