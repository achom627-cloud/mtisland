package defpackage;

import android.media.MediaCodec;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lm6 {
    public final Collection a;
    public final boolean b;
    public final g77 c;
    public final g77 d;
    public final g77 e;
    public final g77 f;
    public final g77 g;

    public lm6(Collection collection, boolean z) {
        this.a = collection;
        this.b = z;
        final int i = 0;
        this.c = new g77(new x83(this) { // from class: km6
            public final /* synthetic */ lm6 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:97:0x0275  */
            /* JADX WARN: Instruction removed from duplicated block: B:97:0x0275, please report this as an issue */
            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                int i3 = 0;
                lm6 lm6Var = this.V;
                switch (i2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (to7 to7Var : lm6Var.a) {
                            boolean z2 = lm6Var.b;
                            to7Var.getClass();
                            jm6 jm6Var = z2 ? to7Var.o : to7Var.p;
                            jm6Var.getClass();
                            arrayList.add(jm6Var);
                            qp7 qp7Var = to7Var.h;
                            qp7Var.getClass();
                            arrayList2.add(qp7Var);
                        }
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((jm6) obj).g.c == 5) {
                                    if (cba.f("CXCP", 6)) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    return lr2.U;
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        fw fwVar = c27.a;
                        ArrayList arrayList3 = new ArrayList(arrayList2);
                        int size2 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList.get(i5);
                            i5++;
                            jm6 jm6Var2 = (jm6) obj2;
                            if (jm6Var2.g.b.U.containsKey(fwVar) && jm6Var2.b().size() != 1) {
                                if (!cba.f("CXCP", 6)) {
                                    return linkedHashMap;
                                }
                                Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + jm6Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                return linkedHashMap;
                            }
                            if (jm6Var2.g.b.U.containsKey(fwVar)) {
                                int size3 = arrayList.size();
                                int i6 = 0;
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj3 = arrayList.get(i7);
                                    i7++;
                                    jm6 jm6Var3 = (jm6) obj3;
                                    if (((qp7) arrayList3.get(i6)).m() == sp7.Z) {
                                        List listB = jm6Var3.b();
                                        listB.getClass();
                                        bj9.f("MeteringRepeating should contain a surface", !listB.isEmpty());
                                        linkedHashMap.put(jm6Var3.b().get(0), 1L);
                                    } else if (jm6Var3.g.b.U.containsKey(fwVar)) {
                                        List listB2 = jm6Var3.b();
                                        listB2.getClass();
                                        if (!listB2.isEmpty()) {
                                            Object obj4 = jm6Var3.b().get(0);
                                            Object objH = jm6Var3.g.b.h(fwVar);
                                            objH.getClass();
                                            linkedHashMap.put(obj4, objH);
                                        }
                                    }
                                    i6++;
                                }
                                if (cba.f("CXCP", 3)) {
                                    return linkedHashMap;
                                }
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                                return linkedHashMap;
                            }
                        }
                        if (cba.f("CXCP", 3)) {
                            return linkedHashMap;
                        }
                        Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                        return linkedHashMap;
                    case 1:
                        Collection<to7> collection2 = lm6Var.a;
                        ArrayList arrayList4 = new ArrayList(ye1.r(collection2, 10));
                        for (to7 to7Var2 : collection2) {
                            boolean z3 = lm6Var.b;
                            to7Var2.getClass();
                            jm6 jm6Var4 = z3 ? to7Var2.o : to7Var2.p;
                            jm6Var4.getClass();
                            arrayList4.add(jm6Var4);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size4 = arrayList4.size();
                        while (i3 < size4) {
                            Object obj5 = arrayList4.get(i3);
                            i3++;
                            jm6 jm6Var5 = (jm6) obj5;
                            List<db2> listB3 = jm6Var5.b();
                            q01 q01Var = jm6Var5.g;
                            for (db2 db2Var : listB3) {
                                td5 td5Var = q01Var.b;
                                fw fwVar2 = bg0.e0;
                                if (!td5Var.U.containsKey(fwVar2) || td5Var.h(fwVar2) == null) {
                                    linkedHashMap2.put(db2Var, Long.valueOf(oz3.d(db2Var.j, MediaCodec.class) ? 1L : 0L));
                                } else {
                                    Object objH2 = td5Var.h(fwVar2);
                                    objH2.getClass();
                                    linkedHashMap2.put(db2Var, objH2);
                                }
                            }
                        }
                        return linkedHashMap2;
                    case 2:
                        im6 im6Var = new im6();
                        for (to7 to7Var3 : lm6Var.a) {
                            boolean z4 = lm6Var.b;
                            to7Var3.getClass();
                            jm6 jm6Var6 = z4 ? to7Var3.o : to7Var3.p;
                            jm6Var6.getClass();
                            im6Var.a(jm6Var6);
                        }
                        return im6Var;
                    case 3:
                        g77 g77Var = lm6Var.e;
                        if (((im6) g77Var.getValue()).c()) {
                            return ((im6) g77Var.getValue()).b();
                        }
                        ev2.r("Check failed.");
                        return null;
                    default:
                        g77 g77Var2 = lm6Var.f;
                        if (!((im6) lm6Var.e.getValue()).c()) {
                            ev2.r("Check failed.");
                            return null;
                        }
                        ex exVar = ((jm6) g77Var2.getValue()).b;
                        if (exVar != null) {
                            ArrayList arrayList5 = new ArrayList();
                            List listB4 = ((jm6) g77Var2.getValue()).b();
                            listB4.getClass();
                            arrayList5.addAll(listB4);
                            db2 db2Var2 = exVar.a;
                            db2Var2.getClass();
                            arrayList5.add(db2Var2);
                            List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
                            if (listUnmodifiableList != null) {
                                return listUnmodifiableList;
                            }
                        }
                        return ((jm6) g77Var2.getValue()).b();
                }
            }
        });
        final int i2 = 1;
        this.d = new g77(new x83(this) { // from class: km6
            public final /* synthetic */ lm6 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:97:0x0275  */
            /* JADX WARN: Instruction removed from duplicated block: B:97:0x0275, please report this as an issue */
            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                int i4 = 0;
                lm6 lm6Var = this.V;
                switch (i3) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (to7 to7Var : lm6Var.a) {
                            boolean z2 = lm6Var.b;
                            to7Var.getClass();
                            jm6 jm6Var = z2 ? to7Var.o : to7Var.p;
                            jm6Var.getClass();
                            arrayList.add(jm6Var);
                            qp7 qp7Var = to7Var.h;
                            qp7Var.getClass();
                            arrayList2.add(qp7Var);
                        }
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj = arrayList.get(i5);
                                i5++;
                                if (((jm6) obj).g.c == 5) {
                                    if (cba.f("CXCP", 6)) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    return lr2.U;
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        fw fwVar = c27.a;
                        ArrayList arrayList3 = new ArrayList(arrayList2);
                        int size2 = arrayList.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            jm6 jm6Var2 = (jm6) obj2;
                            if (jm6Var2.g.b.U.containsKey(fwVar) && jm6Var2.b().size() != 1) {
                                if (!cba.f("CXCP", 6)) {
                                    return linkedHashMap;
                                }
                                Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + jm6Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                return linkedHashMap;
                            }
                            if (jm6Var2.g.b.U.containsKey(fwVar)) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj3 = arrayList.get(i8);
                                    i8++;
                                    jm6 jm6Var3 = (jm6) obj3;
                                    if (((qp7) arrayList3.get(i7)).m() == sp7.Z) {
                                        List listB = jm6Var3.b();
                                        listB.getClass();
                                        bj9.f("MeteringRepeating should contain a surface", !listB.isEmpty());
                                        linkedHashMap.put(jm6Var3.b().get(0), 1L);
                                    } else if (jm6Var3.g.b.U.containsKey(fwVar)) {
                                        List listB2 = jm6Var3.b();
                                        listB2.getClass();
                                        if (!listB2.isEmpty()) {
                                            Object obj4 = jm6Var3.b().get(0);
                                            Object objH = jm6Var3.g.b.h(fwVar);
                                            objH.getClass();
                                            linkedHashMap.put(obj4, objH);
                                        }
                                    }
                                    i7++;
                                }
                                if (cba.f("CXCP", 3)) {
                                    return linkedHashMap;
                                }
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                                return linkedHashMap;
                            }
                        }
                        if (cba.f("CXCP", 3)) {
                            return linkedHashMap;
                        }
                        Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                        return linkedHashMap;
                    case 1:
                        Collection<to7> collection2 = lm6Var.a;
                        ArrayList arrayList4 = new ArrayList(ye1.r(collection2, 10));
                        for (to7 to7Var2 : collection2) {
                            boolean z3 = lm6Var.b;
                            to7Var2.getClass();
                            jm6 jm6Var4 = z3 ? to7Var2.o : to7Var2.p;
                            jm6Var4.getClass();
                            arrayList4.add(jm6Var4);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size4 = arrayList4.size();
                        while (i4 < size4) {
                            Object obj5 = arrayList4.get(i4);
                            i4++;
                            jm6 jm6Var5 = (jm6) obj5;
                            List<db2> listB3 = jm6Var5.b();
                            q01 q01Var = jm6Var5.g;
                            for (db2 db2Var : listB3) {
                                td5 td5Var = q01Var.b;
                                fw fwVar2 = bg0.e0;
                                if (!td5Var.U.containsKey(fwVar2) || td5Var.h(fwVar2) == null) {
                                    linkedHashMap2.put(db2Var, Long.valueOf(oz3.d(db2Var.j, MediaCodec.class) ? 1L : 0L));
                                } else {
                                    Object objH2 = td5Var.h(fwVar2);
                                    objH2.getClass();
                                    linkedHashMap2.put(db2Var, objH2);
                                }
                            }
                        }
                        return linkedHashMap2;
                    case 2:
                        im6 im6Var = new im6();
                        for (to7 to7Var3 : lm6Var.a) {
                            boolean z4 = lm6Var.b;
                            to7Var3.getClass();
                            jm6 jm6Var6 = z4 ? to7Var3.o : to7Var3.p;
                            jm6Var6.getClass();
                            im6Var.a(jm6Var6);
                        }
                        return im6Var;
                    case 3:
                        g77 g77Var = lm6Var.e;
                        if (((im6) g77Var.getValue()).c()) {
                            return ((im6) g77Var.getValue()).b();
                        }
                        ev2.r("Check failed.");
                        return null;
                    default:
                        g77 g77Var2 = lm6Var.f;
                        if (!((im6) lm6Var.e.getValue()).c()) {
                            ev2.r("Check failed.");
                            return null;
                        }
                        ex exVar = ((jm6) g77Var2.getValue()).b;
                        if (exVar != null) {
                            ArrayList arrayList5 = new ArrayList();
                            List listB4 = ((jm6) g77Var2.getValue()).b();
                            listB4.getClass();
                            arrayList5.addAll(listB4);
                            db2 db2Var2 = exVar.a;
                            db2Var2.getClass();
                            arrayList5.add(db2Var2);
                            List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
                            if (listUnmodifiableList != null) {
                                return listUnmodifiableList;
                            }
                        }
                        return ((jm6) g77Var2.getValue()).b();
                }
            }
        });
        final int i3 = 2;
        this.e = new g77(new x83(this) { // from class: km6
            public final /* synthetic */ lm6 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:97:0x0275  */
            /* JADX WARN: Instruction removed from duplicated block: B:97:0x0275, please report this as an issue */
            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                int i5 = 0;
                lm6 lm6Var = this.V;
                switch (i4) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (to7 to7Var : lm6Var.a) {
                            boolean z2 = lm6Var.b;
                            to7Var.getClass();
                            jm6 jm6Var = z2 ? to7Var.o : to7Var.p;
                            jm6Var.getClass();
                            arrayList.add(jm6Var);
                            qp7 qp7Var = to7Var.h;
                            qp7Var.getClass();
                            arrayList2.add(qp7Var);
                        }
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj = arrayList.get(i6);
                                i6++;
                                if (((jm6) obj).g.c == 5) {
                                    if (cba.f("CXCP", 6)) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    return lr2.U;
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        fw fwVar = c27.a;
                        ArrayList arrayList3 = new ArrayList(arrayList2);
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj2 = arrayList.get(i7);
                            i7++;
                            jm6 jm6Var2 = (jm6) obj2;
                            if (jm6Var2.g.b.U.containsKey(fwVar) && jm6Var2.b().size() != 1) {
                                if (!cba.f("CXCP", 6)) {
                                    return linkedHashMap;
                                }
                                Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + jm6Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                return linkedHashMap;
                            }
                            if (jm6Var2.g.b.U.containsKey(fwVar)) {
                                int size3 = arrayList.size();
                                int i8 = 0;
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj3 = arrayList.get(i9);
                                    i9++;
                                    jm6 jm6Var3 = (jm6) obj3;
                                    if (((qp7) arrayList3.get(i8)).m() == sp7.Z) {
                                        List listB = jm6Var3.b();
                                        listB.getClass();
                                        bj9.f("MeteringRepeating should contain a surface", !listB.isEmpty());
                                        linkedHashMap.put(jm6Var3.b().get(0), 1L);
                                    } else if (jm6Var3.g.b.U.containsKey(fwVar)) {
                                        List listB2 = jm6Var3.b();
                                        listB2.getClass();
                                        if (!listB2.isEmpty()) {
                                            Object obj4 = jm6Var3.b().get(0);
                                            Object objH = jm6Var3.g.b.h(fwVar);
                                            objH.getClass();
                                            linkedHashMap.put(obj4, objH);
                                        }
                                    }
                                    i8++;
                                }
                                if (cba.f("CXCP", 3)) {
                                    return linkedHashMap;
                                }
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                                return linkedHashMap;
                            }
                        }
                        if (cba.f("CXCP", 3)) {
                            return linkedHashMap;
                        }
                        Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                        return linkedHashMap;
                    case 1:
                        Collection<to7> collection2 = lm6Var.a;
                        ArrayList arrayList4 = new ArrayList(ye1.r(collection2, 10));
                        for (to7 to7Var2 : collection2) {
                            boolean z3 = lm6Var.b;
                            to7Var2.getClass();
                            jm6 jm6Var4 = z3 ? to7Var2.o : to7Var2.p;
                            jm6Var4.getClass();
                            arrayList4.add(jm6Var4);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size4 = arrayList4.size();
                        while (i5 < size4) {
                            Object obj5 = arrayList4.get(i5);
                            i5++;
                            jm6 jm6Var5 = (jm6) obj5;
                            List<db2> listB3 = jm6Var5.b();
                            q01 q01Var = jm6Var5.g;
                            for (db2 db2Var : listB3) {
                                td5 td5Var = q01Var.b;
                                fw fwVar2 = bg0.e0;
                                if (!td5Var.U.containsKey(fwVar2) || td5Var.h(fwVar2) == null) {
                                    linkedHashMap2.put(db2Var, Long.valueOf(oz3.d(db2Var.j, MediaCodec.class) ? 1L : 0L));
                                } else {
                                    Object objH2 = td5Var.h(fwVar2);
                                    objH2.getClass();
                                    linkedHashMap2.put(db2Var, objH2);
                                }
                            }
                        }
                        return linkedHashMap2;
                    case 2:
                        im6 im6Var = new im6();
                        for (to7 to7Var3 : lm6Var.a) {
                            boolean z4 = lm6Var.b;
                            to7Var3.getClass();
                            jm6 jm6Var6 = z4 ? to7Var3.o : to7Var3.p;
                            jm6Var6.getClass();
                            im6Var.a(jm6Var6);
                        }
                        return im6Var;
                    case 3:
                        g77 g77Var = lm6Var.e;
                        if (((im6) g77Var.getValue()).c()) {
                            return ((im6) g77Var.getValue()).b();
                        }
                        ev2.r("Check failed.");
                        return null;
                    default:
                        g77 g77Var2 = lm6Var.f;
                        if (!((im6) lm6Var.e.getValue()).c()) {
                            ev2.r("Check failed.");
                            return null;
                        }
                        ex exVar = ((jm6) g77Var2.getValue()).b;
                        if (exVar != null) {
                            ArrayList arrayList5 = new ArrayList();
                            List listB4 = ((jm6) g77Var2.getValue()).b();
                            listB4.getClass();
                            arrayList5.addAll(listB4);
                            db2 db2Var2 = exVar.a;
                            db2Var2.getClass();
                            arrayList5.add(db2Var2);
                            List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
                            if (listUnmodifiableList != null) {
                                return listUnmodifiableList;
                            }
                        }
                        return ((jm6) g77Var2.getValue()).b();
                }
            }
        });
        final int i4 = 3;
        this.f = new g77(new x83(this) { // from class: km6
            public final /* synthetic */ lm6 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:97:0x0275  */
            /* JADX WARN: Instruction removed from duplicated block: B:97:0x0275, please report this as an issue */
            @Override // defpackage.x83
            public final Object c() {
                int i5 = i4;
                int i6 = 0;
                lm6 lm6Var = this.V;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (to7 to7Var : lm6Var.a) {
                            boolean z2 = lm6Var.b;
                            to7Var.getClass();
                            jm6 jm6Var = z2 ? to7Var.o : to7Var.p;
                            jm6Var.getClass();
                            arrayList.add(jm6Var);
                            qp7 qp7Var = to7Var.h;
                            qp7Var.getClass();
                            arrayList2.add(qp7Var);
                        }
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i7 = 0;
                            while (i7 < size) {
                                Object obj = arrayList.get(i7);
                                i7++;
                                if (((jm6) obj).g.c == 5) {
                                    if (cba.f("CXCP", 6)) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    return lr2.U;
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        fw fwVar = c27.a;
                        ArrayList arrayList3 = new ArrayList(arrayList2);
                        int size2 = arrayList.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj2 = arrayList.get(i8);
                            i8++;
                            jm6 jm6Var2 = (jm6) obj2;
                            if (jm6Var2.g.b.U.containsKey(fwVar) && jm6Var2.b().size() != 1) {
                                if (!cba.f("CXCP", 6)) {
                                    return linkedHashMap;
                                }
                                Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + jm6Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                return linkedHashMap;
                            }
                            if (jm6Var2.g.b.U.containsKey(fwVar)) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                int i10 = 0;
                                while (i10 < size3) {
                                    Object obj3 = arrayList.get(i10);
                                    i10++;
                                    jm6 jm6Var3 = (jm6) obj3;
                                    if (((qp7) arrayList3.get(i9)).m() == sp7.Z) {
                                        List listB = jm6Var3.b();
                                        listB.getClass();
                                        bj9.f("MeteringRepeating should contain a surface", !listB.isEmpty());
                                        linkedHashMap.put(jm6Var3.b().get(0), 1L);
                                    } else if (jm6Var3.g.b.U.containsKey(fwVar)) {
                                        List listB2 = jm6Var3.b();
                                        listB2.getClass();
                                        if (!listB2.isEmpty()) {
                                            Object obj4 = jm6Var3.b().get(0);
                                            Object objH = jm6Var3.g.b.h(fwVar);
                                            objH.getClass();
                                            linkedHashMap.put(obj4, objH);
                                        }
                                    }
                                    i9++;
                                }
                                if (cba.f("CXCP", 3)) {
                                    return linkedHashMap;
                                }
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                                return linkedHashMap;
                            }
                        }
                        if (cba.f("CXCP", 3)) {
                            return linkedHashMap;
                        }
                        Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                        return linkedHashMap;
                    case 1:
                        Collection<to7> collection2 = lm6Var.a;
                        ArrayList arrayList4 = new ArrayList(ye1.r(collection2, 10));
                        for (to7 to7Var2 : collection2) {
                            boolean z3 = lm6Var.b;
                            to7Var2.getClass();
                            jm6 jm6Var4 = z3 ? to7Var2.o : to7Var2.p;
                            jm6Var4.getClass();
                            arrayList4.add(jm6Var4);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size4 = arrayList4.size();
                        while (i6 < size4) {
                            Object obj5 = arrayList4.get(i6);
                            i6++;
                            jm6 jm6Var5 = (jm6) obj5;
                            List<db2> listB3 = jm6Var5.b();
                            q01 q01Var = jm6Var5.g;
                            for (db2 db2Var : listB3) {
                                td5 td5Var = q01Var.b;
                                fw fwVar2 = bg0.e0;
                                if (!td5Var.U.containsKey(fwVar2) || td5Var.h(fwVar2) == null) {
                                    linkedHashMap2.put(db2Var, Long.valueOf(oz3.d(db2Var.j, MediaCodec.class) ? 1L : 0L));
                                } else {
                                    Object objH2 = td5Var.h(fwVar2);
                                    objH2.getClass();
                                    linkedHashMap2.put(db2Var, objH2);
                                }
                            }
                        }
                        return linkedHashMap2;
                    case 2:
                        im6 im6Var = new im6();
                        for (to7 to7Var3 : lm6Var.a) {
                            boolean z4 = lm6Var.b;
                            to7Var3.getClass();
                            jm6 jm6Var6 = z4 ? to7Var3.o : to7Var3.p;
                            jm6Var6.getClass();
                            im6Var.a(jm6Var6);
                        }
                        return im6Var;
                    case 3:
                        g77 g77Var = lm6Var.e;
                        if (((im6) g77Var.getValue()).c()) {
                            return ((im6) g77Var.getValue()).b();
                        }
                        ev2.r("Check failed.");
                        return null;
                    default:
                        g77 g77Var2 = lm6Var.f;
                        if (!((im6) lm6Var.e.getValue()).c()) {
                            ev2.r("Check failed.");
                            return null;
                        }
                        ex exVar = ((jm6) g77Var2.getValue()).b;
                        if (exVar != null) {
                            ArrayList arrayList5 = new ArrayList();
                            List listB4 = ((jm6) g77Var2.getValue()).b();
                            listB4.getClass();
                            arrayList5.addAll(listB4);
                            db2 db2Var2 = exVar.a;
                            db2Var2.getClass();
                            arrayList5.add(db2Var2);
                            List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
                            if (listUnmodifiableList != null) {
                                return listUnmodifiableList;
                            }
                        }
                        return ((jm6) g77Var2.getValue()).b();
                }
            }
        });
        final int i5 = 4;
        this.g = new g77(new x83(this) { // from class: km6
            public final /* synthetic */ lm6 V;

            {
                this.V = this;
            }

            /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:97:0x0275  */
            /* JADX WARN: Instruction removed from duplicated block: B:97:0x0275, please report this as an issue */
            @Override // defpackage.x83
            public final Object c() {
                int i6 = i5;
                int i7 = 0;
                lm6 lm6Var = this.V;
                switch (i6) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (to7 to7Var : lm6Var.a) {
                            boolean z2 = lm6Var.b;
                            to7Var.getClass();
                            jm6 jm6Var = z2 ? to7Var.o : to7Var.p;
                            jm6Var.getClass();
                            arrayList.add(jm6Var);
                            qp7 qp7Var = to7Var.h;
                            qp7Var.getClass();
                            arrayList2.add(qp7Var);
                        }
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i8 = 0;
                            while (i8 < size) {
                                Object obj = arrayList.get(i8);
                                i8++;
                                if (((jm6) obj).g.c == 5) {
                                    if (cba.f("CXCP", 6)) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    return lr2.U;
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        fw fwVar = c27.a;
                        ArrayList arrayList3 = new ArrayList(arrayList2);
                        int size2 = arrayList.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            Object obj2 = arrayList.get(i9);
                            i9++;
                            jm6 jm6Var2 = (jm6) obj2;
                            if (jm6Var2.g.b.U.containsKey(fwVar) && jm6Var2.b().size() != 1) {
                                if (!cba.f("CXCP", 6)) {
                                    return linkedHashMap;
                                }
                                Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + jm6Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                return linkedHashMap;
                            }
                            if (jm6Var2.g.b.U.containsKey(fwVar)) {
                                int size3 = arrayList.size();
                                int i10 = 0;
                                int i11 = 0;
                                while (i11 < size3) {
                                    Object obj3 = arrayList.get(i11);
                                    i11++;
                                    jm6 jm6Var3 = (jm6) obj3;
                                    if (((qp7) arrayList3.get(i10)).m() == sp7.Z) {
                                        List listB = jm6Var3.b();
                                        listB.getClass();
                                        bj9.f("MeteringRepeating should contain a surface", !listB.isEmpty());
                                        linkedHashMap.put(jm6Var3.b().get(0), 1L);
                                    } else if (jm6Var3.g.b.U.containsKey(fwVar)) {
                                        List listB2 = jm6Var3.b();
                                        listB2.getClass();
                                        if (!listB2.isEmpty()) {
                                            Object obj4 = jm6Var3.b().get(0);
                                            Object objH = jm6Var3.g.b.h(fwVar);
                                            objH.getClass();
                                            linkedHashMap.put(obj4, objH);
                                        }
                                    }
                                    i10++;
                                }
                                if (cba.f("CXCP", 3)) {
                                    return linkedHashMap;
                                }
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                                return linkedHashMap;
                            }
                        }
                        if (cba.f("CXCP", 3)) {
                            return linkedHashMap;
                        }
                        Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                        return linkedHashMap;
                    case 1:
                        Collection<to7> collection2 = lm6Var.a;
                        ArrayList arrayList4 = new ArrayList(ye1.r(collection2, 10));
                        for (to7 to7Var2 : collection2) {
                            boolean z3 = lm6Var.b;
                            to7Var2.getClass();
                            jm6 jm6Var4 = z3 ? to7Var2.o : to7Var2.p;
                            jm6Var4.getClass();
                            arrayList4.add(jm6Var4);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size4 = arrayList4.size();
                        while (i7 < size4) {
                            Object obj5 = arrayList4.get(i7);
                            i7++;
                            jm6 jm6Var5 = (jm6) obj5;
                            List<db2> listB3 = jm6Var5.b();
                            q01 q01Var = jm6Var5.g;
                            for (db2 db2Var : listB3) {
                                td5 td5Var = q01Var.b;
                                fw fwVar2 = bg0.e0;
                                if (!td5Var.U.containsKey(fwVar2) || td5Var.h(fwVar2) == null) {
                                    linkedHashMap2.put(db2Var, Long.valueOf(oz3.d(db2Var.j, MediaCodec.class) ? 1L : 0L));
                                } else {
                                    Object objH2 = td5Var.h(fwVar2);
                                    objH2.getClass();
                                    linkedHashMap2.put(db2Var, objH2);
                                }
                            }
                        }
                        return linkedHashMap2;
                    case 2:
                        im6 im6Var = new im6();
                        for (to7 to7Var3 : lm6Var.a) {
                            boolean z4 = lm6Var.b;
                            to7Var3.getClass();
                            jm6 jm6Var6 = z4 ? to7Var3.o : to7Var3.p;
                            jm6Var6.getClass();
                            im6Var.a(jm6Var6);
                        }
                        return im6Var;
                    case 3:
                        g77 g77Var = lm6Var.e;
                        if (((im6) g77Var.getValue()).c()) {
                            return ((im6) g77Var.getValue()).b();
                        }
                        ev2.r("Check failed.");
                        return null;
                    default:
                        g77 g77Var2 = lm6Var.f;
                        if (!((im6) lm6Var.e.getValue()).c()) {
                            ev2.r("Check failed.");
                            return null;
                        }
                        ex exVar = ((jm6) g77Var2.getValue()).b;
                        if (exVar != null) {
                            ArrayList arrayList5 = new ArrayList();
                            List listB4 = ((jm6) g77Var2.getValue()).b();
                            listB4.getClass();
                            arrayList5.addAll(listB4);
                            db2 db2Var2 = exVar.a;
                            db2Var2.getClass();
                            arrayList5.add(db2Var2);
                            List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
                            if (listUnmodifiableList != null) {
                                return listUnmodifiableList;
                            }
                        }
                        return ((jm6) g77Var2.getValue()).b();
                }
            }
        });
    }

    public final void a(db2 db2Var) {
        rp1 rp1Var;
        Object next;
        jm6 jm6Var;
        db2Var.getClass();
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "Unavailable " + db2Var + ", notify SessionConfig invalid");
        }
        Iterator it = this.a.iterator();
        do {
            rp1Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            to7 to7Var = (to7) next;
            to7Var.getClass();
            jm6Var = this.b ? to7Var.o : to7Var.p;
            jm6Var.getClass();
        } while (!jm6Var.b().contains(db2Var));
        to7 to7Var2 = (to7) next;
        jm6 jm6Var2 = to7Var2 != null ? to7Var2.o : null;
        da2 da2Var = af2.a;
        t7a.e(l69.a(yj4.a.Z), null, null, new i7(jm6Var2, rp1Var, 17), 3);
    }
}
