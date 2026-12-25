package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ex {
    public final db2 a;
    public final List b;
    public final int c;
    public final int d;
    public final ul2 e;

    public ex(db2 db2Var, List list, int i, int i2, ul2 ul2Var) {
        this.a = db2Var;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = ul2Var;
    }

    public static kf1 a(db2 db2Var) {
        kf1 kf1Var = new kf1(2, false);
        if (db2Var == null) {
            b66.d("Null surface");
            return null;
        }
        kf1Var.V = db2Var;
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            b66.d("Null sharedSurfaces");
            return null;
        }
        kf1Var.W = list;
        kf1Var.X = -1;
        kf1Var.Y = -1;
        kf1Var.Z = ul2.d;
        return kf1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ex)) {
            return false;
        }
        ex exVar = (ex) obj;
        return this.a.equals(exVar.a) && this.b.equals(exVar.b) && this.c == exVar.c && this.d == exVar.d && this.e.equals(exVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() ^ ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * (-721379959)) ^ this.c) * 1000003) ^ this.d) * 1000003);
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=null, mirrorMode=" + this.c + ", surfaceGroupId=" + this.d + ", dynamicRange=" + this.e + "}";
    }
}
