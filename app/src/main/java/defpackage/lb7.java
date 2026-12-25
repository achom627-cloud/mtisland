package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lb7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ rb7 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb7(rb7 rb7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = rb7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                long j = ((p95) obj).a;
                return new lb7(this.a0, (rp1) obj2, 0).x(mm7Var);
            case 1:
                return ((lb7) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((lb7) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        rb7 rb7Var = this.a0;
        switch (i) {
            case 0:
                return new lb7(rb7Var, rp1Var, 0);
            case 1:
                return new lb7(rb7Var, rp1Var, 1);
            default:
                return new lb7(rb7Var, rp1Var, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:184:0x036a  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bb  */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        nm nmVarB;
        qc1 qc1Var;
        Object nc1Var;
        Object nmVar;
        CharSequence text;
        int i2;
        nm nmVar2;
        int i3 = this.Y;
        ci3 ci3Var = ci3.U;
        hr1 hr1Var = hr1.U;
        rb7 rb7Var = this.a0;
        mm7 mm7Var = mm7.a;
        switch (i3) {
            case 0:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                    } else {
                        if (i4 != 2) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(obj);
                    }
                    return mm7Var;
                }
                fy9.e(obj);
                this.Z = 1;
                if (rb7Var.s(this) == hr1Var) {
                    return hr1Var;
                }
                ch5 ch5VarA = rb7.a(rb7Var);
                if (ch5VarA != null) {
                    String str = (String) ch5VarA.U;
                    long j = ((ad7) ch5VarA.V).a;
                    hm5 hm5Var = rb7Var.i;
                    if (hm5Var != null) {
                        this.Z = 2;
                        Object objG = (str.length() == 0 || ad7.c(j)) ? mm7Var : t7a.g(hm5Var.a, new hf(hm5Var, new r(hm5Var, str, j, (rp1) null, 2), null, 20), this);
                        if (objG != hr1Var) {
                            objG = mm7Var;
                        }
                        if (objG == hr1Var) {
                            return hr1Var;
                        }
                    }
                }
                return mm7Var;
            case 1:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    if (ad7.c(rb7Var.n().b) || !rb7Var.j()) {
                        i = 1;
                        nmVarB = null;
                    } else {
                        nmVarB = u9a.b(rb7Var.n());
                        nm nmVarD = u9a.d(rb7Var.n(), rb7Var.n().a.V.length());
                        nm nmVarC = u9a.c(rb7Var.n(), rb7Var.n().a.V.length());
                        lm lmVar = new lm(nmVarD);
                        lmVar.a(nmVarC);
                        nm nmVarB2 = lmVar.b();
                        int iF = ad7.f(rb7Var.n().b);
                        rb7Var.c.n(rb7.e(nmVarB2, faa.a(iF, iF)));
                        rb7Var.q(ci3Var);
                        i = 1;
                        rb7Var.a.e = true;
                    }
                    if (nmVarB != null && (qc1Var = rb7Var.g) != null) {
                        nc1 nc1VarE = do8.e(nmVarB);
                        this.Z = i;
                        ((ec) qc1Var).a.l().setPrimaryClip(nc1VarE.a);
                        if (mm7Var == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    qc1 qc1Var2 = rb7Var.g;
                    if (qc1Var2 != null) {
                        this.Z = 1;
                        ClipData primaryClip = ((ec) qc1Var2).a.l().getPrimaryClip();
                        nc1Var = primaryClip != null ? new nc1(primaryClip) : null;
                        if (nc1Var == hr1Var) {
                            return hr1Var;
                        }
                    }
                    return mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                    nc1Var = obj;
                } else {
                    if (i6 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    nmVar = obj;
                    ci3Var = ci3Var;
                }
                nmVar2 = (nm) nmVar;
                if (nmVar2 != null && rb7Var.j()) {
                    lm lmVar2 = new lm(u9a.d(rb7Var.n(), rb7Var.n().a.V.length()));
                    lmVar2.a(nmVar2);
                    nm nmVarB3 = lmVar2.b();
                    nm nmVarC2 = u9a.c(rb7Var.n(), rb7Var.n().a.V.length());
                    lm lmVar3 = new lm(nmVarB3);
                    lmVar3.a(nmVarC2);
                    nm nmVarB4 = lmVar3.b();
                    int length = nmVar2.V.length() + ad7.f(rb7Var.n().b);
                    rb7Var.c.n(rb7.e(nmVarB4, faa.a(length, length)));
                    rb7Var.q(ci3Var);
                    rb7Var.a.e = true;
                }
                return mm7Var;
                nc1 nc1Var2 = (nc1) nc1Var;
                if (nc1Var2 != null) {
                    this.Z = 2;
                    int i7 = 0;
                    ClipData.Item itemAt = nc1Var2.a.getItemAt(0);
                    if (itemAt == null || (text = itemAt.getText()) == null) {
                        ci3Var = ci3Var;
                        nmVar = null;
                    } else if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        annotationArr.getClass();
                        int length2 = annotationArr.length - 1;
                        if (length2 >= 0) {
                            int i8 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i8];
                                if (oz3.d(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned.getSpanStart(annotation);
                                    int spanEnd = spanned.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    Parcel parcelObtain = Parcel.obtain();
                                    byte[] bArrDecode = Base64.decode(value, i7);
                                    parcelObtain.unmarshall(bArrDecode, i7, bArrDecode.length);
                                    parcelObtain.setDataPosition(i7);
                                    long j2 = ef1.j;
                                    long j3 = j2;
                                    long jG = kd7.c;
                                    long jG2 = jG;
                                    n63 n63Var = null;
                                    j63 j63Var = null;
                                    k63 k63Var = null;
                                    String string = null;
                                    v10 v10Var = null;
                                    dc7 dc7Var = null;
                                    ga7 ga7Var = null;
                                    io6 io6Var = null;
                                    while (true) {
                                        if (parcelObtain.dataAvail() > 1) {
                                            byte b = parcelObtain.readByte();
                                            i7 = i7;
                                            if (b != 1) {
                                                ci3Var = ci3Var;
                                                if (b != 2) {
                                                    parcelObtain = parcelObtain;
                                                    spanned = spanned;
                                                    if (b == 3) {
                                                        if (parcelObtain.dataAvail() >= 4) {
                                                            n63Var = new n63(parcelObtain.readInt());
                                                            ci3Var = ci3Var;
                                                            parcelObtain = parcelObtain;
                                                            spanned = spanned;
                                                        } else {
                                                            arrayList.add(new mm(new px6(j2, jG, n63Var, j63Var, k63Var, (n53) null, string, jG2, v10Var, dc7Var, (kf4) null, j3, ga7Var, io6Var, 49152), spanStart, spanEnd));
                                                        }
                                                    } else if (b == 4) {
                                                        if (parcelObtain.dataAvail() >= 1) {
                                                            byte b2 = parcelObtain.readByte();
                                                            j63Var = new j63((b2 != 0 && b2 == 1) ? 1 : i7);
                                                            parcelObtain = parcelObtain;
                                                            spanned = spanned;
                                                        } else {
                                                            arrayList.add(new mm(new px6(j2, jG, n63Var, j63Var, k63Var, (n53) null, string, jG2, v10Var, dc7Var, (kf4) null, j3, ga7Var, io6Var, 49152), spanStart, spanEnd));
                                                        }
                                                    } else if (b == 5) {
                                                        if (parcelObtain.dataAvail() >= 1) {
                                                            byte b3 = parcelObtain.readByte();
                                                            if (b3 == 0) {
                                                                i2 = i7;
                                                            } else if (b3 == 1) {
                                                                i2 = 65535;
                                                            } else if (b3 == 3) {
                                                                i2 = 2;
                                                            } else if (b3 == 2) {
                                                                i2 = 1;
                                                            } else {
                                                                i2 = i7;
                                                            }
                                                            k63Var = new k63(i2);
                                                            parcelObtain = parcelObtain;
                                                            spanned = spanned;
                                                        } else {
                                                            arrayList.add(new mm(new px6(j2, jG, n63Var, j63Var, k63Var, (n53) null, string, jG2, v10Var, dc7Var, (kf4) null, j3, ga7Var, io6Var, 49152), spanStart, spanEnd));
                                                        }
                                                    } else if (b == 6) {
                                                        string = parcelObtain.readString();
                                                    } else {
                                                        if (b != 7) {
                                                            if (b == 8) {
                                                                if (parcelObtain.dataAvail() >= 4) {
                                                                    v10Var = new v10(parcelObtain.readFloat());
                                                                    parcelObtain = parcelObtain;
                                                                    spanned = spanned;
                                                                }
                                                            } else if (b == 9) {
                                                                if (parcelObtain.dataAvail() >= 8) {
                                                                    dc7Var = new dc7(parcelObtain.readFloat(), parcelObtain.readFloat());
                                                                    ci3Var = ci3Var;
                                                                    parcelObtain = parcelObtain;
                                                                    spanned = spanned;
                                                                }
                                                            } else if (b == 10) {
                                                                if (parcelObtain.dataAvail() >= 8) {
                                                                    int i9 = ef1.k;
                                                                    long j4 = parcelObtain.readLong();
                                                                    long j5 = j4 & 63;
                                                                    if (j5 >= 16) {
                                                                        j4 = (j4 & (-64)) | (j5 + 1);
                                                                    }
                                                                    j3 = j4;
                                                                }
                                                            } else if (b != 11) {
                                                                if (b == 12) {
                                                                    if (parcelObtain.dataAvail() >= 20) {
                                                                        int i10 = ef1.k;
                                                                        long j6 = parcelObtain.readLong();
                                                                        long j7 = j6 & 63;
                                                                        if (j7 >= 16) {
                                                                            j6 = (j6 & (-64)) | (j7 + 1);
                                                                        }
                                                                        i7 = i7;
                                                                        parcelObtain = parcelObtain;
                                                                        io6Var = new io6(j6, (((long) Float.floatToRawIntBits(parcelObtain.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcelObtain.readFloat())) & 4294967295L), parcelObtain.readFloat());
                                                                    }
                                                                }
                                                                spanned = spanned;
                                                            } else if (parcelObtain.dataAvail() >= 4) {
                                                                int i11 = parcelObtain.readInt();
                                                                int i12 = (i11 & 2) != 0 ? 1 : i7;
                                                                int i13 = (i11 & 1) != 0 ? 1 : i7;
                                                                ga7 ga7Var2 = ga7.d;
                                                                ga7 ga7Var3 = ga7.c;
                                                                if (i12 != 0 && i13 != 0) {
                                                                    List listL = qz8.l(ga7Var2, ga7Var3);
                                                                    Integer numValueOf = Integer.valueOf(i7);
                                                                    int size = listL.size();
                                                                    for (int i14 = i7; i14 < size; i14++) {
                                                                        numValueOf = Integer.valueOf(numValueOf.intValue() | ((ga7) listL.get(i14)).a);
                                                                    }
                                                                    ga7Var = new ga7(numValueOf.intValue());
                                                                } else if (i12 != 0) {
                                                                    ga7Var = ga7Var2;
                                                                } else {
                                                                    ga7Var = i13 != 0 ? ga7Var3 : ga7.b;
                                                                }
                                                            }
                                                            arrayList.add(new mm(new px6(j2, jG, n63Var, j63Var, k63Var, (n53) null, string, jG2, v10Var, dc7Var, (kf4) null, j3, ga7Var, io6Var, 49152), spanStart, spanEnd));
                                                        } else if (parcelObtain.dataAvail() >= 5) {
                                                            byte b4 = parcelObtain.readByte();
                                                            long j8 = b4 == 1 ? 4294967296L : b4 == 2 ? 8589934592L : 0L;
                                                            jG2 = ld7.a(j8, 0L) ? kd7.c : jaa.g(parcelObtain.readFloat(), j8);
                                                        } else {
                                                            arrayList.add(new mm(new px6(j2, jG, n63Var, j63Var, k63Var, (n53) null, string, jG2, v10Var, dc7Var, (kf4) null, j3, ga7Var, io6Var, 49152), spanStart, spanEnd));
                                                        }
                                                        nmVar2 = (nm) nmVar;
                                                        if (nmVar2 != null) {
                                                            lm lmVar4 = new lm(u9a.d(rb7Var.n(), rb7Var.n().a.V.length()));
                                                            lmVar4.a(nmVar2);
                                                            nm nmVarB5 = lmVar4.b();
                                                            nm nmVarC3 = u9a.c(rb7Var.n(), rb7Var.n().a.V.length());
                                                            lm lmVar5 = new lm(nmVarB5);
                                                            lmVar5.a(nmVarC3);
                                                            nm nmVarB6 = lmVar5.b();
                                                            int length3 = nmVar2.V.length() + ad7.f(rb7Var.n().b);
                                                            rb7Var.c.n(rb7.e(nmVarB6, faa.a(length3, length3)));
                                                            rb7Var.q(ci3Var);
                                                            rb7Var.a.e = true;
                                                        }
                                                    }
                                                } else if (parcelObtain.dataAvail() >= 5) {
                                                    byte b5 = parcelObtain.readByte();
                                                    long j9 = b5 == 1 ? 4294967296L : b5 == 2 ? 8589934592L : 0L;
                                                    jG = ld7.a(j9, 0L) ? kd7.c : jaa.g(parcelObtain.readFloat(), j9);
                                                } else {
                                                    spanned = spanned;
                                                    arrayList.add(new mm(new px6(j2, jG, n63Var, j63Var, k63Var, (n53) null, string, jG2, v10Var, dc7Var, (kf4) null, j3, ga7Var, io6Var, 49152), spanStart, spanEnd));
                                                }
                                                parcelObtain = parcelObtain;
                                                spanned = spanned;
                                            } else if (parcelObtain.dataAvail() >= 8) {
                                                int i15 = ef1.k;
                                                long j10 = parcelObtain.readLong();
                                                long j11 = j10 & 63;
                                                j2 = j11 < 16 ? j10 : (j10 & (-64)) | (j11 + 1);
                                            }
                                            i7 = i7;
                                        } else {
                                            i7 = i7;
                                        }
                                        ci3Var = ci3Var;
                                        spanned = spanned;
                                        arrayList.add(new mm(new px6(j2, jG, n63Var, j63Var, k63Var, (n53) null, string, jG2, v10Var, dc7Var, (kf4) null, j3, ga7Var, io6Var, 49152), spanStart, spanEnd));
                                    }
                                } else {
                                    i7 = i7;
                                    ci3Var = ci3Var;
                                    spanned = spanned;
                                }
                                if (i8 != length2) {
                                    i8++;
                                    i7 = i7;
                                    ci3Var = ci3Var;
                                    spanned = spanned;
                                }
                            }
                        } else {
                            ci3Var = ci3Var;
                        }
                        String string2 = text.toString();
                        nm nmVar3 = om.a;
                        nmVar = new nm(arrayList.isEmpty() ? null : arrayList, string2);
                    } else {
                        nmVar = new nm(text.toString());
                        ci3Var = ci3Var;
                    }
                    if (nmVar == hr1Var) {
                        return hr1Var;
                    }
                    nmVar2 = (nm) nmVar;
                    if (nmVar2 != null) {
                        lm lmVar6 = new lm(u9a.d(rb7Var.n(), rb7Var.n().a.V.length()));
                        lmVar6.a(nmVar2);
                        nm nmVarB7 = lmVar6.b();
                        nm nmVarC4 = u9a.c(rb7Var.n(), rb7Var.n().a.V.length());
                        lm lmVar7 = new lm(nmVarB7);
                        lmVar7.a(nmVarC4);
                        nm nmVarB8 = lmVar7.b();
                        int length4 = nmVar2.V.length() + ad7.f(rb7Var.n().b);
                        rb7Var.c.n(rb7.e(nmVarB8, faa.a(length4, length4)));
                        rb7Var.q(ci3Var);
                        rb7Var.a.e = true;
                    }
                }
                return mm7Var;
        }
    }
}
