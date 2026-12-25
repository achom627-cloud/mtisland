package androidx.camera.camera2.compat.quirk;

import android.os.Build;
import defpackage.bt;
import defpackage.oz3;
import defpackage.qz8;
import defpackage.y27;
import defpackage.yy5;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class CloseCameraDeviceOnCameraGraphCloseQuirk implements yy5 {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;

    /* JADX WARN: Code duplicated, block: B:14:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0078  */
    /* JADX WARN: Code duplicated, block: B:20:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x0095 A[EDGE_INSN: B:23:0x0095->B:24:0x0096 BREAK  A[LOOP:0: B:18:0x007c->B:35:?]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:18:0x007c->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x002c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0048  */
    /* JADX WARN: Code duplicated, block: B:9:0x004a  */
    static {
        String lowerCase;
        boolean z;
        List listL;
        Iterator it;
        String str;
        String str2;
        boolean z2;
        String str3 = Build.HARDWARE;
        a = oz3.d(str3, "samsungexynos7570");
        b = oz3.d(str3, "samsungexynos7870");
        String str4 = Build.MANUFACTURER;
        str4.getClass();
        boolean z3 = false;
        if (str4.equalsIgnoreCase("Xiaomi")) {
            String str5 = Build.DEVICE;
            str5.getClass();
            lowerCase = str5.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (bt.g(new String[]{"aurora", "houji"}, lowerCase)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            String str6 = Build.BRAND;
            str6.getClass();
            if (str6.equalsIgnoreCase("Xiaomi")) {
                String str7 = Build.DEVICE;
                str7.getClass();
                lowerCase = str7.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (bt.g(new String[]{"aurora", "houji"}, lowerCase)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        c = z;
        str4.getClass();
        if (!str4.equalsIgnoreCase("Sony")) {
            String str8 = Build.BRAND;
            str8.getClass();
            if (!str8.equalsIgnoreCase("Sony")) {
                z2 = false;
                break;
            }
            listL = qz8.l("XQ-DQ", "SO", "A301SO");
            if (listL.isEmpty()) {
                it = listL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    str = (String) it.next();
                    str2 = Build.DEVICE;
                    str2.getClass();
                    if (y27.t(str2, str, true)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
        } else {
            listL = qz8.l("XQ-DQ", "SO", "A301SO");
            if (listL.isEmpty()) {
                it = listL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    str = (String) it.next();
                    str2 = Build.DEVICE;
                    str2.getClass();
                    if (y27.t(str2, str, true)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
        }
        d = z2;
        String str9 = Build.MANUFACTURER;
        str9.getClass();
        if (!str9.equalsIgnoreCase("Samsung")) {
            String str10 = Build.BRAND;
            str10.getClass();
            if (str10.equalsIgnoreCase("Samsung")) {
                if (Build.VERSION.SDK_INT <= 34) {
                    z3 = true;
                }
            }
        } else if (Build.VERSION.SDK_INT <= 34) {
            z3 = true;
        }
        e = z3;
    }
}
