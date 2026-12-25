package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6
public final class zp6 {
    public static final yp6 Companion = new yp6();
    public static final m74[] e = {null, null, null, u8a.d(ya4.U, new cm6(6))};
    public final String a;
    public final String b;
    public final int c;
    public final List d;

    public /* synthetic */ zp6(int i, String str, String str2, int i2, List list) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i2;
        }
        if ((i & 8) == 0) {
            this.d = kr2.U;
        } else {
            this.d = list;
        }
    }

    public zp6(int i, ArrayList arrayList) {
        String str = Build.MANUFACTURER;
        String str2 = Build.DEVICE;
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = arrayList;
    }
}
