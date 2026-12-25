package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a34 {
    public static final ds1 a = ds1.R("x", "y");

    public static int a(u24 u24Var) {
        u24Var.g();
        int iE = (int) (u24Var.E() * 255.0d);
        int iE2 = (int) (u24Var.E() * 255.0d);
        int iE3 = (int) (u24Var.E() * 255.0d);
        while (u24Var.y()) {
            u24Var.U();
        }
        u24Var.m();
        return Color.argb(255, iE, iE2, iE3);
    }

    public static PointF b(u24 u24Var, float f) {
        int iD = uq1.D(u24Var.I());
        if (iD == 0) {
            u24Var.g();
            float fE = (float) u24Var.E();
            float fE2 = (float) u24Var.E();
            while (u24Var.I() != 2) {
                u24Var.U();
            }
            u24Var.m();
            return new PointF(fE * f, fE2 * f);
        }
        if (iD != 2) {
            if (iD != 6) {
                ev2.o("Unknown point starts with ".concat(j33.y(u24Var.I())));
                return null;
            }
            float fE3 = (float) u24Var.E();
            float fE4 = (float) u24Var.E();
            while (u24Var.y()) {
                u24Var.U();
            }
            return new PointF(fE3 * f, fE4 * f);
        }
        u24Var.h();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (u24Var.y()) {
            int iR = u24Var.R(a);
            if (iR == 0) {
                fD = d(u24Var);
            } else if (iR != 1) {
                u24Var.T();
                u24Var.U();
            } else {
                fD2 = d(u24Var);
            }
        }
        u24Var.r();
        return new PointF(fD * f, fD2 * f);
    }

    public static ArrayList c(u24 u24Var, float f) {
        ArrayList arrayList = new ArrayList();
        u24Var.g();
        while (u24Var.I() == 1) {
            u24Var.g();
            arrayList.add(b(u24Var, f));
            u24Var.m();
        }
        u24Var.m();
        return arrayList;
    }

    public static float d(u24 u24Var) {
        int I = u24Var.I();
        int iD = uq1.D(I);
        if (iD != 0) {
            if (iD == 6) {
                return (float) u24Var.E();
            }
            ev2.o("Unknown value for token of type ".concat(j33.y(I)));
            return 0.0f;
        }
        u24Var.g();
        float fE = (float) u24Var.E();
        while (u24Var.y()) {
            u24Var.U();
        }
        u24Var.m();
        return fE;
    }
}
