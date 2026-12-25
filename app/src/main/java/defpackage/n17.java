package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n17 {
    public final ne5 a;
    public final LinkedHashMap b;
    public final zm4 c;

    public n17(StreamConfigurationMap streamConfigurationMap, ne5 ne5Var) {
        ne5Var.getClass();
        this.a = ne5Var;
        this.b = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        this.c = Build.VERSION.SDK_INT >= 34 ? new o17(streamConfigurationMap) : new zm4(streamConfigurationMap);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    public final Size[] a(int i) {
        Size[] sizeArr;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.b;
        Size[] sizeArrB = null;
        if (linkedHashMap.containsKey(numValueOf)) {
            Size[] sizeArr2 = (Size[]) linkedHashMap.get(Integer.valueOf(i));
            if (sizeArr2 != null) {
                return (Size[]) sizeArr2.clone();
            }
            return null;
        }
        try {
            sizeArrB = this.c.B(i);
        } catch (Throwable th) {
            cba.h("StreamConfigurationMapCompat", "Failed to get output sizes for " + i, th);
        }
        if (sizeArrB == null || sizeArrB.length == 0) {
            cba.g("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i);
            return sizeArrB;
        }
        ne5 ne5Var = this.a;
        ne5Var.getClass();
        sizeArrB.getClass();
        ArrayList arrayList = new ArrayList(new ns(sizeArrB, false));
        if (ne5Var.c != null) {
            if (i == 34) {
                String str = Build.MANUFACTURER;
                str.getClass();
                if (!str.equalsIgnoreCase("Motorola")) {
                    String str2 = Build.BRAND;
                    str2.getClass();
                    if (!str2.equalsIgnoreCase("Motorola")) {
                        sizeArr = new Size[0];
                    } else if ("moto e5 play".equalsIgnoreCase(Build.MODEL)) {
                        sizeArr = new Size[]{new Size(1440, 1080), new Size(960, 720)};
                    } else {
                        sizeArr = new Size[0];
                    }
                } else if ("moto e5 play".equalsIgnoreCase(Build.MODEL)) {
                    sizeArr = new Size[]{new Size(1440, 1080), new Size(960, 720)};
                } else {
                    sizeArr = new Size[0];
                }
            } else {
                sizeArr = new Size[0];
            }
            if (sizeArr.length != 0) {
                List listAsList = Arrays.asList(sizeArr);
                listAsList.getClass();
                arrayList.addAll(listAsList);
            }
        }
        vi0 vi0Var = ne5Var.a;
        if (vi0Var != null && ne5Var.b != null) {
            String str3 = ((if0) vi0Var).U;
            str3.getClass();
            boolean zC = hv9.c();
            Collection<?> collectionL = kr2.U;
            if (zC) {
                if (str3.equals("0") && i == 256) {
                    collectionL = qz8.l(new Size(4160, 3120), new Size(4000, 3000));
                }
            } else if (hv9.d()) {
                if (str3.equals("0") && i == 256) {
                    collectionL = qz8.l(new Size(4160, 3120), new Size(4000, 3000));
                }
            } else if (hv9.a()) {
                if (str3.equals("0") && (i == 34 || i == 35)) {
                    collectionL = qz8.l(new Size(720, 720), new Size(400, 400));
                }
            } else if (hv9.h()) {
                if (str3.equals("0")) {
                    if (i == 34) {
                        collectionL = qz8.l(new Size(4128, 3096), new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    } else if (i == 35) {
                        collectionL = qz8.l(new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    }
                } else if (str3.equals("1") && (i == 34 || i == 35)) {
                    collectionL = qz8.l(new Size(3264, 2448), new Size(3264, 1836), new Size(2448, 2448), new Size(1920, 1920), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                }
            } else if (hv9.g()) {
                if (str3.equals("0")) {
                    if (i == 34) {
                        collectionL = qz8.l(new Size(4128, 3096), new Size(4128, 2322), new Size(3088, 3088), new Size(3264, 2448), new Size(3264, 1836), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    } else if (i == 35) {
                        collectionL = qz8.l(new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                    }
                } else if (str3.equals("1") && (i == 34 || i == 35)) {
                    collectionL = qz8.l(new Size(2576, 1932), new Size(2560, 1440), new Size(1920, 1920), new Size(2048, 1536), new Size(2048, 1152), new Size(1920, 1080));
                }
            } else if (hv9.e()) {
                if (str3.equals("0") && i == 256) {
                    collectionL = qz8.k(new Size(9280, 6944));
                }
            } else if (hv9.f()) {
                if (i == 35) {
                    collectionL = qz8.l(new Size(3840, 2160), new Size(3264, 2448), new Size(3200, 2400), new Size(2688, 1512), new Size(2592, 1944), new Size(2592, 1940), new Size(1920, 1440));
                }
            } else if (hv9.b()) {
                if (i == 35) {
                    collectionL = qz8.l(new Size(4032, 3024), new Size(4000, 3000), new Size(3264, 2448), new Size(3200, 2400), new Size(3024, 3024), new Size(2976, 2976), new Size(2448, 2448));
                }
            } else if (!hv9.i()) {
                cba.g("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
            } else if (str3.equals("1") && i == 35) {
                collectionL = qz8.l(new Size(1280, 720), new Size(1920, 1080), new Size(2304, 1296), new Size(640, 360), new Size(177, 144), new Size(2336, 1080), new Size(2400, 1080), new Size(1920, 824), new Size(1088, 1088), new Size(1728, 1728), new Size(2736, 2736), new Size(1824, 712));
            }
            Collection<?> collection = collectionL;
            if (!collection.isEmpty()) {
                arrayList.removeAll(collection);
            }
        }
        if (arrayList.isEmpty()) {
            cba.g("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        Size[] sizeArr3 = (Size[]) arrayList.toArray(new Size[0]);
        linkedHashMap.put(Integer.valueOf(i), sizeArr3);
        return (Size[]) sizeArr3.clone();
    }
}
