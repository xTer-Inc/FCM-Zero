package com.google.android.libraries.vision.visionkit.pipeline.alt;

import defpackage.AbstractC0023Cf;
import defpackage.Br;
import defpackage.C0363cy;
import defpackage.C0532gk;
import defpackage.En;
import defpackage.Mo;
import defpackage.Oo;
import defpackage.Qo;
import defpackage.To;
import defpackage.Tq;
import defpackage.Vo;
import defpackage.Zm;
import defpackage.Zo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class PipelineException extends Exception {
    private static final String ROOT_CAUSE_DELIMITER = "#vk ";
    private final Zm statusCode;
    private final String statusMessage;
    private final En visionkitStatus;

    public PipelineException(int i, String str) {
        super(AbstractC0023Cf.h(Zm.values()[i].a, ": ", str));
        this.statusCode = Zm.values()[i];
        this.statusMessage = str;
        this.visionkitStatus = null;
    }

    public List<C0532gk> getComponentStatuses() {
        En en = this.visionkitStatus;
        if (en != null) {
            return en.r();
        }
        To to = Vo.e;
        return Zo.h;
    }

    public Oo getRootCauseMessage() {
        Object next;
        Object obj;
        if (!this.statusMessage.contains(ROOT_CAUSE_DELIMITER)) {
            return Mo.a;
        }
        String str = this.statusMessage;
        C0363cy c0363cy = new C0363cy(7);
        str.getClass();
        Qo qo = new Qo(c0363cy, str);
        ArrayList arrayList = new ArrayList();
        while (qo.hasNext()) {
            arrayList.add((String) qo.next());
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        if (!(listUnmodifiableList instanceof List)) {
            Iterator it = listUnmodifiableList.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            obj = next;
        } else {
            if (listUnmodifiableList.isEmpty()) {
                throw new NoSuchElementException();
            }
            obj = listUnmodifiableList.get(listUnmodifiableList.size() - 1);
        }
        return Oo.d((String) obj);
    }

    public Zm getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    private PipelineException(En en) {
        super(AbstractC0023Cf.h(Zm.values()[en.o()].a, ": ", en.q()));
        this.statusCode = Zm.values()[en.o()];
        this.statusMessage = en.q();
        this.visionkitStatus = en;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PipelineException(byte[] bArr) {
        this(En.p(bArr, Tq.c));
        Tq tq = Tq.b;
        Br br = Br.c;
    }
}
