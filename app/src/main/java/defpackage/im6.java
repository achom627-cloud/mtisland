package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.media.MediaCodec;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class im6 extends em6 {
    public final u57 j = new u57();
    public boolean k = true;
    public final StringBuilder l = new StringBuilder();
    public boolean m = false;
    public final ArrayList n = new ArrayList();

    public final void a(jm6 jm6Var) {
        q01 q01Var = jm6Var.g;
        int i = q01Var.c;
        td5 td5Var = q01Var.b;
        p01 p01Var = this.b;
        if (i != -1) {
            this.m = true;
            int i2 = p01Var.c;
            List list = jm6.j;
            if (list.indexOf(Integer.valueOf(i)) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
            p01Var.c = i;
        }
        Range rangeA = q01Var.a();
        Range range = gx.h;
        boolean zEquals = rangeA.equals(range);
        StringBuilder sb = this.l;
        if (!zEquals) {
            zx4 zx4Var = (zx4) p01Var.d;
            fw fwVar = q01.f;
            boolean zEquals2 = ((Range) zx4Var.c(fwVar, range)).equals(range);
            zx4 zx4Var2 = (zx4) p01Var.d;
            if (zEquals2) {
                zx4Var2.r(fwVar, rangeA);
            } else if (!((Range) zx4Var2.c(fwVar, range)).equals(rangeA)) {
                this.k = false;
                String str = "Different ExpectedFrameRateRange values; current = " + ((Range) ((zx4) p01Var.d).c(fwVar, range)) + ", new = " + rangeA;
                cba.c("ValidatingBuilder", str);
                sb.append(str);
            }
        }
        fw fwVar2 = qp7.O;
        Integer num = (Integer) td5Var.c(fwVar2, 0);
        Objects.requireNonNull(num);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            p01Var.getClass();
            if (iIntValue != 0) {
                ((zx4) p01Var.d).r(fwVar2, num);
            }
        }
        fw fwVar3 = qp7.P;
        Integer num2 = (Integer) td5Var.c(fwVar3, 0);
        Objects.requireNonNull(num2);
        int iIntValue2 = num2.intValue();
        if (iIntValue2 != 0) {
            p01Var.getClass();
            if (iIntValue2 != 0) {
                ((zx4) p01Var.d).r(fwVar3, num2);
            }
        }
        u77 u77Var = q01Var.e;
        ry4 ry4Var = (ry4) p01Var.f;
        HashSet hashSet = (HashSet) p01Var.b;
        ry4Var.a.putAll((Map) u77Var.a);
        this.c.addAll(jm6Var.c);
        this.d.addAll(jm6Var.d);
        p01Var.c(q01Var.d);
        this.e.addAll(jm6Var.e);
        hm6 hm6Var = jm6Var.f;
        if (hm6Var != null) {
            this.n.add(hm6Var);
        }
        InputConfiguration inputConfiguration = jm6Var.i;
        if (inputConfiguration != null) {
            this.g = inputConfiguration;
        }
        ArrayList arrayList = jm6Var.a;
        LinkedHashSet<ex> linkedHashSet = this.a;
        linkedHashSet.addAll(arrayList);
        hashSet.addAll(Collections.unmodifiableList(q01Var.a));
        ArrayList arrayList2 = new ArrayList();
        for (ex exVar : linkedHashSet) {
            arrayList2.add(exVar.a);
            Iterator it = exVar.b.iterator();
            while (it.hasNext()) {
                arrayList2.add((db2) it.next());
            }
        }
        if (!arrayList2.containsAll(hashSet)) {
            cba.b("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.k = false;
            sb.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
        }
        int i3 = jm6Var.h;
        int i4 = this.h;
        if (i3 != i4 && i3 != 0 && i4 != 0) {
            cba.b("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
            this.k = false;
            sb.append("Invalid configuration due to that two non-default session types are set");
        } else if (i3 != 0) {
            this.h = i3;
        }
        ex exVar2 = jm6Var.b;
        if (exVar2 != null) {
            ex exVar3 = this.i;
            if (exVar3 == exVar2 || exVar3 == null) {
                this.i = exVar2;
            } else {
                cba.b("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.k = false;
                sb.append("Invalid configuration due to that two different postview output configs are set");
            }
        }
        p01Var.e(td5Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac A[EDGE_INSN: B:37:0x00ac->B:38:0x00dd BREAK  A[LOOP:0: B:16:0x0039->B:47:?]] */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00ac, please report this as an issue */
    public final jm6 b() {
        fw fwVar;
        Range range;
        if (!this.k) {
            ev2.o("Unsupported session configuration combination");
            return null;
        }
        ArrayList arrayList = new ArrayList(this.a);
        u57 u57Var = this.j;
        if (u57Var.a) {
            Collections.sort(arrayList, new di1(1, u57Var));
        }
        int i = this.h;
        p01 p01Var = this.b;
        if (i == 1) {
            p01Var.getClass();
            if (arrayList.size() == 2 && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    db2 db2Var = ((ex) obj).a;
                    db2Var.getClass();
                    if (oz3.d(db2Var.j, MediaCodec.class)) {
                        HashSet hashSet = (HashSet) p01Var.b;
                        hashSet.getClass();
                        if (!hashSet.isEmpty()) {
                            Iterator it = hashSet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    zx4 zx4Var = (zx4) p01Var.d;
                                    fwVar = q01.f;
                                    range = (Range) zx4Var.c(fwVar, gx.h);
                                    if (range != null) {
                                        break;
                                    }
                                    if (((Number) range.getUpper()).intValue() >= 120) {
                                        range = null;
                                    } else {
                                        range = null;
                                    }
                                    if (range != null) {
                                        break;
                                    }
                                    Range range2 = new Range(30, range.getUpper());
                                    cba.b("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range2);
                                    ((zx4) p01Var.d).r(fwVar, range2);
                                    break;
                                }
                                db2 db2Var2 = (db2) it.next();
                                db2Var2.getClass();
                                if (oz3.d(db2Var2.j, MediaCodec.class)) {
                                    break;
                                }
                            }
                        } else {
                            zx4 zx4Var2 = (zx4) p01Var.d;
                            fwVar = q01.f;
                            range = (Range) zx4Var2.c(fwVar, gx.h);
                            if (range != null) {
                                break;
                            }
                            if (((Number) range.getUpper()).intValue() >= 120 || !oz3.d(range.getLower(), range.getUpper())) {
                                range = null;
                            }
                            if (range != null) {
                                break;
                            }
                            Range range3 = new Range(30, range.getUpper());
                            cba.b("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range3);
                            ((zx4) p01Var.d).r(fwVar, range3);
                            break;
                        }
                    }
                }
            }
        }
        return new jm6(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), p01Var.f(), this.n.isEmpty() ? null : new as3(2, this), this.g, this.h, this.i);
    }

    public final boolean c() {
        return this.m && this.k;
    }
}
