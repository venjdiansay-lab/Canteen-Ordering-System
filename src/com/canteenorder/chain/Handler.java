package com.canteenorder.chain;

import com.canteenorder.model.OrderRequest;

/**
 * Base handler for Chain of Responsibility.
 * Contract: process() returns true to continue; false to stop.
 */
public abstract class Handler {
    private Handler next;

    public Handler setNext(Handler next) {
        if (this.next == null) this.next = next;
        else this.next.setNext(next);
        return this;
    }

    public void handle(OrderRequest req) {
        if (req == null) return;
        if (process(req) && next != null) next.handle(req);
    }

    protected abstract boolean process(OrderRequest req);
}
