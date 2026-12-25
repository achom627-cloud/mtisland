package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ji0 {
    public final ArrayList a;
    public final rw b;

    public ji0(ArrayList arrayList, rw rwVar) {
        this.a = arrayList;
        this.b = rwVar;
        bj9.b("Camera ID set cannot be empty.", !arrayList.isEmpty());
    }

    public final String a() {
        ArrayList arrayList = this.a;
        bj9.f("getInternalId() is only available for single-camera identifiers.", arrayList.size() == 1);
        return (String) df1.F(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji0)) {
            return false;
        }
        ji0 ji0Var = (ji0) obj;
        return this.a.equals(ji0Var.a) && oz3.d(this.b, ji0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        rw rwVar = this.b;
        return iHashCode + (rwVar != null ? rwVar.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CameraIdentifier{cameraIds=");
        sb.append(df1.O(this.a, ",", null, null, null, 62));
        rw rwVar = this.b;
        if (rwVar != null) {
            str = ", compatId=" + rwVar;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
